package com.facebook.common.tempfile;

import com.facebook.delayedworker.AbstractDelayedWorker;
import com.google.common.base.Preconditions;
import p000X.AbstractC93764aE;
import p000X.C272118f;
import p000X.L9S;

@Deprecated
/* loaded from: classes9.dex */
public class TempFileDelayedWorker extends AbstractDelayedWorker {
    public L9S A00;

    @Override // com.facebook.delayedworker.AbstractDelayedWorker
    public void A00() {
        this.A00 = (L9S) C272118f.A01(131280);
    }

    @Override // com.facebook.delayedworker.AbstractDelayedWorker
    public void A01() {
        AbstractC93764aE.A0i();
        L9S l9s = this.A00;
        Preconditions.checkNotNull(l9s);
        l9s.A0A();
    }
}
