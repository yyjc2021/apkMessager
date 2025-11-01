package com.facebook.p116ui.choreographer;

import android.view.Choreographer;
import p000X.AbstractC56277RzT;
import p000X.C0M4;
import p000X.C1CI;
import p000X.C271818c;
import p000X.RunnableC59674TvA;
import p000X.Tv8;
import p000X.Tv9;
import p000X.UAL;

/* loaded from: classes4.dex */
public class DefaultChoreographerWrapper_API16 implements UAL {
    public Choreographer A00;
    public final C0M4 A01 = new C271818c(16424);

    @Override // p000X.UAL
    public void Chx(AbstractC56277RzT abstractC56277RzT) {
        C0M4 c0m4 = this.A01;
        if (!((C1CI) c0m4.get()).A0A()) {
            ((C1CI) c0m4.get()).A04(new Tv8(this, abstractC56277RzT));
            return;
        }
        Choreographer choreographer = this.A00;
        if (choreographer == null) {
            choreographer = Choreographer.getInstance();
            this.A00 = choreographer;
        }
        choreographer.postFrameCallback(abstractC56277RzT.A03());
    }

    @Override // p000X.UAL
    public void Chy(AbstractC56277RzT abstractC56277RzT) {
        C0M4 c0m4 = this.A01;
        if (!((C1CI) c0m4.get()).A0A()) {
            ((C1CI) c0m4.get()).A04(new Tv9(this, abstractC56277RzT));
            return;
        }
        Choreographer choreographer = this.A00;
        if (choreographer == null) {
            choreographer = Choreographer.getInstance();
            this.A00 = choreographer;
        }
        choreographer.postFrameCallbackDelayed(abstractC56277RzT.A03(), 400L);
    }

    @Override // p000X.UAL
    public void Cok(AbstractC56277RzT abstractC56277RzT) {
        C0M4 c0m4 = this.A01;
        if (!((C1CI) c0m4.get()).A0A()) {
            ((C1CI) c0m4.get()).A04(new RunnableC59674TvA(this, abstractC56277RzT));
            return;
        }
        Choreographer choreographer = this.A00;
        if (choreographer == null) {
            choreographer = Choreographer.getInstance();
            this.A00 = choreographer;
        }
        choreographer.removeFrameCallback(abstractC56277RzT.A03());
    }
}
