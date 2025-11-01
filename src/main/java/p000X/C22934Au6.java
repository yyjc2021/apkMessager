package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.Au6 */
/* loaded from: classes6.dex */
public final class C22934Au6 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22933Au5 A01;
    public final BitSet A02;
    public final String[] A03;

    public C22934Au6(C41681s6 c41681s6, C22933Au5 c22933Au5) {
        super(c22933Au5, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c22933Au5;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    public static C22933Au5 A06(C22934Au6 c22934Au6, Object obj, int i) {
        c22934Au6.A2Q(new DFG(obj, i));
        return c22934Au6.A2N();
    }

    public static void A07(C2H4 c2h4, C22934Au6 c22934Au6, Object obj, int i) {
        c22934Au6.A2Q(new DFG(obj, i));
        c2h4.A00(c22934Au6.A2N());
    }

    public static void A08(C22934Au6 c22934Au6, C49D c49d, int i) {
        c22934Au6.A2T(AbstractC480029j.A08(c49d, i));
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22933Au5 A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A04 = AbstractC22352AkD.A0p(this, i);
        this.A02.set(1);
    }

    public void A2Q(View.OnClickListener onClickListener) {
        this.A01.A00 = onClickListener;
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A02 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2S */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A03 = charSequence;
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A04 = charSequence;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2U */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A05 = z;
    }
}
