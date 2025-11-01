package com.facebook.privacy.policyawareencryption;

import com.facebook.jni.HybridData;
import java.util.List;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.JF5;

/* loaded from: classes8.dex */
public final class PAEUtilsJNI {
    public static final JF5 Companion = new JF5();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("policyawareencryption");
    }

    public PAEUtilsJNI(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native KeyPair genKeyPair();

    public static final native List genSealToken(List list, List list2);

    public static final native HybridData initHybrid0();

    public static final native List seal(List list, List list2, List list3);

    public static final native void sealFile(String str, String str2, List list, List list2);

    public static final native void sealFileWithToken(String str, String str2, List list);

    public static final native List unseal(List list, List list2, List list3);

    public static final native void unsealFile(String str, String str2, List list, List list2);

    public static final native void unsealFileWithToken(String str, String str2, List list, List list2);

    public PAEUtilsJNI() {
        this(initHybrid0());
    }
}
