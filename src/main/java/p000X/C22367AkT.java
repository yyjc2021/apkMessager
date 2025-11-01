package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.aidialog.dialogs.AiBotBottomSheetDialogFragment;
import com.facebook.messaging.aibot.launcher.activity.AiBotImmersivePickerWithPreviewFragmentActivity;
import com.facebook.messaging.aibot.launcher.activity.AiBotImmersiveThreadActivity;
import com.facebook.messaging.aibot.launcher.activity.AiStudioCreationFragmentActivity;
import com.facebook.messaging.aibot.launcher.activity.AiStudioFragmentActivity;
import com.facebook.messaging.aibot.launcher.activity.AiStudioImmersiveThreadFirstBloksActivity;
import com.facebook.messaging.aibot.launcher.activity.AiStudioProfileActivity;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.aibot.nux.AiBotNuxFragment;
import com.facebook.messaging.aibot.nux.homenav.AiBotNuxBottomsheetLeftNavFragment;
import com.facebook.messaging.aibot.nux.homenav.AiBotNuxLeftNavFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeAttachment;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeParams;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AkT */
/* loaded from: classes6.dex */
public final class C22367AkT {
    public static final InterfaceC09800Mt[] A09 = {AbstractC93734aB.A1G(B4J.class), AbstractC93734aB.A1G(B5K.class)};
    public static final InterfaceC09800Mt[] A08 = {AbstractC93734aB.A1G(AiStudioFragmentActivity.class), AbstractC93734aB.A1G(AiStudioImmersiveThreadFirstBloksActivity.class)};
    public final C273418w A00 = AbstractC22354AkF.A0G();
    public final C273418w A03 = C273518x.A00(67782);
    public final C273418w A02 = C273518x.A00(66034);
    public final C273418w A01 = AbstractC22354AkF.A0H();
    public final C273418w A06 = C273318u.A00(82525);
    public final C273418w A05 = C273518x.A00(81928);
    public final C273418w A07 = C273518x.A00(98461);
    public final C273418w A04 = C273518x.A00(16691);

    public static final C34781ei A00(C22367AkT c22367AkT) {
        return AbstractC22357AkI.A0P(c22367AkT.A00);
    }

    public static final MediaEditE2eeParams A01(EditWithAiE2eeParams editWithAiE2eeParams) {
        Long l = editWithAiE2eeParams.A01;
        EditWithAiE2eeAttachment editWithAiE2eeAttachment = editWithAiE2eeParams.A00;
        C24750yX.A0G(editWithAiE2eeAttachment, 0);
        String str = editWithAiE2eeAttachment.A03;
        Long l2 = editWithAiE2eeAttachment.A02;
        int i = editWithAiE2eeAttachment.A00;
        MediaEditE2eeAttachment mediaEditE2eeAttachment = new MediaEditE2eeAttachment(l2, str, editWithAiE2eeAttachment.A04, editWithAiE2eeAttachment.A05, editWithAiE2eeAttachment.A06, editWithAiE2eeAttachment.A07, i, editWithAiE2eeAttachment.A01);
        MediaEditE2eeParams mediaEditE2eeParams = new MediaEditE2eeParams();
        mediaEditE2eeParams.A01 = l;
        mediaEditE2eeParams.A00 = mediaEditE2eeAttachment;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mediaEditE2eeParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C22367AkT c22367AkT, boolean z, boolean z2, boolean z3) {
        String str;
        Long lValueOf;
        EAQ dhl;
        Long lValueOf2;
        C62082rd c62082rd;
        View currentFocus;
        C2ON c2on2 = c2on;
        if (c22367AkT.A0S(context, fbUserSession)) {
            C273418w.A0G(c22367AkT.A02);
            if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340211478106606L) || !AbstractC22357AkI.A0P(c22367AkT.A00).A1G(fbUserSession)) {
                C273418w c273418w = c22367AkT.A00;
                if (AbstractC22357AkI.A0P(c273418w).A18(fbUserSession) && c0x0 != null) {
                    Activity activityA04 = C0DE.A04(context);
                    if (activityA04 != null && (currentFocus = activityA04.getCurrentFocus()) != null) {
                        AbstractC22363AkO.A11(currentFocus);
                    }
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    AiBotNuxBottomsheetFragment aiBotNuxBottomsheetLeftNavFragment = c22367AkT.A06(context, c2on2, fbUserSession) ? new AiBotNuxBottomsheetLeftNavFragment() : new AiBotNuxBottomsheetFragment();
                    C273418w c273418w2 = c22367AkT.A06;
                    AbstractC26273Cai.A00(c0x0, c2on2, interfaceC875145m, aiBotNuxBottomsheetLeftNavFragment, CKV.A0E, null, ((C27641CzB) C273418w.A0D(c273418w2)).A00(fbUserSession), "AI_STUDIO_ENGAGEMENT_NUX_CONSENT", C29676DwV.A00(c22367AkT, context, 28), null, z, ((C27641CzB) C273418w.A0D(c273418w2)).A03(fbUserSession), false);
                    return;
                }
                Fragment aiBotNuxLeftNavFragment = c22367AkT.A06(context, c2on2, fbUserSession) ? new AiBotNuxLeftNavFragment() : new AiBotNuxFragment();
                CKV ckv = CKV.A02;
                String str2 = AbstractC22357AkI.A0P(c273418w).A18(fbUserSession) ? "AI_STUDIO_ENGAGEMENT_NUX_CONSENT" : null;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("AiBotNuxFragment.finish_activity_on_picker_close", z);
                bundleA0G.putBoolean("AiBotNuxFragment.skip_bot_picker", false);
                bundleA0G.putSerializable("AiBotNuxFragment.query_surface", ckv);
                if (c2on != null) {
                    bundleA0G.putSerializable("AiBotNuxFragment.entry_point", c2on2);
                }
                if (str2 != null) {
                    bundleA0G.putString("AiBotNuxFragment.nux_type", str2);
                }
                aiBotNuxLeftNavFragment.setArguments(bundleA0G);
                AbstractC22352AkD.A19(aiBotNuxLeftNavFragment, interfaceC875145m, "AiBotNuxFragment");
                return;
            }
        }
        C25U c25u = (C25U) C272118f.A01(16730);
        C273418w c273418w3 = c22367AkT.A00;
        if (!AbstractC22357AkI.A0P(c273418w3).A14(fbUserSession)) {
            C34781ei c34781eiA0P = AbstractC22357AkI.A0P(c273418w3);
            C24750yX.A0G(fbUserSession, 0);
            C34781ei.A02(c34781eiA0P);
            if (C34801ek.A00(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211478499827L) && c2on2 != C2ON.A0H && c2on2 != C2ON.A0B && c2on2 != C2ON.A0e && c2on2 != C2ON.A0Z) {
                C06I c06iA0q = AbstractC22359AkK.A0q();
                Intent intentA0E = C18N.A0E(context, AiStudioImmersiveThreadFirstBloksActivity.class);
                intentA0E.putExtra("AiStudioImmersiveThreadFirstBloksActivity.entry_point", c2on2);
                AbstractC22354AkF.A10(context, intentA0E, c06iA0q);
            } else if (!z2 && AbstractC22357AkI.A0P(c273418w3).A10(c2on2, fbUserSession)) {
                if (c2on == null) {
                    c2on2 = C2ON.A0x;
                }
                C62082rd c23341B4m = new C23341B4m();
                Bundle bundleA0G2 = C18N.A0G();
                AbstractC22364AkP.A0n(bundleA0G2, c2on2);
                c23341B4m.setArguments(bundleA0G2);
                str = C23341B4m.__redex_internal_original_name;
                c62082rd = c23341B4m;
            } else if (C34781ei.A02(AbstractC22357AkI.A0P(c273418w3)).A01(fbUserSession) || AbstractC22359AkK.A1V(fbUserSession, AbstractC22357AkI.A0P(c273418w3)) || C24750yX.areEqual(AbstractC22357AkI.A0P(c273418w3).A0m(fbUserSession), "list_bloks")) {
                A00(c22367AkT);
                boolean z4 = false;
                if (C18N.A1X(C1CO.A03(), 72340211486036512L)) {
                    if (z3) {
                        A00(c22367AkT);
                        if (!C34781ei.A0Y(fbUserSession)) {
                            z4 = true;
                        }
                    }
                    ((D9J) AbstractC272018e.A05(82349)).A0A(c2on2, false);
                    HXU.A00(context);
                    C273418w c273418wA00 = C273518x.A00(67762);
                    MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(context, 66204);
                    C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                    if (!c34781ei.A13(fbUserSession)) {
                        boolean z5 = AbstractC22359AkK.A1V(fbUserSession, c34781ei);
                        if (z5 || AbstractC22359AkK.A1V(fbUserSession, AbstractC22357AkI.A0P(c273418wA00))) {
                            if (c2on == null || (lValueOf = Long.valueOf(c2on2.mValue)) == null) {
                                lValueOf = Long.valueOf(C2ON.A0x.mValue);
                            }
                            Map mapA0D = C05A.A0D(C18N.A17("ig_ai_home_entry_point", null), C18N.A17("ig_show_nux_callback", null), C18N.A17("is_prefetch", null), C18N.A17("is_tab_experience", false), C18N.A17("msg_ai_agent_entry_point", lValueOf), C18N.A17("msg_left_nav_callback", null), C18N.A17("on_appear_callback", null));
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            linkedHashMapA10.putAll(mapA0D);
                            BitSet bitSetA1D = AbstractC93734aB.A1D(0);
                            if (c2on2 == null) {
                                c2on2 = C2ON.A0x;
                            }
                            long jA00 = AbstractC26247CaI.A00(c2on2, fbUserSession);
                            if (bitSetA1D.nextClearBit(0) < 0) {
                                throw AbstractC165607oQ.A0z();
                            }
                            LinkedHashMap linkedHashMapA102 = C18N.A10();
                            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHL.A03);
                            }
                            dhl = new DHL(true, C05A.A0A(linkedHashMapA10), linkedHashMapA102, jA00);
                        } else {
                            if (c2on == null || (lValueOf2 = Long.valueOf(c2on2.mValue)) == null) {
                                lValueOf2 = Long.valueOf(C2ON.A0x.mValue);
                            }
                            C23224AzI c23224AzIA00 = CZY.A00(true, true, lValueOf2, null);
                            if (c2on == null) {
                                c2on2 = C2ON.A0x;
                            }
                            ((AbstractC27207Cqc) c23224AzIA00).A00 = AbstractC26247CaI.A00(c2on2, fbUserSession);
                            dhl = c23224AzIA00.A00();
                        }
                        EAQ eaq = dhl;
                        BTE bte = new BTE((BT6) null, context.getResources().getString(2132034747), (String) null, (List) null, false);
                        if (!z4) {
                            migColorSchemeA0h = null;
                        }
                        eaq.Cjr(context, new LFO(bte, migColorSchemeA0h, null, null, null, false), AbstractC40364JBh.A00(context, interfaceC875145m, true));
                    }
                } else {
                    if (z3) {
                        A00(c22367AkT);
                        if (!C34781ei.A0Y(fbUserSession)) {
                            z4 = true;
                        }
                    }
                    C62082rd c62082rdA00 = AbstractC26248CaJ.A00(c2on2, z, z4, false, z3);
                    str = B4J.__redex_internal_original_name;
                    c62082rd = c62082rdA00;
                }
            } else if (AbstractC22357AkI.A0P(c273418w3).A18(fbUserSession)) {
                C62082rd b5k = new B5K();
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putBoolean("arg_finish_activty_on_close", z);
                if (c2on != null) {
                    AbstractC22364AkP.A0n(bundleA0G3, c2on2);
                }
                b5k.setArguments(bundleA0G3);
                str = B5K.__redex_internal_original_name;
                c62082rd = b5k;
            } else {
                C0NX c0nxA0X = C18P.A0X();
                AbstractC165617oR.A1T(AbstractC22359AkK.A0s(context), 2132018198);
                InterfaceC09250Jq interfaceC09250JqACl = c0nxA0X.ACl("ineligible_access", 895691347);
                interfaceC09250JqACl.A8c("arg_entry_point", c2on != null ? c2on2.name() : null);
                interfaceC09250JqACl.CxF(AnonymousClass001.A0P("Ineligible access of AI Home"));
                interfaceC09250JqACl.report();
            }
            c25u.A01(fbUserSession, "agent_picker");
            if (AbstractC22357AkI.A0P(c273418w3).A15(fbUserSession)) {
                return;
            }
            C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(c22367AkT.A01);
            AbstractC22359AkK.A1Q(C45401z8.A02(c45401z8A0Q), C45401z8.A05(c45401z8A0Q).A00("ai_bot_picker_opened"));
            return;
        }
        AiStudioHomeParams aiStudioHomeParams = new AiStudioHomeParams(EnumC39808IvF.A02, EnumC39809IvG.A04, c2on != null ? c2on2.name() : null, 0.75f, 0, 0, 4, false, true);
        C24750yX.A0G(fbUserSession, 0);
        C28548Dcc c28548Dcc = new C28548Dcc(context, c2on2, fbUserSession, interfaceC875145m, c22367AkT, z);
        C39640IsU c39640IsU = new C39640IsU();
        c39640IsU.setArguments(AbstractC41938Js5.A00(aiStudioHomeParams, null, fbUserSession));
        c39640IsU.A00 = c28548Dcc;
        str = "AiStudioHomeLauncher";
        c62082rd = c39640IsU;
        AbstractC22352AkD.A18(c62082rd, interfaceC875145m, str);
        c25u.A01(fbUserSession, "agent_picker");
        if (AbstractC22357AkI.A0P(c273418w3).A15(fbUserSession)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(Context context, C0X0 c0x0, FbUserSession fbUserSession, E65 e65, C22367AkT c22367AkT, OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, EnumC25905CJd enumC25905CJd, Long l, String str, String str2, boolean z) {
        boolean z2;
        EnumC25905CJd enumC25905CJd2 = enumC25905CJd;
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C43021uj c43021uj = (C43021uj) AbstractC29061Hl.A06(AbstractC93754aD.A0M(context), 66035);
        if (((C64592wF) C273418w.A0D(c22367AkT.A07)).A00()) {
            C0M4 c0m4 = c22367AkT.A04.A00;
            if (!((C40691qE) c0m4.get()).A03() || !((C40691qE) c0m4.get()).A05(C18M.A00(29))) {
                if (c43021uj.A05()) {
                    enumC25905CJd2 = EnumC25905CJd.A03;
                } else if (AbstractC27679Czo.A01()) {
                    enumC25905CJd2 = EnumC25905CJd.A02;
                }
            }
        }
        c03gA0x.element = enumC25905CJd2;
        C29749Dxi c29749Dxi = new C29749Dxi(context, c0x0, fbUserSession, e65, c22367AkT, onThreadOpenLoadPreviewParamsMetadata, onThreadOpenSendMessageParamsMetadata, l, str, str2, c03gA0x, z);
        if (enumC25905CJd2 != EnumC25905CJd.A03) {
            z2 = enumC25905CJd2 == EnumC25905CJd.A04;
        }
        if (!z2) {
            c29749Dxi.invoke(null);
            return;
        }
        C27385Cu3 c27385Cu3 = (C27385Cu3) AbstractC272018e.A05(82659);
        C2ON c2onA0G = AbstractC22356AkH.A0G(EnumC28021Bz.A1r, str);
        C24750yX.A0G(fbUserSession, 0);
        C56715SSy c56715SSyA01 = TUi.A01(fbUserSession);
        c56715SSyA01.onStartFlow(null);
        c27385Cu3.A00(context, c0x0, c2onA0G, fbUserSession, c56715SSyA01, C29962E3d.A00(c29749Dxi, 36), C18O.A1W(c2onA0G, C2ON.A0M));
    }

    @NeverInline
    public static final void A04(Context context, C2ON c2on, boolean z) {
        C06I c06iA0q = AbstractC22359AkK.A0q();
        Intent intentA0E = C18N.A0E(context, AiStudioFragmentActivity.class);
        intentA0E.putExtra("AiStudioFragmentActivity.entry_point", c2on);
        intentA0E.putExtra("AiStudioFragmentActivity.force_non_immersion", z);
        AbstractC22354AkF.A10(context, intentA0E, c06iA0q);
    }

    public static final void A05(Context context, FbUserSession fbUserSession, String str) {
        boolean zA1a = AbstractC22361AkM.A1a(context, fbUserSession, str);
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "media_ent_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "params");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(B9F.class, "MetaAiSendMediaToChat", null, null, "fbandroid", -1814230375, 0, 3146267361L, 3146267361L, false, zA1a));
        C1O9.A00(context).A0A(fbUserSession, C28010DIh.A00, C28017DIo.A00, c99824lLA02, AbstractC93734aB.A1F(16959));
    }

    private final boolean A06(Context context, C2ON c2on, FbUserSession fbUserSession) {
        Activity activityA04;
        return !(C34781ei.A02(AbstractC22357AkI.A0P(this.A00)).A01(fbUserSession) && (activityA04 = C0DE.A04(context)) != null && (activityA04 instanceof AiStudioFragmentActivity)) && (c2on == C2ON.A0Y || c2on == C2ON.A0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0060 A[PHI: r30
      0x0060: PHI (r30v2 boolean) = (r30v0 boolean), (r30v3 boolean) binds: [B:112:0x016e, B:86:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, BSV bsv, ThreadKey threadKey, CKZ ckz, InterfaceC44163Ks7 interfaceC44163Ks7, String str, String str2, Function2 function2, boolean z, boolean z2, boolean z3) {
        Integer num;
        boolean zA1X;
        boolean z4;
        boolean z5;
        String str3 = str;
        boolean zA0Q = C24750yX.A0Q(0, context, c0x0);
        C24750yX.A0G(str2, 5);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C24750yX.A0G(fbUserSessionA08, 0);
        EnumC77263iL enumC77263iLA00 = threadKey != null ? AbstractC77253iK.A00(threadKey) : null;
        int iOrdinal = ckz.ordinal();
        if (iOrdinal == 7) {
            num = C0RG.A0Y;
        } else if (iOrdinal == 15) {
            num = C0RG.A0j;
        } else if (iOrdinal != 5) {
            if (iOrdinal == 14) {
                num = z3 ? C0RG.A0j : C0RG.A0C;
            } else if (iOrdinal == 4 || iOrdinal == 6) {
                num = C0RG.A0C;
            } else {
                if (iOrdinal != 20) {
                    return;
                }
                num = C0RG.A0Y;
            }
        }
        if (iOrdinal == 7) {
            if (threadKey != null && threadKey.A15() == zA0Q) {
                A00(this);
                zA1X = C18N.A1X(C1CO.A08(), 36324634367645468L);
            }
            zA1X = true;
            z4 = iOrdinal == 15;
        } else {
            if (iOrdinal != 15) {
                if (iOrdinal != 5) {
                    if (iOrdinal != 14) {
                    }
                    if (iOrdinal == 15) {
                    }
                }
                zA1X = true;
                if (iOrdinal == 15) {
                }
            }
            zA1X = false;
            if (iOrdinal == 15) {
            }
        }
        String str4 = bsv.A04;
        String str5 = bsv.A03;
        String str6 = bsv.A05;
        Integer num2 = (Integer) bsv.A02;
        Integer num3 = (Integer) bsv.A01;
        EditWithAiE2eeParams editWithAiE2eeParams = (EditWithAiE2eeParams) bsv.A00;
        EditCanvasMediaParams editCanvasMediaParams = new EditCanvasMediaParams(null, editWithAiE2eeParams != null ? A01(editWithAiE2eeParams) : null, num, num2, num3, str4, str5, str6, null, null, C17700kr.A00);
        ImagineSource imagineSourceA00 = AbstractC40477JFw.A00(ckz);
        if (str == null) {
            str3 = "";
        }
        ImagineEditCanvasParams imagineEditCanvasParams = new ImagineEditCanvasParams(enumC77263iLA00, EnumC39955Ixc.A02, editCanvasMediaParams, imagineSourceA00, new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iLA00, str2, str3, null, null, null, null, null, null, null), null, str2, str3, null, threadKey != null ? C18O.A0g(threadKey) : null, null, null, z4, z, false, zA1X, false, zA0Q, false, false);
        if (threadKey != null && threadKey.A13() == zA0Q && AbstractC22357AkI.A0P(this.A00).A1T(C18O.A0g(threadKey))) {
            z5 = true;
            if (!AbstractC23750vr.A07(CKZ.A08, CKZ.A0H, CKZ.A09, CKZ.A0I, CKZ.A0B).contains(ckz)) {
            }
        } else {
            z5 = false;
        }
        C22552AnX c22552AnX = new C22552AnX(0, imagineEditCanvasParams, lifecycleOwner, interfaceC44163Ks7, new KON(context, fbUserSessionA08, this, ckz, function2, zA0Q ? 1 : 0, z5, z2), context, fbUserSessionA08);
        ((C143036mS) AbstractC22352AkD.A0J(context, 82658).get()).A0K(context, c0x0, C2ON.A0x, fbUserSessionA08, EnumC25928CKa.A03, threadKey, C22782ArZ.A01(c22552AnX, 22), C29962E3d.A00(c22552AnX, 35));
    }

    public void A08(Context context, C0X0 c0x0, C2ON c2on, InterfaceC875145m interfaceC875145m, boolean z, boolean z2) {
        C24750yX.A0G(context, 0);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        if (AbstractC22357AkI.A0P(this.A00).A15(fbUserSessionA08)) {
            if (z2 || interfaceC875145m == null) {
                A04(context, c2on, false);
            } else {
                A02(context, c0x0, c2on, fbUserSessionA08, interfaceC875145m, this, z, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x004e, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A08(), 36321052387067100L) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0050, code lost:
    
        r12 = p000X.AbstractC40477JFw.A00(r53);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0054, code lost:
    
        if (r54 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0056, code lost:
    
        r19 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0058, code lost:
    
        A00(r48);
        r27 = p000X.C34781ei.A0R();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x005f, code lost:
    
        if (r52 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0061, code lost:
    
        r21 = p000X.C18O.A0g(r52);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0065, code lost:
    
        A00(r48);
        r35 = p000X.C34781ei.A0S();
        r18 = p000X.C18O.A0e();
        p000X.AbstractC42014Jtp.A03(r49, r51, new com.meta.metaai.imagine.creation.model.ImagineCanvasParams(r10, com.meta.metaai.imagine.model.ImageAspectRatio.A03, r12, null, new com.meta.metaai.shared.model.MetaAILoggingParams(p000X.EnumC40066Izg.MISC, r10, r18, r19, null, null, null, null, null, null, null), null, null, null, r18, r19, null, r21, "", null, null, null, null, r27, false, false, r2, false, false, false, false, r35, false, false, false, false), new p000X.KO1(r51), r4, p000X.E3L.A00, p000X.E3M.A00);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cc, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00dd, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A08(), 36321052387132637L) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e5, code lost:
    
        r1 = new p000X.C29130Dnd(r49, r51, r53, r10, r48, r52, r4, r19, 0);
        r7 = p000X.AbstractC22358AkJ.A0Y(r49);
        r12 = p000X.EnumC25928CKa.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0100, code lost:
    
        if (r53.ordinal() != 9) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0102, code lost:
    
        r10 = p000X.C2ON.A0S;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0104, code lost:
    
        r7.A0K(r49, r50, r10, r51, r12, r52, p000X.C22782ArZ.A01(r1, 20), p000X.C29962E3d.A00(r1, 33));
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0117, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0118, code lost:
    
        r10 = p000X.C2ON.A0x;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, CKZ ckz, String str, Function1 function1) {
        String str2 = str;
        boolean zA0Q = C24750yX.A0Q(0, context, c0x0);
        String strA0g = null;
        EnumC77263iL enumC77263iLA00 = threadKey != null ? AbstractC77253iK.A00(threadKey) : null;
        KOO koo = new KOO(AbstractC40477JFw.A00(ckz), function1, zA0Q ? 1 : 0);
        if (threadKey != null && threadKey.A13() == zA0Q && AbstractC22357AkI.A0P(this.A00).A1T(C18O.A0g(threadKey))) {
            A00(this);
        } else {
            A00(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0025 A[PHI: r25
      0x0025: PHI (r25v3 boolean) = (r25v0 boolean), (r25v4 boolean) binds: [B:65:0x0023, B:63:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x003c A[PHI: r25
      0x003c: PHI (r25v1 boolean) = (r25v0 boolean), (r25v3 boolean), (r25v3 boolean) binds: [B:65:0x0023, B:67:0x0029, B:69:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012a  */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(Context context, C0X0 c0x0, BSV bsv, ThreadKey threadKey, CKZ ckz, PromptParams promptParams, String str, Function1 function1, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        PopoverParams popoverParams;
        ImageAspectRatio imageAspectRatio;
        boolean z5;
        MediaEditParams mediaEditParams;
        ?? A0Q = C24750yX.A0Q(0, context, c0x0);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        ImagineSource imagineSourceA00 = AbstractC40477JFw.A00(ckz);
        if (threadKey != null) {
            z3 = true;
            if (threadKey.A15() != A0Q) {
                z3 = false;
                if (threadKey != null) {
                    if (threadKey.A13() == A0Q) {
                        z4 = AbstractC22357AkI.A0P(this.A00).A1T(C18O.A0g(threadKey));
                    }
                }
            }
        }
        C0M4 c0m4 = this.A01.A00;
        C45401z8 c45401z8 = (C45401z8) c0m4.get();
        int iAtr = C45401z8.A03(c45401z8).Atr(C45401z8.A05(c45401z8).A00("ai_bot_imagine_disclaimer_impression_count"), 0);
        if (!z3 || iAtr >= A0Q) {
            popoverParams = null;
        } else {
            A00(this);
            if (C18N.A1X(C1CO.A0B(fbUserSessionA08, 0), 36321052375467150L)) {
                C45401z8 c45401z82 = (C45401z8) c0m4.get();
                C18O.A1H(C45401z8.A02(c45401z82), C45401z8.A04(c45401z82, "ai_bot_imagine_disclaimer_impression_count"), C45401z8.A03(c45401z82).Atr(C45401z8.A04(c45401z82, "ai_bot_imagine_disclaimer_impression_count"), 0));
                A00(this);
                String strA0l = C18O.A0l(C1CO.A08(), C18M.A00(457), 36884002317862386L);
                EFW efwA0p = AbstractC165627oS.A0p();
                SpannableString spannableString = new SpannableString(AbstractC93744aC.A0k(context.getResources(), 2132026518));
                spannableString.setSpan(AbstractC22352AkD.A0h(context, new ViewOnClickListenerC48819NbW(context, fbUserSessionA08, strA0l, 0), AbstractC93754aD.A0Y(context), efwA0p), 35, 43, 33);
                popoverParams = new PopoverParams();
                popoverParams.A01 = A0Q;
                popoverParams.A00 = spannableString;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        int iOrdinal = ckz.ordinal();
        switch (iOrdinal) {
            case 0:
            case 5:
            case 7:
            case 14:
            case 15:
            case 18:
                imageAspectRatio = ImageAspectRatio.A02;
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                imageAspectRatio = ImageAspectRatio.A03;
                break;
            default:
                throw C18N.A16();
        }
        ImageAspectRatio imageAspectRatio2 = ImageAspectRatio.A03;
        A00(this);
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbUserSessionA08, 0);
        int iA08 = imageAspectRatio == imageAspectRatio2 ? C18N.A08(interfaceC90164IoA0B, 36602527356033318L) : C18N.A08(interfaceC90164IoA0B, 36602527353936165L);
        if (z4 && z2) {
            z5 = true;
            if (!C18N.A1X(C1CO.A08(), 36324634366793489L)) {
            }
        } else {
            z5 = false;
        }
        if (bsv != null) {
            String str2 = bsv.A03;
            String str3 = bsv.A04;
            if (z4) {
                boolean z6 = z5 ? false : true;
                String str4 = bsv.A05;
                Boolean boolValueOf = Boolean.valueOf(bsv.A06);
                Integer num = (Integer) bsv.A02;
                Integer num2 = (Integer) bsv.A01;
                EditWithAiE2eeParams editWithAiE2eeParams = (EditWithAiE2eeParams) bsv.A00;
                mediaEditParams = new MediaEditParams(editWithAiE2eeParams != null ? A01(editWithAiE2eeParams) : null, boolValueOf, num, num2, C0RG.A0N, C0RG.A0C, str2, str3, str4, null, null, null, null, C17700kr.A00, z6, false);
            }
        } else {
            mediaEditParams = null;
        }
        C43407Ket c43407Ket = new C43407Ket(context, fbUserSessionA08, this, threadKey, ckz, imageAspectRatio, imagineSourceA00, mediaEditParams, popoverParams, promptParams, str, function1, iA08, z3, z2, z5, z);
        AbstractC22358AkJ.A0Y(context).A0K(context, c0x0, iOrdinal == 9 ? C2ON.A0S : C2ON.A0x, fbUserSessionA08, iOrdinal == 9 ? EnumC25928CKa.A07 : EnumC25928CKa.A05, threadKey, C22782ArZ.A01(c43407Ket, 21), C29962E3d.A00(c43407Ket, 34));
    }

    public final void A0B(Context context, C0X0 c0x0, BSV bsv, ThreadKey threadKey, CKZ ckz, String str, String str2, Function2 function2, boolean z) {
        A07(context, c0x0, null, bsv, threadKey, ckz, null, str, str2, function2, false, z, false);
    }

    public void A0C(Context context, C0X0 c0x0, OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata, EnumC25905CJd enumC25905CJd, String str) {
        A03(context, c0x0, AbstractC93764aE.A08(context), null, this, onThreadOpenLoadPreviewParamsMetadata, null, enumC25905CJd, null, str, null, AbstractC22357AkI.A1Z(str));
    }

    public void A0D(Context context, C0X0 c0x0, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, EnumC25905CJd enumC25905CJd, Long l, String str, String str2, boolean z) {
        C24750yX.A0G(context, 0);
        AbstractC165637oT.A1P(c0x0, str, enumC25905CJd);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA08, 66035);
        EnumC25905CJd enumC25905CJd2 = EnumC25905CJd.A03;
        if (enumC25905CJd == enumC25905CJd2 && AbstractC22359AkK.A1b(((C43021uj) C273418w.A0D(c273418wA02)).A0b)) {
            return;
        }
        C28048DJt c28048DJt = new C28048DJt(context, c0x0, this);
        InterfaceC30131E9r interfaceC30131E9rA0f = AbstractC22361AkM.A0f(fbUserSessionA08);
        C273418w c273418wA0G = AbstractC22354AkF.A0G();
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = interfaceC30131E9rA0f.Ahw();
        String strA01 = metaAiRsysSdkRealTimeSessionAhw != null ? metaAiRsysSdkRealTimeSessionAhw.A01() : null;
        if ((enumC25905CJd != enumC25905CJd2 && enumC25905CJd != EnumC25905CJd.A04) || strA01 == null || strA01.length() == 0 || AbstractC22357AkI.A0P(c273418wA0G).A1T(strA01)) {
            A03(context, c0x0, fbUserSessionA08, c28048DJt, this, null, onThreadOpenSendMessageParamsMetadata, enumC25905CJd, l, str, str2, z);
            return;
        }
        C29132Dnf c29132Dnf = new C29132Dnf(context, c0x0, fbUserSessionA08, c28048DJt, this, interfaceC30131E9rA0f, onThreadOpenSendMessageParamsMetadata, enumC25905CJd, l, str, str2, z);
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
        c23061AwOA0b.A0M(2132033825);
        c23061AwOA0b.A05(2132033824);
        DDF.A04(c23061AwOA0b, c29132Dnf, 12, 2132033823);
        c23061AwOA0b.A0B(DialogInterfaceOnClickListenerC27884DBy.A00, 2132033822);
        c23061AwOA0b.A03();
    }

    public final void A0E(Context context, C0X0 c0x0, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, String str, boolean z) {
        A0D(context, c0x0, onThreadOpenSendMessageParamsMetadata, EnumC25905CJd.A02, null, str, null, z);
    }

    public final void A0F(Context context, C0X0 c0x0, String str) {
        A0D(context, c0x0, null, EnumC25905CJd.A02, null, str, null, false);
    }

    public void A0G(Context context, EnumC56809SWr enumC56809SWr, C2ON c2on, InterfaceC875145m interfaceC875145m, String str, String str2, String str3) {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, interfaceC875145m, str, str2);
        B5E b5e = new B5E();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("UgcAiBotPickerSeeAllFragment.finish_activity_on_close", true);
        bundleA0G.putString("UgcAiBotPickerSeeAllFragment.section_id", str);
        bundleA0G.putString("UgcAiBotPickerSeeAllFragment.section_name", str2);
        if (str3 != null) {
            bundleA0G.putString("UgcAiBotPickerSeeAllFragment.section_title", str3);
        }
        bundleA0G.putSerializable("UgcAiBotPickerSeeAllFragment.query_type", enumC56809SWr);
        if (c2on != null) {
            bundleA0G.putSerializable("UgcAiBotPickerSeeAllFragment.entry_point", c2on);
        }
        b5e.setArguments(bundleA0G);
        AbstractC22352AkD.A18(b5e, interfaceC875145m, B5E.__redex_internal_original_name);
    }

    public void A0H(Context context, C2ON c2on) {
        C24750yX.A0G(context, 0);
        if (AbstractC22357AkI.A0P(this.A00).A0v()) {
            C06I c06iA0q = AbstractC22359AkK.A0q();
            Intent intentA0E = C18N.A0E(context, AiStudioCreationFragmentActivity.class);
            intentA0E.putExtra("AiStudioCreationFragmentActivity.entry_point", c2on);
            AbstractC22354AkF.A10(context, intentA0E, c06iA0q);
        }
    }

    public void A0I(Context context, C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, Long l, String str, boolean z) {
        C24750yX.A0I(fbUserSession, context);
        A00(this);
        if (C34781ei.A0Y(fbUserSession)) {
            A0K(context, c2on, threadKey, l, str, z);
            return;
        }
        C06I c06i = (C06I) C272118f.A01(3);
        Intent intentA0E = C18N.A0E(context, AiBotImmersivePickerWithPreviewFragmentActivity.class);
        intentA0E.putExtra("AiStudioCreationFragmentActivity.entry_point", c2on);
        intentA0E.putExtra("AiBotImmersivePickerWithPreviewFragmentActivity.threadkey", threadKey);
        intentA0E.putExtra("AiBotImmersivePickerWithPreviewFragmentActivity.threadsource", str);
        intentA0E.putExtra("AiBotImmersivePickerWithPreviewFragmentActivity.forceopeninactivevoicemode", z);
        intentA0E.putExtra("AiBotImmersivePickerWithPreviewFragmentActivity.activityid", l);
        AbstractC22354AkF.A10(context, intentA0E, c06i);
    }

    public void A0J(Context context, C2ON c2on, InterfaceC875145m interfaceC875145m) {
        AbstractC93754aD.A1N(context, interfaceC875145m, 1);
        AbstractC93754aD.A13(context);
        B5O b5o = new B5O();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("UGCAiSearchFragment.finish_activity_on_close", true);
        if (c2on != null) {
            bundleA0G.putSerializable("UGCAiSearchFragment.entry_point", c2on);
        }
        b5o.setArguments(bundleA0G);
        interfaceC875145m.DA6(b5o, C0RG.A0N, B5O.__redex_internal_original_name);
    }

    public void A0K(Context context, C2ON c2on, ThreadKey threadKey, Long l, String str, boolean z) {
        C18P.A1I(threadKey, c2on);
        C06I c06iA0q = AbstractC22359AkK.A0q();
        Intent intentA0E = C18N.A0E(context, AiBotImmersiveThreadActivity.class);
        intentA0E.putExtra("AiBotImmersiveThreadActivity.entry_point", c2on.name());
        intentA0E.putExtra("AiBotImmersiveThreadActivity.thread_key", threadKey);
        intentA0E.putExtra("AiBotImmersiveThreadActivity.thread_view_source", str);
        intentA0E.putExtra("AiBotImmersiveThreadActivity.force_open_in_voice_mode", z);
        if (l != null) {
            intentA0E.putExtra("AiBotImmersiveThreadActivity.activity_id", l.longValue());
        }
        AbstractC22354AkF.A10(context, intentA0E, c06iA0q);
    }

    public void A0L(Context context, C2ON c2on, String str) {
        C06I c06iA0q = AbstractC22359AkK.A0q();
        Intent intentA0E = C18N.A0E(context, AiStudioProfileActivity.class);
        intentA0E.putExtra("AiStudioProfileActivity.entry_point", c2on);
        intentA0E.putExtra("AiStudioProfileActivity.persona_id", str);
        intentA0E.putExtra("AiStudioProfileActivity.fragment_type", "AI_BOT_EDIT_PROFILE");
        AbstractC22354AkF.A10(context, intentA0E, c06iA0q);
    }

    public void A0M(Context context, FbUserSession fbUserSession, ThreadKey threadKey, CKZ ckz, String str, String str2, Function1 function1) {
        String str3 = str;
        C18O.A1N(context, 0, str2);
        EnumC77263iL enumC77263iLA00 = threadKey != null ? AbstractC77253iK.A00(threadKey) : null;
        ImagineSource imagineSourceA00 = AbstractC40477JFw.A00(ckz);
        if (str == null) {
            str3 = "";
        }
        A00(this);
        boolean zA0R = C34781ei.A0R();
        String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
        A00(this);
        boolean zA0S = C34781ei.A0S();
        String strA0e = C18O.A0e();
        AbstractC42014Jtp.A02(context, fbUserSession, new ImagineCanvasParams(enumC77263iLA00, ImageAspectRatio.A03, imagineSourceA00, null, new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iLA00, strA0e, str3, null, null, null, null, null, null, null), null, null, null, strA0e, str3, null, strA0g, str2, null, null, null, null, zA0R, false, false, true, false, false, false, false, zA0S, false, false, false, false), new KO1(fbUserSession), new KOO(imagineSourceA00, function1, 0), C43887Kmx.A00);
    }

    public void A0N(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC44492KxZ interfaceC44492KxZ) {
        C24750yX.A0G(context, 0);
        if (!(context instanceof FragmentActivity)) {
            C18960nH.A0G("AiBotLauncher", "Context is not FragmentActivity");
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        Integer num = C0RG.A01;
        Integer num2 = ThreadKey.A0g(threadKey) ? C0RG.A00 : (ThreadKey.A0m(threadKey) || ThreadKey.A0d(threadKey)) ? num : C0RG.A0C;
        C24750yX.A0G(num, 1);
        C24750yX.A0G(num2, 2);
        J9W j9w = new J9W();
        j9w.A00 = num;
        j9w.A01 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(this);
        long jA0B = C18N.A0B(C1CO.A08(), 36605959019175760L);
        C40321J9q c40321J9q = new C40321J9q();
        c40321J9q.A02 = num;
        c40321J9q.A01 = j9w;
        c40321J9q.A00 = jA0B;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C39662Isq c39662Isq = new C39662Isq(fbUserSession, C0RG.A0N, 48);
        c39662Isq.A00 = fbUserSession;
        c39662Isq.A01 = c40321J9q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC41147Jcw.A01(context, fragmentActivity, null, interfaceC44492KxZ, c39662Isq, AbstractC36434HSp.A00(81), true);
    }

    public void A0O(Context context, ThreadKey threadKey, String str, String str2) {
        C06I c06iA0q = AbstractC22359AkK.A0q();
        Intent intentA0E = C18N.A0E(context, AiStudioProfileActivity.class);
        intentA0E.putExtra("AiStudioProfileActivity.persona_id", str);
        intentA0E.putExtra("AiStudioProfileActivity.bot_name", str2);
        if (threadKey != null) {
            intentA0E.putExtra("AiStudioProfileActivity.thread_key", new OpaqueParcelable(threadKey));
        }
        intentA0E.putExtra("AiStudioProfileActivity.fragment_type", "AI_BOT_INSIGHTS");
        AbstractC22354AkF.A10(context, intentA0E, c06iA0q);
    }

    public void A0P(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        List<Fragment> listA11 = AbstractC22353AkE.A11(c0x0);
        C24750yX.A0C(listA11);
        for (Fragment fragment : listA11) {
            if (fragment instanceof AiBotBottomSheetDialogFragment) {
                AbstractC22352AkD.A1S(fragment);
            } else {
                C0X0 childFragmentManager = fragment.mHost != null ? fragment.mChildFragmentManager : fragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                A0P(childFragmentManager);
            }
        }
    }

    public void A0Q(C2ON c2on, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, Long l, String str, boolean z) {
        AbstractC93754aD.A1K(interfaceC875145m, c2on);
        AbstractC22352AkD.A18(AbstractC26252CaN.A00(c2on, threadKey, AbstractC136606an.A01(EnumC28021Bz.A1r, str), l, z), interfaceC875145m, C23341B4m.__redex_internal_original_name);
    }

    public void A0R(C2ON c2on, InterfaceC875145m interfaceC875145m, String str, boolean z) {
        C24750yX.A0G(interfaceC875145m, 0);
        B59 b59 = new B59();
        Bundle bundleA0G = C18N.A0G();
        if (c2on != null) {
            bundleA0G.putSerializable("UgcVoiceSelectionFragment.entry_point", c2on);
        }
        bundleA0G.putSerializable("UgcVoiceSelectionFragment.creation_type", str);
        bundleA0G.putBoolean("UgcVoiceSelectionFragment.is_edit_mode", z);
        b59.setArguments(bundleA0G);
        AbstractC22352AkD.A18(b59, interfaceC875145m, B59.__redex_internal_original_name);
    }

    public boolean A0S(Context context, FbUserSession fbUserSession) {
        boolean zA1X;
        C24750yX.A0G(fbUserSession, 0);
        C273418w c273418w = this.A00;
        if (!AbstractC22357AkI.A0P(c273418w).A15(fbUserSession)) {
            return false;
        }
        if (AbstractC22357AkI.A0P(c273418w).A18(fbUserSession)) {
            zA1X = ((C27641CzB) C273418w.A0D(this.A06)).A02(context, "AI_STUDIO_ENGAGEMENT_NUX_CONSENT");
        } else {
            C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(this.A01);
            zA1X = AbstractC22355AkG.A1X(C45401z8.A03(c45401z8A0Q), C45401z8.A05(c45401z8A0Q), "old_ai_chat_nux_accepted");
        }
        return !zA1X;
    }
}
