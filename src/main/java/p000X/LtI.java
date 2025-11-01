package p000X;

import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class LtI extends AbstractC46186Lsw {
    public static final String __redex_internal_original_name = "AccountLoginRecPinFragment";
    public long A00;
    public AccountCandidateModel A01;
    public FbUserSession A02;
    public boolean A03;
    public C46964MYj A04;
    public final C0M4 A09 = AbstractC44811L6q.A0G();
    public final C0M4 A0A = AbstractC36436HSr.A0X();
    public final C47726MnB A07 = new C47726MnB(this);
    public final InterfaceC50420ORv A0B = new C49614NrT(this, 0);
    public final C47738MnN A08 = new C47738MnN();
    public final NFA A0C = (NFA) C272118f.A01(132356);
    public final C47230Med A0D = (C47230Med) C272118f.A01(132357);
    public final C0M4 A05 = AbstractC93744aC.A0H();
    public final C0M4 A06 = new C27801Bb(this, 49494);

    public static void A03(LtI ltI) {
        C0M4 c0m4 = ltI.A0A;
        AbstractC44815L6u.A1F(c0m4, C18N.A0V(c0m4), 725092849);
        if (ltI.A1f("action_recovery_confirm_received_code", null, false, ltI.A03)) {
            A04(ltI, EnumC46611MHt.A2c);
        }
    }

    public static void A04(LtI ltI, EnumC46611MHt enumC46611MHt) {
        HashMap mapA0w = AnonymousClass001.A0w();
        NHM.A01(C0RG.A05, AbstractC44967LEr.A02(ltI), mapA0w);
        NPK npkA0J = AbstractC44810L6p.A0J(ltI.A09);
        AnonymousClass066.A00(ltI.A02);
        npkA0J.A0O(enumC46611MHt, mapA0w);
    }

    @Override // p000X.AbstractC883449r
    public void A16() {
        C18N.A0V(this.A0A).markerEnd(725096125, (short) 2);
    }

    @Override // p000X.AbstractC46186Lsw, p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) throws PackageManager.NameNotFoundException {
        super.A1S(bundle);
        this.A02 = ECJ.A09(this);
        this.A04 = (C46964MYj) AbstractC272018e.A07(requireContext(), 132358);
        this.A00 = C18P.A0D(this.A05);
        C46964MYj c46964MYj = this.A04;
        AnonymousClass066.A00(c46964MYj);
        c46964MYj.A01(this.A02, C0RG.A00);
        A04(this, EnumC46611MHt.A2e);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1370951345);
        super.onDestroy();
        C46964MYj c46964MYj = this.A04;
        AnonymousClass066.A00(c46964MYj);
        c46964MYj.A00();
        C0DX.A08(1714075022, iA02);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(794895234);
        super.onStart();
        NFA nfa = this.A0C;
        InterfaceC50420ORv interfaceC50420ORv = this.A0B;
        C24750yX.A0G(interfaceC50420ORv, 0);
        nfa.A00 = interfaceC50420ORv;
        String str = nfa.A01;
        nfa.A01 = null;
        if (str != null) {
            this.A03 = true;
            ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) this).A02).A05 = str;
            A03(this);
        }
        C0DX.A08(-1999847117, iA02);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-196123321);
        super.onStop();
        this.A0C.A00(this.A0B);
        C0DX.A08(1531832276, iA02);
    }
}
