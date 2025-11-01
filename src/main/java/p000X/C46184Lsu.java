package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Lsu */
/* loaded from: classes9.dex */
public final class C46184Lsu extends AbstractC46195Lt5 {
    public static final String __redex_internal_original_name = "AccountLoginSSOInstagramFragment";
    public FbUserSession A00;
    public NOy A01;
    public C47921MqW A02;
    public C125865w9 A03;
    public final C0M4 A06 = C271918d.A00(32885);
    public final C0M4 A04 = AbstractC44814L6t.A0K(this);
    public final InterfaceC50834Of4 A08 = new C49552NqT(this, 1);
    public final MMk A07 = new C46211LtP(this, 12);
    public final OYd A05 = new C49555NqW(this);

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        this.A02 = (C47921MqW) AbstractC272018e.A05(132360);
        this.A03 = (C125865w9) C28231Dh.A01(requireContext(), 49309);
        Context context = getContext();
        if (context != null) {
            MMk mMk = this.A07;
            InterfaceC50834Of4 interfaceC50834Of4 = this.A08;
            LtL ltL = new LtL(context, interfaceC50834Of4);
            ltL.A00 = interfaceC50834Of4;
            NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, ltL, mMk, "auth_password", "authenticateOperation", "passwordCredentials", false);
            NOy.A03(nOy);
            this.A01 = nOy;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0022 A[PHI: r2
      0x0022: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v0 java.lang.String) binds: [B:30:0x0049, B:23:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        int iA02 = C0DX.A02(548558268);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            String str = "is_msite_sso_eligible";
            if (!intent.hasExtra("is_msite_sso_eligible") || !AbstractC44811L6q.A1Z("is_msite_sso_eligible", intent)) {
                str = "is_msite_sso_uri";
                if (intent.hasExtra("is_msite_sso_uri")) {
                    C83943vC c83943vC = (C83943vC) this.A06.get();
                    AnonymousClass066.A00(this.A00);
                    if (c83943vC.A00(intent.getStringExtra("is_msite_sso_uri"), intent)) {
                        intent.removeExtra(str);
                    }
                }
            }
        }
        C0DX.A08(-1929027663, iA02);
    }
}
