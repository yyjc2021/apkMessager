package com.facebook.quickpromotion.login.messenger;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.p100ui.QuickPromotionInterstitialActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22354AkF;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48704NLq;
import p000X.C0DX;
import p000X.C0NX;
import p000X.C118925iq;
import p000X.C118995iy;
import p000X.C18N;
import p000X.C18O;
import p000X.C23Z;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC09250Jq;
import p000X.N1k;
import p000X.NGT;
import p000X.NLf;

/* loaded from: classes9.dex */
public final class QuickPromotionMessengerInterstitialActivity extends QuickPromotionInterstitialActivity {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public QuickPromotionMessengerInterstitialActivity(int i) {
        this.A02 = C273518x.A00(131703);
        this.A01 = AbstractC22354AkF.A0C();
        this.A03 = C273318u.A00(66216);
        this.A00 = C273318u.A00(131655);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0M4] */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0M4] */
    @Override // com.facebook.quickpromotion.p100ui.QuickPromotionInterstitialActivity
    public final void A3F(Bundle bundle) {
        ?? A03 = this.A02.A00;
        AbstractC48704NLq abstractC48704NLq = (AbstractC48704NLq) A03.get();
        if (!abstractC48704NLq.A02) {
            abstractC48704NLq.A03().markerStart(abstractC48704NLq.A00, false);
            abstractC48704NLq.A02 = true;
        }
        FbUserSession fbUserSessionA05 = C273418w.A05(this.A01);
        QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) getIntent().getParcelableExtra("qp_definition");
        String stringExtra = getIntent().getStringExtra("qp_controller_id");
        InterstitialTrigger interstitialTrigger = (InterstitialTrigger) getIntent().getParcelableExtra("qp_trigger");
        if (quickPromotionDefinition == null || stringExtra == null || interstitialTrigger == null) {
            AbstractC48704NLq abstractC48704NLq2 = (AbstractC48704NLq) A03.get();
            AbstractC44814L6t.A1J(AbstractC48704NLq.A00(abstractC48704NLq2), "has_no_root_promotion", C118925iq.A00(abstractC48704NLq2.A01, "has_no_root_promotion", false, false));
            ((AbstractC48704NLq) A03.get()).A05("no_root_promotion");
            return;
        }
        Object objA06 = AbstractC29061Hl.A06(fbUserSessionA05, 131686);
        NGT ngt = (NGT) objA06;
        N1k n1kA00 = ((C118995iy) C273418w.A0D(this.A00)).A00(fbUserSessionA05);
        if (!ngt.A02) {
            synchronized (objA06) {
                ngt.A02 = true;
            }
            if (n1kA00 != null) {
                n1kA00.A00(stringExtra, C23Z.A0A(interstitialTrigger.A00), "login_interstitial_state_manager", C18N.A13(C18O.A0c(quickPromotionDefinition._promotionId)), true);
            }
            AbstractC48704NLq abstractC48704NLq3 = (AbstractC48704NLq) A03.get();
            String str = quickPromotionDefinition._promotionId;
            C24750yX.A0G(str, 0);
            QuickPerformanceLogger quickPerformanceLoggerA03 = abstractC48704NLq3.A03();
            int i = abstractC48704NLq3.A00;
            if (quickPerformanceLoggerA03.isMarkerOn(i)) {
                MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA03.withMarker(i);
                C24750yX.A0F(markerEditorWithMarker);
                markerEditorWithMarker.annotate("root_promotion_id", str);
                C118925iq c118925iq = abstractC48704NLq3.A01;
                markerEditorWithMarker.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0Z("root_promotion_id_", str), false, false));
                String strA0A = C23Z.A0A(interstitialTrigger.A00);
                markerEditorWithMarker.annotate("root_trigger", strA0A);
                markerEditorWithMarker.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0Z("root_trigger_", strA0A), false, false));
                markerEditorWithMarker.markerEditingCompleted();
            }
            NLf nLf = (NLf) C272118f.A01(131685);
            C24750yX.A0G(fbUserSessionA05, 1);
            C273418w.A0G(nLf.A01);
            QuickPromotionDefinition.TemplateType templateType = quickPromotionDefinition.template;
            if (templateType == QuickPromotionDefinition.TemplateType.A0l) {
                nLf.A02(this, fbUserSessionA05, interstitialTrigger, quickPromotionDefinition, ngt, stringExtra);
            } else if (templateType == QuickPromotionDefinition.TemplateType.A0k) {
                AbstractC48704NLq abstractC48704NLq4 = (AbstractC48704NLq) A03.get();
                AbstractC44814L6t.A1J(AbstractC48704NLq.A00(abstractC48704NLq4), "using_legacy_new_account_bloks_root_action_template", C118925iq.A00(abstractC48704NLq4.A01, "using_legacy_new_account_bloks_root_action_template", false, false));
                ((AbstractC48704NLq) A03.get()).A05("new_account_bloks_root_action");
                super.A3F(bundle);
            } else {
                try {
                    A03 = nLf.A03(this, fbUserSessionA05, interstitialTrigger, quickPromotionDefinition, stringExtra, null, true);
                    if (A03 != 0) {
                    }
                } catch (Exception e) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(this.A03)).ACl("unexpected_bloks_rendering_failed_in_activity_base", 533400802);
                    interfaceC09250JqACl.A8c("promotion_id", quickPromotionDefinition._promotionId);
                    interfaceC09250JqACl.CxF(e);
                    interfaceC09250JqACl.report();
                    ngt.A01();
                    ((AbstractC48704NLq) A03.get()).A05("bloks_rendering_failed_in_activity_base");
                }
            }
            synchronized (objA06) {
                ngt.A00 = interstitialTrigger;
            }
            ngt.A02(this);
            return;
        }
        if (n1kA00 != null) {
            n1kA00.A00(stringExtra, C23Z.A0A(interstitialTrigger.A00), "login_interstitial_state_manager", C18N.A13(C18O.A0c(quickPromotionDefinition._promotionId)), false);
        }
        AbstractC48704NLq abstractC48704NLq5 = (AbstractC48704NLq) A03.get();
        AbstractC44814L6t.A1J(AbstractC48704NLq.A00(abstractC48704NLq5), "double_triggered", C118925iq.A00(abstractC48704NLq5.A01, "double_triggering_blocked", false, false));
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC48704NLq abstractC48704NLq = (AbstractC48704NLq) C273418w.A0D(this.A02);
        AbstractC44814L6t.A1J(AbstractC48704NLq.A00(abstractC48704NLq), "user_back_pressed", C118925iq.A00(abstractC48704NLq.A01, "activity_on_back_pressed", false, false));
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(1285138401);
        super.onStop();
        finish();
        C0DX.A07(-1760196588, iA00);
    }

    public QuickPromotionMessengerInterstitialActivity() {
        this(0);
    }
}
