package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CD9 extends CDA {
    public static final String __redex_internal_original_name = "Fb4aSocialProofInstallScreen";
    public final BSZ A00;
    public final AbstractC26202CYj A01 = new C25799CDl(0);
    public final String A02 = "M4A_Fb4aSocialProofInstallScreen";
    public final AtomicBoolean A03;
    public final C0K4 A04;
    public final C26541CfP A05;

    public CD9() {
        C0K4 c0k4A00 = C29681Dwa.A00(C0RG.A0C, C29681Dwa.A01(this, 7), 8);
        C08O c08oA1G = AbstractC93734aB.A1G(C23131Axi.class);
        this.A04 = AbstractC22352AkD.A0C(C29681Dwa.A01(c0k4A00, 9), C29679DwY.A00(this, c0k4A00, 31), C29679DwY.A00(c0k4A00, null, 30), c08oA1G);
        this.A05 = new C26541CfP();
        this.A03 = new AtomicBoolean(true);
        BSh bShA05 = CHM.A05();
        C23911BQo c23911BQo = new C23911BQo(Integer.valueOf(R.id._name_removed__res_0x7f0b01e1), C01932._name_removed__res_0x7f1e01f3, 96);
        C23913BQq c23913BQq = new C23913BQq(null, C01932._name_removed__res_0x7f1e01f5, 768);
        BSP bsp = new BSP(C01932._name_removed__res_0x7f1e035d);
        C23930BRh c23930BRh = new C23930BRh();
        C23929BRg c23929BRgA07 = CHM.A07(this);
        P1K p1kA06 = CHM.A06();
        C23887BPo c23887BPo = new C23887BPo();
        c23887BPo.A02 = R.id._name_removed__res_0x7f0b080b;
        c23887BPo.A01 = R.id._name_removed__res_0x7f0b080a;
        c23887BPo.A00 = R.id._name_removed__res_0x7f0b0695;
        c23887BPo.A03 = 2132033243;
        c23887BPo.A04 = 2132033244;
        c23887BPo.A05 = 2132033245;
        c23887BPo.A06 = 2132033252;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = new BSZ(bShA05, p1kA06, c23929BRgA07, c23930BRh, bsp, c23887BPo, c23911BQo, c23913BQq);
    }

    @Override // p000X.CDA, p000X.CHM, p000X.AbstractC37359Hoh, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        Window window = dialogA0y.getWindow();
        if (window != null) {
            window.clearFlags(2);
        }
        dialogA0y.setOnShowListener(new DialogInterfaceOnShowListenerC22880AtC(dialogA0y, 6));
        return dialogA0y;
    }

    @Override // p000X.CHM, p000X.C09Z, androidx.fragment.app.Fragment
    public void onAttach(Context context) throws OxInstallSdkException {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        C27468Cvc c27468Cvc = new C27468Cvc(this);
        C26541CfP c26541CfP = this.A05;
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BLK.class, null, "M4aFb4aSocialProofQuery", null, "fbandroid", null, 1853559041, 0, 2187584159L, 2187584159L, false, true));
        Executor executorA10 = AbstractC22358AkJ.A10();
        C1E6.A0E(new C28533DcN(c27468Cvc, c26541CfP, 28), AbstractC93744aC.A0T(fbUserSessionA0K, c84793wtA0F), executorA10);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-530553549);
        super.onDestroyView();
        this.A03.set(false);
        C0DX.A08(859564427, iA02);
    }
}
