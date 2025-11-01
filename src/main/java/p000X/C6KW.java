package p000X;

import android.os.Handler;

/* renamed from: X.6KW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KW {
    public final Handler A00;
    public final C6K2 A01;

    public C6KW(Handler handler, C6K2 c6k2) {
        this.A00 = c6k2 == null ? null : handler;
        this.A01 = c6k2;
    }

    public void A00(final int i) {
        final C6K2 c6k2 = this.A01;
        Handler handler = this.A00;
        if (handler == null || c6k2 == null) {
            return;
        }
        handler.post(new Runnable() { // from class: X.RRk
            public static final String __redex_internal_original_name = "HeroRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C6K2 c6k22 = c6k2;
                c6k22.A09.BDJ().Bq5(i);
            }
        });
    }

    public void A01(final int i, final long j) {
        final C6K2 c6k2 = this.A01;
        Handler handler = this.A00;
        if (handler == null || c6k2 == null) {
            return;
        }
        handler.post(new Runnable() { // from class: X.RTr
            public static final String __redex_internal_original_name = "HeroRendererEventListener$EventDispatcher$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() {
                C6K2 c6k22 = c6k2;
                int i2 = i;
                long j2 = j;
                if (c6k22.A0C.gen.min_consecutive_dropped_frames_notification_threshold > 0) {
                    InterfaceC56023RuT interfaceC56023RuT = c6k22.A09;
                    AbstractC116665e2.A01(interfaceC56023RuT, "onConsecutiveDroppedFrames count:%d, elapsedMs:%d", AbstractC50863Ofy.A1Z(Integer.valueOf(i2), j2));
                    interfaceC56023RuT.BDJ().A01.C2H(i2, j2);
                }
            }
        });
    }

    public void A02(final String str) {
        final C6K2 c6k2 = this.A01;
        Handler handler = this.A00;
        if (handler == null || c6k2 == null) {
            return;
        }
        handler.post(new Runnable() { // from class: X.OlF
            public static final String __redex_internal_original_name = "HeroRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                C6K2 c6k22 = c6k2;
                c6k22.A09.BDJ().Bw5(str, false);
            }
        });
    }

    public void A03(final byte[] bArr, final long j) {
        final C6K2 c6k2 = this.A01;
        Handler handler = this.A00;
        if (handler == null || c6k2 == null) {
            return;
        }
        handler.post(new Runnable() { // from class: X.RTq
            public static final String __redex_internal_original_name = "HeroRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C6K2 c6k22 = c6k2;
                c6k22.A09.BDJ().CHB(bArr, j);
            }
        });
    }
}
