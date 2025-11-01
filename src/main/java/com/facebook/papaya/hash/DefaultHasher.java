package com.facebook.papaya.hash;

import p000X.C20050pB;
import p000X.C47297Mfk;

/* loaded from: classes9.dex */
public final class DefaultHasher {
    public static final C47297Mfk Companion = new C47297Mfk();

    static {
        C20050pB.loadLibrary("papaya-hash");
    }

    public static final native long nativeHash(String str);
}
