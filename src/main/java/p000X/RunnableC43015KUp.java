package p000X;

import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.montage.composer.cameracore.view.InstructionView;
import com.facebook.resources.p103ui.FbTextView;
import java.util.EnumSet;

/* renamed from: X.KUp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43015KUp implements Runnable {
    public static final String __redex_internal_original_name = "MessengerEffectInstructionController$getShowInstructionRunnable$1";
    public final /* synthetic */ C41694Jlv A00;
    public final /* synthetic */ EnumSet A01;

    public RunnableC43015KUp(C41694Jlv c41694Jlv, EnumSet enumSet) {
        this.A00 = c41694Jlv;
        this.A01 = enumSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41694Jlv c41694Jlv = this.A00;
        EnumSet enumSet = this.A01;
        C43961wV c43961wV = c41694Jlv.A03;
        ((InstructionView) c43961wV.A01()).A0F(enumSet);
        c43961wV.A04();
        C273418w.A0G(c41694Jlv.A02);
        FbDraweeView fbDraweeView = ((InstructionView) c43961wV.A01()).A00;
        if (fbDraweeView != null) {
            fbDraweeView.getDrawable();
        }
        FbTextView fbTextView = ((InstructionView) c43961wV.A01()).A01;
        String.valueOf(fbTextView != null ? fbTextView.getText() : null);
    }
}
