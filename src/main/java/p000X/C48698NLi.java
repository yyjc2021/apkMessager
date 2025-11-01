package p000X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.orca.R;
import com.facebook.payments.p2p.phases.PaymentPhaseActivity;
import com.facebook.payments.p2p.phases.PaymentPhaseWrapper;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.NLi */
/* loaded from: classes9.dex */
public final class C48698NLi {
    public OUK A01;
    public PaymentPhaseWrapper A02;
    public OY8 A03;
    public ImmutableList A04 = ImmutableList.m410of();
    public int A00 = 0;
    public final C48053Msn A05 = (C48053Msn) AbstractC272018e.A05(132121);

    public static void A00(C48698NLi c48698NLi) {
        C48053Msn c48053Msn = c48698NLi.A05;
        LAp lAp = new LAp(c48698NLi, 19);
        c48053Msn.A02.A08(new C45184LWe(LWn.A00(c48698NLi, 17), c48053Msn, 11), "phase_end_task_key", lAp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(C48698NLi c48698NLi, int i, boolean z) {
        AnonymousClass066.A04(AnonymousClass001.A1S(c48698NLi.A02));
        c48698NLi.A00 = i;
        Object obj = c48698NLi.A01;
        if (!z) {
            FragmentActivity fragmentActivity = (FragmentActivity) obj;
            AnonymousClass066.A04(fragmentActivity.BH4().A0T() > 1);
            fragmentActivity.BH4().A0v();
            return;
        }
        PaymentPhaseWrapper paymentPhaseWrapper = c48698NLi.A02;
        C58462jc c58462jc = paymentPhaseWrapper == null ? null : paymentPhaseWrapper.A00;
        Preconditions.checkNotNull(c58462jc);
        C58462jc c58462jc2 = (C58462jc) AbstractC44812L6r.A0t(c58462jc).get(i);
        PaymentPhaseActivity paymentPhaseActivity = (PaymentPhaseActivity) obj;
        if ("DECISION".equals(c58462jc2.A1M())) {
            String strA0v = c58462jc2.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentDecisionType", -504847939);
            Intent intentA0E = C18N.A0E(paymentPhaseActivity, PaymentPhaseActivity.class);
            intentA0E.putExtras(AbstractC22356AkH.A0B(paymentPhaseActivity));
            intentA0E.putExtra("decision_type_key", strA0v);
            intentA0E.putExtra("is_first_phase_key", false);
            intentA0E.removeExtra("phase_list_key");
            AbstractC22359AkK.A16(paymentPhaseActivity, intentA0E);
            paymentPhaseActivity.finish();
            return;
        }
        int i2 = paymentPhaseActivity.A06.A00;
        paymentPhaseActivity.A02.setVisibility(8);
        paymentPhaseActivity.A03.setVisibility(8);
        paymentPhaseActivity.A01.setVisibility(0);
        OUM oum = paymentPhaseActivity.A08;
        FbUserSession fbUserSession = paymentPhaseActivity.A05;
        AnonymousClass066.A00(fbUserSession);
        C62082rd c62082rdApl = oum.Apl(fbUserSession, paymentPhaseActivity, c58462jc2);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(paymentPhaseActivity);
        int i3 = R.anim._name_removed__res_0x7f010032;
        if (i2 == 0) {
            i3 = 0;
        }
        c0a7A0F.A0F(i3, R.anim._name_removed__res_0x7f010034, R.anim._name_removed__res_0x7f010031, R.anim._name_removed__res_0x7f010035);
        AbstractC44812L6r.A1M(c0a7A0F, c62082rdApl, R.id._name_removed__res_0x7f0b08f6);
        PaymentPhaseActivity.A1A(paymentPhaseActivity);
        NLC nlc = paymentPhaseActivity.A07;
        AnonymousClass066.A00(paymentPhaseActivity.A05);
        MLA mlaA00 = NLC.A00(c58462jc2);
        if (mlaA00 != null) {
            C6UO c6uo = nlc.A00;
            MZp mZpA04 = C45074LNr.A04("init");
            mZpA04.A01(mlaA00);
            c6uo.A06(mZpA04);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C58462jc A02() {
        C58462jc c58462jc;
        PaymentPhaseWrapper paymentPhaseWrapper = this.A02;
        if (paymentPhaseWrapper == null || (c58462jc = paymentPhaseWrapper.A00) == null) {
            return null;
        }
        return (C58462jc) AbstractC44812L6r.A0t(c58462jc).get(this.A00);
    }

    public void A03() {
        PaymentPhaseWrapper paymentPhaseWrapper = this.A02;
        if (paymentPhaseWrapper != null) {
            int i = this.A00 + 1;
            C58462jc c58462jc = paymentPhaseWrapper.A00;
            Preconditions.checkNotNull(c58462jc);
            if (i < AbstractC44812L6r.A0t(c58462jc).size()) {
                A01(this, this.A00 + 1, true);
            } else {
                A00(this);
            }
        }
    }
}
