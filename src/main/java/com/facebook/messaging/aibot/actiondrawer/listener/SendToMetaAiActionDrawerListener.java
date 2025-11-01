package com.facebook.messaging.aibot.actiondrawer.listener;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import kotlin.jvm.functions.Function0;
import p000X.AMA;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC187088rA;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC42681u7;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0X0;
import p000X.C113955Wf;
import p000X.C130906Du;
import p000X.C143036mS;
import p000X.C153787Gr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C209489xe;
import p000X.C22367AkT;
import p000X.C22561Ang;
import p000X.C22613AoX;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C2BR;
import p000X.C2BT;
import p000X.C2J8;
import p000X.C2ON;
import p000X.C41681s6;
import p000X.C5L7;
import p000X.C5W2;
import p000X.C5WZ;
import p000X.C6BA;
import p000X.C6BT;
import p000X.C9II;
import p000X.EnumC25997CMr;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC1519178w;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC21908AcS;
import p000X.InterfaceC22127AgD;
import p000X.InterfaceC90084Ig;
import p000X.L8D;

/* loaded from: classes6.dex */
public final class SendToMetaAiActionDrawerListener implements InterfaceC22127AgD {
    public Fragment A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public InterfaceC90084Ig A03;
    public Function0 A04;

    /* JADX WARN: Removed duplicated region for block: B:104:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener, InterfaceC164647mX interfaceC164647mX, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        User user;
        EnumC25997CMr enumC25997CMr;
        if (C22613AoX.A03(16, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(sendToMetaAiActionDrawerListener, interfaceC09350Kg, 16);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C2BT c2btA01 = ((C2BR) C273318u.A05(context, 66826)).A01(C18N.A0a(((FbUserSessionImpl) sendToMetaAiActionDrawerListener.A01).A02));
                C22613AoX.A01(sendToMetaAiActionDrawerListener, interfaceC164647mX, c22613AoXA00, 1);
                objA00 = C5L7.A00(c2btA01.A00(), c22613AoXA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                interfaceC164647mX = (InterfaceC164647mX) c22613AoXA00.A02;
                C0AX.A01(objA00);
            }
            user = (User) objA00;
        } catch (Exception e) {
            C18960nH.A0H("SendToMetaAiActionDrawerListener", "Fetch user by userKey failed", e);
            user = null;
        }
        C153787Gr c153787Gr = new C153787Gr();
        String strA0z = user != null ? AbstractC22353AkE.A0z(user) : null;
        if (strA0z == null) {
            strA0z = "";
        }
        c153787Gr.A08(AbstractC93724aA.A00(1325), strA0z);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str = abstractC187088rA.A05.A07;
        C24750yX.A0C(str);
        c153787Gr.A08(AbstractC93724aA.A00(1336), str);
        C9II c9ii = (C9II) interfaceC164647mX.B09(AMA.A00);
        String str2 = c9ii != null ? c9ii.A03 : null;
        c153787Gr.A08(AbstractC93724aA.A00(1340), str2 != null ? str2 : "");
        c153787Gr.A07(AbstractC93724aA.A00(1341), Long.valueOf(abstractC187088rA.A02));
        if (interfaceC164647mX instanceof C5W2) {
            enumC25997CMr = EnumC25997CMr.TEXT;
        } else if (interfaceC164647mX instanceof C6BT) {
            enumC25997CMr = EnumC25997CMr.VOICE;
        } else if (interfaceC164647mX instanceof C113955Wf) {
            InterfaceC1519178w interfaceC1519178w = ((C113955Wf) interfaceC164647mX).A04;
            String strA00 = AbstractC93724aA.A00(3);
            C24750yX.A0K(interfaceC1519178w, strA00);
            String str3 = ((C130906Du) interfaceC1519178w).A06;
            if (!C24750yX.areEqual(str3, AbstractC93724aA.A00(217))) {
                C24750yX.A0K(interfaceC1519178w, strA00);
                enumC25997CMr = !C24750yX.areEqual(str3, AbstractC93724aA.A00(1727)) ? EnumC25997CMr.LINK_1P : EnumC25997CMr.LINK_3P;
            }
        } else {
            enumC25997CMr = interfaceC164647mX instanceof C5WZ ? EnumC25997CMr.IMAGE : EnumC25997CMr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        }
        c153787Gr.A03(enumC25997CMr, "message_type");
        return C24750yX.A03(c153787Gr.A00);
    }

    public static final void A01(Context context, SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata) {
        C0X0 c0x0BjJ;
        Fragment fragment;
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G == null || (c0x0BjJ = sendToMetaAiActionDrawerListener.A03.BjJ()) == null || (fragment = sendToMetaAiActionDrawerListener.A00) == null) {
            return;
        }
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22561Ang(onThreadOpenSendMessageParamsMetadata, c0x0BjJ, context, c22367AkTA0G, (InterfaceC09350Kg) null, 14), AbstractC22355AkG.A0E(fragment), 2);
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0H(c41681s6, 0, interfaceC21908AcS);
        C2J8 c2j8A10 = AbstractC165627oS.A10();
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A02;
        C2J8.A0L(threadKey, c2j8A10, "message_long_press_meta_ai_send", 0);
        C0X0 c0x0BjJ = this.A03.BjJ();
        if (c0x0BjJ != null) {
            ((C143036mS) AbstractC165607oQ.A13(c41681s6.A0C, 82658)).A0S(c0x0BjJ, C2ON.A0s, fbUserSession, threadKey, new L8D(31, c41681s6, interfaceC21908AcS, this), false);
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(fbUserSession, 0);
        C2J8.A0L(this.A02, AbstractC165627oS.A10(), "message_long_press_meta_ai_send", 1);
    }
}
