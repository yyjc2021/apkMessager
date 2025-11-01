package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.Lro */
/* loaded from: classes9.dex */
public final class C46134Lro extends AbstractC88894Cm {
    public C41681s6 A00;
    public LsD A01;
    public BitSet A02;
    public String[] A03;

    public static C46132Lrm A06(FbUserSession fbUserSession, C26u c26u, C41681s6 c41681s6, AbstractC48665NFq abstractC48665NFq, C46134Lro c46134Lro) {
        c26u.A2P(c46134Lro.A2N());
        C46132Lrm c46132LrmA05 = LsC.A05(c41681s6);
        c46132LrmA05.A01.A00 = fbUserSession;
        c46132LrmA05.A02.set(0);
        c46132LrmA05.A01.A01 = abstractC48665NFq;
        c46132LrmA05.A02.set(1);
        return c46132LrmA05;
    }

    public static C46134Lro A07(FbUserSession fbUserSession, C41681s6 c41681s6, AbstractC48665NFq abstractC48665NFq) {
        C46134Lro c46134LroA05 = LsD.A05(c41681s6);
        c46134LroA05.A01.A00 = fbUserSession;
        c46134LroA05.A02.set(0);
        c46134LroA05.A01.A01 = abstractC48665NFq;
        c46134LroA05.A02.set(1);
        return c46134LroA05;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public LsD A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A03 = super.A02.A0C(i);
        this.A02.set(2);
    }

    public void A2Q(Object[] objArr, int i) {
        this.A01.A03 = super.A02.A0D(i, objArr);
        this.A02.set(2);
    }
}
