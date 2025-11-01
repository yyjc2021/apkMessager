package p000X;

import android.app.Dialog;
import android.os.Bundle;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes6.dex */
public final class CD2 extends CD4 {
    public static final String __redex_internal_original_name = "BarcelonaInstallFullScreen";
    public final BSZ A00;
    public final AbstractC26202CYj A02 = new C25799CDl(6);
    public final InterfaceC30052E6p A01 = new C28300DTu(this, 1);

    public CD2() {
        BSh bShA05 = CHM.A05();
        C23911BQo c23911BQo = new C23911BQo(Integer.valueOf(R.id._name_removed__res_0x7f0b01e1), C01932._name_removed__res_0x7f1e07aa, 96);
        C23913BQq c23913BQq = new C23913BQq(null, C01932._name_removed__res_0x7f1e07ab, 768);
        BSP bsp = new BSP(C01932._name_removed__res_0x7f1e035d);
        C23930BRh c23930BRh = new C23930BRh();
        this.A00 = new BSZ(bShA05, new P1K(2132019750, 2132019749, 2132019746, 2132019745, 1), new C23929BRg(2132018647, 2132018644, 2132018645, 2132018646, AbstractC22353AkE.A03(getContext(), EnumC41571rt.A0z), 0), c23930BRh, bsp, (C23887BPo) null, c23911BQo, c23913BQq, 384);
    }

    @Override // p000X.CHM, p000X.AbstractC37359Hoh, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setOnShowListener(new DialogInterfaceOnShowListenerC22880AtC(dialogA0y, 4));
        return dialogA0y;
    }
}
