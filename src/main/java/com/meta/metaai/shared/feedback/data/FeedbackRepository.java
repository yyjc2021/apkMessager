package com.meta.metaai.shared.feedback.data;

import android.app.Application;
import com.facebook.graphservice.tree.TreeJNI;
import p000X.AbstractC36440HSv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C43308Kcq;
import p000X.InterfaceC09350Kg;
import p000X.JGU;
import p000X.L69;

/* loaded from: classes8.dex */
public final class FeedbackRepository {
    public Application A00;
    public AnonymousClass473 A01;
    public MetaAIFeedbackNetworkService A02;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, String str2, String str3, String str4, String str5, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(17, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 17);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A02;
            c43308KcqA02.A00 = 1;
            objA00 = metaAIFeedbackNetworkService.A00(str, str2, str3, str4, "FOA_INTENTS", str5, c43308KcqA02);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA0U = (JGU) objA00;
        if (objA0U instanceof C25860CHg) {
            Object objBPN = ((L69) ((C25860CHg) objA0U).A00).BPN();
            objA0U = AbstractC36440HSv.A0U(objBPN != null && ((TreeJNI) objBPN).getBooleanValue(348678395));
        } else if (!(objA0U instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA0U instanceof C25860CHg) {
            return ((C25860CHg) objA0U).A00;
        }
        if (objA0U instanceof C39433Iox) {
            return C18N.A0g();
        }
        throw C18N.A16();
    }
}
