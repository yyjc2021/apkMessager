package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.fb4a.RawTextInputView;

/* renamed from: X.KQl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42907KQl implements Runnable {
    public static final String __redex_internal_original_name = "RawTextInputView$4";
    public final /* synthetic */ RawTextInputView A00;

    public RunnableC42907KQl(RawTextInputView rawTextInputView) {
        this.A00 = rawTextInputView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RawTextInputView rawTextInputView = this.A00;
        if (rawTextInputView.A00.showSoftInput(rawTextInputView, 2)) {
            return;
        }
        rawTextInputView.A00.toggleSoftInput(2, 0);
        rawTextInputView.A00.showSoftInput(rawTextInputView, 2);
    }
}
