package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* loaded from: classes8.dex */
public final class JX9 {
    public long A01;
    public final C273418w A06 = C273518x.A00(16691);
    public final C273418w A03 = AbstractC93734aB.A0d();
    public final C273418w A07 = AbstractC93734aB.A0b();
    public final C273418w A05 = C18N.A0L();
    public final C273418w A04 = C273518x.A00(16414);
    public final Context A02 = FbInjector.A00();
    public long A00 = C18N.A0B(AbstractC93744aC.A0L(this.A07), 36603386333764354L);

    public JX9() {
        C1BN.A09();
        this.A01 = C18O.A06(C273418w.A0B(this.A05), C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A06));
    }

    public final Integer A00(Integer num) {
        if (C18N.A1X(AbstractC93744aC.A0L(this.A07), C18P.A02(num) != 1 ? 36321911357196721L : 36321911357131184L)) {
            for (Integer num2 : AbstractC22354AkF.A1b()) {
                if (((C40691qE) C273418w.A0D(this.A06)).A05(C3DH.A00(num2))) {
                    long j = (this.A00 * 1000) + this.A01;
                    C0M4 c0m4 = this.A03.A00;
                    if (j < ((InterfaceC17960lN) c0m4.get()).now()) {
                        C1BN.A09();
                        this.A01 = ((InterfaceC17960lN) c0m4.get()).now();
                        C48c c48cA0A = C273418w.A0A(this.A05);
                        c48cA0A.CkB(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A06), this.A01);
                        c48cA0A.commit();
                        return num2;
                    }
                }
            }
        }
        return null;
    }
}
