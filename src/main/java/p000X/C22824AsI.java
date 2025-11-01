package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.AsI */
/* loaded from: classes6.dex */
public final class C22824AsI extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22825AsJ A01;
    public final BitSet A02;
    public final String[] A03;

    public C22824AsI(C41681s6 c41681s6, C22825AsJ c22825AsJ) {
        super(c22825AsJ, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c22825AsJ;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    public static C22824AsI A06(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A2R(migColorScheme);
        return c22824AsIA05;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22825AsJ A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A02 = super.A02.A0A(i);
    }

    public void A2Q(int i) {
        this.A01.A08 = AbstractC22352AkD.A0p(this, i);
        this.A02.set(1);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A06 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2S */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A07 = charSequence;
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A08 = charSequence;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2U */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A09 = z;
    }
}
