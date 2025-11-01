package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.Hww, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37756Hww extends C62082rd {
    public static final String __redex_internal_original_name = "PIIPrivacyNuxFragment";
    public FbUserSession A00;
    public GTB A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public final C0M4 A07 = C273318u.A01(requireContext(), 66203);
    public final C273418w A06 = C273518x.A00(67756);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        this.A01 = (GTB) AbstractC272018e.A05(101283);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(351745564);
        C24750yX.A0G(layoutInflater, 0);
        Bundle bundle2 = this.mArguments;
        this.A05 = bundle2 != null ? bundle2.getString("privacy_title") : null;
        Bundle bundle3 = this.mArguments;
        this.A03 = bundle3 != null ? bundle3.getString("privacy_description") : null;
        Bundle bundle4 = this.mArguments;
        this.A04 = bundle4 != null ? bundle4.getString(ECE.A00(5)) : null;
        Bundle bundle5 = this.mArguments;
        this.A02 = bundle5 != null ? bundle5.getString("privacy_url") : null;
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e064c, viewGroup, false);
        C0DX.A08(276705629, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        String str = this.A05;
        if (str != null) {
            TextView textView = (TextView) AbstractC22353AkE.A0G(view, R.id._name_removed__res_0x7f0b117a);
            textView.setText(str);
            AbstractC22355AkG.A16(textView, ECF.A0v(this.A07));
        }
        String str2 = this.A03;
        if (str2 != null) {
            TextView textView2 = (TextView) AbstractC22353AkE.A0G(view, R.id._name_removed__res_0x7f0b117b);
            textView2.setText(str2);
            ECG.A1B(textView2, ECF.A0v(this.A07));
        }
        String str3 = this.A04;
        if (str3 != null) {
            TextView textView3 = (TextView) AbstractC22353AkE.A0G(view, R.id._name_removed__res_0x7f0b1179);
            textView3.setText(str3);
            AbstractC22355AkG.A16(textView3, ECF.A0v(this.A07));
            K0A.A02(textView3, this, view, 22);
        }
        ImageView imageViewA0k = AbstractC36435HSq.A0k(view, R.id._name_removed__res_0x7f0b1178);
        MigColorScheme migColorSchemeA0v = ECF.A0v(this.A07);
        C33291be c33291be = new C33291be();
        c33291be.A01 = Integer.valueOf(C01892.pii_privacy_lock_light);
        int iA03 = AbstractC22362AkN.A03(c33291be, migColorSchemeA0v, C01892.pii_privacy_lock_dark);
        C273418w.A0G(this.A06);
        AbstractC36436HSr.A0y(requireContext(), imageViewA0k, iA03);
    }
}
