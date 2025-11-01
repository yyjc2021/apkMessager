package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import java.util.List;

/* loaded from: classes6.dex */
public final class Da7 implements InterfaceC30531Og {
    public Context A00;
    public C2ON A01;
    public FbUserSession A02;
    public C273418w A03;
    public ThreadKey A04;
    public C4H5 A05;
    public InterfaceC90084Ig A06;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        AbstractC187088rA abstractC187088rA;
        String str2;
        BWN bwn;
        C0X0 c0x0BjJ;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated")) {
            throw C18P.A0c(str);
        }
        OnBotMessagesUpdated onBotMessagesUpdated = (OnBotMessagesUpdated) interfaceC872644c;
        C24750yX.A0G(onBotMessagesUpdated, 0);
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) AbstractC12100Xa.A0V(onBotMessagesUpdated.A00);
        if (interfaceC164647mX == null || (str2 = (abstractC187088rA = (AbstractC187088rA) interfaceC164647mX).A0A) == null || (bwn = (BWN) interfaceC164647mX.B09(C28483DbZ.A00)) == null || bwn.A00.ordinal() != zA0Q) {
            return;
        }
        CWZ cwz = (CWZ) C273418w.A0D(this.A03);
        String str3 = abstractC187088rA.A08;
        C24750yX.A0G(str3, 0);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(cwz.A00);
        C28051Cd c28051Cd = C1DM.A2a;
        if (str3.equals(fbSharedPreferencesA0B.BGH(c28051Cd)) || (c0x0BjJ = this.A06.BjJ()) == null) {
            return;
        }
        C48c c48cA0A = C273418w.A0A(((CWZ) C273418w.A0D(this.A03)).A00);
        c48cA0A.CkF(c28051Cd, str3);
        c48cA0A.commit();
        C113905Vz c113905Vz = new C113905Vz();
        c113905Vz.A02 = bwn.A02;
        AbstractC22356AkH.A1Q(C28484Dba.A00, c113905Vz, C0RG.A15, C18M.A00(664));
        C5WY c5wy = C5WY.A00;
        List listA07 = C24750yX.A07(Boolean.valueOf(zA0Q));
        C17700kr c17700kr = C17700kr.A00;
        c113905Vz.A01(c5wy, new AIGeneratedMetadata(listA07, c17700kr, C24750yX.A07(C6HJ.HIDDEN_METADATA.toString()), c17700kr, c17700kr));
        c113905Vz.A01(C28485Dbb.A00, new C9IO(str2, 0));
        ((CWZ) C273418w.A0D(this.A03)).A00(this.A00, c0x0BjJ, this.A01, this.A04, c113905Vz, AbstractC22352AkD.A0v(this.A05, 23));
    }
}
