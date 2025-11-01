package p000X;

import android.graphics.Canvas;
import java.util.ArrayList;

/* renamed from: X.OwL */
/* loaded from: classes10.dex */
public abstract class AbstractC51615OwL extends AbstractC53782Qb4 {
    public static final ArrayList A0C;
    public static final String[] A0D;
    public int A00;
    public int A01;
    public QQ8 A02;
    public C53550QNp A03;
    public C53923Qiy A04;
    public int[] A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;

    static {
        String[] strArr = new String[22];
        A0D = strArr;
        int i = 0;
        do {
            strArr[i] = String.valueOf(i);
            i++;
        } while (i <= 21);
        A0C = AnonymousClass001.A0u(5);
    }

    @Override // p000X.AbstractC53782Qb4
    public void A05(boolean z) {
        super.A05(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x0201 A[PHI: r13
      0x0201: PHI (r13v5 boolean) = (r13v4 boolean), (r13v7 boolean) binds: [B:183:0x0194, B:185:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0235  */
    @Override // p000X.AbstractC53782Qb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08(Canvas canvas) {
        int i;
        AbstractC51389OsH abstractC51389OsH = super.A08.A0E;
        this.A01 = 0;
        this.A00 = 0;
        int i2 = abstractC51389OsH.A0H;
        int i3 = this.A0A;
        if (i2 != i3) {
            if (i3 >= 0) {
                String str = i3 < 22 ? A0D[i3] : "INVALID_ZOOM_LEVEL";
                NOh.A00().AEG(str);
            }
        }
        this.A0A = abstractC51389OsH.A0H;
        C53938QjL c53938QjL = super.A0B;
        C53550QNp c53550QNp = this.A03;
        c53938QjL.A06(c53550QNp);
        double dCeil = abstractC51389OsH.A02;
        if (dCeil < c53550QNp.A01) {
            dCeil += Math.ceil(abstractC51389OsH.A00);
        }
        double d = abstractC51389OsH.A03;
        canvas.save();
        canvas.rotate(abstractC51389OsH.A0B, abstractC51389OsH.A04, abstractC51389OsH.A05);
        float f = abstractC51389OsH.A0C;
        canvas.scale(f, f, abstractC51389OsH.A04, abstractC51389OsH.A05);
        double d2 = abstractC51389OsH.A0F;
        int i4 = (int) (d2 * c53550QNp.A01);
        int i5 = (int) (d2 * c53550QNp.A03);
        int i6 = (int) (d2 * c53550QNp.A02);
        int i7 = (int) (d2 * c53550QNp.A00);
        if (this.A08 != i4 || this.A09 != i5 || this.A06 != i6 || this.A07 != i7) {
            int i8 = abstractC51389OsH.A0H;
            if (i8 >= 0) {
                String str2 = i8 < 22 ? A0D[i8] : "INVALID_ZOOM_LEVEL";
                NOh.A00().AEG(str2);
            }
        }
        this.A08 = i4;
        this.A09 = i5;
        this.A06 = i6;
        this.A07 = i7;
        int i9 = abstractC51389OsH.A0F;
        int i10 = i9 - 1;
        int i11 = (i6 - i4) + 1;
        int i12 = (i7 - i5) + 1;
        int i13 = i12;
        if (i11 > i12) {
            i13 = i11;
        }
        int i14 = i13 * i13;
        int i15 = ((i11 - 1) >> 1) + i4;
        int i16 = ((i12 - 1) >> 1) + i5;
        double d3 = abstractC51389OsH.A0K;
        double d4 = i9;
        float f2 = (float) ((d3 * (((i15 * 1.0d) / d4) - dCeil)) + abstractC51389OsH.A04);
        float f3 = (float) ((d3 * (((i16 * 1.0d) / d4) - d)) + abstractC51389OsH.A05);
        int i17 = -1;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        for (int i21 = 0; i21 < i14; i21++) {
            int i22 = i18 + i15;
            int i23 = i19 + i16;
            int i24 = super.A0A;
            float f4 = f2 + (i24 * i18);
            float f5 = f3 + (i24 * i19);
            if (i23 >= i5 && i23 <= i7) {
                float f6 = i24;
                if (!canvas.quickReject(f4, f5, f4 + f6, f5 + f6, Canvas.EdgeType.BW)) {
                    int i25 = i22 & i10;
                    C53923Qiy c53923Qiy = this.A04;
                    int i26 = abstractC51389OsH.A0H;
                    QQ8 qq8 = this.A02;
                    int i27 = 0;
                    qq8.A03 = 0;
                    qq8.A05 = null;
                    qq8.A04 = null;
                    do {
                        qq8.A06[i27] = null;
                        i27++;
                    } while (i27 < 4);
                    qq8.A00 = i25;
                    qq8.A01 = i23;
                    qq8.A02 = i26;
                    C53997QlF c53997QlF = c53923Qiy.A06;
                    while (c53997QlF.A04 < i26) {
                        if (c53997QlF.A02() != null) {
                            qq8.A04 = c53997QlF;
                        }
                        C53997QlF c53997QlF2 = c53997QlF.A09[AbstractC50865Og0.A05(i26, c53997QlF.A04, i25, i23)];
                        if (c53997QlF2 == null) {
                            break;
                        } else {
                            c53997QlF = c53997QlF2;
                        }
                    }
                    if (c53997QlF.A04 == i26 && c53997QlF.A02 == i25 && c53997QlF.A03 == i23) {
                        if (c53997QlF.A02() != null) {
                            qq8.A05 = c53997QlF;
                        } else {
                            qq8.A03 = c53997QlF.A0B;
                            C53997QlF[] c53997QlFArr = c53997QlF.A09;
                            int i28 = 0;
                            System.arraycopy(c53997QlFArr, 0, qq8.A06, 0, 4);
                            do {
                                C53997QlF c53997QlF3 = c53997QlFArr[i28];
                                if (c53997QlF3 != null) {
                                    C53923Qiy.A01(c53923Qiy, c53997QlF3);
                                    C53997QlF c53997QlF4 = c53923Qiy.A05;
                                    c53997QlF4.A07 = c53997QlF3;
                                    c53997QlF3.A06 = c53997QlF4;
                                    c53923Qiy.A05 = c53997QlF3;
                                }
                                i28++;
                            } while (i28 < 4);
                        }
                    }
                    C53997QlF c53997QlF5 = qq8.A05;
                    if (c53997QlF5 != null || (c53997QlF5 = qq8.A04) != null) {
                        C53923Qiy.A01(c53923Qiy, c53997QlF5);
                        C53997QlF c53997QlF6 = c53923Qiy.A05;
                        c53997QlF6.A07 = c53997QlF5;
                        c53997QlF5.A06 = c53997QlF6;
                        c53923Qiy.A05 = c53997QlF5;
                    }
                    QQ8 qq82 = this.A02;
                    boolean z = true;
                    if (qq82.A05 == null) {
                        z = false;
                        if (qq82.A03 != 1) {
                            A0B(i25, i23, abstractC51389OsH.A0H, 2);
                        } else if (qq82.A03 == 1) {
                            AbstractC22359AkK.A1T(this, A0C);
                        }
                        this.A02.A00(canvas, f4, f5);
                        this.A01++;
                        if (!z) {
                            this.A00++;
                        }
                    }
                }
            }
            if (i18 == i19 || (i18 >= 0 ? !(i18 <= 0 || i18 != 1 - i19) : (-i18) == i19)) {
                i = -i17;
                i17 = i20;
            } else {
                i = i20;
            }
            int i29 = i22 + i;
            int i30 = i23 + i17;
            if (i5 > i30 || i30 > i7 || i4 > i29 || i29 > i6) {
                int i31 = ((((i & 1) << 1) - 1) * i18) + ((i17 >> 1) & 1);
                int i32 = -i;
                i20 = i32;
                int i33 = ((((i17 & 1) << 1) - 1) * i19) + ((i32 >> 1) & 1);
                i17 = -i17;
                i18 = i31;
                i19 = i33;
            } else {
                i18 += i;
                i19 += i17;
                i20 = i;
            }
        }
        int i34 = this.A01;
        if (i34 > this.A0B) {
            this.A0B = i34;
            int[] iArr = this.A05;
            AbstractC22359AkK.A1T(this, C51634Owe.A07);
            C51634Owe.A00(iArr);
            C53923Qiy c53923Qiy2 = this.A04;
            c53923Qiy2.A01 = AbstractC50863Ofy.A0G(iArr);
            c53923Qiy2.A02 = iArr[1];
        }
        canvas.restore();
    }

    public abstract C53997QlF A09(int i, int i2, int i3);

    public void A0A() {
        C53923Qiy c53923Qiy = this.A04;
        C53997QlF c53997QlF = c53923Qiy.A04;
        while (c53997QlF != null) {
            C53997QlF c53997QlF2 = c53997QlF.A07;
            c53997QlF.A03();
            c53997QlF = c53997QlF2;
        }
        C53997QlF c53997QlF3 = new C53997QlF(-1, -1);
        c53923Qiy.A06 = c53997QlF3;
        c53997QlF3.A02 = 0;
        c53997QlF3.A03 = 0;
        c53997QlF3.A04 = 0;
        c53923Qiy.A04 = c53997QlF3;
        c53923Qiy.A05 = c53997QlF3;
        c53923Qiy.A00 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(int i, int i2, int i3, int i4) {
        String str;
        int i5 = super.A0A;
        C53997QlF c53997QlF = new C53997QlF(i5, i5);
        c53997QlF.A02 = i;
        c53997QlF.A03 = i2;
        c53997QlF.A04 = i3;
        c53997QlF.A0B = 1;
        this.A04.A03(c53997QlF);
        C51633Owd c51633Owd = new C51633Owd(this, c53997QlF, i, i2, i3, i4);
        if (i3 >= 0) {
            str = i3 < 22 ? A0D[i3] : "INVALID_ZOOM_LEVEL";
        }
        NOh.A03(c51633Owd, str);
    }
}
