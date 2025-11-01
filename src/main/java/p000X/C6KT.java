package p000X;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;

/* renamed from: X.6KT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KT {
    public final Handler A00;
    public final InterfaceC161257gp A01;

    public C6KT(Handler handler, InterfaceC161257gp interfaceC161257gp) {
        if (handler == null) {
            AbstractC116205dI.A01(handler);
            throw C0RU.createAndThrow();
        }
        this.A00 = handler;
        this.A01 = interfaceC161257gp;
    }

    public void A00(final int i, final long j) {
        Handler handler = this.A00;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.RSt
                public static final String __redex_internal_original_name = "VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() {
                    C6KT c6kt = this.A02;
                    int i2 = i;
                    long j2 = j;
                    C6K2 c6k2 = (C6K2) c6kt.A01;
                    if (c6k2.A0C.gen.dropped_frames_notification_threshold > 0) {
                        AbstractC116665e2.A01(c6k2.A09, "onDroppedFrames count:%d, elapsedMs:%d", AbstractC50863Ofy.A1Z(Integer.valueOf(i2), j2));
                    }
                    c6k2.A09.BDJ().A01.C2I(i2, j2);
                }
            });
        }
    }

    public void A01(final C132756Mc c132756Mc, final C53583QPp c53583QPp) {
        Handler handler = this.A00;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.6PS
                public static final String __redex_internal_original_name = "VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda7";

                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public void A02(final C6KV c6kv) {
        Handler handler = this.A00;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.6PW
                public static final String __redex_internal_original_name = "VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    C6KT c6kt = this;
                    C6KV c6kv2 = c6kv;
                    C6K2 c6k2 = (C6K2) c6kt.A01;
                    if (c6k2.A0C.gen.hero_video_listener_ignore_unknown_size_notify && c6kv2 == C6KV.A03) {
                        return;
                    }
                    c6k2.A09.BDJ().Cdo(c6kv2.A02, c6kv2.A01, c6kv2.A00);
                }
            });
        }
    }

    public void A03(final C6P2 c6p2) {
        synchronized (c6p2) {
        }
        Handler handler = this.A00;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.6Pm
                public static final String __redex_internal_original_name = "VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8";

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (c6p2) {
                    }
                }
            });
        }
    }

    public void A04(final Object obj) {
        Handler handler = this.A00;
        if (handler != null) {
            SystemClock.elapsedRealtime();
            handler.post(new Runnable() { // from class: X.Okd
                public static final String __redex_internal_original_name = "VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    C6KT c6kt = this.A00;
                    Object obj2 = obj;
                    C6K2 c6k2 = (C6K2) c6kt.A01;
                    Surface surface = obj2 instanceof Surface ? (Surface) obj2 : null;
                    if (c6k2.A0C.enableVideoEffectsGrootSurfaceViewSupport && surface == null) {
                        return;
                    }
                    InterfaceC56023RuT interfaceC56023RuT = c6k2.A09;
                    interfaceC56023RuT.C2A(surface);
                    interfaceC56023RuT.BDJ().C29();
                }
            });
        }
    }
}
