package com.meta.metaai.promptsheet.service;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC36435HSq;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C40321J9q;
import p000X.C41068Jbd;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC89604Fx;
import p000X.JGU;
import p000X.K89;

/* loaded from: classes8.dex */
public final class PromptSheetAINetworkService {
    public Context A00;
    public C4JT A01;
    public AnonymousClass473 A02;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(C40321J9q c40321J9q, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        String str;
        Object obj;
        if (C43308Kcq.A04(16, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 16);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C4JT c4jt = this.A01;
            try {
                Object objA0n = AbstractC93754aD.A0n(C41068Jbd.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.promptsheet.graphql.model.MetaAIPromptSheetPromptsQuery.BuilderForApp");
                K89 k89 = (K89) objA0n;
                int iIntValue = c40321J9q.A02.intValue();
                if (iIntValue == 0) {
                    str = "IGD";
                } else {
                    if (iIntValue != 1) {
                        throw C18N.A16();
                    }
                    str = "MSGR";
                }
                k89.A01.A06("app", str);
                InterfaceC89604Fx interfaceC89604FxACR = k89.ACR();
                long j = c40321J9q.A00 * 1000;
                interfaceC89604FxACR.setFreshCacheAgeMs(j);
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(j);
                objA00 = C43308Kcq.A00(c4jt, interfaceC89604FxACR, c43308KcqA02);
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
