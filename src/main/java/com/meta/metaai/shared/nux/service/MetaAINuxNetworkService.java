package com.meta.metaai.shared.nux.service;

import android.app.Application;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC36435HSq;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C41065Jba;
import p000X.C41067Jbc;
import p000X.C42469K8t;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.EnumC39908Iwr;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC89604Fx;
import p000X.JGU;
import p000X.K88;

/* loaded from: classes8.dex */
public final class MetaAINuxNetworkService {
    public Application A00;
    public C4JT A01;
    public AnonymousClass473 A02;

    public static final String A00(EnumC39908Iwr enumC39908Iwr) {
        switch (enumC39908Iwr.ordinal()) {
            case 0:
                return "IMAGINE";
            case 1:
                return "RESPONSE_CARD";
            case 2:
                return "WRITE_WITH_AI";
            case 3:
                return "WRITE_WITH_AI_MMLLM";
            case 4:
                return "EDIT_WITH_AI";
            case 5:
                return "EDIT_BACKDROP";
            case 6:
                return "WRITE_WITH_AI_E2EE";
            case 7:
                return "IG_STORIES_AI_CREATIVE_TOOLS";
            case 8:
                return "MUSIC_ASSISTANT";
            case 9:
            case 10:
            case 11:
            case 12:
                return "";
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(EnumC39908Iwr enumC39908Iwr, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(20, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 20);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41067Jbc.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.shared.nux.graphql.MetaAIIntentCardNuxImpresionQuery.BuilderForIntentCardType");
                K88 k88 = (K88) objA0n;
                k88.A01.A06("intent_card_type", A00(enumC39908Iwr));
                InterfaceC89604Fx interfaceC89604FxACR = k88.ACR();
                interfaceC89604FxACR.setNetworkTimeoutSeconds(3);
                objA00 = C43308Kcq.A00(this.A01, interfaceC89604FxACR, c43308KcqA02);
                if (objA00 == c0ay) {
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
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        if (jgu instanceof C25860CHg) {
            Object objA01 = JGU.A01(jgu);
            if (objA01 != null) {
                return AbstractC36435HSq.A18(objA01);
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

    /* JADX WARN: Removed duplicated region for block: B:71:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(EnumC39908Iwr enumC39908Iwr, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(21, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 21);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C4JT c4jt = this.A01;
            try {
                Object objA0n = AbstractC93754aD.A0n(C41065Jba.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.shared.nux.graphql.MetaAIIntentCardNuxEligibilityResetMutation.BuilderForData");
                C42469K8t c42469K8t = (C42469K8t) objA0n;
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, A00(enumC39908Iwr), "intent_card_type"), c42469K8t.A01, "data");
                objA00 = C43308Kcq.A00(c4jt, C42469K8t.A00(c42469K8t), c43308KcqA02);
                if (objA00 == c0ay) {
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
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        if (jgu instanceof C25860CHg) {
            Object objA01 = JGU.A01(jgu);
            if (objA01 != null) {
                return AbstractC36435HSq.A18(objA01);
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
