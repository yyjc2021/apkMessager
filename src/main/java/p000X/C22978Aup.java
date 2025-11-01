package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.Aup */
/* loaded from: classes6.dex */
public final class C22978Aup extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22977Auo A01;
    public final BitSet A02;
    public final String[] A03;

    public C22978Aup(C41681s6 c41681s6, C22977Auo c22977Auo) {
        super(c22977Auo, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c22977Auo;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22977Auo A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A04 = AbstractC22352AkD.A0p(this, i);
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A02 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2R */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A03 = charSequence;
    }

    public void A2S(CharSequence charSequence) {
        this.A01.A04 = charSequence;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2T */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A05 = z;
    }
}
