package com.meta.metaai.shared.feedback.data;

import android.app.Application;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93734aB;
import p000X.AbstractC99564kv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass473;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C41063JbY;
import p000X.C42468K8s;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.C79W;
import p000X.InterfaceC09350Kg;
import p000X.JGU;

/* loaded from: classes8.dex */
public final class MetaAIFeedbackNetworkService {
    public final Application A00;
    public final C4JT A01;
    public final AnonymousClass473 A02;

    public /* synthetic */ MetaAIFeedbackNetworkService(Application application, AnonymousClass473 anonymousClass473) {
        C79W c79wA00 = AbstractC99564kv.A00(application, anonymousClass473, C0RG.A00);
        C18Q.A0W(application, anonymousClass473, c79wA00);
        this.A00 = application;
        this.A02 = anonymousClass473;
        this.A01 = c79wA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, String str2, String str3, String str4, String str5, String str6, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        boolean z;
        AnonymousClass067 anonymousClass067 = null;
        C06T c06tA02 = null;
        if (C43308Kcq.A04(18, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 18);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        Object obj = null;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C4JT c4jt = this.A01;
            try {
                Object objA0s = AbstractC36438HSt.A0s(C41063JbY.class);
                C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.shared.feedback.graphql.MetaAIFeedbackMutation.BuilderForMetagenRequestId");
                C42468K8s c42468K8s = (C42468K8s) objA0s;
                C24750yX.A0G(str, 0);
                GraphQlQueryParamSet graphQlQueryParamSet = c42468K8s.A01;
                graphQlQueryParamSet.A06(AbstractC50862Ofx.A00(18), str);
                C24750yX.A0G(str2, 0);
                graphQlQueryParamSet.A06(AbstractC50862Ofx.A00(38), str2);
                C24750yX.A0G(str3, 0);
                graphQlQueryParamSet.A06("feedback_kind", str3);
                C24750yX.A0G(str4, 0);
                graphQlQueryParamSet.A06("intent_task", str4);
                C24750yX.A0G(str5, 0);
                graphQlQueryParamSet.A06("surface", str5);
                if (str6 != null) {
                    anonymousClass067 = GraphQlCallInput.A02;
                    C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str6, "signal_id");
                    c06tA02 = anonymousClass067.A02();
                    c06tA02.A0I(c06tA0Q, "transparency_and_control_signal_feedback_payload");
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C06T c06tA03 = graphQlQueryParamSet.A00.A03();
                    if (c06tA02 == null) {
                        c06tA02 = anonymousClass067.A02();
                    }
                    c06tA03.A0I(c06tA02, "payload");
                }
                objA00 = C43308Kcq.A00(c4jt, C42468K8s.A00(c42468K8s), c43308KcqA02);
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
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            obj = ((C39433Iox) jgu).A00;
        }
        return C39433Iox.A00(obj);
    }
}
