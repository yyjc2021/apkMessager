package p000X;

import android.os.Bundle;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueAutoIdentificationOauthContinueAs;

/* renamed from: X.Lsv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46185Lsv extends AbstractC46195Lt5 {
    public static final String __redex_internal_original_name = "AccountLoginAutoIdentificationOauthContinueAsFragment";
    public FbUserSession A00;
    public boolean A01;
    public final C0M4 A06 = C271918d.A00(670);
    public final C0M4 A02 = AbstractC44811L6q.A0G();
    public final C0M4 A03 = new C27801Bb(this, 49309);
    public final C0M4 A07 = C271918d.A00(16396);
    public final C0M4 A05 = AbstractC44814L6t.A0K(this);
    public final C0M4 A04 = C271918d.A00(115364);
    public final OY4 A0A = new C49551NqS(this, 0);
    public final MMk A0B = new C46211LtP(this, 0);
    public final OZR A09 = new C49550NqR(this, 0);
    public final C47724Mn9 A08 = new C47724Mn9(this);

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        AbstractC44810L6p.A0J(this.A02).A0F(EnumC46611MHt.A0N, A1e());
        this.A01 = false;
    }

    public String A1e() {
        AccountLoginSegueAutoIdentificationOauthContinueAs accountLoginSegueAutoIdentificationOauthContinueAs = (AccountLoginSegueAutoIdentificationOauthContinueAs) ((AbstractC44967LEr) this).A02;
        MHA mha = accountLoginSegueAutoIdentificationOauthContinueAs.A03;
        if (mha == MHA.LOGIN_WITH_GOOGLE_CONFIRMATION) {
            return "ltm_login_with_google";
        }
        String str = mha == MHA.SSO_LIKE_OAUTH ? "sso_like_oauth_" : "auto_identification_continue_as_oauth_login_";
        AccountCandidateModel accountCandidateModel = accountLoginSegueAutoIdentificationOauthContinueAs.A01;
        return AbstractC10760Rg.A0Z(str, (accountCandidateModel == null || accountCandidateModel.firstName == null) ? "non_fully_displayed_" : "fully_displayed_");
    }
}
