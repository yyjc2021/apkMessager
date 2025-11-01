package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.montage.composer.cameracore.view.InstructionView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbTextView;
import java.util.EnumSet;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Jlv */
/* loaded from: classes8.dex */
public final class C41694Jlv {
    public int A00;
    public Context A01;
    public C273418w A02;
    public C43961wV A03;
    public Runnable A04;
    public ExecutorService A05;
    public boolean A06;

    public static final void A00(C41694Jlv c41694Jlv, String str) {
        FbTextView fbTextView = ((InstructionView) c41694Jlv.A03.A01()).A01;
        if (fbTextView != null) {
            fbTextView.setText(str);
        }
    }

    public static final void A01(C41694Jlv c41694Jlv, String str) throws Resources.NotFoundException {
        if (str != null) {
            InstructionView instructionView = (InstructionView) c41694Jlv.A03.A01();
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            int dimensionPixelSize = instructionView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900b2);
            FbDraweeView fbDraweeView = instructionView.A00;
            if (fbDraweeView != null) {
                C2F8 c2f8A01 = C2F8.A01(uriA04);
                c2f8A01.A06 = new C78303kQ(dimensionPixelSize, dimensionPixelSize, 2048.0f, 0.6666667f);
                C2CD c2cdA04 = c2f8A01.A04();
                CallerContext callerContext = InstructionView.A03;
                AbstractC1286864n.A05(fbDraweeView, fbDraweeView.A00.A01(), C53Y.A01(c2cdA04), callerContext);
            }
        }
    }

    public final void A02(String str) {
        if (str == null || this.A06) {
            return;
        }
        A00(this, str);
        this.A03.A01();
        ExecutorService executorService = this.A05;
        EnumSet enumSetOf = EnumSet.of(EnumC39739Iu8.A03);
        C24750yX.A0C(enumSetOf);
        executorService.execute(new RunnableC43015KUp(this, enumSetOf));
    }
}
