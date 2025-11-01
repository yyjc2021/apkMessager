package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5lF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120025lF implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C4CS A03;
    public final C2X3 A04;

    public C120025lF(FbUserSession fbUserSession, C4CS c4cs) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c4cs, 2);
        this.A00 = fbUserSession;
        this.A03 = c4cs;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65699);
        this.A04 = new C2X3();
        this.A02 = C273518x.A00(67828);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        int i;
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            throw C18P.A0c(str);
        }
        C02M.A05("SelectiveSyncCommunityContainersHandler.onInboxVisible", -266090065);
        try {
            if (this.A04.A01(((C57212hJ) this.A02.A00.get()).A00)) {
                C4CS c4cs = this.A03;
                if (c4cs.D8X()) {
                    c4cs.COz();
                    ((C52742Wq) this.A01.A00.get()).A08(new C22406Al6(this, 8));
                }
                i = 1111004433;
            } else {
                i = -1988754924;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1904707074);
            throw th;
        }
    }
}
