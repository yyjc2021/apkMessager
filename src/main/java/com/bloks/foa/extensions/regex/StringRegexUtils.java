package com.bloks.foa.extensions.regex;

import p000X.C20050pB;

/* loaded from: classes9.dex */
public final class StringRegexUtils {
    public static final StringRegexUtils INSTANCE = new StringRegexUtils();

    static {
        C20050pB.loadLibrary("stringregex-jni");
    }

    public static final native boolean matchesRegex(String str, String str2);
}
