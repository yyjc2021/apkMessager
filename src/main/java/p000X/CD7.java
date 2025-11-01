package p000X;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes6.dex */
public final class CD7 extends CDA {
    public static final String __redex_internal_original_name = "Fb4aInstallFullScreen";
    public final BSZ A00;
    public final AbstractC26202CYj A01 = new C25799CDl(0);

    public CD7() {
        BSh bShA05 = CHM.A05();
        int i = C01932._name_removed__res_0x7f1e01f3;
        Integer numValueOf = Integer.valueOf(R.id._name_removed__res_0x7f0b01e1);
        C23911BQo c23911BQo = new C23911BQo(numValueOf, i, 96);
        C23913BQq c23913BQq = new C23913BQq(numValueOf, C01932._name_removed__res_0x7f1e01f5, 512);
        BSP bsp = new BSP(C01932._name_removed__res_0x7f1e035d);
        C23930BRh c23930BRh = new C23930BRh();
        this.A00 = new BSZ(bShA05, CHM.A06(), CHM.A07(this), c23930BRh, bsp, (C23887BPo) null, c23911BQo, c23913BQq, 384);
    }

    @Override // p000X.CDA, p000X.CHM, p000X.AbstractC37359Hoh, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        Window window = dialogA0y.getWindow();
        if (window != null) {
            window.clearFlags(2);
        }
        dialogA0y.setOnShowListener(new DDK(dialogA0y, this, 5));
        return dialogA0y;
    }
}
