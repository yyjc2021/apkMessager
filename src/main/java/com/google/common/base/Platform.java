package com.google.common.base;

/* loaded from: classes2.dex */
public abstract class Platform {
    public static final JdkPatternCompiler patternCompiler = new JdkPatternCompiler();

    public final class JdkPatternCompiler {
    }

    public static boolean stringIsNullOrEmpty(String string) {
        return string == null || string.isEmpty();
    }
}
