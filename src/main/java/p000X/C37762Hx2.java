package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;

/* renamed from: X.Hx2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37762Hx2 extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentAwarenessFragment";
    public FbUserSession A00;
    public PaymentsLoggingSessionData A01;
    public InterfaceC44457Kwz A02;
    public InterfaceC44319Kue A03;
    public KFE A04;
    public final C0M4 A05 = new C271918d(this, 99056);
    public final C0M4 A08 = C271818c.A00(49324);
    public final C0M4 A07 = C271818c.A00(132002);
    public final C0M4 A06 = C271918d.A00(68409);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A04 = (KFE) AbstractC165617oR.A0l(this, 115208);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-801058225);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e009b);
        C0DX.A08(-1946091359, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1180022981);
        AbstractC36439HSu.A0b(((C40790JSk) this.A05.get()).A01).A02();
        super.onDestroy();
        C0DX.A08(-1873524078, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC47321Mg9.A00(((C6UO) this.A08.get()).A00, null);
        EnumC46592MHa enumC46592MHa = (EnumC46592MHa) this.mArguments.getSerializable(AbstractC44809L6o.A00(511));
        ThreadSummary threadSummary = (ThreadSummary) this.mArguments.getParcelable(C18M.A00(36));
        KFE kfe = this.A04;
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        InterfaceC44319Kue interfaceC44319KueB4t = kfe.B4t(fbUserSession, threadSummary, enumC46592MHa);
        this.A03 = interfaceC44319KueB4t;
        interfaceC44319KueB4t.D0p(new KFA(this));
        if (this.A03 instanceof C38967IdB) {
            C40790JSk c40790JSk = (C40790JSk) this.A05.get();
            FbUserSession fbUserSession2 = this.A00;
            AnonymousClass066.A00(fbUserSession2);
            JOJ joj = new JOJ(this);
            C85303yD c85303yDA0A = ECG.A0A(fbUserSession2, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(I6C.class, null, "P2pNuxQuery", null, "fbandroid", null, -1150510636, 0, 2596824053L, 2596824053L, false, true)));
            C2AH c2ahA0o = ECI.A0o(c40790JSk.A02, new KJ7(c40790JSk, 8), c85303yDA0A);
            EnumC39721Itq enumC39721Itq = EnumC39721Itq.A01;
            C0M4 c0m4 = c40790JSk.A01;
            AbstractC36439HSu.A0b(c0m4).A04(new C37820Hy2(joj, c40790JSk, 7), c2ahA0o, enumC39721Itq);
            if (AbstractC36439HSu.A0b(c0m4).A09(enumC39721Itq)) {
                C37762Hx2 c37762Hx2 = joj.A00;
                ((NMB) c37762Hx2.A07.get()).A04(PaymentsFlowStep.A1T, c37762Hx2.A01, "payflows_api_init");
            }
        }
        ((ViewGroup) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0581)).addView((View) this.A03);
    }
}
