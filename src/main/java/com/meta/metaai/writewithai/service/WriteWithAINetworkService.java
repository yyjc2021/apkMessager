package com.meta.metaai.writewithai.service;

import android.app.Application;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41152Jd1;
import p000X.AbstractC41827JoK;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass473;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C21484AOm;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C29008Dky;
import p000X.C36447HTf;
import p000X.C39433Iox;
import p000X.C40946JZb;
import p000X.C40971Ja0;
import p000X.C41074Jbj;
import p000X.C41075Jbk;
import p000X.C41078Jbn;
import p000X.C42473K8x;
import p000X.C42474K8y;
import p000X.C42811uK;
import p000X.C42879KPb;
import p000X.C42880KPc;
import p000X.C42881KPd;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.C58472je;
import p000X.C92434Tx;
import p000X.C99824lL;
import p000X.DI8;
import p000X.EnumC84823wx;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44198Ksg;
import p000X.InterfaceC44627Kzl;
import p000X.JGU;
import p000X.K8D;
import p000X.KPZ;
import p000X.S0M;

/* loaded from: classes8.dex */
public final class WriteWithAINetworkService {
    public Application A00;
    public S0M A01;
    public C4JT A02;
    public AnonymousClass473 A03;

    public static final C58472je A00(InterfaceC44627Kzl interfaceC44627Kzl, C40946JZb c40946JZb) {
        C58472je c58472jeA0H;
        C06T c06tA0Q;
        String str;
        AnonymousClass067 anonymousClass067;
        String str2;
        InterfaceC44198Ksg interfaceC44198Ksg = c40946JZb.A01;
        if (interfaceC44198Ksg instanceof C42879KPb) {
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(190);
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((C42879KPb) interfaceC44198Ksg).A00, "feedback_id_encoded");
            C06T.A00(c06tA0Q2, interfaceC44627Kzl instanceof KPZ ? ((KPZ) interfaceC44627Kzl).A02 : null, "prompt_id");
            AbstractC22354AkF.A1B(c06tA0Q2, c58472jeA0H2, "fb_comments_context");
            return c58472jeA0H2;
        }
        if (interfaceC44198Ksg instanceof C42881KPd) {
            c58472jeA0H = AbstractC22352AkD.A0H(190);
            anonymousClass067 = GraphQlCallInput.A02;
            str2 = ((C42881KPd) interfaceC44198Ksg).A02;
        } else {
            if (!(interfaceC44198Ksg instanceof C42880KPc)) {
                if (!(interfaceC44198Ksg instanceof C21484AOm)) {
                    return null;
                }
                c58472jeA0H = AbstractC22352AkD.A0H(190);
                c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((C21484AOm) interfaceC44198Ksg).A00, "text");
                str = "msgr_thread_context";
                AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, str);
                return c58472jeA0H;
            }
            c58472jeA0H = AbstractC22352AkD.A0H(190);
            anonymousClass067 = GraphQlCallInput.A02;
            str2 = "";
        }
        c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str2, "image_url");
        str = "fb_stories_context";
        AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, str);
        return c58472jeA0H;
    }

    public static final C58472je A01(C40946JZb c40946JZb) {
        C58472je c58472jeA0H;
        C06T c06tA0Q;
        String str;
        InterfaceC44198Ksg interfaceC44198Ksg = c40946JZb.A01;
        if (interfaceC44198Ksg instanceof C42879KPb) {
            c58472jeA0H = AbstractC22352AkD.A0H(191);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            Integer numA10 = AbstractC93734aB.A10();
            c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, numA10, AbstractC165597oP.A00(22));
            C06T.A00(c06tA0Q, ((C42879KPb) interfaceC44198Ksg).A00, "feedback_id_encoded");
            C06T.A00(c06tA0Q, numA10, "prompt_id");
            str = "fb_comments_context";
        } else if (interfaceC44198Ksg instanceof C42881KPd) {
            C42881KPd c42881KPd = (C42881KPd) interfaceC44198Ksg;
            String str2 = c42881KPd.A00;
            boolean zAreEqual = C24750yX.areEqual(str2, "FEED");
            c58472jeA0H = AbstractC22352AkD.A0H(191);
            AnonymousClass067 anonymousClass0672 = GraphQlCallInput.A02;
            if (zAreEqual) {
                c06tA0Q = AbstractC93734aB.A0Q(anonymousClass0672, "", "text");
                C06T.A00(c06tA0Q, str2, AbstractC93724aA.A00(35));
                C06T.A00(c06tA0Q, c42881KPd.A02, "image_url");
                str = "fb_feed_composer_context";
            } else {
                c06tA0Q = AbstractC93734aB.A0Q(anonymousClass0672, c42881KPd.A02, "image_url");
                str = "fb_stories_context";
            }
        } else if (interfaceC44198Ksg instanceof C42880KPc) {
            c58472jeA0H = AbstractC22352AkD.A0H(191);
            c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((C42880KPc) interfaceC44198Ksg).A01, "text");
            C06T.A00(c06tA0Q, "", "image_url");
            str = "fb_stories_context";
        } else {
            if (!(interfaceC44198Ksg instanceof C21484AOm)) {
                throw C18N.A16();
            }
            c58472jeA0H = AbstractC22352AkD.A0H(191);
            c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((C21484AOm) interfaceC44198Ksg).A00, "text");
            str = "msgr_thread_context";
        }
        AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, str);
        return c58472jeA0H;
    }

    public static final String A02(Integer num) {
        String strA00;
        switch (num.intValue()) {
            case 0:
                strA00 = "FB_COMMENTS_CREATION";
                break;
            case 1:
                strA00 = "FB_POST_CREATION";
                break;
            case 2:
                strA00 = "FB_POST_CREATION_CAPTIONS";
                break;
            case 3:
                strA00 = "FB_STORIES_CREATION";
                break;
            case 4:
                strA00 = "FB_STORIES_REPLY";
                break;
            case 5:
                strA00 = "FB_STORIES_TEXT_TOOL";
                break;
            case 6:
                strA00 = "FB_MARKETPLACE_COMPOSER";
                break;
            case 7:
                strA00 = "IG_STORIES_CREATION";
                break;
            case 8:
                strA00 = "IG_STORIES_IMAGE_CAPTION";
                break;
            case 9:
                strA00 = "IG_PROFILE_BIO";
                break;
            case 10:
                strA00 = "IG_COMMENTS";
                break;
            case 11:
                strA00 = "IG_COLD_START_COMMENTS";
                break;
            case 12:
                strA00 = "IG_COLD_START_COMMENTS_FEED";
                break;
            case 13:
                strA00 = "IG_COLD_START_COMMENTS_STORIES";
                break;
            case 14:
                strA00 = "IG_AI_CHARACTERS_CAPTION";
                break;
            case 15:
                strA00 = "IG_REELS_CREATION";
                break;
            case 16:
                strA00 = "IG_FEED_CREATION";
                break;
            case 17:
                strA00 = "FB_VIDEO_CREATION";
                break;
            case 18:
                strA00 = AbstractC44809L6o.A00(337);
                break;
            case 19:
                strA00 = "IG_STORIES_REPLY";
                break;
            case 20:
                strA00 = "IG_DIRECT";
                break;
            case 21:
                strA00 = "MSGR_THREAD";
                break;
            case 22:
                strA00 = "IG_POST_CAPTIONS";
                break;
            default:
                throw AbstractC10760Rg.A04("Unsupported surface: ", AbstractC41152Jd1.A01(num));
        }
        return C24750yX.A04(strA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC44627Kzl interfaceC44627Kzl, C40971Ja0 c40971Ja0, String str, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(40, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 40);
            }
        }
        Object objA01 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C4JT c4jt = this.A02;
            try {
                Object objA0n = AbstractC93754aD.A0n(C41075Jbk.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAIGenerateSuggestionMutation.BuilderForContext");
                C42474K8y c42474K8y = (C42474K8y) objA0n;
                C40946JZb c40946JZb = c40971Ja0.A02;
                C58472je c58472jeA01 = A01(c40946JZb);
                GraphQlQueryParamSet graphQlQueryParamSet = c42474K8y.A01;
                graphQlQueryParamSet.A01(c58472jeA01, "context");
                graphQlQueryParamSet.A06("target_surface", A02(c40971Ja0.A05));
                graphQlQueryParamSet.A06("surface_session_id", c40971Ja0.A0A);
                graphQlQueryParamSet.A06("initial_content", c40946JZb.A02);
                graphQlQueryParamSet.A06("prompt", interfaceC44627Kzl.BIU());
                graphQlQueryParamSet.A05("output_quantity", AbstractC22352AkD.A0k(c40971Ja0.A00));
                graphQlQueryParamSet.A06("prompt_request_id", str);
                objA01 = C43308Kcq.A01(c4jt, C42474K8y.A00(c42474K8y), c43308KcqA02);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            Object objA012 = JGU.A01(jgu);
            if (objA012 != null) {
                return AbstractC36435HSq.A18(objA012);
            }
            obj = null;
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            obj = ((C39433Iox) jgu).A00;
        }
        return C39433Iox.A00(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(InterfaceC44627Kzl interfaceC44627Kzl, C40971Ja0 c40971Ja0, String str, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C29008Dky c29008Dky;
        WriteWithAINetworkService writeWithAINetworkService;
        Object obj;
        if (C29008Dky.A02(31, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 31);
            }
        }
        Object objA0F = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            c29008Dky.A01 = this;
            C29008Dky.A00(c40971Ja0, str, interfaceC44627Kzl, c29008Dky, 1);
            C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c29008Dky);
            this.A01.A02(new DI8(c42811uKA0w, 3), null, null, AbstractC22351AkC.A00(344));
            objA0F = c42811uKA0w.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
            writeWithAINetworkService = this;
            obj = str;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            interfaceC44627Kzl = (InterfaceC44627Kzl) c29008Dky.A04;
            Object obj2 = c29008Dky.A03;
            c40971Ja0 = (C40971Ja0) c29008Dky.A02;
            writeWithAINetworkService = (WriteWithAINetworkService) c29008Dky.A01;
            C0AX.A01(objA0F);
            obj = obj2;
        }
        C92434Tx c92434Tx = (C92434Tx) objA0F;
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA02 = null;
        C40946JZb c40946JZb = c40971Ja0.A02;
        C58472je c58472jeA00 = A00(interfaceC44627Kzl, c40946JZb);
        if (c58472jeA00 != null) {
            c06tA02 = anonymousClass067.A02();
            AbstractC36436HSr.A1J(c06tA02, c58472jeA00, "context");
        }
        String str2 = c40946JZb.A02;
        if (c06tA02 == null) {
            c06tA02 = anonymousClass067.A02();
        }
        C06T.A00(c06tA02, str2, "initial_content");
        InterfaceC44627Kzl.A00(c06tA02, interfaceC44627Kzl, c40971Ja0, AbstractC22352AkD.A0k(c40971Ja0.A00), obj);
        try {
            Object objA0s = AbstractC36438HSt.A0s(C41074Jbj.class);
            C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAIE2EESuggestionsStreamMutation.BuilderForInput");
            C42473K8x c42473K8x = (C42473K8x) objA0s;
            GraphQlQueryParamSet.A00(c06tA02, c42473K8x.A01, "input");
            C99824lL c99824lLA00 = C42473K8x.A00(c42473K8x);
            c99824lLA00.setMaxToleratedCacheAgeMs(0L);
            if (c92434Tx != null) {
                c99824lLA00.setAcsToken(c92434Tx.A00);
                c99824lLA00.setOhaiConfig(c92434Tx.A01);
            }
            if (c40971Ja0.A0I) {
                c99824lLA00.setOverrideRequestURL(EnumC84823wx.A03);
            }
            return new C36447HTf(AbstractC41827JoK.A02(writeWithAINetworkService.A02, c99824lLA00), 20);
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(C40971Ja0 c40971Ja0, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(39, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 39);
            }
        }
        Object objA01 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C4JT c4jt = this.A02;
            try {
                Object objA0n = AbstractC93754aD.A0n(C41078Jbn.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAiSuggestedPromptsQuery.BuilderForTargetSurface");
                K8D k8d = (K8D) objA0n;
                String strA02 = A02(c40971Ja0.A05);
                GraphQlQueryParamSet graphQlQueryParamSet = k8d.A01;
                graphQlQueryParamSet.A06("target_surface", strA02);
                graphQlQueryParamSet.A01(A01(c40971Ja0.A02), "context");
                objA01 = C43308Kcq.A01(c4jt, k8d.ACR(), c43308KcqA02);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        JGU jgu = (JGU) objA01;
        if (jgu instanceof C25860CHg) {
            Object objA012 = JGU.A01(jgu);
            if (objA012 != null) {
                return AbstractC36435HSq.A18(objA012);
            }
            obj = null;
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            obj = ((C39433Iox) jgu).A00;
        }
        return C39433Iox.A00(obj);
    }
}
