package p000X;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.HxJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37778HxJ extends C62082rd implements InterfaceC83863v3 {
    public static final String __redex_internal_original_name = "FreeMessengerOptinPreferenceFragment";
    public CompoundButton.OnCheckedChangeListener A00;
    public CompoundButton A01;
    public FbUserSession A02;
    public InterfaceC879347t A03;
    public InterfaceC44476KxI A04;
    public FbTextView A05;
    public final C0M4 A09 = new C271918d(this, 115185);
    public final C0M4 A07 = C271818c.A00(16702);
    public final C0M4 A06 = C271818c.A00(16424);
    public final C0M4 A08 = AbstractC36436HSr.A0Z();

    public static void A01(C37778HxJ c37778HxJ, boolean z) {
        String string;
        String string2;
        int i;
        c37778HxJ.A01.setOnCheckedChangeListener(null);
        c37778HxJ.A01.setChecked(z);
        c37778HxJ.A01.setOnCheckedChangeListener(c37778HxJ.A00);
        if (z) {
            string = c37778HxJ.getString(2132022867);
            string2 = c37778HxJ.getString(2132022868);
            i = 2132022869;
        } else {
            string = c37778HxJ.getString(2132022870);
            string2 = c37778HxJ.getString(2132022871);
            i = 2132022872;
        }
        String string3 = c37778HxJ.getString(i);
        FbTextView fbTextView = c37778HxJ.A05;
        String strA12 = AbstractC10760Rg.A12(string, "<br><br>", string2, "<br><br>", string3);
        if (strA12 == null) {
            strA12 = "";
        }
        fbTextView.setText(Html.fromHtml(strA12));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = ECJ.A09(this);
        this.A00 = new K1O(this, 5);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "orca_free_messenger_pref";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(631569420);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e082a);
        C0DX.A08(-1005762406, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1806666257);
        super.onPause();
        J7R j7r = (J7R) this.A09.get();
        j7r.A03.remove(this.A04);
        if (this.A03 != null) {
            ((C41771sF) this.A07.get()).A0N(this.A03);
        }
        C0DX.A08(-1253169766, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-581296404);
        super.onResume();
        if (this.A04 == null) {
            this.A03 = new KIH(this, 1);
            this.A04 = new KIQ(this);
        }
        J7R j7r = (J7R) this.A09.get();
        j7r.A03.add(this.A04);
        C0DX.A08(-1940257664, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A05 = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b069b);
        Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1731);
        toolbar.A0L(2132022862);
        K07.A02(toolbar, this, 73);
        toolbar.A0J(R.menu._name_removed__res_0x7f0f0001);
        View actionView = toolbar.A0F().findItem(R.id._name_removed__res_0x7f0b172a).getActionView();
        C06D.A02(actionView);
        CompoundButton compoundButton = (CompoundButton) actionView.requireViewById(R.id._name_removed__res_0x7f0b0055);
        this.A01 = compoundButton;
        compoundButton.setOnCheckedChangeListener(this.A00);
        A01(this, AbstractC93734aB.A0t(this.A08).A05("free_messenger_features_banner"));
    }
}
