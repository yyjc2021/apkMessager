package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;

/* renamed from: X.KYr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43121KYr implements Runnable {
    public static final String __redex_internal_original_name = "MultimediaEditorView$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ CanvasEditorView A04;

    public RunnableC43121KYr(CanvasEditorView canvasEditorView, int i, int i2, int i3, int i4) {
        this.A04 = canvasEditorView;
        this.A03 = i;
        this.A00 = i2;
        this.A02 = i3;
        this.A01 = i4;
    }

    @Override // java.lang.Runnable
    public void run() {
        CanvasEditorView canvasEditorView = this.A04;
        int i = this.A03;
        int i2 = this.A00;
        int i3 = this.A02;
        int i4 = this.A01;
        C40849JVb c40849JVb = canvasEditorView.A0B;
        if (c40849JVb == null || i3 == 0 || i4 == 0) {
            return;
        }
        KD9 kd9 = c40849JVb.A00;
        if (kd9.A0S == KD9.A0c) {
            C42349K4c c42349K4c = kd9.A0K.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A11.A0l(i, i2);
        }
    }
}
