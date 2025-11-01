package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.BitSet;

/* renamed from: X.8r8 */
/* loaded from: classes5.dex */
public final class C187068r8 extends AbstractC88894Cm {
    public C41681s6 A00;
    public HUJ A01;
    public final BitSet A02;
    public final String[] A03;

    public C187068r8(C41681s6 c41681s6, HUJ huj) {
        super(huj, c41681s6, 0, 0);
        this.A03 = new String[]{"dotColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        this.A02 = bitSetA1D;
        this.A01 = huj;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    public static void A06(C187068r8 c187068r8, C79553mp c79553mp, int i) {
        c187068r8.A01.A00 = i;
        c187068r8.A02.set(0);
        c187068r8.A01.A01 = !((MobileConfigUnsafeContext) c79553mp.A00).Ac4(72343239428744972L);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public HUJ A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
