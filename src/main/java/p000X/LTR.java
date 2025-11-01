package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.search.SearchEditText;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class LTR extends C62082rd implements CallerContextable {
    public static final String __redex_internal_original_name = "MessengerAccountSearchFragment";
    public View A00;
    public View A01;
    public View A02;
    public View A03;
    public C1CI A04;
    public C44965LEo A05;
    public InterfaceC50411ORm A06;
    public SearchEditText A07;
    public FbUserSession A09;
    public C30851Pw A0A;
    public BlueServiceOperationFactory A0B;
    public C5LB A0C;
    public final C0M4 A0E = AbstractC44811L6q.A0D();
    public String A0D = "";
    public boolean A08 = false;

    public static void A01(LTR ltr) {
        if (ltr.A1V()) {
            C41804Jnv c41804Jnv = new C41804Jnv(ltr.requireContext());
            c41804Jnv.A0B(ltr.getString(ltr.A08 ? 2132029680 : 2132029639));
            c41804Jnv.A0A(ltr.getString(ltr.A08 ? 2132029679 : 2132029638));
            c41804Jnv.A08(DialogInterfaceOnClickListenerC48749NQv.A01(ltr, 16), ltr.getString(2132021612));
            c41804Jnv.A01();
        }
    }

    public static void A02(LTR ltr, String str) {
        Bundle bundleA0G = C18N.A0G();
        String str2 = ltr.A0D;
        String strA0j = AbstractC44810L6p.A0j(ltr.A0A);
        AccountRecoverySearchAccountMethodParams accountRecoverySearchAccountMethodParams = new AccountRecoverySearchAccountMethodParams();
        accountRecoverySearchAccountMethodParams.A0E = str2;
        accountRecoverySearchAccountMethodParams.A04 = "";
        accountRecoverySearchAccountMethodParams.A06 = null;
        accountRecoverySearchAccountMethodParams.A07 = str;
        accountRecoverySearchAccountMethodParams.A02 = strA0j;
        accountRecoverySearchAccountMethodParams.A0A = "";
        accountRecoverySearchAccountMethodParams.A0B = "";
        accountRecoverySearchAccountMethodParams.A0C = null;
        accountRecoverySearchAccountMethodParams.A0I = null;
        accountRecoverySearchAccountMethodParams.A0D = null;
        AbstractC44815L6u.A16(accountRecoverySearchAccountMethodParams);
        bundleA0G.putParcelable("accountRecoverySearchAccountParamsKey", accountRecoverySearchAccountMethodParams);
        C5LB c5lb = ltr.A0C;
        MFH mfh = MFH.A01;
        BlueServiceOperationFactory blueServiceOperationFactory = ltr.A0B;
        c5lb.A04(new C45218La2(ltr, 2), AbstractC44810L6p.A0E(C1EO.A01(bundleA0G, ltr.A09, CallerContext.A06(LTR.class), blueServiceOperationFactory, "account_recovery_search_account", 0, 1017638947)), mfh);
    }

    public static void A03(LTR ltr, String str) {
        AbstractC44813L6s.A13(ltr, 0, 8);
        ltr.A07.A07();
        ltr.A08 = false;
        ltr.A0D = str;
        ListenableFuture listenableFutureA00 = ltr.A05.A00("account_search");
        C1E6.A0C(ltr.A0E, new KJX(ltr, 5), listenableFutureA00);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A0C = AbstractC44814L6t.A0d();
        this.A0B = AbstractC44811L6q.A09();
        this.A05 = (C44965LEo) AbstractC165617oR.A0l(this, 66710);
        this.A04 = (C1CI) C272118f.A01(16424);
        this.A0A = AbstractC44812L6r.A0P();
        this.A09 = ECJ.A09(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-232373260);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e041e);
        C0DX.A08(-1815879039, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-740518104);
        this.A0C.A02();
        super.onDestroy();
        C0DX.A08(-226377215, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-965361589);
        this.A07.A07();
        super.onPause();
        C0DX.A08(435364819, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1155452076);
        super.onResume();
        SearchEditText.A01(this.A07, false);
        C0DX.A08(627583084, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A07 = (SearchEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0044);
        this.A00 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0040);
        this.A02 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b13cd);
        this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
        this.A03 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0045);
        this.A02.setEnabled(C18O.A1T(AbstractC36437HSs.A0J(this.A07)));
        this.A07.addTextChangedListener(new M2q(this, 1));
        this.A07.A01 = new C47748MnX(this);
        ViewOnClickListenerC48818NbV.A01(this.A00, this, 55);
        ViewOnClickListenerC48818NbV.A01(this.A02, this, 56);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            String string = bundle2.getString("user_identifier");
            bundle2.remove("user_identifier");
            if (AbstractC29281Ij.A0A(string)) {
                return;
            }
            A03(this, string);
        }
    }
}
