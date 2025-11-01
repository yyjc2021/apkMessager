package com.facebook.bpf;

import java.util.HashMap;
import p000X.AbstractC15440fG;
import p000X.C17950lL;
import p000X.C18960nH;

/* loaded from: classes.dex */
public final class BpfCounters {
    public static final boolean A00;

    public static final native void closeBpfMapImpl(int i);

    public static final native void getBpfCountersImpl(HashMap map, int i);

    public static final native int openBpfMapImpl(String str);

    static {
        boolean z;
        if (AbstractC15440fG.A00.length() == 0) {
            z = false;
        } else {
            try {
                C17950lL.loadLibrary("bpfcounters");
                z = true;
            } catch (UnsatisfiedLinkError e) {
                C18960nH.A06(BpfCounters.class, "Could not load bpfcounters library", e);
                C18960nH.A03(BpfCounters.class, "Consider adding dependency on bpfcounters-jni");
                z = false;
            }
        }
        A00 = z;
    }
}
