package p000X;

import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;

/* renamed from: X.KYq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43120KYq implements Runnable {
    public static final String __redex_internal_original_name = "MultimediaEditorView$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ CanvasEditorView A04;

    public RunnableC43120KYq(CanvasEditorView canvasEditorView, int i, int i2, int i3, int i4) {
        this.A04 = canvasEditorView;
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
    }

    @Override // java.lang.Runnable
    public void run() {
        C40849JVb c40849JVb = this.A04.A0B;
        if (c40849JVb != null) {
            c40849JVb.A00(this.A01, this.A03, this.A02, this.A00);
        }
    }
}
