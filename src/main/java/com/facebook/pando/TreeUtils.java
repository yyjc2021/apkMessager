package com.facebook.pando;

import p000X.C20050pB;
import p000X.C3ES;

/* loaded from: classes2.dex */
public final class TreeUtils {
    public static final C3ES Companion = new C3ES();

    static {
        C20050pB.loadLibrary("pando-jni");
    }

    public static final native String appendWeakRecordIndex(String str, int i);

    public static final native String appendWeakRecordPath(String str, String str2);

    public static final native String canonicalNameFromTemplate(String str, TreeJNI treeJNI);

    public static final native String makeStrongConcatenatedKey(String str, String str2);
}
