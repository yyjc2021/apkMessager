package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.HxH */
/* loaded from: classes8.dex */
public final class C37776HxH extends C62082rd implements HRL {
    public static final String __redex_internal_original_name = "ZeroRatingStatusBarFragment";
    public final C273418w A01 = AbstractC22354AkF.A0V(this);
    public final C273418w A02 = C273318u.A00(16396);
    public final C273418w A03 = C273318u.A00(65997);
    public final C273418w A00 = AbstractC93734aB.A0X();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1840442331);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e082f, viewGroup, false);
        K07.A01(viewInflate.findViewById(R.id._name_removed__res_0x7f0b019b), this, 6);
        TextView textViewA0D = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b019d);
        C0M4 c0m4 = this.A01.A00;
        AbstractC22355AkG.A16(textViewA0D, AbstractC22354AkF.A0i(c0m4));
        ImageView imageViewA0k = AbstractC36435HSq.A0k(viewInflate, R.id._name_removed__res_0x7f0b019c);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolean zA04 = AbstractC41985JtG.A04(activity);
            int i = C01903.icon;
            if (zA04) {
                i = C01903.icon_dark;
            }
            imageViewA0k.setImageResource(i);
        }
        TextView textViewA0D2 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b019a);
        textViewA0D2.setTextColor(AbstractC22354AkF.A0i(c0m4).B7L());
        K07.A01(textViewA0D2, this, 7);
        AbstractC165617oR.A11(viewInflate.findViewById(R.id._name_removed__res_0x7f0b0206), -5196872);
        String string = getString(2132018877);
        C24750yX.A0C(string);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "zero_banner_impression");
        C0M4 c0m42 = this.A03.A00;
        String strA09 = ((C36881iW) c0m42.get()).A09(C36881iW.A02());
        String strA0C = ((C36881iW) c0m42.get()).A0C(AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317)));
        if (strA0C == null) {
            strA0C = "";
        }
        if (c62112rgA0A.isSampled()) {
            AbstractC36439HSu.A1K(c62112rgA0A, "auto_messenger_banner", strA09, strA0C);
            c62112rgA0A.A7f("banner_text", string);
            c62112rgA0A.Beo();
        }
        C0DX.A08(329600919, iA02);
        return viewInflate;
    }
}
