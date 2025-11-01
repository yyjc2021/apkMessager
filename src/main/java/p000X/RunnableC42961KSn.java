package p000X;

import com.facebook.rtc.views.self.SelfOverlayContentView;

/* renamed from: X.KSn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42961KSn implements Runnable {
    public static final String __redex_internal_original_name = "SelfOverlayContentView$fadeOutInstructionAnimationRunnable$1";
    public final /* synthetic */ SelfOverlayContentView A00;

    public RunnableC42961KSn(SelfOverlayContentView selfOverlayContentView) {
        this.A00 = selfOverlayContentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SelfOverlayContentView selfOverlayContentView = this.A00;
        AbstractC165627oS.A0I(selfOverlayContentView.A08.A01()).setListener(new C39076Ifn(selfOverlayContentView, 6));
    }
}
