package p000X;

import android.os.Handler;

/* renamed from: X.6Ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132396Ks {
    public final Handler A00;
    public final InterfaceC164977n4 A01;

    public C132396Ks(Handler handler, InterfaceC164977n4 interfaceC164977n4) {
        if (interfaceC164977n4 == null) {
            handler = null;
        } else if (handler == null) {
            AbstractC116205dI.A01(handler);
            throw C0RU.createAndThrow();
        }
        this.A00 = handler;
        this.A01 = interfaceC164977n4;
    }

    public void A00(final C132756Mc c132756Mc, final C53583QPp c53583QPp) {
        Handler handler = this.A00;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.6PU
                public static final String __redex_internal_original_name = "AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda6";

                @Override // java.lang.Runnable
                public final void run() {
                    C132396Ks c132396Ks = this;
                    c132396Ks.A01.BqE(c132756Mc, c53583QPp);
                }
            });
        }
    }

    public void A01(final C6P2 c6p2) {
        synchronized (c6p2) {
        }
        Handler handler = this.A00;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.6Po
                public static final String __redex_internal_original_name = "AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda10";

                @Override // java.lang.Runnable
                public final void run() {
                    C132396Ks c132396Ks = this;
                    C6P2 c6p22 = c6p2;
                    synchronized (c6p22) {
                    }
                    c132396Ks.A01.BqA(c6p22);
                }
            });
        }
    }

    public void A02(final String str, final long j) {
        Handler handler = this.A00;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.6PT
                public static final String __redex_internal_original_name = "AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8";

                @Override // java.lang.Runnable
                public final void run() {
                    C132396Ks c132396Ks = this.A01;
                    c132396Ks.A01.Bq7(str, j);
                }
            });
        }
    }
}
