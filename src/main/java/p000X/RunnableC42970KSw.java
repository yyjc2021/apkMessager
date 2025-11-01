package p000X;

import com.facebook.smartcapture.p109ui.view.FaceDirectionHintView;

/* renamed from: X.KSw */
/* loaded from: classes8.dex */
public final class RunnableC42970KSw implements Runnable {
    public static final String __redex_internal_original_name = "FaceDirectionHintView$startLeftAnimation$1";
    public final /* synthetic */ FaceDirectionHintView A00;

    public RunnableC42970KSw(FaceDirectionHintView faceDirectionHintView) {
        this.A00 = faceDirectionHintView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceDirectionHintView faceDirectionHintView = this.A00;
        faceDirectionHintView.A04(new RunnableC42969KSv(faceDirectionHintView));
    }
}
