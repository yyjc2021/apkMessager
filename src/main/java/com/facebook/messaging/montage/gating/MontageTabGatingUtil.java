package com.facebook.messaging.montage.gating;

import com.facebook.inject.FbInjector;
import p000X.C0M4;
import p000X.C1Y5;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34581eE;

/* loaded from: classes2.dex */
public final class MontageTabGatingUtil {
    public Boolean A00;
    public Boolean A01;
    public final C273418w A02 = C273518x.A00(98435);

    public MontageTabGatingUtil() {
        if (FbInjector.A02 == null) {
            FbInjector.A00();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 com.facebook.messaging.montage.gating.MontageTabGatingUtil) */
    public static final synchronized void A00(MontageTabGatingUtil montageTabGatingUtil) {
        synchronized (montageTabGatingUtil) {
            C1Y5.A00++;
            montageTabGatingUtil.A01 = null;
            montageTabGatingUtil.A00 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0026 A[Catch: all -> 0x002c, PHI: r0
      0x0026: PHI (r0v2 java.lang.Boolean) = (r0v1 java.lang.Boolean), (r0v9 java.lang.Boolean) binds: [B:19:0x0003, B:21:0x0019] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {, blocks: (B:18:0x0001, B:20:0x0005, B:22:0x001b, B:23:0x0026), top: B:29:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A01() {
        boolean zA00;
        Boolean boolValueOf = this.A00;
        if (boolValueOf == null) {
            C0M4 c0m4 = this.A02.A00;
            boolValueOf = Boolean.valueOf(((C34581eE) c0m4.get()).A00());
            this.A00 = boolValueOf;
            zA00 = boolValueOf == null ? ((C34581eE) c0m4.get()).A00() : boolValueOf.booleanValue();
        }
        return zA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0026 A[Catch: all -> 0x002c, PHI: r0
      0x0026: PHI (r0v2 java.lang.Boolean) = (r0v1 java.lang.Boolean), (r0v9 java.lang.Boolean) binds: [B:19:0x0003, B:21:0x0019] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {, blocks: (B:18:0x0001, B:20:0x0005, B:22:0x001b, B:23:0x0026), top: B:29:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A02() {
        boolean zA00;
        Boolean boolValueOf = this.A01;
        if (boolValueOf == null) {
            C0M4 c0m4 = this.A02.A00;
            boolValueOf = Boolean.valueOf(((C34581eE) c0m4.get()).A00());
            this.A01 = boolValueOf;
            zA00 = boolValueOf == null ? ((C34581eE) c0m4.get()).A00() : boolValueOf.booleanValue();
        }
        return zA00;
    }
}
