package com.facebook.quickpromotion.p100ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22361AkM;
import p000X.AbstractC48704NLq;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0NX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1C7;
import p000X.C22464Am4;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.CVZ;
import p000X.HTL;
import p000X.NGT;
import p000X.NLf;
import p000X.NM5;

/* loaded from: classes9.dex */
public final class QpInterstitialChainActivity extends FragmentActivity {
    public FbUserSession A00;
    public final C0K4 A01 = AnonymousClass016.A01(new C22464Am4(this, 41));

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        QuickPromotionDefinition quickPromotionDefinition;
        int iA00 = C0DX.A00(635142906);
        super.onCreate(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        CVZ cvz = (CVZ) this.A01.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        AbstractC48704NLq abstractC48704NLq = (AbstractC48704NLq) C273418w.A0D(cvz.A03);
        AbstractC48704NLq.A01(abstractC48704NLq, abstractC48704NLq.A01, "chain_interstitial_deeplink");
        NGT ngt = (NGT) C1C7.A02(null, fbUserSession, 131686);
        if (!ngt.A02) {
            synchronized (ngt) {
                ngt.A02 = true;
            }
            QpInterstitialChainActivity qpInterstitialChainActivity = cvz.A06;
            String stringExtra = qpInterstitialChainActivity.getIntent().getStringExtra(AbstractC76793hO.A00(668));
            if (stringExtra == null || stringExtra.length() == 0) {
                ((C0NX) C273418w.A0D(cvz.A04)).ACl("qp_interstitial_deeplink_triggered_empty_nux_id", 533400802).report();
            } else {
                String stringExtra2 = qpInterstitialChainActivity.getIntent().getStringExtra(AbstractC76793hO.A00(448));
                if (stringExtra2 == null) {
                    stringExtra2 = "false";
                }
                if (stringExtra2.equals("true") && (quickPromotionDefinition = ngt.A01) != null) {
                    NM5 nm5A1H = ((HTL) C273418w.A0D(cvz.A05)).A1H(cvz.A00, fbUserSession, null, quickPromotionDefinition.A05(), quickPromotionDefinition, stringExtra);
                    AbstractC48704NLq abstractC48704NLq2 = (AbstractC48704NLq) C273418w.A0D(cvz.A03);
                    String str = quickPromotionDefinition._promotionId;
                    C24750yX.A0G(str, 0);
                    AbstractC48704NLq.A01(abstractC48704NLq2, abstractC48704NLq2.A01, AbstractC10760Rg.A0Z("deeplink_dismiss_", str));
                    nm5A1H.A06(null);
                }
                NLf.A01(qpInterstitialChainActivity, fbUserSession, (NLf) C273418w.A0D(cvz.A02), stringExtra, null);
            }
        }
        finish();
        C0DX.A07(1107582677, iA00);
    }
}
