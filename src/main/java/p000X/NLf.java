package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.p100ui.QuickPromotionLoginInterstitialBloksActivity;
import com.facebook.quickpromotion.p100ui.QuickPromotionLoginInterstitialBloksActivityV2;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NLf {
    public final C273418w A00 = C273518x.A00(131098);
    public final C273418w A03 = C273318u.A00(66216);
    public final C273418w A04 = C273518x.A00(131703);
    public final C273418w A02 = AbstractC22354AkF.A09();
    public final C273418w A01 = C273518x.A00(148106);

    public static final C46418Lzn A00(NLf nLf) {
        return (C46418Lzn) C273418w.A0D(nLf.A04);
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x00de A[PHI: r4
      0x00de: PHI (r4v1 com.facebook.interstitial.triggers.InterstitialTrigger) = 
      (r4v0 com.facebook.interstitial.triggers.InterstitialTrigger)
      (r4v3 com.facebook.interstitial.triggers.InterstitialTrigger)
     binds: [B:153:0x00a5, B:155:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, FbUserSession fbUserSession, NLf nLf, String str, Function0 function0) {
        QuickPromotionDefinition quickPromotionDefinition;
        Integer num;
        C46418Lzn c46418LznA00;
        String str2;
        C24750yX.A0G(str, 2);
        C46418Lzn c46418LznA002 = A00(nLf);
        AbstractC44814L6t.A1J(AbstractC48704NLq.A00(c46418LznA002), "is_interstitial_stacked", C118925iq.A00(c46418LznA002.A01, "interstitial_chain_launcher_start", false, false));
        if (context instanceof Activity) {
            Object objA02 = C1C7.A02(null, fbUserSession, 131686);
            NGT ngt = (NGT) objA02;
            Activity activity = (Activity) context;
            ngt.A02(activity);
            InterstitialTrigger interstitialTriggerA03 = ngt.A00;
            AbstractC120575mF abstractC120575mF = (AbstractC120575mF) ((C58342jQ) C273418w.A0D(nLf.A00)).A0V(fbUserSession, interstitialTriggerA03, str, null);
            if (abstractC120575mF != null) {
                if (interstitialTriggerA03 == null) {
                    C46418Lzn c46418LznA003 = A00(nLf);
                    AbstractC48704NLq.A01(c46418LznA003, c46418LznA003.A01, AbstractC10760Rg.A0k("initial_trigger_", "<null>", "_not_saved"));
                    interstitialTriggerA03 = abstractC120575mF.A03();
                    if (interstitialTriggerA03 == null) {
                        C46418Lzn c46418LznA004 = A00(nLf);
                        AbstractC44814L6t.A1J(AbstractC48704NLq.A00(c46418LznA004), "no_trigger_in_login_interstitial_activity", C118925iq.A00(c46418LznA004.A01, "no_trigger_in_login_interstitial_activity", false, false));
                        ngt.A01();
                        c46418LznA00 = A00(nLf);
                        str2 = "no_trigger_in_interstitial_activity_when_stacking_interstitial";
                    } else if (C18N.A1X(C1CO.A0B(interstitialTriggerA03, 3), 36322104631577159L)) {
                        synchronized (objA02) {
                            QuickPromotionDefinition quickPromotionDefinition2 = ngt.A01;
                            quickPromotionDefinition = quickPromotionDefinition2 != null ? (QuickPromotionDefinition) ngt.A03.get(quickPromotionDefinition2._promotionId) : null;
                        }
                        if (quickPromotionDefinition != null) {
                            num = C0RG.A01;
                        } else {
                            C119195jf c119195jfA05 = abstractC120575mF.A00.A05(fbUserSession, interstitialTriggerA03, null);
                            if (c119195jfA05 == null) {
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                C46418Lzn c46418LznA005 = A00(nLf);
                                AbstractC48704NLq.A01(c46418LznA005, c46418LznA005.A01, "no_more_promotions");
                                A00(nLf).A04();
                                ngt.A01();
                                C46418Lzn c46418LznA006 = A00(nLf);
                                if (c46418LznA006.A02) {
                                    c46418LznA006.A03().markerPoint(((AbstractC48704NLq) c46418LznA006).A00, "QpLoginInterstitialQpl_clear_points_counter");
                                    c46418LznA006.A01.A01();
                                    c46418LznA006.A03().markerEnd(((AbstractC48704NLq) c46418LznA006).A00, (short) 2);
                                    c46418LznA006.A02 = false;
                                    return;
                                }
                                return;
                            }
                            quickPromotionDefinition = c119195jfA05.A00;
                            num = C0RG.A00;
                        }
                        C24750yX.A0G(num, 2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        boolean zA1W = C18O.A1W(num, C0RG.A00);
                        C46418Lzn c46418LznA007 = A00(nLf);
                        String str3 = quickPromotionDefinition._promotionId;
                        String str4 = num.intValue() != 1 ? "evaluated" : "memoized";
                        C24750yX.A0G(str3, 0);
                        AbstractC48704NLq.A01(c46418LznA007, c46418LznA007.A01, AbstractC10760Rg.A0n("next_promotion_", str3, str4, '_'));
                        C24750yX.A0G(activity, 0);
                        C273418w.A0G(nLf.A01);
                        if (C24750yX.areEqual(quickPromotionDefinition.templateParameters.get("qp_login_interstitial_is_self_dismissing"), "true")) {
                            synchronized (objA02) {
                                NGT.A00(ngt);
                            }
                        }
                        if (quickPromotionDefinition.template == QuickPromotionDefinition.TemplateType.A0l) {
                            Activity activity2 = (Activity) AnonymousClass039.A00(context, FbFragmentActivity.class);
                            if (activity2 != null) {
                                nLf.A02(activity2, fbUserSession, interstitialTriggerA03, quickPromotionDefinition, ngt, abstractC120575mF.AuD());
                                A00(nLf).A04();
                                return;
                            } else {
                                ngt.A01();
                                A00(nLf).A04();
                                c46418LznA00 = A00(nLf);
                                str2 = "native_notif_prompt_failed";
                            }
                        } else {
                            try {
                                if (nLf.A03(context, fbUserSession, interstitialTriggerA03, quickPromotionDefinition, str, new C22464Am4(nLf, 42), zA1W)) {
                                    A00(nLf).A04();
                                    return;
                                } else {
                                    ngt.A01();
                                    A00(nLf).A05("bloks_rendering_did_not_run_in_chain_launcher");
                                    return;
                                }
                            } catch (Exception e) {
                                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(nLf.A03)).ACl("unexpected_bloks_rendering_failed_in_chain_launcher", 533400802);
                                interfaceC09250JqACl.A8c("promotion_id", quickPromotionDefinition._promotionId);
                                interfaceC09250JqACl.CxF(e);
                                interfaceC09250JqACl.report();
                                ngt.A01();
                                c46418LznA00 = A00(nLf);
                                str2 = "bloks_rendering_failed_in_chain_launcher";
                            }
                        }
                    }
                }
                c46418LznA00.A05(str2);
            }
            C46418Lzn c46418LznA008 = A00(nLf);
            MarkerEditor markerEditorA00 = AbstractC48704NLq.A00(c46418LznA008);
            String strA00 = C118925iq.A00(c46418LznA008.A01, AbstractC10760Rg.A0Z("missing_controller_for_nux_id_", str), false, false);
            markerEditorA00.annotate("missing_controller_for_nux_id", str);
            markerEditorA00.point(strA00);
            markerEditorA00.markerEditingCompleted();
            str2 = "missing_controller_for_interstitial_chaining_when_stacking_interstitial";
            InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) C273418w.A0D(nLf.A03)).ACl("missing_controller_for_interstitial_chaining_when_stacking_interstitial", 533400802);
            interfaceC09250JqACl2.A8c("surfaceId", str);
            interfaceC09250JqACl2.report();
            ngt.A01();
        } else {
            str2 = "unexpected_context_is_not_an_activity_when_stacking_interstitial";
            ((C0NX) C273418w.A0D(nLf.A03)).ACl("unexpected_context_is_not_an_activity_when_stacking_interstitial", 533400802).report();
        }
        c46418LznA00 = A00(nLf);
        c46418LznA00.A05(str2);
    }

    public final void A02(Activity activity, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, QuickPromotionDefinition quickPromotionDefinition, NGT ngt, String str) {
        C24750yX.A0G(str, 4);
        C46418Lzn c46418LznA00 = A00(this);
        String str2 = quickPromotionDefinition._promotionId;
        C24750yX.A0G(str2, 0);
        AbstractC48704NLq.A02(c46418LznA00, c46418LznA00.A01, AbstractC10760Rg.A0n("native_", "notif_prompt", str2, '_'), true, false);
        GR8.A00(activity, new C50319OMb(activity, fbUserSession, interstitialTrigger, quickPromotionDefinition, this, ngt, str), 448, true, C18N.A1X(C1CO.A08(), 36322104632232525L), C18N.A1X(C1CO.A08(), 36322104632298062L));
        C46418Lzn c46418LznA002 = A00(this);
        String str3 = quickPromotionDefinition._promotionId;
        C24750yX.A0G(str3, 0);
        AbstractC48704NLq.A02(c46418LznA002, c46418LznA002.A01, AbstractC10760Rg.A0n("native_", "notif_prompt", str3, '_'), false, true);
    }

    public final boolean A03(Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, QuickPromotionDefinition quickPromotionDefinition, String str, Function0 function0, boolean z) {
        boolean zA00;
        Intent intentA0E;
        C24750yX.A0G(context, 4);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 148107);
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 131686);
        String str2 = quickPromotionDefinition._promotionId;
        C58462jc c58462jcA02 = quickPromotionDefinition.A02();
        if ((c58462jcA02 != null ? c58462jcA02.A0h(EnumC46635MIr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 386264100) : null) != EnumC46635MIr.BLOKS_PAYLOAD || quickPromotionDefinition.A01() == null) {
            c29931LmA0L.get();
            C46418Lzn c46418LznA00 = A00(this);
            C24750yX.A0G(str2, 0);
            AbstractC48704NLq.A02(c46418LznA00, c46418LznA00.A01, AbstractC10760Rg.A0Z("bloks_action_", str2), true, false);
            zA00 = ((C48261MyD) C28231Dh.A01(context, 114747)).A00(fbUserSession, quickPromotionDefinition);
            C46418Lzn c46418LznA002 = A00(this);
            AbstractC48704NLq.A02(c46418LznA002, c46418LznA002.A01, AbstractC10760Rg.A0Z("bloks_action_", str2), false, true);
            if (zA00) {
                ((NGT) c29931Lm.get()).A03(quickPromotionDefinition);
            } else {
                if (function0 != null) {
                    function0.invoke();
                }
                C46418Lzn c46418LznA003 = A00(this);
                MarkerEditor markerEditorA00 = AbstractC48704NLq.A00(c46418LznA003);
                String strA00 = C118925iq.A00(c46418LznA003.A01, AbstractC10760Rg.A0Z("bloks_action_failed_promotion_", str2), false, false);
                markerEditorA00.annotate("bloks_action_failed_promotion", str2);
                markerEditorA00.point(strA00);
                markerEditorA00.markerEditingCompleted();
            }
            if (z) {
                C46418Lzn c46418LznA004 = A00(this);
                AbstractC48704NLq.A01(c46418LznA004, c46418LznA004.A01, AbstractC10760Rg.A0Z("log_impression_", str2));
                NM5 nm5A1H = AbstractC44812L6r.A0X().A1H(context, fbUserSession, interstitialTrigger, quickPromotionDefinition.A05(), quickPromotionDefinition, str);
                c29931Lm.get();
                NM5.A02(nm5A1H, null, null);
                return zA00;
            }
        } else {
            C46418Lzn c46418LznA005 = A00(this);
            C24750yX.A0G(str2, 0);
            AbstractC48704NLq.A02(c46418LznA005, c46418LznA005.A01, AbstractC10760Rg.A0Z("bloks_payload_", str2), true, false);
            if (C18N.A1X(C1CO.A08(), 36322104631511622L)) {
                C46418Lzn c46418LznA006 = A00(this);
                c46418LznA006.A03().markerAnnotate(((AbstractC48704NLq) c46418LznA006).A00, "using_bloks_activity_ve", true);
                intentA0E = C18N.A0E(context, QuickPromotionLoginInterstitialBloksActivityV2.class);
                intentA0E.setFlags(131072);
            } else {
                intentA0E = C18N.A0E(context, QuickPromotionLoginInterstitialBloksActivity.class);
            }
            intentA0E.putExtra("qp_definition", quickPromotionDefinition);
            intentA0E.putExtra("qp_trigger", interstitialTrigger);
            intentA0E.putExtra("qp_controller_id", str);
            zA00 = ((C10E) ((C06I) C273418w.A0D(this.A02)).A05.get()).A0B(context, intentA0E);
            if (zA00) {
                ((NGT) c29931Lm.get()).A03(quickPromotionDefinition);
            } else {
                if (function0 != null) {
                    function0.invoke();
                }
                C46418Lzn c46418LznA007 = A00(this);
                MarkerEditor markerEditorA002 = AbstractC48704NLq.A00(c46418LznA007);
                String strA002 = C118925iq.A00(c46418LznA007.A01, AbstractC10760Rg.A0Z("bloks_payload_failed_promotion_", str2), false, false);
                markerEditorA002.annotate("bloks_payload_failed_promotion", str2);
                markerEditorA002.point(strA002);
                markerEditorA002.markerEditingCompleted();
            }
            C46418Lzn c46418LznA008 = A00(this);
            AbstractC48704NLq.A02(c46418LznA008, c46418LznA008.A01, AbstractC10760Rg.A0Z("bloks_payload_", str2), false, true);
        }
        return zA00;
    }
}
