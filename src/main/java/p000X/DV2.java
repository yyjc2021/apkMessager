package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes6.dex */
public final class DV2 implements InterfaceC90334Jk {
    public static final DV2 A00 = new DV2();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0780, (ViewGroup) null);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return viewInflate;
    }
}
