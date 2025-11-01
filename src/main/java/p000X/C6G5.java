package p000X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.6G5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6G5 extends C1H4 {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03 = -1.0f;
    public final float A04;
    public final float A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final Drawable A0A;
    public final C1GB A0B;
    public final C45441zC A0C;
    public final String A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public C6G5(Drawable drawable, C1GB c1gb, C45441zC c45441zC, String str, float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A0B = c1gb;
        this.A0A = drawable;
        this.A0D = str;
        this.A06 = i;
        this.A0C = c45441zC;
        this.A07 = i2;
        this.A09 = i3;
        this.A08 = i4;
        this.A00 = f;
        this.A01 = f2;
        this.A05 = f3;
        this.A02 = f4;
        this.A04 = f5;
        this.A0I = z;
        this.A0G = z2;
        this.A0H = z3;
        this.A0E = z4;
        this.A0F = z5;
    }

    public static final BtW A05(float f, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), C0RG.A01, 1, 9221401712017801216L);
        BtW btW = new BtW();
        btW.A01 = i;
        btW.A00 = f;
        btW.A05 = z;
        btW.A06 = z2;
        btW.A03 = z3;
        btW.A04 = z4;
        btW.A02 = c29xA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return btW;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0204  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        double d;
        double d2;
        float f;
        float f2;
        Integer num;
        C2GD c2gd;
        Integer num2;
        boolean z;
        boolean z2;
        C26T c26tA0F;
        C24750yX.A0G(c479229a, 0);
        float f3 = this.A00;
        float fFloatValue = ((Number) C2J4.A00(c479229a, new C186688qS(7, c479229a, this), new Object[]{Float.valueOf(f3)})).floatValue();
        float fFloatValue2 = ((Number) C2J4.A00(c479229a, new C186688qS(8, c479229a, this), new Object[]{Float.valueOf(this.A01)})).floatValue();
        float f4 = this.A05;
        if (f4 == -1.0f) {
            int i = (int) (fFloatValue2 + 0.5f);
            int i2 = i;
            int i3 = i % 2;
            if (i3 == 1) {
                i--;
            }
            float f5 = i * 0.5f;
            if (i3 == 1) {
                i2--;
            }
            d = i2 - f5;
        } else {
            d = f4;
        }
        int iCeil = (int) Math.ceil(d);
        float f6 = this.A02;
        if (f6 == -1.0f) {
            int i4 = (int) (fFloatValue2 + 0.5f);
            int i5 = i4;
            int i6 = i4 % 2;
            if (i6 == 1) {
                i4--;
            }
            float f7 = i4 * 0.5f;
            if (i6 == 1) {
                i5--;
            }
            d2 = i5 + f7;
        } else {
            d2 = f6;
        }
        int iCeil2 = (int) Math.ceil(d2);
        float f8 = this.A03;
        if (f8 == -1.0f) {
            int i7 = (int) (fFloatValue2 + 0.5f);
            if (i7 % 2 == 1) {
                i7--;
            }
            f = i7 - 0.0f;
        } else {
            f = f8;
        }
        int iCeil3 = (int) Math.ceil(f);
        float f9 = this.A04;
        if (f9 == -1.0f) {
            int i8 = (int) (fFloatValue2 + 0.5f);
            if (i8 % 2 == 1) {
                i8--;
            }
            f2 = i8 + 0.0f;
        } else {
            f2 = f9;
        }
        int iCeil4 = (int) Math.ceil(f2);
        C29Y c29y = C29X.A02;
        long j = iCeil3 | 9221401712017801216L;
        long j2 = iCeil4 | 9221401712017801216L;
        boolean z3 = this.A0G;
        long j3 = (z3 && this.A0H) ? 9221401712017801216L : iCeil | 9221401712017801216L;
        boolean z4 = this.A0E;
        C29X c29x = new C29X(new C29X(new C29X(new C29X(null, new C61682qx(C0RG.A0A, 0, j3)), new C61682qx(C0RG.A0D, 0, (z4 && this.A0F) ? 9221401712017801216L : iCeil2 | 9221401712017801216L)), new C61682qx(C0RG.A0E, 0, j)), new C61682qx(C0RG.A0F, 0, j2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        if (this.A0I) {
            int i9 = this.A07;
            if (i9 == Integer.MIN_VALUE) {
                i9 = 0;
            }
            C29X c29x2 = new C29X(c29x, new C61692qy(C0RG.A00, new C480229l(i9), 2));
            C41681s6 c41681s62 = c2h4.A00;
            C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
            C41681s6 c41681s63 = c2h42.A00;
            Drawable drawable = this.A0A;
            int i10 = this.A06;
            C45441zC c45441zC = this.A0C;
            z = this.A0H;
            z2 = this.A0F;
            String str = this.A0D;
            c2gd = C2GD.ABSOLUTE;
            num2 = C0RG.A0Y;
            C29X c29xA01 = null;
            C29X c29x3 = new C29X(null, new C61692qy(num2, c2gd, 1));
            num = C0RG.A01;
            C29X c29x4 = new C29X(new C29X(c29x3, new C61682qx(num, 1, 9221401712017801216L)), new C123305rI(c41681s63, EnumC51922Rv.GLOBAL, str));
            if ((z4 || z2 || z3 || z) && i9 == 0) {
                c29xA01 = C61692qy.A01(null, C0RG.A0J, C18N.A17(1, null), 2);
            }
            c2h42.A00(new C6G6(drawable, c45441zC, c29x4.A00(c29xA01), f3, i10, i9, z3, z, z4, z2));
            c2h42.A00(this.A0B);
            c26tA0F = C2H5.A0H(c41681s62, c2h42, c29x2, null, null, null, null, null, false);
        } else {
            C41681s6 c41681s64 = c2h4.A00;
            C2H4 c2h4A00 = C1GB.A00(c41681s64);
            C29X c29xA012 = C61692qy.A01(null, C0RG.A00, new C480229l(this.A06), 2);
            num = C0RG.A01;
            C29X c29xA00 = C61672qw.A00(C61672qw.A00(c29xA012, num, 1.0f, 1), C0RG.A0C, 0.0f, 1);
            c2gd = C2GD.ABSOLUTE;
            num2 = C0RG.A0Y;
            C29X c29xA002 = C61682qx.A00(C61692qy.A01(c29xA00, num2, c2gd, 1), num, 1, 9221401712017801216L);
            C41681s6 c41681s65 = c2h4A00.A00;
            c2h4A00.A00(C2H5.A0F(c41681s65, C1GB.A00(c41681s65), new C29X(c29xA002, new C123305rI(c41681s65, EnumC51922Rv.GLOBAL, this.A0D))));
            c2h4A00.A00(this.A0B);
            int i11 = this.A07;
            if (i11 == Integer.MIN_VALUE) {
                i11 = -1;
            }
            z = this.A0H;
            boolean z5 = this.A0F;
            z2 = z5;
            c2h4A00.A00(A05(f3, i11, z3, z, z4, z5));
            c26tA0F = C2H5.A0F(c41681s64, c2h4A00, c29x);
        }
        c2h4.A00(c26tA0F);
        if (fFloatValue2 > 0.0f) {
            int i12 = this.A09;
            int i13 = this.A08;
            if (z3) {
                boolean z6 = z;
                if (z4) {
                    boolean z7 = z2;
                    c2h4.A00(new C22520Amy(new C29X(new C29X(null, new C61692qy(num2, c2gd, 1)), new C61682qx(num, 1, 9221401712017801216L)), fFloatValue, fFloatValue2, -1.0f, -1.0f, f8, f9, i12, i13, z6, z7));
                }
            }
        }
        return C2H5.A0H(c41681s6, c2h4, null, null, null, null, null, null, false);
    }
}
