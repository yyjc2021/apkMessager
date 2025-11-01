package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bx9 */
/* loaded from: classes6.dex */
public final class C25471Bx9 extends AbstractC63432tz {
    public static final int[] A07 = {-16777216};

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.FLOAT)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A05;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int[] A06;

    public C25471Bx9() {
        super("DeterminateProgressBar");
        this.A06 = A07;
        this.A01 = -1;
        this.A04 = "progress";
        this.A02 = -7829368;
    }

    public static BZ8 A05(C41681s6 c41681s6) {
        C25471Bx9 c25471Bx9 = new C25471Bx9();
        BZ8 bz8 = new BZ8(c25471Bx9, c41681s6, 0, 0);
        bz8.A03 = new String[]{"progress"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bz8.A02 = bitSetA1D;
        bz8.A00 = c25471Bx9;
        bz8.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bz8;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        String str = this.A04;
        C24750yX.A0G(str, 1);
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02(str);
        c51932RwA02.A03(C2IU.A06);
        return c51932RwA02;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        float f = this.A00;
        boolean z = this.A05;
        int i = this.A02;
        int iA00 = this.A01;
        int[] iArr = this.A06;
        String str = this.A04;
        C1GB c1gbA0P = this.A03;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93754aD.A1M(iArr, str);
        if (iA00 == -1) {
            iA00 = JCC.A00(C41681s6.A00(c41681s6), 10.0f);
        }
        float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        if (iArr.length == 1) {
            gradientDrawable.setColor(iArr[0]);
        }
        if (z) {
            gradientDrawable.setCornerRadius(iA00 / 2.0f);
        }
        int[] iArr2 = {i};
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, iArr2);
        gradientDrawable2.setColor(iArr2[0]);
        if (z) {
            gradientDrawable2.setCornerRadius(iA00 / 2.0f);
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A19(iA00);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(gradientDrawable, c41681s6, 0);
        c49312FhA0g.A0Y(fMax);
        c49312FhA0g.A2C(str);
        c49312FhA0g.A0S();
        anonymousClass273A00.A2O(c49312FhA0g);
        if (c1gbA0P == null) {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        anonymousClass273A00.A2P(c1gbA0P);
        anonymousClass273A00.A1Q(gradientDrawable2);
        anonymousClass273A00.A2L(c41681s6.A0C.getString(2132017789, AnonymousClass001.A1Z(Math.round(fMax * 100.0f))));
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, Integer.valueOf(this.A01), this.A04, Integer.valueOf(this.A02), Float.valueOf(this.A00), Boolean.valueOf(this.A05), this.A03, null};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25471Bx9 c25471Bx9 = (C25471Bx9) super.makeShallowCopy();
        c25471Bx9.A03 = AbstractC93754aD.A0R(c25471Bx9.A03);
        return c25471Bx9;
    }
}
