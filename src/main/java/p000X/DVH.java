package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes6.dex */
public final class DVH implements InterfaceC90334Jk {
    public static final DVH A00 = new DVH();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        CEM cem = new CEM(context, null, 0, 0);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e047a, cem);
        AbstractC07540Bh.A02(cem, R.id._name_removed__res_0x7f0b0d88).setBackground(null);
        return cem;
    }
}
