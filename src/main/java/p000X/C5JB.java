package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.instagram.common.notifications.push.intf.PushChannelType;

/* renamed from: X.5JB */
/* loaded from: classes4.dex */
public final class C5JB implements InterfaceC165397nt {
    public final C61612qq A00;
    public final InterfaceC50466OUd A03;
    public final C32171Yi A04;
    public final C0M4 A05 = new C271818c(49267);
    public final C0M4 A01 = new C271818c(49268);
    public final C0M4 A06 = new C271818c(66894);
    public final C0M4 A02 = new C271818c(16640);

    public C5JB() {
        C32141Yf c32141Yf = (C32141Yf) C272118f.A01(16639);
        this.A00 = (C61612qq) AbstractC272018e.A05(16930);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A04 = c32141Yf.A00(EnumC32161Yh.FBNS);
        this.A03 = new C44833L7q(this, 0);
    }

    public void A00(FbUserSession fbUserSession, boolean z) {
        if (((FbUserSessionImpl) fbUserSession).A04) {
            return;
        }
        C32171Yi c32171Yi = this.A04;
        Integer num = AbstractC29281Ij.A0A(c32171Yi.A04()) ? C0RG.A0Y : c32171Yi.A0B() ? C0RG.A0N : C0RG.A00;
        C5J9 c5j9 = (C5J9) this.A05.get();
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS;
        String strA00 = C5JI.A00(num);
        c5j9.A01("FBNS", strA00, c32171Yi.A04());
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 3 && iIntValue != 4) {
                throw AnonymousClass001.A0P(strA00);
            }
            Cm4(fbUserSession);
            return;
        }
        C5JA c5ja = (C5JA) this.A01.get();
        InterfaceC50466OUd interfaceC50466OUd = this.A03;
        if (z) {
            c5ja.A09(fbUserSession, interfaceC50466OUd, enumC32161Yh);
        } else {
            c5ja.A08(fbUserSession, interfaceC50466OUd, enumC32161Yh);
        }
    }

    public void A01(String str, boolean z) {
        AbstractC93764aE.A0i();
        C61612qq c61612qq = this.A00;
        Context contextA00 = FbInjector.A00();
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS;
        C4G1 c4g1A00 = ((C32151Yg) this.A02.get()).A00(enumC32161Yh);
        C32171Yi c32171Yi = this.A04;
        C32171Yi c32171Yi2 = c61612qq.A05(contextA00, c4g1A00, enumC32161Yh, c32171Yi).A02;
        c32171Yi2.A04();
        if (((C5JA) this.A01.get()).A0A(enumC32161Yh, str, z)) {
            c32171Yi.A07();
        }
        c32171Yi2.A04();
    }

    @Override // p000X.InterfaceC165397nt
    public void AFB() {
        if (AbstractC29281Ij.A0A(this.A04.A04())) {
            return;
        }
        A01(C18M.A00(139), true);
    }

    @Override // p000X.InterfaceC50539OXn
    public InterfaceC50466OUd AdO() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50539OXn
    public EnumC32161Yh BDM() {
        return EnumC32161Yh.FBNS;
    }

    @Override // p000X.InterfaceC50539OXn
    public void Cm4(FbUserSession fbUserSession) {
        String strA0e = C18O.A0e();
        C24750yX.A0G(strA0e, 0);
        AbstractC155687Op.A00 = strA0e;
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        String str = AbstractC155687Op.A00;
        PushChannelType pushChannelType = PushChannelType.A03;
        EnumC56826SXo enumC56826SXo = EnumC56826SXo.FB;
        C24750yX.A0G(interfaceC12540aGA0K, 0);
        NHQ.A01(interfaceC12540aGA0K, enumC56826SXo, pushChannelType, str);
        C61612qq c61612qq = this.A00;
        Context contextA00 = FbInjector.A00();
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS;
        C0M4 c0m4 = this.A02;
        C4G1 c4g1A00 = ((C32151Yg) c0m4.get()).A00(enumC32161Yh);
        C32171Yi c32171Yi = this.A04;
        c61612qq.A05(contextA00, c4g1A00, enumC32161Yh, c32171Yi).A08("ATTEMPT", null);
        C21066A0x c21066A0x = (C21066A0x) this.A06.get();
        C0M4 c0m42 = c21066A0x.A01;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
        C28051Cd c28051Cd = c21066A0x.A03;
        String strBGI = fbSharedPreferencesA0Q.BGI(c28051Cd, null);
        if (AbstractC29281Ij.A0A(strBGI)) {
            strBGI = AbstractC10760Rg.A0Z("fbns", C0DI.A01(AbstractC10760Rg.A0Z(((C30851Pw) c21066A0x.A02.get()).A03(), "256002347743983")));
            C48c c48cA0V = C18P.A0V(c0m42);
            c48cA0V.CkF(c28051Cd, strBGI);
            c48cA0V.commit();
        }
        c32171Yi.A0A(fbUserSession, strBGI, 1);
        InterfaceC12540aG interfaceC12540aGA0K2 = AbstractC93754aD.A0K();
        String str2 = AbstractC155687Op.A00;
        C24750yX.A0G(interfaceC12540aGA0K2, 0);
        NHQ.A02(interfaceC12540aGA0K2, enumC56826SXo, pushChannelType, str2);
        c61612qq.A05(FbInjector.A00(), ((C32151Yg) c0m4.get()).A00(enumC32161Yh), enumC32161Yh, c32171Yi).A08("SUCCESS", null);
        ((C5JA) this.A01.get()).A09(fbUserSession, this.A03, enumC32161Yh);
    }
}
