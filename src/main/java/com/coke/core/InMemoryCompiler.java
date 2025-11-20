package com.coke.core;


import javax.tools.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.util.*;

/**
 * @author wuq
 * @version 1.0.0
 * @class InMemoryCompiler.java
 * @department R&D Center
 * @date 2025/11/20 09:17
 * @desc
 */
public class InMemoryCompiler {

    public static class MemoryJavaFileObject extends SimpleJavaFileObject {
        private final String code;
        private ByteArrayOutputStream byteCode;

        public MemoryJavaFileObject(String name, String code) {
            super(URI.create("string:///" + name.replace('.', '/') + Kind.SOURCE.extension), Kind.SOURCE);
            this.code = code;
        }

        public MemoryJavaFileObject(String name, String code, Kind kind) {
            super(URI.create("string:///" + name.replace('.', '/') + kind.extension), kind);
            this.code = code;
        }

        @Override
        public CharSequence getCharContent(boolean ignoreEncodingErrors) {
            return code;
        }

        @Override
        public OutputStream openOutputStream() {
            return byteCode = new ByteArrayOutputStream();
        }

        public byte[] getByteCode() {
            return byteCode != null ? byteCode.toByteArray() : new byte[0];
        }
    }

    public static Class<?> compile(String className, String sourceCode, ClassLoader parentClassLoader)

            throws IOException, ClassNotFoundException {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            throw new IllegalStateException("Run with JDK, not JRE!");
        }

        MemoryJavaFileObject sourceFile = new MemoryJavaFileObject(className, sourceCode);
        List<MemoryJavaFileObject> outputFiles = new ArrayList<>();

        StandardJavaFileManager fileManager = compiler.getStandardFileManager(null, null, null);
        JavaFileManager delegating = new ForwardingJavaFileManager<JavaFileManager>(fileManager) {
            @Override
            public JavaFileObject getJavaFileForOutput(Location location, String className,
                                                       JavaFileObject.Kind kind, FileObject sibling) {
                MemoryJavaFileObject outputFile = new MemoryJavaFileObject(className, sourceCode, kind);
                outputFiles.add(outputFile);
                return outputFile;
            }
        };

        JavaCompiler.CompilationTask task = compiler.getTask(
                null, delegating, null, null, null, Collections.singletonList(sourceFile)
        );
        boolean success = false;
        try {
            success = task.call();
        } catch (Throwable throwable) {
            System.out.println("---->" + throwable.getMessage());
        }
//        if (!success) {
//            throw new RuntimeException("Compilation failed for class: " + className);
//        }

        // 构建 Map<simpleClassName, byte[]>
        Map<String, byte[]> classBytes = new HashMap<>();
        for (MemoryJavaFileObject obj : outputFiles) {
            String uri = obj.toUri().toString();
            if (uri.startsWith("string:///") && uri.endsWith(".class")) {
                String simpleName = uri.substring("string:///".length(), uri.length() - ".class".length());
                classBytes.put(simpleName, obj.getByteCode());
            }
        }

        // 自定义 ClassLoader
        return new ClassLoader(parentClassLoader) {
            @Override
            protected Class<?> findClass(String name) throws ClassNotFoundException {
                byte[] buf = classBytes.get(name);
                if (buf != null && buf.length > 0) {
                    return defineClass(name, buf, 0, buf.length);
                }
                return super.findClass(name);
            }
        }.loadClass(className);
    }
}
