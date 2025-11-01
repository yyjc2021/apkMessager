package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BZl */
/* loaded from: classes6.dex */
public final class C24064BZl extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25372BvY A01;
    public BitSet A02;
    public String[] A03;

    public static void A06(C2H4 c2h4, C24064BZl c24064BZl, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        c24064BZl.A2P(new C1087458v(migColorScheme, 0, 0, 0, 0));
        c2h4.A00(c24064BZl.A2N());
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25372BvY A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(C1087458v c1087458v) {
        this.A01.A00 = c1087458v;
        this.A02.set(0);
    }
}
