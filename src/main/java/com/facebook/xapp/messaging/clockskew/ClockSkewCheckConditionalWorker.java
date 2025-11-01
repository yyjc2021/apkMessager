package com.facebook.xapp.messaging.clockskew;

import com.facebook.common.callercontext.CallerContextable;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C271818c;
import p000X.C51K;
import p000X.FQN;
import p000X.GKN;
import p000X.InterfaceC162087iA;

/* loaded from: classes7.dex */
public final class ClockSkewCheckConditionalWorker implements InterfaceC162087iA, CallerContextable {
    public final C0M4 A00 = C271818c.A00(100838);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        boolean z = false;
        if (!c51k.A01()) {
            return false;
        }
        try {
            ((GKN) this.A00.get()).A00();
            z = true;
            return true;
        } catch (FQN e) {
            C18960nH.A0H("com.facebook.xapp.messaging.clockskew.ClockSkewCheckConditionalWorker", "Exception in running ClockSkewCheckConditionalWorker", e);
            return z;
        }
    }
}
