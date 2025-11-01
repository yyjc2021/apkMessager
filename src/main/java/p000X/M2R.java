package p000X;

import android.content.Context;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceScreen;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class M2R extends LT4 implements Preference.OnPreferenceChangeListener {
    public static final String __redex_internal_original_name = "SemiFreeMessengerOptinPreferenceFragment";
    public M2d A00;
    public C47858MpT A01;
    public FbUserSession A02;
    public final C273418w A03 = C18N.A0L();
    public final C273418w A05 = C273518x.A00(16758);
    public final C273418w A04 = C273518x.A00(32773);
    public final C273418w A06 = C273518x.A00(16691);

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A02 = C18P.A0L(this);
        boolean z = !C273418w.A0B(this.A03).Ac7(((C28991He) AbstractC272018e.A05(69206)).A01(C18M.A00(572)), true);
        Context context = getContext();
        if (context != null) {
            PreferenceScreen preferenceScreenCreatePreferenceScreen = super.A01.createPreferenceScreen(context);
            M2d m2d = new M2d(context);
            m2d.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
            m2d.setTitle(2132032820);
            m2d.setSummary(2132032819);
            m2d.setChecked(z);
            this.A00 = m2d;
            preferenceScreenCreatePreferenceScreen.addPreference(m2d);
            M2d m2d2 = this.A00;
            C24750yX.A0F(m2d2);
            m2d2.setOnPreferenceChangeListener(this);
            A1X(preferenceScreenCreatePreferenceScreen);
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1891741703);
        super.onActivityCreated(bundle);
        Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1433);
        toolbar.A0L(2132032810);
        toolbar.A0P(ViewOnClickListenerC48815NbS.A00(this, 68));
        AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d68).setVisibility(8);
        TextView textViewA0G = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b1430);
        String strA0k = AbstractC10760Rg.A0k(getString(((C40691qE) C273418w.A0D(this.A06)).A05(C18M.A00(438)) ? 2132032817 : 2132032816), "<br><br>", getString(2132032818));
        if (strA0k == null) {
            strA0k = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(strA0k);
        C24750yX.A0C(spannedFromHtml);
        textViewA0G.setText(spannedFromHtml);
        C0DX.A08(-1292162035, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1895217272);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0832, viewGroup, false);
        C0DX.A08(1465237231, iA02);
        return viewInflate;
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        C24750yX.A0G(obj, 1);
        boolean zA1U = AnonymousClass001.A1U(obj);
        C0M4 c0m4 = this.A04.A00;
        boolean z = !zA1U;
        ((C77543iv) c0m4.get()).A01(C18M.A00(572), z);
        ((C77543iv) c0m4.get()).A01(C18M.A00(437), z);
        ((C77543iv) c0m4.get()).A01(C18M.A00(92), z);
        ((C77543iv) c0m4.get()).A01(C18M.A00(48), z);
        ((C77543iv) c0m4.get()).A01(C18M.A00(116), z);
        if (zA1U) {
            Iterator it = ((C2A6) C273418w.A0D(this.A05)).A01.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R(AbstractC36434HSp.A00(379));
            }
        }
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
    }
}
