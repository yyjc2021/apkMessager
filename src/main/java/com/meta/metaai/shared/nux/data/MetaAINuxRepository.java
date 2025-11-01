package com.meta.metaai.shared.nux.data;

import android.app.Application;
import android.content.SharedPreferences;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.meta.metaai.shared.nux.service.MetaAINuxNetworkService;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41827JoK;
import p000X.AbstractC93754aD;
import p000X.AbstractC99564kv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C41066Jbb;
import p000X.C42470K8u;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.C79W;
import p000X.EnumC39908Iwr;
import p000X.HT4;
import p000X.ID5;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44767L4x;
import p000X.InterfaceC44768L4y;
import p000X.JGU;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MetaAINuxRepository {
    public final Application A00;
    public final AnonymousClass473 A01;
    public final MetaAINuxNetworkService A02;

    public /* synthetic */ MetaAINuxRepository(Application application, AnonymousClass473 anonymousClass473) {
        C79W c79wA00 = AbstractC99564kv.A00(application, anonymousClass473, C0RG.A00);
        C18Q.A0W(application, anonymousClass473, c79wA00);
        MetaAINuxNetworkService metaAINuxNetworkService = new MetaAINuxNetworkService();
        metaAINuxNetworkService.A00 = application;
        metaAINuxNetworkService.A02 = anonymousClass473;
        metaAINuxNetworkService.A01 = c79wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = application;
        this.A01 = anonymousClass473;
        this.A02 = metaAINuxNetworkService;
    }

    public static SharedPreferences A00(MetaAINuxRepository metaAINuxRepository) {
        return metaAINuxRepository.A00.getSharedPreferences("MetaAINuxImpressionCache", 0);
    }

    public static final Object A01(MetaAINuxRepository metaAINuxRepository, EnumC39908Iwr enumC39908Iwr, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        if (enumC39908Iwr != EnumC39908Iwr.A0A) {
            metaAINuxRepository.A04(enumC39908Iwr, true);
            C4JT c4jt = metaAINuxRepository.A02.A01;
            try {
                Object objA0n = AbstractC93754aD.A0n(C41066Jbb.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.shared.nux.graphql.MetaAIIntentCardNuxImpresionMutation.BuilderForIntentCardType");
                C42470K8u c42470K8u = (C42470K8u) objA0n;
                String strA00 = MetaAINuxNetworkService.A00(enumC39908Iwr);
                GraphQlQueryParamSet graphQlQueryParamSet = c42470K8u.A01;
                graphQlQueryParamSet.A06("intent_card_type", strA00);
                graphQlQueryParamSet.A03("has_seen");
                Object objA01 = AbstractC41827JoK.A01(c4jt, C42470K8u.A00(c42470K8u), interfaceC09350Kg);
                C0AY c0ay = C0AY.A02;
                if (objA01 != c0ay) {
                    objA01 = C0Es.A00;
                }
                if (objA01 == c0ay) {
                    return objA01;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        }
        return C0Es.A00;
    }

    public static final String A02(EnumC39908Iwr enumC39908Iwr) {
        switch (enumC39908Iwr.ordinal()) {
            case 0:
                return "IMAGINE";
            case 1:
            case 9:
            case 11:
            case 12:
                return "RESPONSE_CARD";
            case 2:
                return "WRITE_WITH_AI";
            case 3:
                return "WRITE_WITH_AI_MMLLM";
            case 4:
                return "IMAGINE_EDIT";
            case 5:
                return "IMAGINE_EDIT_BACKDROP";
            case 6:
                return "WRITE_WITH_AI_E2EE";
            case 7:
                return "IG_STORIES_AI_CREATIVE_TOOLS";
            case 8:
                return "MUSIC_ASSISTANT";
            case 10:
                return "FAB_VOICE";
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(EnumC39908Iwr enumC39908Iwr, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(19, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 19);
            }
        }
        Object objA01 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        boolean zA1U = false;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (enumC39908Iwr != EnumC39908Iwr.A0A) {
                MetaAINuxNetworkService metaAINuxNetworkService = this.A02;
                c43308KcqA02.A00 = 1;
                objA01 = metaAINuxNetworkService.A01(enumC39908Iwr, c43308KcqA02);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            }
            return Boolean.valueOf(zA1U);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA01);
        Object objA0U = (JGU) objA01;
        if (objA0U instanceof C25860CHg) {
            Object obj2 = (InterfaceC44767L4x) ((HT4) ((InterfaceC44768L4y) ((C25860CHg) objA0U).A00)).A0L(-1409818158, ID5.class, 409393016);
            objA0U = AbstractC36440HSv.A0U(obj2 != null ? ((TreeJNI) obj2).getBooleanValue(976167444) : false);
        } else if (!(objA0U instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA0U instanceof C25860CHg) {
            obj = ((C25860CHg) objA0U).A00;
        } else {
            if (!(objA0U instanceof C39433Iox)) {
                throw C18N.A16();
            }
            obj = false;
        }
        zA1U = AnonymousClass001.A1U(obj);
        return Boolean.valueOf(zA1U);
    }

    public final void A04(EnumC39908Iwr enumC39908Iwr, boolean z) {
        C24750yX.A0G(enumC39908Iwr, 0);
        A00(this).edit().putBoolean(A02(enumC39908Iwr), z).commit();
    }
}
