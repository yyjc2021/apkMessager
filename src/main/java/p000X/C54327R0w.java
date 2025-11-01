package p000X;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* renamed from: X.R0w, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54327R0w implements InterfaceC55784RpY {
    public Inflater A00;
    public final C6OJ A01 = AbstractC50863Ofy.A0Q();
    public final C6OJ A02 = AbstractC50863Ofy.A0Q();
    public final C53500QKj A03 = new C53500QKj();

    /* JADX WARN: Removed duplicated region for block: B:79:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0037 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55784RpY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CgT(InterfaceC56100Rvq interfaceC56100Rvq, C53427QGw c53427QGw, byte[] bArr, int i, int i2) {
        C53730QZt c53730QZt;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int iA0D;
        C6OJ c6oj = this.A01;
        AbstractC50866Og1.A1E(c6oj, bArr, i2, i);
        Inflater inflater = this.A00;
        if (inflater == null) {
            inflater = new Inflater();
            this.A00 = inflater;
        }
        AbstractC50866Og1.A1D(c6oj, this.A02, inflater);
        C53500QKj c53500QKj = this.A03;
        c53500QKj.A05 = 0;
        c53500QKj.A04 = 0;
        c53500QKj.A02 = 0;
        c53500QKj.A03 = 0;
        c53500QKj.A01 = 0;
        c53500QKj.A00 = 0;
        C6OJ c6oj2 = c53500QKj.A07;
        c6oj2.A0V(0);
        c53500QKj.A06 = false;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (c6oj.A05() >= 3) {
            int i7 = c6oj.A00;
            int iA0B = c6oj.A0B();
            int iA0G = c6oj.A0G();
            int i8 = c6oj.A01 + iA0G;
            C53730QZt c53730QZt2 = null;
            if (i8 > i7) {
                c6oj.A0X(i7);
            } else {
                if (iA0B != 128) {
                    switch (iA0B) {
                        case 20:
                            if (iA0G % 5 == 2) {
                                c6oj.A0Y(2);
                                int[] iArr = c53500QKj.A08;
                                Arrays.fill(iArr, 0);
                                int i9 = iA0G / 5;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    AbstractC50867Og2.A0u(c6oj, iArr);
                                }
                                z = true;
                                break;
                            }
                            break;
                        case 21:
                            if (iA0G >= 4) {
                                int i11 = iA0G - 4;
                                if (!AnonymousClass001.A1N(AbstractC50863Ofy.A0B(c6oj, 3) & 128)) {
                                    i5 = c6oj2.A01;
                                    i6 = c6oj2.A00;
                                    if (i5 < i6 && i11 > 0) {
                                        int iA07 = AbstractC50863Ofy.A07(i6, i5, i11);
                                        c6oj.A0a(c6oj2.A02, i5, iA07);
                                        c6oj2.A0X(i5 + iA07);
                                        break;
                                    }
                                } else if (i11 >= 7 && (iA0D = c6oj.A0D()) >= 4) {
                                    c53500QKj.A01 = c6oj.A0G();
                                    c53500QKj.A00 = c6oj.A0G();
                                    c6oj2.A0V(iA0D - 4);
                                    i11 -= 7;
                                    i5 = c6oj2.A01;
                                    i6 = c6oj2.A00;
                                    if (i5 < i6) {
                                        int iA072 = AbstractC50863Ofy.A07(i6, i5, i11);
                                        c6oj.A0a(c6oj2.A02, i5, iA072);
                                        c6oj2.A0X(i5 + iA072);
                                    }
                                }
                            }
                            break;
                        case 22:
                            if (iA0G >= 19) {
                                c53500QKj.A05 = c6oj.A0G();
                                c53500QKj.A04 = c6oj.A0G();
                                c53500QKj.A02 = AbstractC50863Ofy.A0A(c6oj, 11);
                                c53500QKj.A03 = c6oj.A0G();
                                break;
                            }
                            break;
                    }
                    c6oj.A0X(i8);
                    if (c53730QZt2 == null) {
                        arrayListA0t.add(c53730QZt2);
                    }
                } else {
                    if (c53500QKj.A05 == 0 || c53500QKj.A04 == 0 || c53500QKj.A01 == 0 || c53500QKj.A00 == 0 || (i3 = c6oj2.A00) == 0 || c6oj2.A01 != i3 || !c53500QKj.A06) {
                        c53730QZt = null;
                    } else {
                        c6oj2.A0X(0);
                        int[] iArr2 = new int[c53500QKj.A01 * c53500QKj.A00];
                        int i12 = 0;
                        while (i12 < iArr2.length) {
                            int iA0B2 = c6oj2.A0B();
                            if (iA0B2 != 0) {
                                i4 = i12 + 1;
                                iArr2[i12] = c53500QKj.A08[iA0B2];
                            } else {
                                int iA0B3 = c6oj2.A0B();
                                if (iA0B3 != 0) {
                                    int iA0B4 = iA0B3 & 63;
                                    if ((iA0B3 & 64) != 0) {
                                        iA0B4 = (iA0B4 << 8) | c6oj2.A0B();
                                    }
                                    int i13 = iA0B3 & 128;
                                    int[] iArr3 = c53500QKj.A08;
                                    i4 = iA0B4 + i12;
                                    Arrays.fill(iArr2, i12, i4, i13 == 0 ? iArr3[0] : iArr3[c6oj2.A0B()]);
                                }
                            }
                            i12 = i4;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, c53500QKj.A01, c53500QKj.A00, Bitmap.Config.ARGB_8888);
                        float f = c53500QKj.A02;
                        float f2 = c53500QKj.A05;
                        float f3 = c53500QKj.A03;
                        float f4 = c53500QKj.A04;
                        c53730QZt = new C53730QZt(bitmapCreateBitmap, null, null, null, f3 / f4, f / f2, -3.4028235E38f, c53500QKj.A01 / f2, c53500QKj.A00 / f4, 0.0f, 0, 0, 0, Integer.MIN_VALUE, -16777216, Integer.MIN_VALUE, 0, false);
                    }
                    c53730QZt2 = c53730QZt;
                    z = false;
                    c53500QKj.A05 = 0;
                    c53500QKj.A04 = 0;
                    c53500QKj.A02 = 0;
                    c53500QKj.A03 = 0;
                    c53500QKj.A01 = 0;
                    c53500QKj.A00 = 0;
                    c6oj2.A0V(0);
                }
                c53500QKj.A06 = z;
                c6oj.A0X(i8);
                if (c53730QZt2 == null) {
                }
            }
        }
        InterfaceC56100Rvq.A00(interfaceC56100Rvq, arrayListA0t);
    }

    @Override // p000X.InterfaceC55784RpY
    public /* synthetic */ InterfaceC55899Rs1 CgY(byte[] bArr, int i, int i2) {
        throw C0RU.createAndThrow();
    }
}
