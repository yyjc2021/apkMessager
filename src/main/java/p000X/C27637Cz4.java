package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.Set;

/* renamed from: X.Cz4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27637Cz4 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C0WC A07;
    public final C0WF A08;
    public final C4GU A09;
    public final Set A0A;

    public C27637Cz4(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = fbUserSession;
        this.A03 = C18N.A0L();
        this.A01 = AbstractC165607oQ.A0J();
        this.A04 = C273318u.A01(context, 49560);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 82247);
        this.A02 = C273318u.A00(82447);
        this.A06 = C273318u.A00(82448);
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        C28081Cg c28081Cg = C28061Ce.A01;
        C28061Ce c28061Ce = C27798D4t.A01;
        this.A0A = AbstractC23750vr.A07(c28081Cg.A03(c28061Ce, str), c28081Cg.A03(C1DM.A7Z, str));
        this.A09 = new DUF(this, 3);
        boolean zContains = AbstractC23750vr.A07(EnumC122555pn.A05, EnumC122555pn.A02).contains(((C122545pm) C273418w.A0D(this.A05)).A03());
        C27798D4t c27798D4t = (C27798D4t) C273418w.A0D(this.A02);
        long jA06 = C18O.A06(C273418w.A0B(c27798D4t.A00), c28081Cg.A03(c28061Ce, ((FbUserSessionImpl) this.A00).A00));
        BRH brh = new BRH();
        brh.A05 = false;
        brh.A02 = 0;
        brh.A04 = false;
        brh.A06 = zContains;
        brh.A01 = 0;
        brh.A03 = jA06;
        brh.A00 = 0;
        C0VW c0vwA11 = AbstractC22355AkG.A11(brh);
        this.A07 = c0vwA11;
        this.A08 = AbstractC22356AkH.A12(c0vwA11);
    }

    public final void A00() {
        C273418w.A0B(this.A03).DH2(this.A09, this.A0A);
        ((C95214d3) C273418w.A0D(this.A04)).A0E("security_checkup_status_query");
    }

    public final void A01() {
        C273418w.A0B(this.A03).CmY(this.A09, this.A0A);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BIL.class, null, "QuerySecurityCheckupStatus", null, "fbandroid", null, -1277600611, 0, 3416721860L, 3416721860L, false, true));
        B6G b6g = new B6G(this, 2);
        ((C95214d3) C273418w.A0D(this.A04)).A09(this.A00, new C28014DIl(b6g, 20), new C28018DIp(b6g, 19), c84793wtA0F, "security_checkup_status_query", C273418w.A0E(this.A01));
    }

    public final boolean A02() {
        BRH brh = (BRH) this.A08.getValue();
        if (brh.A04) {
            return ((C27524Cwg) C273418w.A0D(this.A06)).A00(this.A00, brh.A03) && brh.A05 && brh.A06;
        }
        return false;
    }
}
