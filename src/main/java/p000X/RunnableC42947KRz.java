package p000X;

import com.facebook.messaging.montage.composer.cameracore.view.InstructionView;

/* renamed from: X.KRz */
/* loaded from: classes8.dex */
public final class RunnableC42947KRz implements Runnable {
    public static final String __redex_internal_original_name = "InstructionView$fadeOutInstructionAnimationRunnable$1";
    public final /* synthetic */ InstructionView A00;

    public RunnableC42947KRz(InstructionView instructionView) {
        this.A00 = instructionView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.animate().alpha(0.0f);
    }
}
