package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.google.common.base.Preconditions;

/* loaded from: classes10.dex */
public final class RWQ implements Runnable {
    public static final String __redex_internal_original_name = "CaptureDataProcessor$1";
    public final /* synthetic */ QP0 A00;
    public final /* synthetic */ InterfaceC22225Ai3 A01;
    public final /* synthetic */ C174378Ce A02;
    public final /* synthetic */ C174378Ce A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ byte[] A06;

    public RWQ(QP0 qp0, InterfaceC22225Ai3 interfaceC22225Ai3, C174378Ce c174378Ce, C174378Ce c174378Ce2, Integer num, byte[] bArr, boolean z) {
        this.A06 = bArr;
        this.A03 = c174378Ce;
        this.A02 = c174378Ce2;
        this.A04 = num;
        this.A05 = z;
        this.A01 = interfaceC22225Ai3;
        this.A00 = qp0;
    }

    public static final int A00(byte[] bArr, int i, int i2, boolean z) {
        int i3 = 1;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        }
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & 255) | (i4 << 8);
            i += i3;
            i2 = i5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        int i;
        int i2;
        C174378Ce c174378Ce;
        C174378Ce c174378CeA00;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        Bitmap bitmapAJb;
        int iA00;
        int iA002;
        byte[] bArr = this.A06;
        C174378Ce c174378Ce2 = this.A03;
        C174378Ce c174378Ce3 = this.A02;
        Integer num = this.A04;
        boolean z2 = this.A05;
        InterfaceC22225Ai3 interfaceC22225Ai3 = this.A01;
        QP0 qp0 = this.A00;
        C174378Ce c174378CeASz = interfaceC22225Ai3.ASz(bArr);
        C174378Ce c174378Ce4 = c174378CeASz;
        if (c174378Ce2 != null && !c174378Ce2.A00(c174378CeASz)) {
            int i8 = c174378CeASz.A01;
            int i9 = c174378CeASz.A00;
            int i10 = c174378Ce2.A01;
            int i11 = c174378Ce2.A00;
            int i12 = i11;
            if ((i8 - i9) * (i10 - i11) >= 0) {
                i12 = i10;
                i10 = i11;
            }
            while (i8 / 2 >= i12 && i9 / 2 >= i10) {
                i8 /= 2;
                i9 /= 2;
            }
            c174378Ce4 = new C174378Ce(i8, i9);
        }
        int i13 = c174378CeASz.A01 / c174378Ce4.A01;
        if (bArr != null) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 3;
                int length = bArr.length;
                boolean z3 = true;
                if (i15 >= length) {
                    break;
                }
                int i16 = i14 + 1;
                if ((bArr[i14] & 255) != 255) {
                    break;
                }
                int i17 = bArr[i16] & 255;
                if (i17 != 255) {
                    i16++;
                    if (i17 != 1 && i17 != 216) {
                        if (i17 == 217 || i17 == 218 || (iA00 = A00(bArr, i16, 2, false)) < 2 || i16 + iA00 > length) {
                            break;
                        }
                        if (i17 == 225 && iA00 >= 8 && A00(bArr, i16 + 2, 4, false) == 1165519206 && A00(bArr, i16 + 6, 2, false) == 0) {
                            int i18 = i16 + 8;
                            int i19 = iA00 - 8;
                            if (i19 <= 8) {
                                break;
                            }
                            int iA003 = A00(bArr, i18, 4, false);
                            if (iA003 == 1229531648) {
                                iA002 = A00(bArr, i18 + 4, 4, z3) + 2;
                                if (iA002 >= 10 || iA002 > i19) {
                                    break;
                                }
                                int i20 = i18 + iA002;
                                int i21 = i19 - iA002;
                                int iA004 = A00(bArr, i20 - 2, 2, z3);
                                while (true) {
                                    int i22 = iA004 - 1;
                                    if (iA004 <= 0 || i21 < 12) {
                                        break;
                                    }
                                    if (A00(bArr, i20, 2, z3) == 274) {
                                        int iA005 = A00(bArr, i20 + 8, 2, z3);
                                        if (iA005 == 3) {
                                            i = 180;
                                        } else if (iA005 != 6) {
                                            i = 270;
                                            if (iA005 != 8) {
                                                break;
                                            }
                                        } else {
                                            i = 90;
                                        }
                                    } else {
                                        i20 += 12;
                                        i21 -= 12;
                                        iA004 = i22;
                                    }
                                }
                            } else if (iA003 == 1296891946) {
                                z3 = false;
                                iA002 = A00(bArr, i18 + 4, 4, z3) + 2;
                                if (iA002 >= 10) {
                                }
                            }
                        } else {
                            i14 = iA00 + i16;
                        }
                    }
                }
                i14 = i16;
            }
            i = 0;
        } else {
            i = 0;
        }
        if (AbstractC52932Pvu.A00()) {
            i += 90;
        }
        if (!z2) {
            i2 = i;
        } else if (i != 90) {
            i2 = 90;
            if (i != 270) {
            }
        } else {
            i2 = 270;
        }
        Bitmap bitmapAMg = interfaceC22225Ai3.AMg(bArr, i13);
        if (bitmapAMg == null) {
            qp0.A01(C51784P2p.A01("Error decoding jpeg bounds"));
            return;
        }
        int width = bitmapAMg.getWidth();
        int height = bitmapAMg.getHeight();
        if (c174378Ce3 != null) {
            if (num == null) {
                c174378Ce = new C174378Ce(width, height);
                c174378CeA00 = AbstractC174778Dv.A01(c174378Ce, c174378Ce3);
            } else {
                c174378Ce = new C174378Ce(width, height);
                int iIntValue = num.intValue();
                c174378CeA00 = null;
                int i23 = c174378Ce.A01;
                if (i23 != 0 && (i3 = c174378Ce.A00) != 0 && (i4 = c174378Ce3.A01) != 0 && (i5 = c174378Ce3.A00) != 0) {
                    if (((i2 / 90) + iIntValue) % 2 != 0) {
                        c174378Ce3 = new C174378Ce(i5, i4);
                    }
                    if (AbstractC50863Ofy.A00(i23 / i3, c174378Ce3.A01 / c174378Ce3.A00) > 0.019999999552965164d) {
                        c174378CeA00 = AbstractC174778Dv.A00(c174378Ce3, i23, i3);
                    }
                }
            }
            z = true;
            if (c174378CeA00 == null) {
            }
            if (z2 && !z && i2 == 0) {
                qp0.A00(bitmapAMg);
                return;
            }
            Matrix matrixA0T = AbstractC36435HSq.A0T();
            if (z) {
                i6 = width;
                i7 = height;
            } else {
                Preconditions.checkNotNull(c174378CeA00);
                i6 = c174378CeA00.A01;
                i7 = c174378CeA00.A00;
            }
            if (i2 != 0) {
                matrixA0T.postRotate(i2);
            }
            if (z2) {
                matrixA0T.preScale(-1.0f, 1.0f);
            }
            bitmapAJb = interfaceC22225Ai3.AJb(bitmapAMg, matrixA0T, (width - i6) / 2, (height - i7) / 2, i6, i7);
            if (bitmapAMg != bitmapAJb) {
                bitmapAMg.recycle();
                if (bitmapAJb == null) {
                    qp0.A01(C51784P2p.A01("Error processing bitmap"));
                    return;
                }
            }
            qp0.A00(bitmapAJb);
        }
        c174378CeA00 = null;
        z = false;
        if (z2) {
        }
        Matrix matrixA0T2 = AbstractC36435HSq.A0T();
        if (z) {
        }
        if (i2 != 0) {
        }
        if (z2) {
        }
        bitmapAJb = interfaceC22225Ai3.AJb(bitmapAMg, matrixA0T2, (width - i6) / 2, (height - i7) / 2, i6, i7);
        if (bitmapAMg != bitmapAJb) {
        }
        qp0.A00(bitmapAJb);
    }
}
