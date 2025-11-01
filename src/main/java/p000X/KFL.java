package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KFL implements OUL {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public C6UO A02;

    @Override // p000X.OUL
    public void ABn(FbUserSession fbUserSession, C62082rd c62082rd, C48698NLi c48698NLi) {
        if (!(c62082rd instanceof C37759Hwz)) {
            ((KFM) this.A00.get()).ABn(fbUserSession, c62082rd, c48698NLi);
            return;
        }
        C37759Hwz c37759Hwz = (C37759Hwz) c62082rd;
        String strA0t = c48698NLi.A02() == null ? null : c48698NLi.A02().A0t(1809547558);
        C6UO c6uo = this.A02;
        MZp mZpA04 = C45074LNr.A04("custom");
        mZpA04.A01(MLA.A0E);
        mZpA04.A05("appear");
        if (strA0t != null) {
            mZpA04.A01.put("idv_screen", strA0t);
        }
        c6uo.A06(mZpA04);
        c37759Hwz.A05 = new C40791JSl(fbUserSession, this, c48698NLi, strA0t);
    }
}
