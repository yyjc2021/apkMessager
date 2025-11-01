package com.facebook.quickpromotion.p100ui;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Map;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC48704NLq;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC50470OUh;
import p000X.LT0;
import p000X.MPN;
import p000X.MU0;
import p000X.NDU;
import p000X.NF0;
import p000X.NGT;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class QuickPromotionLoginInterstitialBloksActivityV2 extends FbFragmentActivity implements InterfaceC50470OUh {
    public FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04 = C273518x.A00(131680);
    public final NDU A05 = new NDU(this);

    public QuickPromotionLoginInterstitialBloksActivityV2() {
        C273418w c273418wA0C = AbstractC22354AkF.A0C();
        this.A01 = c273418wA0C;
        this.A03 = C273518x.A00(131703);
        this.A02 = AbstractC29061Hl.A02(C273418w.A05(c273418wA0C), 131686);
    }

    private final void A1A(Intent intent) {
        MPN mpn;
        NDU ndu = this.A05;
        C24750yX.A0G(intent, 0);
        QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) intent.getParcelableExtra("qp_definition");
        if (quickPromotionDefinition != null) {
            Map map = ndu.A02;
            MU0 mu0 = (MU0) map.get(quickPromotionDefinition._promotionId);
            if (mu0 == null) {
                QuickPromotionLoginInterstitialBloksActivityV2 quickPromotionLoginInterstitialBloksActivityV2 = ndu.A03;
                NF0 nf0 = (NF0) C273418w.A0D(quickPromotionLoginInterstitialBloksActivityV2.A04);
                FbUserSession fbUserSession = quickPromotionLoginInterstitialBloksActivityV2.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                LT0 lt0A01 = nf0.A01(intent, fbUserSession);
                if (lt0A01 != null) {
                    lt0A01.setRetainInstance(true);
                    String str = ndu.A01;
                    mu0 = new MU0();
                    mu0.A01 = lt0A01;
                    mu0.A02 = str;
                    mu0.A00 = quickPromotionDefinition;
                    String str2 = quickPromotionDefinition._promotionId;
                    mu0.A03 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(str2, mu0);
                    ndu.A01 = quickPromotionDefinition._promotionId;
                }
                mpn = new MPN();
                mpn.A00 = false;
            }
            NDU.A00(ndu, mu0);
            mpn = new MPN();
            mpn.A00 = true;
        } else {
            mpn = new MPN();
            mpn.A00 = false;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (mpn.A00) {
            return;
        }
        C273418w.A0G(this.A03);
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
        C0M4 c0m4 = this.A03.A00;
        AbstractC48704NLq abstractC48704NLq = (AbstractC48704NLq) c0m4.get();
        AbstractC48704NLq.A02(abstractC48704NLq, abstractC48704NLq.A01, "bloks_activity_v2_new_intent", true, false);
        A1A(intent);
        AbstractC48704NLq abstractC48704NLq2 = (AbstractC48704NLq) c0m4.get();
        AbstractC48704NLq.A02(abstractC48704NLq2, abstractC48704NLq2.A01, "bloks_activity_v2_new_intent", false, true);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
    }

    @Override // p000X.InterfaceC50470OUh
    public void CNi() {
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MU0 mu0;
        AbstractC08940Hq.A00(this);
        C0M4 c0m4 = this.A03.A00;
        AbstractC48704NLq abstractC48704NLq = (AbstractC48704NLq) c0m4.get();
        AbstractC48704NLq.A02(abstractC48704NLq, abstractC48704NLq.A01, "bloks_activity_v2_backpress", true, false);
        NDU ndu = this.A05;
        A2g();
        String str = ndu.A00;
        QuickPromotionDefinition quickPromotionDefinition = null;
        if (str != null) {
            Map map = ndu.A02;
            MU0 mu02 = (MU0) map.get(str);
            if (mu02 != null && (mu0 = (MU0) map.get(mu02.A02)) != null) {
                NDU.A00(ndu, mu0);
                quickPromotionDefinition = mu0.A00;
            }
        }
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (C18N.A1X(C1CO.A08(), 36322104631577159L) && quickPromotionDefinition != null) {
            ((NGT) C273418w.A0D(this.A02)).A03(quickPromotionDefinition);
        }
        AbstractC48704NLq abstractC48704NLq2 = (AbstractC48704NLq) c0m4.get();
        AbstractC48704NLq.A02(abstractC48704NLq2, abstractC48704NLq2.A01, "bloks_activity_v2_backpress", false, true);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        C0M4 c0m4 = this.A03.A00;
        AbstractC48704NLq abstractC48704NLq = (AbstractC48704NLq) c0m4.get();
        AbstractC48704NLq.A02(abstractC48704NLq, abstractC48704NLq.A01, "bloks_activity_v2_post_create", true, false);
        ((NGT) C273418w.A0D(this.A02)).A02(this);
        A1A(getIntent());
        overridePendingTransition(0, 0);
        AbstractC48704NLq abstractC48704NLq2 = (AbstractC48704NLq) c0m4.get();
        AbstractC48704NLq.A02(abstractC48704NLq2, abstractC48704NLq2.A01, "bloks_activity_v2_post_create", false, true);
    }
}
