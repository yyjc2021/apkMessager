package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;

/* renamed from: X.LtH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46207LtH extends AbstractC46186Lsw {
    public static final String __redex_internal_original_name = "AccountLoginRecSmartAuthPinFragment";
    public AccountCandidateModel A00;
    public FbFragmentActivity A01;
    public boolean A02;
    public final C0M4 A05 = C271818c.A00(132365);
    public final C0M4 A04 = AbstractC44814L6t.A0K(this);
    public final C49N A03 = new LWE(this, 2);
    public final C47731MnG A08 = new C47731MnG(this);
    public final InterfaceC50420ORv A0C = new C49614NrT(this, 1);
    public final C47739MnO A09 = new C47739MnO();
    public final C0M4 A0A = C271818c.A00(132356);
    public final C0M4 A0B = ECF.A0V(this, 132358);
    public final C0M4 A06 = C271818c.A00(132357);
    public final C0M4 A07 = new C27801Bb(this, 49494);

    public static void A03(C46207LtH c46207LtH) {
        c46207LtH.A06.get();
        ((C48669NFw) c46207LtH.A05.get()).A00(ECJ.A09(c46207LtH), C0RG.A03, c46207LtH.A02 ? C0RG.A00 : C0RG.A01);
        c46207LtH.A1f("action_recovery_confirm_received_code", null, false, c46207LtH.A02);
    }

    @Override // p000X.AbstractC46186Lsw, p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) throws PackageManager.NameNotFoundException {
        super.A1S(bundle);
        ((C46964MYj) this.A0B.get()).A01(ECJ.A09(this), C0RG.A00);
    }

    @Override // p000X.AbstractC46186Lsw, p000X.AbstractC44967LEr, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof FbFragmentActivity) {
            this.A01 = (FbFragmentActivity) context;
        }
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-737368161);
        super.onDestroy();
        ((C46964MYj) this.A0B.get()).A00();
        C0DX.A08(-447939497, iA02);
    }

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-474133086);
        super.onDetach();
        this.A01 = null;
        C0DX.A08(100708600, iA02);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-87888242);
        super.onStart();
        FbFragmentActivity fbFragmentActivity = this.A01;
        if (fbFragmentActivity != null) {
            fbFragmentActivity.A5G(this.A03);
        }
        C18O.A0C().A05(this);
        ((C48669NFw) this.A05.get()).A01(C0RG.A0u);
        C0M4 c0m4 = this.A0A;
        NFA nfa = (NFA) c0m4.get();
        InterfaceC50420ORv interfaceC50420ORv = this.A0C;
        C24750yX.A0G(interfaceC50420ORv, 0);
        nfa.A00 = interfaceC50420ORv;
        NFA nfa2 = (NFA) c0m4.get();
        String str = nfa2.A01;
        nfa2.A01 = null;
        if (str != null) {
            this.A02 = true;
            this.A09.A00 = str;
            ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) this).A02).A05 = str;
            A03(this);
        }
        C0DX.A08(-1720145930, iA02);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(90156072);
        super.onStop();
        ((NFA) this.A0A.get()).A00(this.A0C);
        FbFragmentActivity fbFragmentActivity = this.A01;
        if (fbFragmentActivity != null) {
            fbFragmentActivity.Co8(this.A03);
        }
        C0DX.A08(-295056430, iA02);
    }
}
