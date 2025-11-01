package com.meta.metaai.promptsheet.creation.impl.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41827JoK;
import p000X.AnonymousClass001;
import p000X.AnonymousClass189;
import p000X.AnonymousClass473;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C29056DmN;
import p000X.C36447HTf;
import p000X.C39667Isv;
import p000X.C40933JYn;
import p000X.C41080Jbp;
import p000X.C41611JkR;
import p000X.C41612JkS;
import p000X.C41755Jn0;
import p000X.C41952JsM;
import p000X.C43248Kba;
import p000X.C43261Kbq;
import p000X.C43306Kco;
import p000X.C43744KkS;
import p000X.C58472je;
import p000X.EnumC40064Ize;
import p000X.EnumC84823wx;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC89604Fx;
import p000X.K8F;

/* loaded from: classes8.dex */
public final class DeterministicThreadAIViewModel extends ViewModel {
    public Context A00;
    public AnonymousClass473 A01;
    public C41611JkR A02;
    public C41952JsM A03;
    public C39667Isv A04;
    public C0WC A05;
    public C0WF A06;
    public boolean A07;
    public boolean A08;

    public static C41755Jn0 A00(C0K4 c0k4) {
        return (C41755Jn0) ((DeterministicThreadAIViewModel) c0k4.getValue()).A06.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(DeterministicThreadAIViewModel deterministicThreadAIViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        String str;
        Object obj = deterministicThreadAIViewModel;
        if (C43306Kco.A02(31, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(deterministicThreadAIViewModel, interfaceC09350Kg, 31);
            }
        }
        Object anonymousClass189 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(anonymousClass189);
            C40933JYn.A00(EnumC40064Ize.REQUEST_EXECUTION, deterministicThreadAIViewModel.A02.A00, null, C05A.A0E());
            deterministicThreadAIViewModel.A08 = false;
            deterministicThreadAIViewModel.A07 = false;
            C41952JsM c41952JsM = deterministicThreadAIViewModel.A03;
            C39667Isv c39667Isv = deterministicThreadAIViewModel.A04;
            C43744KkS c43744KkSA00 = C43744KkS.A00(deterministicThreadAIViewModel, 39);
            c43306KcoA01.A01 = deterministicThreadAIViewModel;
            c43306KcoA01.A00 = 1;
            Integer num = C0RG.A0N;
            C41612JkS c41612JkS = c41952JsM.A02;
            String str2 = c39667Isv.A02;
            String str3 = c39667Isv.A03;
            Integer num2 = c39667Isv.A01;
            AbstractC22360AkL.A0x(1, 2, str2, str3, num2);
            C24750yX.A0G(num, 4);
            try {
                Object objA0s = AbstractC36438HSt.A0s(C41080Jbp.class);
                C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.promptsheet.graphql.model.ThreadPromptSheetMessagingChatTasksQuery.BuilderForParams");
                K8F k8f = (K8F) objA0s;
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(185);
                int iIntValue = num2.intValue();
                if (iIntValue == 0) {
                    str = "IG_DIRECT";
                } else {
                    if (iIntValue != 1) {
                        throw C18N.A16();
                    }
                    str = "MESSENGER";
                }
                c58472jeA0H.A0A("surface_type", str);
                c58472jeA0H.A0A("task_list_name", C41612JkS.A01(num));
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(187);
                C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(189);
                c58472jeA0H3.A0A("thread_id", str2);
                c58472jeA0H3.A0A("thread_type", str3);
                AbstractC36439HSu.A1O(c58472jeA0H3, c58472jeA0H2);
                c58472jeA0H.A06(c58472jeA0H2, "task_context");
                k8f.A01.A01(c58472jeA0H, "params");
                InterfaceC89604Fx interfaceC89604FxACR = k8f.ACR();
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
                interfaceC89604FxACR.setFreshCacheAgeMs(0L);
                interfaceC89604FxACR.setOverrideRequestURL(EnumC84823wx.A03);
                anonymousClass189 = new AnonymousClass189(new C29056DmN(c43744KkSA00, null, 16), new C43248Kba(c41952JsM, new C36447HTf(AbstractC41827JoK.A02(c41612JkS.A01, interfaceC89604FxACR), 14), 4), 0);
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(anonymousClass189);
                return C0Es.A00;
            }
            obj = c43306KcoA01.A01;
            C0AX.A01(anonymousClass189);
        }
        C43261Kbq c43261Kbq = new C43261Kbq(obj, 17);
        c43306KcoA01.A01 = null;
        c43306KcoA01.A00 = 2;
        if (((InterfaceC17500kW) anonymousClass189).collect(c43261Kbq, c43306KcoA01) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public final void A02() {
        String str = ((C41755Jn0) this.A05.getValue()).A02;
        if (str == null || this.A08) {
            return;
        }
        this.A02.A00.A01(str);
        this.A08 = true;
    }
}
