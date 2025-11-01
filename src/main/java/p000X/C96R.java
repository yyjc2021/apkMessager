package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.96R */
/* loaded from: classes5.dex */
public final class C96R extends C1H4 {
    public static final C273418w A05 = C273518x.A00(68559);
    public final FbUserSession A00;
    public final InterfaceC187048r6 A01;
    public final C181488gO A02;
    public final boolean A03;
    public final boolean A04;

    public C96R(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC187048r6, 3);
        this.A00 = fbUserSession;
        this.A02 = c181488gO;
        this.A01 = interfaceC187048r6;
        this.A04 = z;
        this.A03 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01a7  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        String strA09;
        C118265hN c118265hNBG0;
        C183048jR c183048jRA0x;
        int i;
        C24750yX.A0G(c479229a, 0);
        C1925596a c1925596a = (C1925596a) C273318u.A05(AbstractC480329m.A00(c479229a), 67177);
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        C8Z5 c8z5 = (C8Z5) AbstractC272018e.A05(67778);
        FbUserSession fbUserSession = this.A00;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        String strA01 = null;
        C1925996g c1925996g = (C1925996g) C1C7.A02(null, fbUserSession, 66810);
        C181488gO c181488gO = this.A02;
        boolean z2 = this.A04;
        Integer num = z2 ? C0RG.A0C : c181488gO.A0F;
        if (num == null) {
            C24750yX.A0F(num);
        }
        C24750yX.A0G(num, 0);
        boolean z3 = c181488gO.A0a;
        Message message = c181488gO.A03;
        ThreadKey threadKey = message.A0V;
        C178458aD c178458aD = new C178458aD(threadKey, num, 0, false, z3, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false);
        C41681s6 c41681s6 = c479229a.A06;
        C178478aF c178478aFA05 = C178468aE.A05(c41681s6);
        c178478aFA05.A2P(fbUserSession);
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        boolean z4 = this.A03;
        C178438aB c178438aBA05 = C178428aA.A05(c41681s6);
        c178438aBA05.A2P(fbUserSession);
        c178438aBA05.A2R(c178458aD);
        c178438aBA05.A2Q(interfaceC187048r6);
        ParticipantInfo participantInfo = message.A0K;
        if (participantInfo == null) {
            participantInfo = message.A0L;
        }
        String str2 = null;
        if (z3) {
            z = true;
        } else {
            z = false;
            if (C24750yX.areEqual(str, participantInfo != null ? participantInfo.A0G.f3830id : null)) {
            }
        }
        if (threadKey != null && participantInfo != null) {
            C36611i3 c36611i3 = c1925996g.A00;
            boolean z5 = c1925996g.A01;
            strA01 = C36611i3.A01(c36611i3, participantInfo, threadKey);
            if (strA01 == null) {
                strA01 = ((C2NK) c36611i3.A02.get()).A02(participantInfo, z5);
            }
            str2 = strA01;
        }
        if (c8z5.A00(fbUserSession, message)) {
            Context contextA00 = AbstractC480329m.A00(c479229a);
            if (z) {
                i = 2132025714;
            } else if (strA01 == null) {
                i = 2132025713;
            } else {
                strA09 = C18O.A0f(contextA00, strA01, 2132025712);
                C24750yX.A0C(strA09);
            }
            strA09 = contextA00.getString(i);
            C24750yX.A0C(strA09);
        } else if (z2) {
            C273418w.A0G(A05);
            strA09 = AbstractC480029j.A08(c479229a, C143016mQ.A00(fbUserSession, threadKey) ? 2132025710 : 2132025711);
        } else {
            InterfaceC22304AjR interfaceC22304AjR = message.A09;
            if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c183048jRA0x = c118265hNBG0.A0x()) == null || (strA09 = c183048jRA0x.A0k()) == null) {
                strA09 = message.A0E().A00;
                if (strA09 == null || strA09.length() == 0) {
                    int iA00 = c1925596a.A00(fbUserSession, threadKey, z);
                    if (z) {
                        strA09 = AbstractC480029j.A08(c479229a, iA00);
                    } else if (strA01 != null) {
                        strA09 = AbstractC480029j.A09(c479229a, str2, iA00);
                    } else if (participantInfo != null) {
                        str2 = participantInfo.A0A.A00;
                        if (str2 == null) {
                            str2 = "";
                        }
                        strA09 = AbstractC480029j.A09(c479229a, str2, iA00);
                    } else {
                        strA09 = AbstractC480029j.A08(c479229a, c1925596a.A00(fbUserSession, threadKey, true));
                    }
                }
            } else {
                boolean z6 = true;
                if (threadKey != null) {
                    boolean z7 = threadKey.A1H();
                    if (!ThreadKey.A0a(threadKey)) {
                        c118265hNBG0.BGY().contains(C6GL.A0J);
                    }
                    if (threadKey == null || (!threadKey.A1L() && !threadKey.A18())) {
                        z6 = false;
                    }
                    if (!z7 && !z6) {
                    }
                }
            }
        }
        c178438aBA05.A2S(interfaceC77103i2A0x.BjF(C18N.A0F(c41681s6.A0C).getDimensionPixelSize((z4 ? C0RG.A00 : C0RG.A0C) != C0RG.A0C ? C01882._name_removed__res_0x7f190117 : C01882._name_removed__res_0x7f1900b0), strA09));
        if (z2 && z4) {
            c178438aBA05.A01.A00 = C01882._name_removed__res_0x7f19009a;
        }
        c178478aFA05.A2Q(c178438aBA05.A2N());
        c178478aFA05.A2S(c178458aD);
        c178478aFA05.A2R(interfaceC187048r6);
        c178478aFA05.A29("tool_tip_key_report_UnsendMessageComponentSpec");
        return c178478aFA05.A2N();
    }
}
