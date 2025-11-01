package com.meta.metaai.promptsheet.creation.impl.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22363AkO;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36447HTf;
import p000X.C39668Isw;
import p000X.C41611JkR;
import p000X.C41612JkS;
import p000X.C41952JsM;
import p000X.C42462K8m;
import p000X.C43261Kbq;
import p000X.C43306Kco;
import p000X.C58472je;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.JHL;

/* loaded from: classes8.dex */
public final class DeterministicThreadAIAskMetaAiViewModel extends ViewModel {
    public Context A00;
    public AnonymousClass473 A01;
    public C41611JkR A02;
    public C41952JsM A03;
    public C39668Isw A04;
    public C0WC A05;
    public C0WF A06;

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        String str;
        Object obj;
        if (C43306Kco.A02(30, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(deterministicThreadAIAskMetaAiViewModel, interfaceC09350Kg, 30);
            }
        }
        Object c36447HTf = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(c36447HTf);
            C41952JsM c41952JsM = deterministicThreadAIAskMetaAiViewModel.A03;
            C39668Isw c39668Isw = deterministicThreadAIAskMetaAiViewModel.A04;
            c43306KcoA01.A01 = deterministicThreadAIAskMetaAiViewModel;
            c43306KcoA01.A00 = 1;
            C41612JkS c41612JkS = c41952JsM.A02;
            String str2 = c39668Isw.A04;
            String str3 = c39668Isw.A05;
            Integer num = c39668Isw.A01;
            Integer num2 = C0RG.A0j;
            Integer num3 = C0RG.A01;
            String str4 = c39668Isw.A03;
            C24750yX.A0G(str2, 1);
            C24750yX.A0G(str3, 2);
            AbstractC22363AkO.A0u(3, num, num2, num3, str4);
            C42462K8m c42462K8mA00 = JHL.A00();
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(183);
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                str = "IG_DIRECT";
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                str = "MESSENGER";
            }
            c58472jeA0H.A0A("surface_type", str);
            c58472jeA0H.A0A("task_name", C41612JkS.A01(num2));
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(187);
            C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(189);
            c58472jeA0H3.A0A("thread_id", str2);
            c58472jeA0H3.A0A("thread_type", str3);
            AbstractC36439HSu.A1O(c58472jeA0H3, c58472jeA0H2);
            C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(188);
            c58472jeA0H4.A0A("param", "user_prompt");
            c58472jeA0H4.A0A("value", str4);
            c36447HTf = new C36447HTf(C41612JkS.A00(c58472jeA0H2, c58472jeA0H4, c58472jeA0H, c42462K8mA00, c41612JkS), 12);
            obj = deterministicThreadAIAskMetaAiViewModel;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(c36447HTf);
                return C0Es.A00;
            }
            Object obj2 = c43306KcoA01.A01;
            C0AX.A01(c36447HTf);
            obj = obj2;
        }
        C43261Kbq c43261Kbq = new C43261Kbq(obj, 16);
        c43306KcoA01.A01 = null;
        c43306KcoA01.A00 = 2;
        if (((InterfaceC17500kW) c36447HTf).collect(c43261Kbq, c43306KcoA01) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
