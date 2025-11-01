package com.meta.metaai.voicecard.conversationstarters.impl.data;

import com.meta.metaai.voicecard.conversationstarters.service.MetaAiConversationStartersNetworkService;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C43308Kcq;
import p000X.CJF;
import p000X.InterfaceC09350Kg;

/* loaded from: classes8.dex */
public final class MetaAiConversationStartersRepository {
    public int A00;
    public MetaAiConversationStartersNetworkService A01;
    public boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(CJF cjf, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(37, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 37);
            }
        }
        Object obj = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        MetaAiConversationStartersNetworkService metaAiConversationStartersNetworkService = this.A01;
        int i3 = this.A00;
        c43308KcqA02.A00 = 1;
        Object objA00 = metaAiConversationStartersNetworkService.A00(cjf, c43308KcqA02, i3);
        return objA00 == c0ay ? c0ay : objA00;
    }
}
