package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;

/* renamed from: X.9gA */
/* loaded from: classes5.dex */
public final class C200979gA {
    public C1Ae A00;
    public C273418w A01;

    public final void A00(FbUserSession fbUserSession, InterfaceC21952AdB interfaceC21952AdB, UserKey userKey, String str) {
        AbstractC93754aD.A1L(fbUserSession, interfaceC21952AdB);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C2BK c2bk = (C2BK) C1C7.A03(interfaceC76673fl, fbUserSession, 66825);
        C2BW c2bw = (C2BW) C1C7.A03(interfaceC76673fl, fbUserSession, 69180);
        String str2 = userKey.f3830id;
        C24750yX.A0C(str2);
        C180828f0 c180828f0A00 = c2bk.A00(c2bw.A00(c2bw.A01(new C21187ABr(str2, str))));
        String str3 = userKey.f3830id;
        C24750yX.A0C(str3);
        C187188rL c187188rL = new C187188rL(new C2BZ(c180828f0A00, new C21187ABr(str3, str)), c2bk, 0);
        C2BT c2btA00 = AbstractC165617oR.A0L(this.A01).A00(AbstractC165607oQ.A07(interfaceC76673fl), fbUserSession, userKey);
        c2btA00.A01 = c187188rL;
        c2btA00.A02(new C21195ABz(interfaceC21952AdB, 1));
    }
}
