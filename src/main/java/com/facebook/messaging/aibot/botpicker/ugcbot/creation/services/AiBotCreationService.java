package com.facebook.messaging.aibot.botpicker.ugcbot.creation.services;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC26261CaW;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.AnonymousClass473;
import p000X.BCX;
import p000X.BCY;
import p000X.BE9;
import p000X.BEA;
import p000X.BEB;
import p000X.BEC;
import p000X.BED;
import p000X.BEG;
import p000X.BEH;
import p000X.BEI;
import p000X.BEM;
import p000X.BEN;
import p000X.BEO;
import p000X.BER;
import p000X.BES;
import p000X.BET;
import p000X.BFN;
import p000X.BFP;
import p000X.BOM;
import p000X.BOO;
import p000X.BPz;
import p000X.BSQ;
import p000X.BSa;
import p000X.BSd;
import p000X.BSg;
import p000X.BSk;
import p000X.BTM;
import p000X.BUo;
import p000X.BUp;
import p000X.BUr;
import p000X.BUs;
import p000X.BUt;
import p000X.C03R;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C118805ie;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C22381Akh;
import p000X.C22454Alu;
import p000X.C22456Alw;
import p000X.C22460Am0;
import p000X.C22712AqD;
import p000X.C23535BCa;
import p000X.C23536BCb;
import p000X.C23537BCc;
import p000X.C23538BCd;
import p000X.C23539BCe;
import p000X.C23540BCf;
import p000X.C23541BCg;
import p000X.C23542BCh;
import p000X.C23543BCi;
import p000X.C23544BCj;
import p000X.C23545BCk;
import p000X.C23567BDg;
import p000X.C23568BDh;
import p000X.C23591BEe;
import p000X.C23592BEf;
import p000X.C23593BEg;
import p000X.C23935BRm;
import p000X.C23936BRn;
import p000X.C23949BSm;
import p000X.C23960BSx;
import p000X.C24750yX;
import p000X.C26747Ciu;
import p000X.C27855DAk;
import p000X.C28533DcN;
import p000X.C28999Dkp;
import p000X.C29008Dky;
import p000X.C29009Dkz;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C84803wu;
import p000X.C85253y2;
import p000X.C99824lL;
import p000X.CM3;
import p000X.CMC;
import p000X.CMG;
import p000X.D9M;
import p000X.DK1;
import p000X.DK2;
import p000X.DK5;
import p000X.DK6;
import p000X.DK7;
import p000X.EZI;
import p000X.EnumC25983CMd;
import p000X.EnumC25989CMj;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.LAK;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiBotCreationService {
    public C118805ie A00;

    public static final List A00(String str, List list, Map map) {
        if (map == null || map.isEmpty() || map.get(str) != EnumC25983CMd.PUBLIC) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((C23949BSm) obj).A03) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C18N.A1L(((C23949BSm) it.next()).A00, arrayListA1R);
        }
        return arrayListA1R;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, FbUserSession fbUserSession, BSQ bsq, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, Map map, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String strA0t;
        int i;
        EnumC25983CMd enumC25983CMd;
        Context context2 = context;
        if (C22460Am0.A02(24, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i2 = c22460Am0.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 24);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c22460Am0.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                EZI ezi = new EZI(81);
                ezi.A0A("name", str3);
                ezi.A0A("persona_id", str);
                ezi.A0A("persona_version_id", str2);
                ezi.A0A("description", str5);
                ezi.A0A("tagline", str4);
                ezi.A0A("updated_image_prompt", str7);
                ezi.A0A("updated_image_id", str6);
                ezi.A0A("audience", (map == null || (enumC25983CMd = (EnumC25983CMd) map.get(str9)) == null) ? null : enumC25983CMd.name());
                ezi.A0B("discoverable_apps", A00(str9, list, map));
                ezi.A0A("voice_id", bsq != null ? bsq.A03 : null);
                ezi.A0A("voice_selection_name", bsq != null ? bsq.A04 : null);
                ezi.A0A("voice_intensity", bsq != null ? bsq.A00 : null);
                ezi.A0A("voice_sentiment", bsq != null ? bsq.A02 : null);
                ezi.A0A("session_id", str10);
                if (str8 != null) {
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str8, "style_id");
                    C06T.A00(c06tA0Q, str7, "style_prompt");
                    C06T.A00(c06tA0Q, str6, "imagine_image_id");
                    AbstractC22354AkF.A1B(c06tA0Q, ezi, "style_info");
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(ezi, "input");
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BED.class, "MSGAIStudioCreationCompleteQuickCreationMutation", null, "input", "fbandroid", -616458160, 384, 3401033582L, 3401033582L, false, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            String message = thA00.getMessage();
            if (message != null) {
                i = !AbstractC22354AkF.A1a(message, "4288029") ? 2132018277 : 2132018278;
            }
            return new BUp(AbstractC22353AkE.A0v(context2, i));
        }
        String strA0t2 = C18N.A0t(context2, 2132018277);
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BEC.class, 1202342594, -903663206)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, BEB.class, -28707597, 1406855005)) == null || (strA0t = ht4A0J2.A0t(-1383249261)) == null) {
            return new BUp(strA0t2);
        }
        String strA0t3 = ht4A0J2.A0t(-1562235024);
        BUo bUo = new BUo();
        bUo.A00 = strA0t;
        bUo.A01 = strA0t3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bUo;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00d5  */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16, types: [X.473] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(Context context, FbUserSession fbUserSession, C26747Ciu c26747Ciu, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        AiBotCreationService aiBotCreationService;
        Object objA0u;
        AnonymousClass473 anonymousClass473;
        Throwable thA00;
        HT4 ht4;
        BOO boo;
        String strA0m;
        int i;
        Context context2 = context;
        ?? r1 = fbUserSession;
        Object obj = c26747Ciu;
        if (C29008Dky.A02(5, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i2 = c29008Dky.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 5);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i3 = c29008Dky.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "description");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str2, "session_id");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(r1, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BEI.class, "MSGAIStudioCreationQuickCreateAiMutation", null, "input", "fbandroid", -905108200, 384, 2131776668L, 2131776668L, false, true)));
                c29008Dky.A01 = this;
                c29008Dky.A02 = context2;
                c29008Dky.A03 = r1;
                c29008Dky.A04 = obj;
                c29008Dky.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c29008Dky);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                aiBotCreationService = this;
                r1 = r1;
                objA0u = (GraphQLResult) objA00;
                anonymousClass473 = r1;
            } catch (Throwable th) {
                th = th;
                aiBotCreationService = this;
                objA0u = AbstractC22352AkD.A0u(th);
                anonymousClass473 = r1;
                thA00 = C0AW.A00(objA0u);
                if (thA00 == null) {
                }
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            obj = c29008Dky.A04;
            r1 = (AnonymousClass473) c29008Dky.A03;
            context2 = (Context) c29008Dky.A02;
            aiBotCreationService = (AiBotCreationService) c29008Dky.A01;
            try {
                C0AX.A01(objA00);
                r1 = r1;
                try {
                    objA0u = (GraphQLResult) objA00;
                    anonymousClass473 = r1;
                } catch (Throwable th2) {
                    th = th2;
                    objA0u = AbstractC22352AkD.A0u(th);
                    anonymousClass473 = r1;
                    thA00 = C0AW.A00(objA0u);
                    if (thA00 == null) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                objA0u = AbstractC22352AkD.A0u(th);
                anonymousClass473 = r1;
                thA00 = C0AW.A00(objA0u);
                if (thA00 == null) {
                }
            }
        }
        thA00 = C0AW.A00(objA0u);
        if (thA00 == null) {
            String message = thA00.getMessage();
            if (message != null) {
                i = !AbstractC22354AkF.A1a(message, "4288029") ? 2132018469 : 2132018468;
            }
            String strA0v = AbstractC22353AkE.A0v(context2, i);
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 0);
            AbstractC26261CaW.A00(num, 400888008);
            return new C23935BRm(strA0v, 63, false);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (boo = (BOO) ht4.A0L(1539534226, BOO.class, 989768518)) == null) {
            return new C23935BRm("", 63, false);
        }
        BEH behA0w = boo.A0w();
        if (behA0w != null && (strA0m = behA0w.A0m()) != null) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("persona_version_Id", strA0m);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C85253y2(BEG.class, "MSGAIStudioCreationImageGenerationSubscription", "xfb_genai_persona_initial_creation_image_subscribe", -1084866348, 757258064L, 757258064L));
            LAK lak = (LAK) AbstractC29061Hl.A06(anonymousClass473, 131277);
            C24750yX.A0F(c84793wtA0F);
            aiBotCreationService.A00 = lak.A00(c84793wtA0F, null, new C28533DcN(context2, obj, 1));
        }
        String strA0t = C18N.A0t(context2, 2132018469);
        String strA0m2 = boo.A0m();
        BEH behA0w2 = boo.A0w();
        String strA0m3 = behA0w2 != null ? behA0w2.A0m() : null;
        BEH behA0w3 = boo.A0w();
        String strA0l = behA0w3 != null ? behA0w3.A0l() : null;
        BEH behA0w4 = boo.A0w();
        String strA0l2 = behA0w4 != null ? AbstractC22363AkO.A0l(behA0w4) : null;
        BEH behA0w5 = boo.A0w();
        String strA0j = behA0w5 != null ? behA0w5.A0j() : null;
        BEH behA0w6 = boo.A0w();
        C23591BEe c23591BEe = behA0w6 != null ? (C23591BEe) behA0w6.A0W(C23591BEe.class, -1296403423, 42196336, 84938181) : null;
        LinkedHashMap linkedHashMapA01 = D9M.A01(c23591BEe);
        EnumC25983CMd enumC25983CMd = c23591BEe != null ? (EnumC25983CMd) c23591BEe.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -390933201) : null;
        List listA02 = D9M.A02(c23591BEe, true);
        if (strA0m2 == null || strA0m2.length() == 0 || strA0l == null || strA0l.length() == 0 || strA0l2 == null || strA0l2.length() == 0 || strA0j == null || strA0j.length() == 0) {
            Integer num2 = C0RG.A01;
            C24750yX.A0G(num2, 0);
            AbstractC26261CaW.A00(num2, 400888008);
            return new C23935BRm(strA0t, 48, false);
        }
        C27855DAk.A02("quick_creation_content_loaded", 400888008);
        C22381Akh c22381Akh = new C22381Akh(enumC25983CMd, (String) null, listA02, (List) null, (List) null, (List) null, (List) null, linkedHashMapA01, 504);
        C23935BRm c23935BRm = new C23935BRm();
        c23935BRm.A01 = strA0m2;
        c23935BRm.A05 = strA0m3;
        c23935BRm.A04 = strA0l;
        c23935BRm.A02 = strA0j;
        c23935BRm.A06 = strA0l2;
        c23935BRm.A00 = c22381Akh;
        c23935BRm.A03 = null;
        c23935BRm.A07 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23935BRm;
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(Context context, FbUserSession fbUserSession, C22456Alw c22456Alw, BSd bSd, BSa bSa, C23960BSx c23960BSx, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        BSQ bsq;
        BSQ bsq2;
        BSQ bsq3;
        BSQ bsq4;
        Context context2 = context;
        if (C22460Am0.A02(27, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 27);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        Enum enumA0f = null;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlCallInput ezi = new EZI(80);
            ezi.A0A("persona_id", c22456Alw.A0G);
            ezi.A0A("persona_version_id", c22456Alw.A0H);
            C22454Alu c22454Alu = c22456Alw.A04;
            Map map = (Map) c22454Alu.A00;
            String str2 = c22454Alu.A06;
            EnumC25983CMd enumC25983CMd = (EnumC25983CMd) map.get(str2);
            ezi.A0A("audience", enumC25983CMd != null ? enumC25983CMd.name() : null);
            ezi.A0B("discoverable_apps", A00(str2, (List) c22454Alu.A02, map));
            if (bSd == null || (str = bSd.A05) == null) {
                str = bSa.A06;
            }
            GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(137);
            graphQlCallInputA0H.A0A("name", c22456Alw.A0B);
            BTM btm = c22456Alw.A05;
            String str3 = null;
            graphQlCallInputA0H.A0A("description", btm != null ? btm.A03 : null);
            String str4 = bSa.A03;
            graphQlCallInputA0H.A0A("image_prompt", str4);
            graphQlCallInputA0H.A0A("new_persona_version_image_id", str);
            graphQlCallInputA0H.A0A("tagline", c22456Alw.A0J);
            graphQlCallInputA0H.A07("update_capabilities", true);
            C22454Alu c22454Alu2 = c22456Alw.A04;
            List list = (List) c22454Alu2.A01;
            ArrayList arrayListA1S = AnonymousClass177.A1S(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C58472je c58472jeA00 = C23949BSm.A00(it);
                c58472jeA00.A0B("plugin_overrides", null);
                c58472jeA00.A0B("enabled_apps", C24750yX.A07("MESSENGER"));
                arrayListA1S.add(c58472jeA00);
            }
            graphQlCallInputA0H.A0B("capabilities", arrayListA1S);
            List list2 = (List) c22454Alu2.A03;
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayListA1S2.add(AbstractC22364AkP.A0H(AbstractC22353AkE.A12(it2)));
            }
            graphQlCallInputA0H.A0B("example_dialogue", arrayListA1S2);
            graphQlCallInputA0H.A07("update_facts", true);
            graphQlCallInputA0H.A0B("facts", (List) c22454Alu2.A05);
            graphQlCallInputA0H.A0A("welcome_message", c22454Alu2.A07);
            graphQlCallInputA0H.A0A("voice_id", (c23960BSx == null || (bsq4 = c23960BSx.A01) == null) ? null : bsq4.A03);
            graphQlCallInputA0H.A0A("voice_selection_name", (c23960BSx == null || (bsq3 = c23960BSx.A01) == null) ? null : bsq3.A04);
            graphQlCallInputA0H.A07("not_remixable", AbstractC22353AkE.A0q(c22456Alw.A0R));
            graphQlCallInputA0H.A0A("voice_intensity", (c23960BSx == null || (bsq2 = c23960BSx.A01) == null) ? null : bsq2.A00);
            if (c23960BSx != null && (bsq = c23960BSx.A01) != null) {
                str3 = bsq.A02;
            }
            graphQlCallInputA0H.A0A("voice_sentiment", str3);
            graphQlCallInputA0H.A07("user_selected_parody", Boolean.valueOf(c22456Alw.A0W));
            graphQlCallInputA0H.A07("user_uploaded_image", Boolean.valueOf(c22456Alw.A0N));
            List list3 = (List) c22454Alu2.A04;
            if (!list3.isEmpty() && list3.size() >= 3) {
                graphQlCallInputA0H.A0A("icebreaker_prompt_1", (String) C18N.A0p(list3));
                graphQlCallInputA0H.A0A("icebreaker_prompt_2", C18N.A0w(list3, 1));
                graphQlCallInputA0H.A0A("icebreaker_prompt_3", C18N.A0w(list3, 2));
            }
            String str5 = bSa.A08;
            if (str5 != null) {
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str5, "style_id");
                C06T.A00(c06tA0Q, str4, "style_prompt");
                C06T.A00(c06tA0Q, bSa.A06, "imagine_image_id");
                AbstractC22354AkF.A1B(c06tA0Q, graphQlCallInputA0H, "style_info");
            }
            List listA0g = null;
            if (bSd != null) {
                C03R c03r = bSd.A08;
                C03R c03r2 = bSd.A0A;
                C03R c03r3 = bSd.A07;
                C03R c03r4 = bSd.A09;
                if (c03r3 != null) {
                    obj = c03r3.first;
                    obj2 = c03r3.second;
                } else {
                    obj = null;
                    obj2 = null;
                }
                if (c03r4 != null) {
                    obj3 = c03r4.first;
                    obj4 = c03r4.second;
                } else {
                    obj3 = null;
                    obj4 = null;
                }
                List listA0g2 = (obj == null || obj2 == null) ? null : AbstractC22364AkP.A0g(obj, obj2);
                if (obj3 != null && obj4 != null) {
                    listA0g = AbstractC22364AkP.A0g(obj3, obj4);
                }
                if (c03r2 != null) {
                    boolean z = listA0g != null;
                    boolean z2 = (c03r == null || listA0g2 == null) ? false : true;
                    if (z || z2) {
                        C58472je c58472jeA0H = AbstractC22352AkD.A0H(135);
                        if (z && listA0g != null) {
                            c58472jeA0H.A08("profile_picture_width", (Double) c03r2.first);
                            c58472jeA0H.A0B("profile_picture_center", listA0g);
                        }
                        if (z2 && listA0g2 != null) {
                            AbstractC22364AkP.A0x(c58472jeA0H, listA0g2, c03r);
                        }
                        graphQlCallInputA0H.A06(c58472jeA0H, "cropping_points");
                    }
                }
                String strA0t = C18N.A0t(context2, 2132018326);
                if (C0AW.A00(objA0u) == null) {
                    if (objA0u instanceof C0AK) {
                        objA0u = null;
                    }
                    AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
                    if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C23544BCj.class, 879552317, 248611687)) != null) {
                        enumA0f = ht4A0J.A0f(CMG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    }
                    if (enumA0f != null) {
                        return DK7.A00;
                    }
                }
                BUt bUt = new BUt();
                bUt.A00 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUt;
            }
            ezi.A06(graphQlCallInputA0H, "attributes");
            ezi.A07("is_anonymous_creator", Boolean.valueOf(c22456Alw.A0S));
            boolean z3 = c22456Alw.A0K;
            ezi.A07("is_profile_active", z3 != c22456Alw.A0O ? Boolean.valueOf(z3) : null);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23545BCk.class, "AiStudioSavePersonaMutation", null, "input", "fbandroid", 526686833, 384, 438216834L, 438216834L, false, true)), context2, c22460Am0);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            context2 = (Context) c22460Am0.A01;
            C0AX.A01(objA00);
        }
        objA0u = (GraphQLResult) objA00;
        String strA0t2 = C18N.A0t(context2, 2132018326);
        if (C0AW.A00(objA0u) == null) {
        }
        BUt bUt2 = new BUt();
        bUt2.A00 = strA0t2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bUt2;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0147  */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.03R, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(Context context, FbUserSession fbUserSession, String str, String str2, String str3, String str4, List list, C03R c03r, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28999Dkp c28999Dkp;
        SettableFuture settableFutureA0T;
        Object objA0u;
        boolean z2;
        Throwable thA00;
        HT4 ht4;
        Context context2 = context;
        ?? r6 = c03r;
        String str5 = str;
        boolean z3 = z;
        if (C28999Dkp.A00(0, interfaceC09350Kg)) {
            c28999Dkp = (C28999Dkp) interfaceC09350Kg;
            int i = c28999Dkp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28999Dkp.A00 = i - Integer.MIN_VALUE;
            } else {
                c28999Dkp = new C28999Dkp(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c28999Dkp.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c28999Dkp.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C24750yX.A0G(str4, 0);
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str4, "persona_id");
            if (c03r != null) {
                c06tA0Q.A0I(AbstractC22364AkP.A0H(r6).A03(), "new_example_dialogue");
            }
            if (str != null && str5.length() != 0) {
                C06T.A00(c06tA0Q, str5, "new_fact");
            }
            if (list != null && !list.isEmpty() && list.size() > 2) {
                C06T.A00(c06tA0Q, list.get(0), "icebreaker_prompt_1");
                C06T.A00(c06tA0Q, list.get(1), "icebreaker_prompt_2");
                C06T.A00(c06tA0Q, list.get(2), "icebreaker_prompt_3");
            }
            if (str2 != null && str2.length() != 0) {
                C06T.A00(c06tA0Q, str2, "new_welcome_message");
            }
            if (str3 != null && str3.length() != 0) {
                C06T.A00(c06tA0Q, str3, "new_intro");
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            try {
                settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BET.class, "MSGAIStudioUpdatePersonaFromConversationalEditingMutation", null, "input", "fbandroid", 1331776318, 384, 3738246265L, 3738246265L, false, true)));
                c28999Dkp.A01 = context2;
                c28999Dkp.A02 = r6;
                c28999Dkp.A03 = str5;
            } catch (Throwable th) {
                th = th;
            }
            try {
                c28999Dkp.A05 = z3;
                c28999Dkp.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c28999Dkp);
                r6 = r6;
                if (objA00 == c0ay) {
                    return c0ay;
                }
                objA0u = (GraphQLResult) objA00;
                z2 = r6;
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                z2 = r6;
                String strA0t = C18N.A0t(context2, 2132018326);
                thA00 = C0AW.A00(objA0u);
                TreeJNI treeJNIA0L = null;
                if (thA00 != null) {
                }
                BUt bUt = new BUt();
                bUt.A00 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUt;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z3 = c28999Dkp.A05;
            str5 = (String) c28999Dkp.A03;
            r6 = c28999Dkp.A02;
            context2 = (Context) c28999Dkp.A01;
            try {
                C0AX.A01(objA00);
                r6 = r6;
            } catch (Throwable th3) {
                th = th3;
                objA0u = AbstractC22352AkD.A0u(th);
                z2 = r6;
                String strA0t2 = C18N.A0t(context2, 2132018326);
                thA00 = C0AW.A00(objA0u);
                TreeJNI treeJNIA0L2 = null;
                if (thA00 != null) {
                }
                BUt bUt2 = new BUt();
                bUt2.A00 = strA0t2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUt2;
            }
            try {
                objA0u = (GraphQLResult) objA00;
                z2 = r6;
            } catch (Throwable th4) {
                th = th4;
                objA0u = AbstractC22352AkD.A0u(th);
                z2 = r6;
                String strA0t22 = C18N.A0t(context2, 2132018326);
                thA00 = C0AW.A00(objA0u);
                TreeJNI treeJNIA0L22 = null;
                if (thA00 != null) {
                }
                BUt bUt22 = new BUt();
                bUt22.A00 = strA0t22;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUt22;
            }
        }
        String strA0t222 = C18N.A0t(context2, 2132018326);
        thA00 = C0AW.A00(objA0u);
        TreeJNI treeJNIA0L222 = null;
        if (thA00 != null) {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null) {
                treeJNIA0L222 = ht4.A0L(448101513, BES.class, 1874963829);
            }
            if (treeJNIA0L222 != null) {
                return DK7.A00;
            }
        } else if (z3) {
            String message = thA00.getMessage();
            if (message != null && AbstractC18130li.A0V(message, "4288040", false) && str5 != null && str5.length() != 0) {
                return DK6.A00;
            }
            String message2 = thA00.getMessage();
            if (message2 != null && AbstractC18130li.A0V(message2, "4288040", false) && z2) {
                return DK5.A00;
            }
        }
        BUt bUt222 = new BUt();
        bUt222.A00 = strA0t222;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bUt222;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(Context context, FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        Object objA0u;
        boolean z;
        String string;
        HT4 ht4;
        HT4 ht4A0J;
        Context context2 = context;
        String str3 = str;
        String str4 = str2;
        if (C22712AqD.A02(4, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str3, "persona_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str4, "image_prompt");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BEO.class, "MSGAIStudioGenerateCandidateProfilePictureMutation", null, "input", "fbandroid", -1246150165, 384, 381433614L, 381433614L, false, true)));
                C22712AqD.A00(context2, str3, str4, c22712AqD, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22712AqD);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                str4 = (String) c22712AqD.A03;
                str3 = (String) c22712AqD.A02;
                context2 = (Context) c22712AqD.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            String message = thA00.getMessage();
            if (message != null) {
                int i3 = !AbstractC22354AkF.A1a(message, "4288022") ? 2132018427 : 2132018426;
                string = context2.getString(i3);
                C24750yX.A0F(string);
            }
            return new C23936BRn(null, null, null, null, null, string, C17700kr.A00, z);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BEN.class, 1838370045, -822157718)) == null) {
            Integer num = C0RG.A01;
            z = false;
            C24750yX.A0G(num, 0);
            AbstractC26261CaW.A00(num, 400896062);
            string = context2.getString(2132018427);
            return new C23936BRn(null, null, null, null, null, string, C17700kr.A00, z);
        }
        string = C18N.A0t(context2, 2132018427);
        C24750yX.A0H(str3, 1, str4);
        String strA0t = ht4A0J.A0t(1751370251);
        String strA0t2 = ht4A0J.A0t(-423443283);
        if (str3.length() != 0 && strA0t != null && strA0t.length() != 0 && strA0t2 != null && strA0t2.length() != 0 && str4.length() != 0) {
            Integer num2 = C0RG.A00;
            C24750yX.A0G(num2, 0);
            AbstractC26261CaW.A00(num2, 400896062);
            return new C23936BRn(null, str3, strA0t, strA0t2, str4, null, C17700kr.A00, false);
        }
        Integer num3 = C0RG.A01;
        z = false;
        C24750yX.A0G(num3, 0);
        AbstractC26261CaW.A00(num3, 400896062);
        return new C23936BRn(null, null, null, null, null, string, C17700kr.A00, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(Context context, FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22460Am0 c22460Am0;
        Object objA0u;
        Context context2 = context;
        if (C22460Am0.A02(28, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 28);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1E = AbstractC22364AkP.A1E(graphQlQueryParamSetA0U, str);
                C24750yX.A0G(str2, zA1E ? 1 : 0);
                graphQlQueryParamSetA0U.A06("scenario", str2);
                AbstractC22355AkG.A1A(graphQlQueryParamSetA0U, "is_enabled", z);
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BER.class, "MSGAIStudioProfileUpdateAICommentingOptionMutation", null, null, "fbandroid", 656233248, zA1E ? 1 : 0, 3602788340L, 3602788340L, zA1E, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t = C18N.A0t(context2, 2132018326);
        if (C0AW.A00(objA0u) == null) {
            return DK7.A00;
        }
        BUt bUt = new BUt();
        bUt.A00 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bUt;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        HT4 ht4;
        Context context2 = context;
        if (C22460Am0.A02(25, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 25);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C06T c06tA02 = GraphQlCallInput.A02.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "persona_id");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BEM.class, "MSGAIStudioDeleteAiMutation", null, "input", "fbandroid", 1131414748, 384, 3663132606L, 3663132606L, false, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t = C18N.A0t(context2, 2132018325);
        if (C0AW.A00(objA0u) == null) {
            String strA0t2 = null;
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null) {
                strA0t2 = ht4.A0t(-2097128147);
            }
            if (strA0t2 != null) {
                return DK1.A00;
            }
        }
        BUr bUr = new BUr();
        bUr.A00 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bUr;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        BPz bPz;
        HT4 ht4;
        String str3 = str2;
        if (C22460Am0.A02(26, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 26);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "persona_version_id");
                C06T.A00(c06tA0Q, ((FbUserSessionImpl) fbUserSession).A02, "owner_id");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BCY.class, "AICharacterCreateImagineImageFromPersonaVersionMutation", null, null, "fbandroid", -133581625, 0, 2266284360L, 2266284360L, false, true)), str3, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                str3 = (String) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (C0AW.A00(objA0u) == null) {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            HT4 ht4A0J = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, BCX.class, -2022715267, -664114905);
            String strA0m = ht4A0J != null ? ht4A0J.A0m() : null;
            String strA0t = ht4A0J != null ? ht4A0J.A0t(-979805852) : null;
            String strA0n = ht4A0J != null ? ht4A0J.A0n() : null;
            if (strA0m == null || strA0t == null || strA0n == null) {
                bPz = null;
            } else {
                bPz = new BPz();
                bPz.A00 = strA0m;
                bPz.A01 = strA0t;
                bPz.A02 = strA0n;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (bPz != null) {
                C24750yX.A0G(str3, 2);
                BUs bUs = new BUs();
                bUs.A00 = bPz;
                bUs.A01 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUs;
            }
        }
        return DK2.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A09(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        if (C29009Dkz.A03(23, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 23);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1E = AbstractC22364AkP.A1E(graphQlQueryParamSetA0U, str);
                objA00 = C29009Dkz.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BEA.class, "MSGAIStudioCreateAiProfileMutation", null, null, "fbandroid", -1825185162, zA1E ? 1 : 0, 3776520262L, 3776520262L, zA1E, true)), c29009DkzA01);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (C0AW.A00(objA0u) != null) {
            return null;
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BE9.class, -1232304148, 317885040)) == null) {
            return null;
        }
        return ht4A0J.A0t(-1102636175);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x04d1  */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0A(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        boolean z;
        BSk bSk;
        BSg bSg;
        String strA0m;
        String strA0l;
        String strA0t;
        String strA0l2;
        String strA0j;
        String strA0t2;
        String strA0t3;
        String strA0t4;
        String strA0t5;
        ImmutableList immutableListA0R;
        List listA1R;
        List listA1R2;
        List listA0m;
        BSQ bsqA00;
        BFP bfp;
        C23542BCh c23542BChA0w;
        boolean z2;
        BFN bfn;
        String strA0t6;
        HT4 ht4;
        if (C29009Dkz.A03(25, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 25);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1E = AbstractC22364AkP.A1E(graphQlQueryParamSetA0U, str);
                objA00 = C29009Dkz.A00(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23543BCi.class, null, "AiStudioFetchAiQuery", null, "fbandroid", null, 208320171, zA1E ? 1 : 0, 1439870109L, 1439870109L, zA1E, true)), c29009DkzA01);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        BOM bom = null;
        Object obj = objA0u;
        if (objA0u instanceof C0AK) {
            obj = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null) {
            bom = (BOM) ht4.A0L(-2139108459, BOM.class, -89126576);
        }
        if (C0AW.A00(objA0u) == null && bom != null) {
            C23542BCh c23542BChA0w2 = bom.A0w();
            HT4 ht4A0K = c23542BChA0w2 != null ? AbstractC165647oU.A0K(c23542BChA0w2, C23539BCe.class, -150463546, -572947247) : null;
            HT4 ht4A0J = C18N.A0J(bom, C23541BCg.class, -28707597, 23639497);
            String strA0t7 = ht4A0J != null ? ht4A0J.A0t(-1383249261) : null;
            String strA0m2 = bom.A0m();
            if (ht4A0K != null) {
                strA0m = ht4A0K.A0m();
                strA0l = ht4A0K.A0l();
                strA0t = ht4A0K.A0t(100361836);
                strA0l2 = AbstractC22363AkO.A0l(ht4A0K);
                if (strA0l2 == null) {
                    strA0l2 = ht4A0K.A0t(100361836);
                }
                strA0j = ht4A0K.A0j();
            } else {
                strA0m = null;
                strA0l = null;
                strA0t = null;
                strA0l2 = null;
                strA0j = null;
            }
            C23591BEe c23591BEe = c23542BChA0w2 != null ? (C23591BEe) c23542BChA0w2.A0W(C23591BEe.class, -1296403423, 42196336, 84938181) : null;
            LinkedHashMap linkedHashMapA01 = D9M.A01(c23591BEe);
            EnumC25983CMd enumC25983CMd = c23591BEe != null ? (EnumC25983CMd) c23591BEe.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -390933201) : null;
            List listA02 = D9M.A02(c23591BEe, false);
            if (ht4A0K != null) {
                HT4 ht4A0I = AbstractC22364AkP.A0I(ht4A0K, C23538BCd.class, -1195190243);
                if (ht4A0I == null || (strA0t2 = ht4A0I.A0t(-1471857336)) == null) {
                    strA0t2 = ht4A0K.A0t(-698352555);
                }
                strA0t3 = ht4A0K.A0t(-174080651);
                strA0t4 = ht4A0K.A0t(-168253766);
                strA0t5 = ht4A0K.A0t(662274248);
                immutableListA0R = AbstractC93764aE.A0R(ht4A0K, 97187719);
                if (!AbstractC165607oQ.A0x(ht4A0K, C23537BCc.class, 643799394, 1865400325).isEmpty()) {
                    ImmutableList immutableListA0c = ht4A0K.A0c(643799394, C23537BCc.class, 1865400325);
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                    Iterator it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        HT4 ht42 = (HT4) next;
                        String strA0t8 = ht42.A0t(-979805852);
                        if (strA0t8 != null && !AbstractC18130li.A0Q(strA0t8) && (strA0t6 = ht42.A0t(-340323263)) != null && !AbstractC18130li.A0Q(strA0t6)) {
                            arrayListA0y.add(next);
                        }
                    }
                    listA1R = AnonymousClass177.A1R(arrayListA0y);
                    Iterator it2 = arrayListA0y.iterator();
                    while (it2.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                        String strA0t9 = ht4A0V.A0t(-979805852);
                        C24750yX.A0F(strA0t9);
                        String strA0t10 = ht4A0V.A0t(-340323263);
                        C24750yX.A0F(strA0t10);
                        AbstractC22356AkH.A1V(strA0t9, strA0t10, listA1R);
                    }
                }
                if (ht4A0K != null || AbstractC165607oQ.A0x(ht4A0K, C23536BCb.class, -204096905, -1819931834).isEmpty()) {
                    listA1R2 = C17700kr.A00;
                } else {
                    ImmutableList immutableListA0c2 = ht4A0K.A0c(-204096905, C23536BCb.class, -1819931834);
                    ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0c2);
                    Iterator it3 = immutableListA0c2.iterator();
                    while (it3.hasNext()) {
                        AbstractC22364AkP.A1B(arrayListA0y2, it3);
                    }
                    listA1R2 = AnonymousClass177.A1R(arrayListA0y2);
                    Iterator it4 = arrayListA0y2.iterator();
                    while (it4.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it4);
                        String strA0l3 = ht4A0V2.A0l();
                        C24750yX.A0F(strA0l3);
                        String strA0j2 = ht4A0V2.A0j();
                        CMC cmc = (CMC) ht4A0V2.A0g(CMC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        C24750yX.A0F(cmc);
                        listA1R2.add(new C23949BSm(cmc, strA0l3, strA0j2, ht4A0V2.getBooleanValue(-109284052)));
                    }
                }
                String strA0t11 = ht4A0K == null ? ht4A0K.A0t(1365360682) : null;
                if (c23542BChA0w2 != null) {
                    listA0m = C17700kr.A00;
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    String strA0t12 = c23542BChA0w2.A0t(-1807731308);
                    if (strA0t12 == null) {
                        strA0t12 = "";
                    }
                    arrayListA0t.add(strA0t12);
                    arrayListA0t.add(AbstractC22356AkH.A0r(c23542BChA0w2, -1807731307));
                    String strA0t13 = c23542BChA0w2.A0t(-1807731306);
                    arrayListA0t.add(strA0t13 != null ? strA0t13 : "");
                    listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                }
                if (ht4A0K != null || (bfn = (BFN) ht4A0K.A0W(BFN.class, 1490472999, 42196336, 1110729959)) == null) {
                    bsqA00 = null;
                    if (ht4A0K != null) {
                        bfp = null;
                    }
                    List listA03 = D9M.A03(bfp);
                    boolean booleanValue = bom.getBooleanValue(-936846722);
                    HT4 ht4A0J2 = C18N.A0J(bom, C23540BCf.class, -2019253621, -1241092777);
                    String strA0t14 = ht4A0J2 != null ? ht4A0J2.A0t(1223469997) : null;
                    Enum enumA0h = bom.A0h(CM3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 530507286);
                    String string = enumA0h != null ? enumA0h.toString() : null;
                    TreeJNI treeJNIA0L = bom.A0L(-2019253621, C23540BCf.class, -1241092777);
                    boolean booleanValue2 = treeJNIA0L != null ? treeJNIA0L.getBooleanValue(563644676) : false;
                    TreeJNI treeJNIA0L2 = bom.A0L(-2019253621, C23540BCf.class, -1241092777);
                    boolean booleanValue3 = treeJNIA0L2 != null ? treeJNIA0L2.getBooleanValue(-958911557) : false;
                    c23542BChA0w = bom.A0w();
                    if ((c23542BChA0w != null ? AbstractC22363AkO.A0g(c23542BChA0w) : null) == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED) {
                        z2 = true;
                        C23542BCh c23542BChA0w3 = bom.A0w();
                        boolean booleanValue4 = c23542BChA0w3 == null ? c23542BChA0w3.getBooleanValue(1342992051) : false;
                        C23542BCh c23542BChA0w4 = bom.A0w();
                        boolean booleanValue5 = c23542BChA0w4 == null ? c23542BChA0w4.getBooleanValue(352613808) : false;
                        TreeJNI treeJNIA0L3 = AbstractC165647oU.A0K(bom, C23593BEg.class, 1214374101, 77734999).A0L(-2019253621, C23592BEf.class, 397105282);
                        boolean booleanValue6 = treeJNIA0L3 == null ? treeJNIA0L3.getBooleanValue(563644676) : false;
                        boolean booleanValue7 = bom.getBooleanValue(1936694917);
                        if (!bom.hasFieldValue(-198775986)) {
                            z = bom.getBooleanValue(-198775986);
                            TreeJNI treeJNIA0H = AbstractC165607oQ.A0H(bom, C23535BCa.class, -600909677, -1438559834);
                            bSk = new BSk(0, treeJNIA0H.getBooleanValue(986590218), treeJNIA0H.getBooleanValue(1980096097), treeJNIA0H.getBooleanValue(-2014438106));
                            if (strA0m2 == null || strA0m2.length() == 0 || strA0l == null || strA0l.length() == 0 || ((!C24750yX.areEqual(string, "PERSONAL_AI") && (strA0l2 == null || strA0l2.length() == 0)) || strA0j == null || strA0j.length() == 0 || strA0t5 == null || strA0t5.length() == 0 || strA0t3 == null || strA0t3.length() == 0 || strA0t2 == null || strA0t2.length() == 0)) {
                                C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
                                C17700kr c17700kr = C17700kr.A00;
                                BSk bSk2 = new BSk(null, 7, 0, false, false, false);
                                C24750yX.A0G(c17700kr, 14);
                                bSg = new BSg();
                                BSg.A00(c22381Akh, bSg);
                                bSg.A02 = null;
                                bSg.A0H = c17700kr;
                                bSg.A06 = "";
                                BSg.A01(bSg);
                                bSg.A0N = false;
                                bSg.A00 = bSk2;
                            } else {
                                C22381Akh c22381Akh2 = new C22381Akh(enumC25983CMd, strA0t11, listA02, immutableListA0R != null ? AbstractC12100Xa.A0m(immutableListA0R) : C17700kr.A00, listA1R, listA1R2, listA0m, linkedHashMapA01, booleanValue6);
                                bSg = new BSg();
                                bSg.A04 = strA0t7;
                                bSg.A0B = strA0m2;
                                bSg.A0C = strA0m;
                                bSg.A0A = strA0l;
                                bSg.A09 = strA0t;
                                bSg.A05 = strA0j;
                                bSg.A0G = strA0l2;
                                bSg.A0E = strA0t2;
                                bSg.A0F = strA0t3;
                                bSg.A03 = strA0t4;
                                bSg.A07 = strA0t5;
                                bSg.A01 = c22381Akh2;
                                bSg.A02 = bsqA00;
                                bSg.A0H = listA03;
                                bSg.A06 = null;
                                bSg.A0D = strA0t14;
                                bSg.A08 = string;
                                bSg.A0K = booleanValue2;
                                bSg.A0J = booleanValue;
                                bSg.A0I = booleanValue3;
                                bSg.A0P = z2;
                                bSg.A0O = booleanValue4;
                                bSg.A0L = booleanValue5;
                                bSg.A0M = booleanValue7;
                            }
                        }
                    } else {
                        C23542BCh c23542BChA0w5 = bom.A0w();
                        z2 = false;
                        if ((c23542BChA0w5 != null ? AbstractC22363AkO.A0g(c23542BChA0w5) : null) == EnumC25989CMj.ELIGIBLE_FOR_PARODY_PENDING_ACKNOWLEDGEMENT) {
                        }
                        C23542BCh c23542BChA0w32 = bom.A0w();
                        if (c23542BChA0w32 == null) {
                        }
                        C23542BCh c23542BChA0w42 = bom.A0w();
                        if (c23542BChA0w42 == null) {
                        }
                        TreeJNI treeJNIA0L32 = AbstractC165647oU.A0K(bom, C23593BEg.class, 1214374101, 77734999).A0L(-2019253621, C23592BEf.class, 397105282);
                        if (treeJNIA0L32 == null) {
                        }
                        boolean booleanValue72 = bom.getBooleanValue(1936694917);
                        if (!bom.hasFieldValue(-198775986)) {
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return bSg;
                }
                bsqA00 = D9M.A00(bfn);
                bfp = (BFP) ht4A0K.A0W(BFP.class, -781714344, 42196336, 461431403);
                List listA032 = D9M.A03(bfp);
                boolean booleanValue8 = bom.getBooleanValue(-936846722);
                HT4 ht4A0J22 = C18N.A0J(bom, C23540BCf.class, -2019253621, -1241092777);
                if (ht4A0J22 != null) {
                }
                Enum enumA0h2 = bom.A0h(CM3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 530507286);
                if (enumA0h2 != null) {
                }
                TreeJNI treeJNIA0L4 = bom.A0L(-2019253621, C23540BCf.class, -1241092777);
                if (treeJNIA0L4 != null) {
                }
                TreeJNI treeJNIA0L22 = bom.A0L(-2019253621, C23540BCf.class, -1241092777);
                if (treeJNIA0L22 != null) {
                }
                c23542BChA0w = bom.A0w();
                if ((c23542BChA0w != null ? AbstractC22363AkO.A0g(c23542BChA0w) : null) == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED) {
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bSg;
            }
            strA0t2 = null;
            strA0t3 = null;
            strA0t4 = null;
            strA0t5 = null;
            immutableListA0R = null;
            listA1R = C17700kr.A00;
            if (ht4A0K != null) {
                listA1R2 = C17700kr.A00;
                if (ht4A0K == null) {
                }
                if (c23542BChA0w2 != null) {
                }
                if (ht4A0K != null) {
                    bsqA00 = null;
                    if (ht4A0K != null) {
                        bfp = (BFP) ht4A0K.A0W(BFP.class, -781714344, 42196336, 461431403);
                    }
                    List listA0322 = D9M.A03(bfp);
                    boolean booleanValue82 = bom.getBooleanValue(-936846722);
                    HT4 ht4A0J222 = C18N.A0J(bom, C23540BCf.class, -2019253621, -1241092777);
                    if (ht4A0J222 != null) {
                    }
                    Enum enumA0h22 = bom.A0h(CM3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 530507286);
                    if (enumA0h22 != null) {
                    }
                    TreeJNI treeJNIA0L42 = bom.A0L(-2019253621, C23540BCf.class, -1241092777);
                    if (treeJNIA0L42 != null) {
                    }
                    TreeJNI treeJNIA0L222 = bom.A0L(-2019253621, C23540BCf.class, -1241092777);
                    if (treeJNIA0L222 != null) {
                    }
                    c23542BChA0w = bom.A0w();
                    if ((c23542BChA0w != null ? AbstractC22363AkO.A0g(c23542BChA0w) : null) == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED) {
                    }
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bSg;
        }
        z = false;
        C22381Akh c22381Akh3 = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        C17700kr c17700kr2 = C17700kr.A00;
        bSk = new BSk(null, 7, 0, false, false, false);
        C24750yX.A0G(c17700kr2, 14);
        bSg = new BSg();
        BSg.A00(c22381Akh3, bSg);
        bSg.A02 = null;
        bSg.A0H = c17700kr2;
        bSg.A06 = "";
        BSg.A01(bSg);
        bSg.A0N = z;
        bSg.A00 = bSk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bSg;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x00cf, code lost:
    
        if (r3 == r0) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0025  */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0B(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        if (C29009Dkz.A03(24, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 24);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        Object objA0t = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                objA00 = C29009Dkz.A00(fbUserSession, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23568BDh.class, null, "MSGAIHomePersonaDiscoveryTrendingQuery", null, "fbandroid", null, -436944851, 0, 1254583630L, 1254583630L, false, true)), c29009DkzA01);
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (C0AW.A00(objA0u) != null) {
            return C17700kr.A00;
        }
        ImmutableList immutableListA0x = null;
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null) {
            immutableListA0x = AbstractC165607oQ.A0x(ht4, C23567BDg.class, 1936879479, -1772289756);
        }
        objA0t = AnonymousClass001.A0t();
        if (immutableListA0x != null) {
            Iterator<E> it = immutableListA0x.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                objA0t.add(new BSQ((String) C18N.A0p(AbstractC93764aE.A0R(ht4A0V, 1296033522)), ht4A0V.A0t(-670747680), ht4A0V.A0t(1861544007), ht4A0V.A0t(1661687189), ht4A0V.A0t(96632902), 1));
            }
        }
        return objA0t;
    }
}
