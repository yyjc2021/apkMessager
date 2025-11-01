package com.facebook.privacy.policyawareencryption;

import com.facebook.jni.HybridData;
import java.util.List;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.JF4;

/* loaded from: classes8.dex */
public final class PAEContextJNI {
    public static final JF4 Companion = new JF4();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("policyawareencryption");
    }

    public PAEContextJNI(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native List getPLEMetadata();

    public static final native HybridData initHybrid0();

    public static final native List initReceiverContext(PAEContextJNI pAEContextJNI, List list, List list2, List list3);

    public static final native void initSenderContext(PAEContextJNI pAEContextJNI, List list, List list2);

    public final native List seal(List list);

    public final native List unseal(List list);

    public PAEContextJNI() {
        this(initHybrid0());
    }
}
