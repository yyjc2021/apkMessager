package p000X;

import androidx.media3.common.util.CodecSpecificDataUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133266Ob {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final String A08;
    public final List A09;

    public C133266Ob(String str, List list, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.A09 = list;
        this.A07 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A05 = i6;
        this.A06 = i7;
        this.A00 = f;
        this.A08 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C133266Ob A00(C6OJ c6oj) throws C152217Ae {
        String str;
        int i;
        int i2;
        int iA01;
        int i3;
        int iA02;
        int iA00;
        float f;
        int iA002;
        int iA003;
        try {
            c6oj.A0Y(4);
            int iA0B = (c6oj.A0B() & 3) + 1;
            if (iA0B == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iA0B2 = c6oj.A0B() & 31;
            for (int i4 = 0; i4 < iA0B2; i4++) {
                int iA0G = c6oj.A0G();
                int i5 = c6oj.A01;
                c6oj.A0Y(iA0G);
                byte[] bArr = c6oj.A02;
                byte[] bArr2 = new byte[iA0G + 4];
                System.arraycopy(CodecSpecificDataUtil.A01, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i5, bArr2, 4, iA0G);
                arrayList.add(bArr2);
            }
            int iA0B3 = c6oj.A0B();
            for (int i6 = 0; i6 < iA0B3; i6++) {
                int iA0G2 = c6oj.A0G();
                int i7 = c6oj.A01;
                c6oj.A0Y(iA0G2);
                byte[] bArr3 = c6oj.A02;
                byte[] bArr4 = new byte[iA0G2 + 4];
                System.arraycopy(CodecSpecificDataUtil.A01, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i7, bArr4, 4, iA0G2);
                arrayList.add(bArr4);
            }
            if (iA0B2 > 0) {
                C133276Od c133276Od = new C133276Od((byte[]) arrayList.get(0), 5, ((byte[]) arrayList.get(0)).length);
                int iA03 = c133276Od.A03(8);
                int iA032 = c133276Od.A03(8);
                int iA033 = c133276Od.A03(8);
                C133276Od.A00(c133276Od);
                if (iA03 == 100 || iA03 == 110 || iA03 == 122 || iA03 == 244 || iA03 == 44 || iA03 == 83 || iA03 == 86 || iA03 == 118 || iA03 == 128 || iA03 == 138) {
                    int iA004 = C133276Od.A00(c133276Od);
                    if (iA004 == 3) {
                        c133276Od.A04();
                    }
                    iA002 = C133276Od.A00(c133276Od);
                    iA003 = C133276Od.A00(c133276Od);
                    c133276Od.A04();
                    if (c133276Od.A06()) {
                        int i8 = iA004 == 3 ? 12 : 8;
                        int i9 = 0;
                        do {
                            if (c133276Od.A06()) {
                                int i10 = i9 < 6 ? 16 : 64;
                                int i11 = 8;
                                int i12 = 0;
                                while (true) {
                                    int iA005 = C133276Od.A00(c133276Od);
                                    int i13 = ((((iA005 % 2 == 0 ? -1 : 1) * ((iA005 + 1) / 2)) + i11) + 256) % 256;
                                    if (i13 != 0) {
                                        i11 = i13;
                                    }
                                    do {
                                        i12++;
                                        if (i12 >= i10) {
                                            break;
                                        }
                                    } while (i13 == 0);
                                }
                            }
                            i9++;
                        } while (i9 < i8);
                    }
                } else {
                    iA002 = 0;
                    iA003 = 0;
                }
                C133276Od.A00(c133276Od);
                int iA006 = C133276Od.A00(c133276Od);
                if (iA006 == 0) {
                    C133276Od.A00(c133276Od);
                } else if (iA006 == 1) {
                    c133276Od.A04();
                    C133276Od.A00(c133276Od);
                    C133276Od.A00(c133276Od);
                    long jA00 = C133276Od.A00(c133276Od);
                    for (int i14 = 0; i14 < jA00; i14++) {
                        C133276Od.A00(c133276Od);
                    }
                }
                C133276Od.A00(c133276Od);
                c133276Od.A04();
                C133276Od.A00(c133276Od);
                C133276Od.A00(c133276Od);
                if (!c133276Od.A06()) {
                    c133276Od.A04();
                }
                c133276Od.A04();
                if (c133276Od.A06()) {
                    C133276Od.A00(c133276Od);
                    C133276Od.A00(c133276Od);
                    C133276Od.A00(c133276Od);
                    C133276Od.A00(c133276Od);
                }
                if (iA03 == 44 || iA03 == 86 || iA03 == 100 || iA03 == 110 || iA03 == 122 || iA03 == 244) {
                    iA00 = (iA032 & 16) == 0 ? 16 : 0;
                    iA01 = -1;
                    f = 1.0f;
                    if (c133276Od.A06()) {
                        if (c133276Od.A06()) {
                            int iA034 = c133276Od.A03(8);
                            if (iA034 == 255) {
                                int iA035 = c133276Od.A03(16);
                                int iA036 = c133276Od.A03(16);
                                if (iA035 != 0 && iA036 != 0) {
                                    f = iA035 / iA036;
                                }
                            } else {
                                float[] fArr = C6OK.A03;
                                if (iA034 < 17) {
                                    f = fArr[iA034];
                                } else {
                                    AbstractC116545dq.A04("NalUnitUtil", AbstractC10760Rg.A0V(AbstractC50862Ofx.A00(174), iA034));
                                }
                            }
                        }
                        if (c133276Od.A06()) {
                            c133276Od.A04();
                        }
                        if (c133276Od.A06()) {
                            c133276Od.A05(3);
                            i3 = c133276Od.A06() ? 1 : 2;
                            if (c133276Od.A06()) {
                                int iA037 = c133276Od.A03(8);
                                int iA038 = c133276Od.A03(8);
                                c133276Od.A05(8);
                                iA01 = C133286Oe.A01(iA037);
                                iA02 = C133286Oe.A02(iA038);
                            } else {
                                iA02 = -1;
                            }
                        } else {
                            iA02 = -1;
                            i3 = -1;
                        }
                        if (c133276Od.A06()) {
                            C133276Od.A00(c133276Od);
                            C133276Od.A00(c133276Od);
                        }
                        if (c133276Od.A06()) {
                            c133276Od.A05(65);
                        }
                        boolean zA06 = c133276Od.A06();
                        if (zA06) {
                            int iA007 = C133276Od.A00(c133276Od) + 1;
                            c133276Od.A05(8);
                            for (int i15 = 0; i15 < iA007; i15++) {
                                C133276Od.A00(c133276Od);
                                C133276Od.A00(c133276Od);
                                c133276Od.A04();
                            }
                            c133276Od.A05(20);
                        }
                        boolean zA062 = c133276Od.A06();
                        if (zA062) {
                            int iA008 = C133276Od.A00(c133276Od) + 1;
                            c133276Od.A05(8);
                            for (int i16 = 0; i16 < iA008; i16++) {
                                C133276Od.A00(c133276Od);
                                C133276Od.A00(c133276Od);
                                c133276Od.A04();
                            }
                            c133276Od.A05(20);
                        }
                        if (zA06 || zA062) {
                            c133276Od.A04();
                        }
                        c133276Od.A04();
                        if (c133276Od.A06()) {
                            c133276Od.A04();
                            C133276Od.A00(c133276Od);
                            C133276Od.A00(c133276Od);
                            C133276Od.A00(c133276Od);
                            C133276Od.A00(c133276Od);
                            iA00 = C133276Od.A00(c133276Od);
                            C133276Od.A00(c133276Od);
                        }
                    } else {
                        i3 = -1;
                        iA02 = -1;
                    }
                    i = iA002 + 8;
                    i2 = iA003 + 8;
                    str = String.format("avc1.%02X%02X%02X", Integer.valueOf(iA03), Integer.valueOf(iA032), Integer.valueOf(iA033));
                }
            } else {
                str = null;
                i = -1;
                i2 = -1;
                iA01 = -1;
                i3 = -1;
                iA02 = -1;
                iA00 = 16;
                f = 1.0f;
            }
            return new C133266Ob(str, arrayList, f, iA0B, i, i2, iA01, i3, iA02, iA00);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C152217Ae("Error parsing AVC config", e, 1, true);
        }
    }
}
