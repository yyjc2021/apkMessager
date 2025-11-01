package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;

/* renamed from: X.Cuk */
/* loaded from: classes6.dex */
public final class C27419Cuk {
    public void A00(View view) {
        try {
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
            B42 b42 = new B42();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("ENTRYPOINT", "account_settings");
            b42.setArguments(bundleA0G);
            AbstractC22352AkD.A17(b42, interfaceC875145mA00, "safe_website_browsing_fragment");
        } catch (IllegalStateException unused) {
            Context context = view.getContext();
            if (context instanceof FragmentActivity) {
                B42 b422 = new B42();
                C0X0 c0x0BH4 = ((FragmentActivity) context).BH4();
                C24750yX.A0C(c0x0BH4);
                C0A7 c0a7 = new C0A7(c0x0BH4);
                c0a7.A0S(b422, "safe_website_browsing_fragment", R.id._name_removed__res_0x7f0b08f6);
                c0a7.A06();
            }
        }
    }
}
