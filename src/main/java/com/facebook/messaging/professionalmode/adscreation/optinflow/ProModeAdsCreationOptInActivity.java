package com.facebook.messaging.professionalmode.adscreation.optinflow;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC76793hO;
import p000X.AbstractC83903v8;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass251;
import p000X.B0W;
import p000X.B0Y;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1tQ;
import p000X.C24398Bf9;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2O6;
import p000X.C34155G9s;
import p000X.C34369GKf;
import p000X.C48707NLu;
import p000X.C62112rg;
import p000X.C93774aF;
import p000X.CLQ;
import p000X.DFH;
import p000X.EnumC25889CIj;
import p000X.U9Q;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ProModeAdsCreationOptInActivity extends FbFragmentActivity {
    public static final U9Q A02 = new C2O6(-3219201, -16503181);
    public final C273418w A00 = AbstractC22354AkF.A0U(this);
    public final C34369GKf A01 = (C34369GKf) AbstractC272018e.A05(99869);

    public static final CLQ A1A(ProModeAdsCreationOptInActivity proModeAdsCreationOptInActivity) {
        String stringExtra = proModeAdsCreationOptInActivity.getIntent().getStringExtra("ad_entrypoint");
        if (stringExtra != null) {
            return CLQ.valueOf(AbstractC93754aD.A0t(stringExtra));
        }
        return null;
    }

    public static final void A1B(FbUserSession fbUserSession, CLQ clq, EnumC25889CIj enumC25889CIj, ProModeAdsCreationOptInActivity proModeAdsCreationOptInActivity) {
        A1C(proModeAdsCreationOptInActivity);
        C48707NLu.A02(proModeAdsCreationOptInActivity, (C48707NLu) AbstractC29061Hl.A06(fbUserSession, 132479), clq, enumC25889CIj, null, true);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(proModeAdsCreationOptInActivity.A01.A00), C18M.A00(1666));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
            B0W b0w = new B0W();
            b0w.A01(C34369GKf.A00(clq), "entrypoint");
            c62112rgA0A.A7h(b0w, "event_data");
            c62112rgA0A.Beo();
        }
        if (enumC25889CIj == EnumC25889CIj.A02) {
            AbstractC272018e.A05(67912);
            C1tQ.A00();
        }
        proModeAdsCreationOptInActivity.finish();
    }

    public static final void A1C(ProModeAdsCreationOptInActivity proModeAdsCreationOptInActivity) {
        CLQ clqA1A = A1A(proModeAdsCreationOptInActivity);
        if ("PRO_MODE_INBOX_QP".equals(clqA1A != null ? clqA1A.name() : null)) {
            Intent intentA00 = ((C34155G9s) C272118f.A01(98400)).A00();
            AbstractC83903v8.A00(intentA00, C0RG.A0A, AbstractC76793hO.A00(290));
            intentA00.setFlags(65536);
            proModeAdsCreationOptInActivity.startActivity(intentA00);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        CLQ clqA1A = A1A(this);
        String stringExtra = getIntent().getStringExtra("ad_action");
        EnumC25889CIj enumC25889CIjValueOf = stringExtra != null ? EnumC25889CIj.valueOf(AbstractC93754aD.A0t(stringExtra)) : null;
        if (clqA1A == null || enumC25889CIjValueOf == null) {
            finish();
            return;
        }
        if (C18O.A1Y(((AnonymousClass251) AbstractC29061Hl.A06(fbUserSessionA0B, 67908)).A00, true)) {
            A1B(fbUserSessionA0B, clqA1A, enumC25889CIjValueOf, this);
        }
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(this);
        setContentView(lithoViewA0N);
        C0M4 c0m4 = this.A00.A00;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        DFH dfhA01 = DFH.A01(this, 68);
        DFH dfhA012 = DFH.A01(this, 69);
        C24750yX.A0H(migColorSchemeA0i, 1, fbUserSessionA0B);
        C24398Bf9 c24398Bf9 = new C24398Bf9();
        c24398Bf9.A03 = migColorSchemeA0i;
        c24398Bf9.A02 = fbUserSessionA0B;
        c24398Bf9.A01 = dfhA01;
        c24398Bf9.A00 = dfhA012;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0N.A10(c24398Bf9);
        C271918d c271918dA00 = C271918d.A00(49152);
        Window window = getWindow();
        if (window != null) {
            int iCsG = AbstractC22354AkF.A0i(c0m4).CsG(A02);
            c271918dA00.get();
            C93774aF.A00(this, window, iCsG, AbstractC22354AkF.A0i(c0m4).BHB());
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01.A00), C18M.A00(1667));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
            B0Y b0y = new B0Y();
            b0y.A01(C34369GKf.A00(clqA1A), "entrypoint");
            c62112rgA0A.A7h(b0y, "event_data");
            c62112rgA0A.Beo();
        }
        AbstractC272018e.A05(67912);
        if (C18N.A1X(C1CO.A08(), 36325355921430840L)) {
            ((C48707NLu) AbstractC29061Hl.A06(fbUserSessionA0B, 132479)).A05(this, clqA1A);
        }
    }
}
