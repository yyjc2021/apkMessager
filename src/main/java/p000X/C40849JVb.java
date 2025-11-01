package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;

/* renamed from: X.JVb */
/* loaded from: classes8.dex */
public final class C40849JVb {
    public final /* synthetic */ KD9 A00;

    public C40849JVb(KD9 kd9) {
        this.A00 = kd9;
    }

    public void A00(int i, int i2, int i3, int i4) {
        JVW jvw;
        int width;
        int height;
        KD9 kd9 = this.A00;
        if (kd9.A0S != KD9.A0c) {
            if (kd9.A0O != null || C6HW.A07(kd9.A0J.A01())) {
                jvw = kd9.A0K;
                CanvasEditorView canvasEditorView = kd9.A0L;
                width = canvasEditorView.getWidth();
                height = canvasEditorView.getHeight();
            } else {
                jvw = kd9.A0K;
                width = i3 - i;
                height = i4 - i2;
            }
            C42349K4c c42349K4c = jvw.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A11.A0l(width, height);
            ((AbstractC186918qp) c42349K4c.A0W.get()).A00.markerEnd(5505192, (short) 2);
        }
    }
}
