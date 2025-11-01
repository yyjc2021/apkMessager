package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.At8 */
/* loaded from: classes6.dex */
public final class C22876At8 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22877At9 A01;
    public final BitSet A02;
    public final String[] A03;

    public C22876At8(C41681s6 c41681s6, C22877At9 c22877At9) {
        super(c22877At9, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        this.A02 = bitSetA1D;
        this.A01 = c22877At9;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    public static void A06(C2H4 c2h4, C22876At8 c22876At8) {
        c2h4.A00(c22876At8.A2N());
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2O */
    public C22877At9 A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A00 = AbstractC22352AkD.A01(this, f);
    }

    @NeverInline
    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A02 = migColorScheme;
        this.A02.set(0);
    }
}
