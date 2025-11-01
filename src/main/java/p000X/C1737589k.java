package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.livelocation.bindings.msys.MsysLiveLocationSharingRepository;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.89k */
/* loaded from: classes5.dex */
public final class C1737589k {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;
    public String A05;
    public HashMap A06;
    public HashMap A07;

    public C89X A00(String str) {
        HashMap map = this.A06;
        C89X c89x = (C89X) map.get(str);
        if (c89x != null) {
            return c89x;
        }
        String str2 = ((FbUserSessionImpl) this.A00).A00;
        C119495kE c119495kEALp = ((C119475kC) C273418w.A0D(this.A01)).ALp();
        C142996mO c142996mO = (C142996mO) C273418w.A0D(this.A02);
        C18O.A1M(c119495kEALp, 3, c142996mO);
        C89X c89x2 = new C89X();
        ((EUE) c89x2).A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC32131EzV) c89x2).A01 = str2;
        ((AbstractC32131EzV) c89x2).A00 = c119495kEALp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c89x2.A01 = str2;
        c89x2.A00 = c142996mO;
        c89x2.A02 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c89x2);
        return c89x2;
    }

    public C89Y A01(String str) {
        HashMap map = this.A07;
        C89Y c89y = (C89Y) map.get(str);
        if (c89y != null) {
            return c89y;
        }
        String str2 = ((FbUserSessionImpl) this.A00).A00;
        C119475kC c119475kC = (C119475kC) C273418w.A0D(this.A01);
        C1737989p c1737989p = c119475kC.A04;
        if (c1737989p == null) {
            c119475kC.A04 = new C1737989p((MsysLiveLocationSharingRepository) AbstractC29061Hl.A06(c119475kC.A00, 82894), C273418w.A0E(c119475kC.A01), C273418w.A0E(c119475kC.A02));
            c1737989p = c119475kC.A04;
            C24750yX.A0K(c1737989p, "null cannot be cast to non-null type com.facebook.locationsharing.core.LiveLocationSharingRepositoryProxy");
        }
        C142996mO c142996mO = (C142996mO) C273418w.A0D(this.A02);
        C18O.A1M(c1737989p, 3, c142996mO);
        C89Y c89y2 = new C89Y(c1737989p, str, str2);
        c89y2.A00 = c142996mO;
        c89y2.A01 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c89y2);
        return c89y2;
    }
}
