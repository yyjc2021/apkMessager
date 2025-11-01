package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.montage.composer.cameracore.view.InstructionView;
import com.facebook.orca.R$drawable.C01892;
import java.util.EnumSet;

/* renamed from: X.KRw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42944KRw implements Runnable {
    public static final String __redex_internal_original_name = "MessengerEffectInstructionController$showMaskPlaceholderRunnable$1";
    public final /* synthetic */ C41694Jlv A00;

    public RunnableC42944KRw(C41694Jlv c41694Jlv) {
        this.A00 = c41694Jlv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41694Jlv c41694Jlv = this.A00;
        Context context = c41694Jlv.A01;
        C41694Jlv.A00(c41694Jlv, context.getResources().getString(2132019671));
        C43961wV c43961wV = c41694Jlv.A03;
        InstructionView instructionView = (InstructionView) c43961wV.A01();
        Drawable drawable = context.getDrawable(C01892.mask_placeholder);
        FbDraweeView fbDraweeView = instructionView.A00;
        if (fbDraweeView != null) {
            fbDraweeView.setImageDrawable(drawable);
        }
        InstructionView instructionView2 = (InstructionView) c43961wV.A01();
        EnumSet enumSetOf = EnumSet.of(EnumC39739Iu8.A02, EnumC39739Iu8.A03);
        C24750yX.A0C(enumSetOf);
        instructionView2.A0F(enumSetOf);
        c43961wV.A04();
    }
}
