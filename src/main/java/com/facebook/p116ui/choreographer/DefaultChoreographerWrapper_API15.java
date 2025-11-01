package com.facebook.p116ui.choreographer;

import android.os.Handler;
import p000X.AbstractC56277RzT;
import p000X.AnonymousClass001;
import p000X.RunnableC59616Ttv;
import p000X.UAL;

/* loaded from: classes11.dex */
public class DefaultChoreographerWrapper_API15 implements UAL {
    public final Handler A00 = AnonymousClass001.A09();

    @Override // p000X.UAL
    public void Chx(AbstractC56277RzT abstractC56277RzT) {
        Handler handler = this.A00;
        Runnable runnableC59616Ttv = abstractC56277RzT.A00;
        if (runnableC59616Ttv == null) {
            runnableC59616Ttv = new RunnableC59616Ttv(abstractC56277RzT);
            abstractC56277RzT.A00 = runnableC59616Ttv;
        }
        handler.postDelayed(runnableC59616Ttv, 0L);
    }

    @Override // p000X.UAL
    public void Chy(AbstractC56277RzT abstractC56277RzT) {
        Handler handler = this.A00;
        Runnable runnableC59616Ttv = abstractC56277RzT.A00;
        if (runnableC59616Ttv == null) {
            runnableC59616Ttv = new RunnableC59616Ttv(abstractC56277RzT);
            abstractC56277RzT.A00 = runnableC59616Ttv;
        }
        handler.postDelayed(runnableC59616Ttv, 417L);
    }

    @Override // p000X.UAL
    public void Cok(AbstractC56277RzT abstractC56277RzT) {
        Handler handler = this.A00;
        Runnable runnableC59616Ttv = abstractC56277RzT.A00;
        if (runnableC59616Ttv == null) {
            runnableC59616Ttv = new RunnableC59616Ttv(abstractC56277RzT);
            abstractC56277RzT.A00 = runnableC59616Ttv;
        }
        handler.removeCallbacks(runnableC59616Ttv);
    }
}
