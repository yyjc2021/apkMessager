package p000X;

import android.graphics.Typeface;
import android.text.TextUtils;
import java.util.BitSet;

/* renamed from: X.2IJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2IJ extends AbstractC88894Cm {
    public C2II A00;
    public C41681s6 A01;
    public final BitSet A02;
    public final String[] A03;

    public C2IJ(C2II c2ii, C41681s6 c41681s6, int i) {
        super(c2ii, c41681s6, 0, i);
        this.A03 = new String[]{"text"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A00 = c2ii;
        this.A01 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C2II A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A00;
    }

    public void A2P(float f) {
        this.A00.A01 = super.A02.A01(f);
    }

    public void A2Q(float f) {
        this.A00.A0M = super.A02.A02(f);
    }

    public void A2R(int i) {
        this.A00.A0D = i;
    }

    public void A2S(int i) {
        this.A00.A0L = super.A02.A08(i, 0);
    }

    public void A2T(int i) {
        this.A00.A0Y = super.A02.A0C(i);
        this.A02.set(0);
    }

    public void A2U(Typeface typeface) {
        this.A00.A0P = typeface;
    }

    public void A2V(TextUtils.TruncateAt truncateAt) {
        this.A00.A0R = truncateAt;
    }

    public void A2W(CharSequence charSequence) {
        this.A00.A0Y = charSequence;
        this.A02.set(0);
    }
}
