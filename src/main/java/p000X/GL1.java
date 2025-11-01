package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GL1 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(GL1 gl1) {
        C28051Cd c28051Cd = C1DM.A4W;
        if (C273418w.A0B(gl1.A02).Atr(c28051Cd, -1) != 25) {
            C48c c48cA0A = C273418w.A0A(gl1.A02);
            c48cA0A.Ck8(c28051Cd, 25);
            c48cA0A.commit();
        }
    }

    public static final boolean A01(GL1 gl1) {
        return C273418w.A0B(gl1.A02).Atr(C1DM.A4W, -1) != 25;
    }

    public final boolean A02() {
        long jA00 = C273418w.A00(this.A01) - C273418w.A0B(this.A02).AxM(C1DM.A4V, -1L);
        C273418w.A0G(this.A03);
        return (C18O.A1T((jA00 > TimeUnit.MINUTES.toMillis(C18N.A0B(AbstractC93734aB.A0o(this.A00, 0), 72624529721067146L)) ? 1 : (jA00 == TimeUnit.MINUTES.toMillis(C18N.A0B(AbstractC93734aB.A0o(this.A00, 0), 72624529721067146L)) ? 0 : -1))) || A01(this)) ? false : true;
    }

    public final boolean A03() {
        long jA00 = C273418w.A00(this.A01) - C273418w.A0B(((C33904Fxt) C273418w.A0D(this.A04)).A00).AxM(C1DM.A4U, -1L);
        C273418w.A0G(this.A03);
        return (C18O.A1T((jA00 > TimeUnit.MINUTES.toMillis(C18N.A0B(AbstractC93734aB.A0o(this.A00, 0), 72624529721263755L)) ? 1 : (jA00 == TimeUnit.MINUTES.toMillis(C18N.A0B(AbstractC93734aB.A0o(this.A00, 0), 72624529721263755L)) ? 0 : -1))) || A01(this)) ? false : true;
    }
}
