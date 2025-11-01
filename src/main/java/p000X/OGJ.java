package p000X;

import android.os.Handler;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class OGJ implements Runnable {
    public static Handler A05 = null;
    public static final String __redex_internal_original_name = "AsyncTaskLoader$LoadTask";
    public final FutureTask A00;
    public final AtomicBoolean A01;
    public final AtomicBoolean A02;
    public volatile Integer A03;
    public final /* synthetic */ LLu A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OGJ(LLu lLu) {
        this();
        this.A04 = lLu;
    }

    public void A00(Object obj) {
        Handler handlerA09;
        synchronized (OGJ.class) {
            handlerA09 = A05;
            if (handlerA09 == null) {
                handlerA09 = AnonymousClass001.A09();
                A05 = handlerA09;
            }
        }
        handlerA09.post(new RunnableC50032O9o(this, obj));
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A04.A04();
    }

    public OGJ() {
        this.A03 = C0RG.A00;
        this.A01 = new AtomicBoolean();
        this.A02 = new AtomicBoolean();
        this.A00 = new OLI(this, new LAp(this, 0));
    }
}
