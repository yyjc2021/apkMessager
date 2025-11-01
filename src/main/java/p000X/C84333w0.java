package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.3w0 */
/* loaded from: classes3.dex */
public final class C84333w0 {
    public static long A0G;
    public static boolean A0H;
    public C84353w2[] A06;
    public InterfaceC93204Yg A0B;
    public InterfaceC93204Yg A0C;
    public final C84363w3 A0F;
    public int A08 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
    public boolean A04 = false;
    public int A03 = 0;
    public int A0A = 32;
    public int A00 = 32;
    public boolean A05 = false;
    public boolean[] A0E = new boolean[32];
    public int A01 = 1;
    public int A02 = 0;
    public int A07 = 32;
    public C84343w1[] A0D = new C84343w1[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
    public int A09 = 0;

    public C84333w0() {
        this.A06 = null;
        this.A06 = new C84353w2[32];
        A04();
        C84363w3 c84363w3 = new C84363w3();
        this.A0F = c84363w3;
        C84383w5 c84383w5 = new C84383w5(c84363w3);
        c84383w5.A03 = new C84343w1[128];
        c84383w5.A04 = new C84343w1[128];
        c84383w5.A00 = 0;
        c84383w5.A02 = new C84403w7(c84383w5, c84383w5);
        c84383w5.A01 = c84363w3;
        this.A0B = c84383w5;
        this.A0C = new C84353w2(c84363w3);
    }

    public static int A00(Object obj) {
        C84343w1 c84343w1 = ((C84293vw) obj).A03;
        if (c84343w1 != null) {
            return (int) (c84343w1.A00 + 0.5f);
        }
        return 0;
    }

    public static C84343w1 A01(C84333w0 c84333w0) {
        if (c84333w0.A01 + 1 >= c84333w0.A00) {
            c84333w0.A03();
        }
        C84343w1 c84343w1A02 = c84333w0.A02(C0RG.A0C);
        int i = c84333w0.A03 + 1;
        c84333w0.A03 = i;
        c84333w0.A01++;
        c84343w1A02.A01 = i;
        c84333w0.A0F.A03[i] = c84343w1A02;
        return c84343w1A02;
    }

    private C84343w1 A02(Integer num) {
        Object obj;
        C84373w4 c84373w4 = (C84373w4) this.A0F.A02;
        int i = c84373w4.A00;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c84373w4.A01;
            obj = objArr[i2];
            objArr[i2] = null;
            c84373w4.A00 = i2;
        } else {
            obj = null;
        }
        C84343w1 c84343w1 = (C84343w1) obj;
        if (c84343w1 == null) {
            c84343w1 = new C84343w1(num);
        } else {
            c84343w1.A00();
        }
        c84343w1.A06 = num;
        int i3 = this.A09;
        int i4 = this.A08;
        if (i3 >= i4) {
            int i5 = i4 * 2;
            this.A08 = i5;
            this.A0D = (C84343w1[]) Arrays.copyOf(this.A0D, i5);
        }
        C84343w1[] c84343w1Arr = this.A0D;
        int i6 = this.A09;
        this.A09 = i6 + 1;
        c84343w1Arr[i6] = c84343w1;
        return c84343w1;
    }

    private void A03() {
        int i = this.A0A * 2;
        this.A0A = i;
        this.A06 = (C84353w2[]) Arrays.copyOf(this.A06, i);
        C84363w3 c84363w3 = this.A0F;
        c84363w3.A03 = (C84343w1[]) Arrays.copyOf(c84363w3.A03, this.A0A);
        int i2 = this.A0A;
        this.A0E = new boolean[i2];
        this.A00 = i2;
        this.A07 = i2;
    }

    private void A04() {
        for (int i = 0; i < this.A02; i++) {
            C84353w2[] c84353w2Arr = this.A06;
            C84353w2 c84353w2 = c84353w2Arr[i];
            if (c84353w2 != null) {
                C84373w4 c84373w4 = (C84373w4) this.A0F.A00;
                int i2 = c84373w4.A00;
                Object[] objArr = c84373w4.A01;
                if (i2 < 256) {
                    objArr[i2] = c84353w2;
                    c84373w4.A00 = i2 + 1;
                }
            }
            c84353w2Arr[i] = null;
        }
    }

    private void A05(C84353w2 c84353w2) {
        int i;
        int i2;
        if (c84353w2.A04) {
            c84353w2.A02.A04(this, c84353w2.A00);
        } else {
            C84353w2[] c84353w2Arr = this.A06;
            int i3 = this.A02;
            c84353w2Arr[i3] = c84353w2;
            C84343w1 c84343w1 = c84353w2.A02;
            c84343w1.A03 = i3;
            this.A02 = i3 + 1;
            c84343w1.A03(c84353w2, this);
        }
        if (this.A04) {
            int i4 = 0;
            while (i4 < this.A02) {
                if (this.A06[i4] == null) {
                    System.out.println("WTF");
                }
                C84353w2[] c84353w2Arr2 = this.A06;
                C84353w2 c84353w22 = c84353w2Arr2[i4];
                if (c84353w22 != null && c84353w22.A04) {
                    C84353w2 c84353w23 = c84353w2Arr2[i4];
                    c84353w23.A02.A04(this, c84353w23.A00);
                    C84373w4 c84373w4 = (C84373w4) this.A0F.A00;
                    int i5 = c84373w4.A00;
                    Object[] objArr = c84373w4.A01;
                    if (i5 < 256) {
                        objArr[i5] = c84353w23;
                        c84373w4.A00 = i5 + 1;
                    }
                    c84353w2Arr2[i4] = null;
                    int i6 = i4 + 1;
                    int i7 = i6;
                    while (true) {
                        i = i6;
                        i6 = i7;
                        i2 = this.A02;
                        if (i7 >= i2) {
                            break;
                        }
                        int i8 = i7 - 1;
                        c84353w2Arr2[i8] = c84353w2Arr2[i7];
                        if (c84353w2Arr2[i8].A02.A03 == i7) {
                            int i9 = i7 - 1;
                            c84353w2Arr2[i9].A02.A03 = i9;
                        }
                        i7++;
                    }
                    if (i < i2) {
                        c84353w2Arr2[i] = null;
                    }
                    this.A02 = i2 - 1;
                    i4--;
                }
                i4++;
            }
            this.A04 = false;
        }
    }

    private void A06(InterfaceC93204Yg interfaceC93204Yg) {
        C84343w1 c84343w1A00;
        C84393w6 c84393w6;
        int i;
        for (int i2 = 0; i2 < this.A01; i2++) {
            this.A0E[i2] = false;
        }
        int i3 = 0;
        while (true) {
            i3++;
            if (i3 >= this.A01 * 2) {
                return;
            }
            C84353w2 c84353w2 = (C84353w2) interfaceC93204Yg;
            C84343w1 c84343w1 = c84353w2.A02;
            if (c84343w1 != null) {
                this.A0E[c84343w1.A01] = true;
            }
            boolean[] zArr = this.A0E;
            if (c84353w2 instanceof C84383w5) {
                C84383w5 c84383w5 = (C84383w5) c84353w2;
                int i4 = -1;
                for (int i5 = 0; i5 < c84383w5.A00; i5++) {
                    C84343w1[] c84343w1Arr = c84383w5.A03;
                    C84343w1 c84343w12 = c84343w1Arr[i5];
                    if (!zArr[c84343w12.A01]) {
                        c84383w5.A02.A01 = c84343w12;
                        if (i4 == -1) {
                            int i6 = 8;
                            do {
                                float f = c84343w12.A09[i6];
                                if (f > 0.0f) {
                                    break;
                                }
                                if (f < 0.0f) {
                                    i4 = i5;
                                    break;
                                }
                                i6--;
                            } while (i6 >= 0);
                        } else {
                            C84343w1 c84343w13 = c84343w1Arr[i4];
                            int i7 = 8;
                            while (true) {
                                float f2 = c84343w13.A09[i7];
                                float f3 = c84343w12.A09[i7];
                                if (f3 == f2) {
                                    i7--;
                                    if (i7 >= 0) {
                                    }
                                } else if (f3 < f2) {
                                }
                            }
                        }
                    }
                }
                if (i4 == -1) {
                    return;
                } else {
                    c84343w1A00 = c84383w5.A03[i4];
                }
            } else {
                c84343w1A00 = C84353w2.A00(c84353w2, null, zArr);
            }
            if (c84343w1A00 == null) {
                return;
            }
            int i8 = c84343w1A00.A01;
            if (zArr[i8]) {
                return;
            }
            zArr[i8] = true;
            float f4 = Float.MAX_VALUE;
            int i9 = -1;
            for (int i10 = 0; i10 < this.A02; i10++) {
                C84353w2 c84353w22 = this.A06[i10];
                if (c84353w22.A02.A06 != C0RG.A00 && !c84353w22.A04 && (i = (c84393w6 = (C84393w6) c84353w22.A01).A01) != -1) {
                    int i11 = 0;
                    while (true) {
                        if (i == -1 || i11 >= c84393w6.A00) {
                            break;
                        }
                        if (c84393w6.A03[i] == i8) {
                            float fAVt = c84353w22.A01.AVt(c84343w1A00);
                            if (fAVt < 0.0f) {
                                float f5 = (-c84353w22.A00) / fAVt;
                                if (f5 < f4) {
                                    i9 = i10;
                                    f4 = f5;
                                }
                            }
                        } else {
                            i = c84393w6.A04[i];
                            i11++;
                        }
                    }
                }
            }
            if (i9 > -1) {
                C84353w2 c84353w23 = this.A06[i9];
                c84353w23.A02.A03 = -1;
                c84353w23.A05(c84343w1A00);
                C84343w1 c84343w14 = c84353w23.A02;
                c84343w14.A03 = i9;
                c84343w14.A03(c84353w23, this);
            }
        }
    }

    private C84343w1 A08(int i) {
        if (this.A01 + 1 >= this.A00) {
            A03();
        }
        C84343w1 c84343w1A02 = A02(C0RG.A0N);
        int i2 = this.A03 + 1;
        this.A03 = i2;
        this.A01++;
        c84343w1A02.A01 = i2;
        c84343w1A02.A04 = i;
        this.A0F.A03[i2] = c84343w1A02;
        C84353w2 c84353w2 = (C84353w2) this.A0B;
        if (c84353w2 instanceof C84383w5) {
            C84383w5 c84383w5 = (C84383w5) c84353w2;
            c84383w5.A02.A01 = c84343w1A02;
            float[] fArr = c84343w1A02.A09;
            Arrays.fill(fArr, 0.0f);
            fArr[c84343w1A02.A04] = 1.0f;
            C84383w5.A01(c84383w5, c84343w1A02);
            return c84343w1A02;
        }
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        c84353w2.A01.Cjt(c84343w1A02, f);
        return c84343w1A02;
    }

    public C84353w2 A07() {
        Object obj;
        C84363w3 c84363w3 = this.A0F;
        C84373w4 c84373w4 = (C84373w4) c84363w3.A00;
        int i = c84373w4.A00;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c84373w4.A01;
            obj = objArr[i2];
            objArr[i2] = null;
            c84373w4.A00 = i2;
        } else {
            obj = null;
        }
        C84353w2 c84353w2 = (C84353w2) obj;
        if (c84353w2 == null) {
            c84353w2 = new C84353w2(c84363w3);
            A0G++;
        } else {
            c84353w2.A02 = null;
            c84353w2.A01.clear();
            c84353w2.A00 = 0.0f;
            c84353w2.A04 = false;
        }
        C84343w1.A0C++;
        return c84353w2;
    }

    public C84343w1 A09(Object obj) {
        C84343w1 c84343w1 = null;
        if (obj != null) {
            if (this.A01 + 1 >= this.A00) {
                A03();
            }
            if (obj instanceof C84293vw) {
                C84293vw c84293vw = (C84293vw) obj;
                c84343w1 = c84293vw.A03;
                if (c84343w1 == null) {
                    c84293vw.A04();
                    c84343w1 = c84293vw.A03;
                }
                int i = c84343w1.A01;
                if (i == -1) {
                    int i2 = this.A03 + 1;
                    this.A03 = i2;
                    this.A01++;
                    c84343w1.A01 = i2;
                    c84343w1.A06 = C0RG.A00;
                    this.A0F.A03[i2] = c84343w1;
                } else if (i > this.A03 || this.A0F.A03[i] == null) {
                    c84343w1.A00();
                    int i22 = this.A03 + 1;
                    this.A03 = i22;
                    this.A01++;
                    c84343w1.A01 = i22;
                    c84343w1.A06 = C0RG.A00;
                    this.A0F.A03[i22] = c84343w1;
                }
            }
        }
        return c84343w1;
    }

    public void A0A() {
        InterfaceC93204Yg interfaceC93204Yg = this.A0B;
        if (!interfaceC93204Yg.isEmpty()) {
            if (this.A05) {
                for (int i = 0; i < this.A02; i++) {
                    if (this.A06[i].A04) {
                    }
                }
            }
            int i2 = 0;
            while (true) {
                if (i2 >= this.A02) {
                    break;
                }
                C84353w2[] c84353w2Arr = this.A06;
                Integer num = c84353w2Arr[i2].A02.A06;
                Integer num2 = C0RG.A00;
                if (num != num2 && c84353w2Arr[i2].A00 < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    do {
                        i3++;
                        float f = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        for (int i7 = 0; i7 < this.A02; i7++) {
                            C84353w2 c84353w2 = this.A06[i7];
                            if (c84353w2.A02.A06 != num2 && !c84353w2.A04 && c84353w2.A00 < 0.0f) {
                                int i8 = ((C84393w6) c84353w2.A01).A00;
                                for (int i9 = 0; i9 < i8; i9++) {
                                    InterfaceC93414Zb interfaceC93414Zb = c84353w2.A01;
                                    C84343w1 c84343w1BMr = interfaceC93414Zb.BMr(i9);
                                    float fAVt = interfaceC93414Zb.AVt(c84343w1BMr);
                                    if (fAVt > 0.0f) {
                                        int i10 = 0;
                                        do {
                                            float f2 = c84343w1BMr.A0A[i10] / fAVt;
                                            if ((f2 < f && i10 == i6) || i10 > i6) {
                                                i5 = c84343w1BMr.A01;
                                                i6 = i10;
                                                i4 = i7;
                                                f = f2;
                                            }
                                            i10++;
                                        } while (i10 < 9);
                                    }
                                }
                            }
                        }
                        if (i4 != -1) {
                            C84353w2 c84353w22 = this.A06[i4];
                            c84353w22.A02.A03 = -1;
                            c84353w22.A05(this.A0F.A03[i5]);
                            C84343w1 c84343w1 = c84353w22.A02;
                            c84343w1.A03 = i4;
                            c84343w1.A03(c84353w22, this);
                        } else {
                            z = true;
                        }
                        if (i3 > this.A01 / 2) {
                            break;
                        }
                    } while (!z);
                } else {
                    i2++;
                }
            }
            A06(interfaceC93204Yg);
            for (int i11 = 0; i11 < this.A02; i11++) {
                C84353w2 c84353w23 = this.A06[i11];
                c84353w23.A02.A00 = c84353w23.A00;
            }
            return;
        }
        for (int i12 = 0; i12 < this.A02; i12++) {
            C84353w2 c84353w24 = this.A06[i12];
            c84353w24.A02.A00 = c84353w24.A00;
        }
    }

    public void A0B() {
        C84363w3 c84363w3;
        C84343w1[] c84343w1Arr;
        C84353w2 c84353w2;
        int i = 0;
        while (true) {
            c84363w3 = this.A0F;
            c84343w1Arr = c84363w3.A03;
            if (i >= c84343w1Arr.length) {
                break;
            }
            C84343w1 c84343w1 = c84343w1Arr[i];
            if (c84343w1 != null) {
                c84343w1.A00();
            }
            i++;
        }
        C4YZ c4yz = c84363w3.A02;
        C84343w1[] c84343w1Arr2 = this.A0D;
        int i2 = this.A09;
        C84373w4 c84373w4 = (C84373w4) c4yz;
        int length = c84343w1Arr2.length;
        if (i2 > length) {
            i2 = length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            C84343w1 c84343w12 = c84343w1Arr2[i3];
            int i4 = c84373w4.A00;
            Object[] objArr = c84373w4.A01;
            if (i4 < 256) {
                objArr[i4] = c84343w12;
                c84373w4.A00 = i4 + 1;
            }
        }
        this.A09 = 0;
        Arrays.fill(c84343w1Arr, (Object) null);
        this.A03 = 0;
        C84353w2 c84353w22 = (C84353w2) this.A0B;
        if (c84353w22 instanceof C84383w5) {
            C84383w5 c84383w5 = (C84383w5) c84353w22;
            c84383w5.A00 = 0;
            c84353w2 = c84383w5;
        } else {
            c84353w22.A01.clear();
            c84353w22.A02 = null;
            c84353w2 = c84353w22;
        }
        c84353w2.A00 = 0.0f;
        this.A01 = 1;
        for (int i5 = 0; i5 < this.A02; i5++) {
        }
        A04();
        this.A02 = 0;
        this.A0C = new C84353w2(c84363w3);
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x0160 A[PHI: r7
      0x0160: PHI (r7v4 X.3w1) = (r7v3 X.3w1), (r7v6 X.3w1) binds: [B:214:0x0101, B:216:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:277:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C(C84353w2 c84353w2) {
        C84393w6 c84393w6;
        boolean z;
        C84343w1 c84343w1;
        C84343w1 c84343w1A00;
        boolean z2 = true;
        if (this.A02 + 1 >= this.A07 || this.A01 + 1 >= this.A00) {
            A03();
        }
        if (!c84353w2.A04) {
            if (this.A06.length != 0) {
                while (true) {
                    InterfaceC93414Zb interfaceC93414Zb = c84353w2.A01;
                    c84393w6 = (C84393w6) interfaceC93414Zb;
                    int i = c84393w6.A00;
                    for (int i2 = 0; i2 < i; i2++) {
                        C84343w1 c84343w1BMr = interfaceC93414Zb.BMr(i2);
                        if (c84343w1BMr.A03 != -1 || c84343w1BMr.A08) {
                            c84353w2.A03.add(c84343w1BMr);
                        }
                    }
                    ArrayList arrayList = c84353w2.A03;
                    int size = arrayList.size();
                    if (size <= 0) {
                        break;
                    }
                    int i3 = 0;
                    do {
                        C84343w1 c84343w12 = (C84343w1) arrayList.get(i3);
                        if (c84343w12.A08) {
                            c84353w2.A04(this, c84343w12, true);
                        } else {
                            c84353w2.A03(this.A06[c84343w12.A03], this, true);
                        }
                        i3++;
                    } while (i3 < size);
                    arrayList.clear();
                }
                if (c84353w2.A02 != null && c84393w6.A00 == 0) {
                    c84353w2.A04 = true;
                    this.A04 = true;
                }
            }
            if (c84353w2.isEmpty()) {
                return;
            }
            float f = c84353w2.A00;
            float f2 = 0.0f;
            if (f < 0.0f) {
                c84353w2.A00 = f * (-1.0f);
                C84393w6 c84393w62 = (C84393w6) c84353w2.A01;
                int i4 = c84393w62.A01;
                for (int i5 = 0; i4 != -1 && i5 < c84393w62.A00; i5++) {
                    float[] fArr = c84393w62.A02;
                    fArr[i4] = fArr[i4] * (-1.0f);
                    i4 = c84393w62.A04[i4];
                }
            }
            InterfaceC93414Zb interfaceC93414Zb2 = c84353w2.A01;
            C84393w6 c84393w63 = (C84393w6) interfaceC93414Zb2;
            int i6 = c84393w63.A00;
            C84343w1 c84343w13 = null;
            C84343w1 c84343w14 = null;
            boolean z3 = false;
            boolean z4 = false;
            float f3 = 0.0f;
            for (int i7 = 0; i7 < i6; i7++) {
                float fBMs = interfaceC93414Zb2.BMs(i7);
                C84343w1 c84343w1BMr2 = interfaceC93414Zb2.BMr(i7);
                if (c84343w1BMr2.A06 == C0RG.A00) {
                    if (c84343w13 == null || f2 > fBMs) {
                        z3 = c84343w1BMr2.A05 <= 1;
                        f2 = fBMs;
                        c84343w13 = c84343w1BMr2;
                    } else if (!z3 && c84343w1BMr2.A05 <= 1) {
                        f2 = fBMs;
                        c84343w13 = c84343w1BMr2;
                        z3 = true;
                    }
                } else if (c84343w13 == null && fBMs < 0.0f) {
                    if (c84343w14 == null || f3 > fBMs) {
                        z4 = c84343w1BMr2.A05 <= 1;
                        f3 = fBMs;
                        c84343w14 = c84343w1BMr2;
                    } else if (!z4 && c84343w1BMr2.A05 <= 1) {
                        f3 = fBMs;
                        c84343w14 = c84343w1BMr2;
                        z4 = true;
                    }
                }
            }
            if (c84343w13 == null) {
                c84343w13 = c84343w14;
                if (c84343w14 == null) {
                    z = true;
                } else {
                    c84353w2.A05(c84343w13);
                    z = false;
                }
                if (c84393w63.A00 == 0) {
                    c84353w2.A04 = true;
                }
                if (z) {
                    if (this.A01 + 1 >= this.A00) {
                        A03();
                    }
                    C84343w1 c84343w1A02 = A02(C0RG.A0C);
                    int i8 = this.A03 + 1;
                    this.A03 = i8;
                    this.A01++;
                    c84343w1A02.A01 = i8;
                    C84363w3 c84363w3 = this.A0F;
                    c84363w3.A03[i8] = c84343w1A02;
                    c84353w2.A02 = c84343w1A02;
                    int i9 = this.A02;
                    A05(c84353w2);
                    if (this.A02 == i9 + 1) {
                        C84353w2 c84353w22 = (C84353w2) this.A0C;
                        c84353w22.A02 = null;
                        InterfaceC93414Zb interfaceC93414Zb3 = c84353w22.A01;
                        interfaceC93414Zb3.clear();
                        for (int i10 = 0; i10 < c84393w63.A00; i10++) {
                            interfaceC93414Zb3.A4u(interfaceC93414Zb2.BMr(i10), interfaceC93414Zb2.BMs(i10), true);
                        }
                        A06(this.A0C);
                        if (c84343w1A02.A03 == -1) {
                            if (c84353w2.A02 == c84343w1A02 && (c84343w1A00 = C84353w2.A00(c84353w2, c84343w1A02, null)) != null) {
                                c84353w2.A05(c84343w1A00);
                            }
                            if (!c84353w2.A04) {
                                c84353w2.A02.A03(c84353w2, this);
                            }
                            C84373w4 c84373w4 = (C84373w4) c84363w3.A00;
                            int i11 = c84373w4.A00;
                            Object[] objArr = c84373w4.A01;
                            if (i11 < 256) {
                                objArr[i11] = c84353w2;
                                c84373w4.A00 = i11 + 1;
                            }
                            this.A02--;
                        }
                    }
                    c84343w1 = c84353w2.A02;
                    if (c84343w1 != null) {
                    }
                } else {
                    z2 = false;
                    c84343w1 = c84353w2.A02;
                    if (c84343w1 != null) {
                        return;
                    }
                    if ((c84343w1.A06 != C0RG.A00 && c84353w2.A00 < 0.0f) || z2) {
                        return;
                    }
                }
            }
        }
        A05(c84353w2);
    }

    public void A0D(C84343w1 c84343w1, int i) {
        InterfaceC93414Zb interfaceC93414Zb;
        float f;
        int i2 = c84343w1.A03;
        if (i2 == -1) {
            c84343w1.A04(this, i);
            for (int i3 = 0; i3 < this.A03 + 1; i3++) {
            }
            return;
        }
        C84353w2 c84353w2 = this.A06[i2];
        if (!c84353w2.A04) {
            if (((C84393w6) c84353w2.A01).A00 != 0) {
                C84353w2 c84353w2A07 = A07();
                if (i < 0) {
                    c84353w2A07.A00 = -i;
                    interfaceC93414Zb = c84353w2A07.A01;
                    f = 1.0f;
                } else {
                    c84353w2A07.A00 = i;
                    interfaceC93414Zb = c84353w2A07.A01;
                    f = -1.0f;
                }
                interfaceC93414Zb.Cjt(c84343w1, f);
                A0C(c84353w2A07);
                return;
            }
            c84353w2.A04 = true;
        }
        c84353w2.A00 = i;
    }

    public void A0E(C84343w1 c84343w1, C84343w1 c84343w12, int i, int i2) {
        if (i2 == 8 && c84343w12.A08 && c84343w1.A03 == -1) {
            c84343w1.A04(this, c84343w12.A00 + i);
            return;
        }
        C84353w2 c84353w2A07 = A07();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            }
            c84353w2A07.A00 = i;
        }
        InterfaceC93414Zb interfaceC93414Zb = c84353w2A07.A01;
        if (z) {
            interfaceC93414Zb.Cjt(c84343w1, 1.0f);
            interfaceC93414Zb.Cjt(c84343w12, -1.0f);
        } else {
            interfaceC93414Zb.Cjt(c84343w1, -1.0f);
            interfaceC93414Zb.Cjt(c84343w12, 1.0f);
        }
        if (i2 != 8) {
            interfaceC93414Zb.Cjt(A08(i2), 1.0f);
            interfaceC93414Zb.Cjt(A08(i2), -1.0f);
        }
        A0C(c84353w2A07);
    }

    public void A0F(C84343w1 c84343w1, C84343w1 c84343w12, int i, int i2) {
        C84353w2 c84353w2A07 = A07();
        C84343w1 c84343w1A01 = A01(this);
        c84343w1A01.A04 = 0;
        c84353w2A07.A06(c84343w1, c84343w12, c84343w1A01, i);
        if (i2 != 8) {
            c84353w2A07.A01.Cjt(A08(i2), (int) (r2.AVt(c84343w1A01) * (-1.0f)));
        }
        A0C(c84353w2A07);
    }

    public void A0G(C84343w1 c84343w1, C84343w1 c84343w12, int i, int i2) {
        C84353w2 c84353w2A07 = A07();
        C84343w1 c84343w1A01 = A01(this);
        c84343w1A01.A04 = 0;
        c84353w2A07.A07(c84343w1, c84343w12, c84343w1A01, i);
        if (i2 != 8) {
            c84353w2A07.A01.Cjt(A08(i2), (int) (r2.AVt(c84343w1A01) * (-1.0f)));
        }
        A0C(c84353w2A07);
    }

    public void A0H(C84343w1 c84343w1, C84343w1 c84343w12, C84343w1 c84343w13, C84343w1 c84343w14, float f, int i, int i2, int i3) {
        InterfaceC93414Zb interfaceC93414Zb;
        float f2;
        int i4;
        C84353w2 c84353w2A07 = A07();
        if (c84343w12 == c84343w13) {
            interfaceC93414Zb = c84353w2A07.A01;
            interfaceC93414Zb.Cjt(c84343w1, 1.0f);
            interfaceC93414Zb.Cjt(c84343w14, 1.0f);
            interfaceC93414Zb.Cjt(c84343w12, -2.0f);
        } else {
            if (f == 0.5f) {
                interfaceC93414Zb = c84353w2A07.A01;
                interfaceC93414Zb.Cjt(c84343w1, 1.0f);
                interfaceC93414Zb.Cjt(c84343w12, -1.0f);
                interfaceC93414Zb.Cjt(c84343w13, -1.0f);
                interfaceC93414Zb.Cjt(c84343w14, 1.0f);
                if (i > 0 || i2 > 0) {
                    i4 = (-i) + i2;
                    f2 = i4;
                }
            } else if (f <= 0.0f) {
                interfaceC93414Zb = c84353w2A07.A01;
                interfaceC93414Zb.Cjt(c84343w1, -1.0f);
                interfaceC93414Zb.Cjt(c84343w12, 1.0f);
                f2 = i;
            } else {
                interfaceC93414Zb = c84353w2A07.A01;
                if (f >= 1.0f) {
                    interfaceC93414Zb.Cjt(c84343w14, -1.0f);
                    interfaceC93414Zb.Cjt(c84343w13, 1.0f);
                    i4 = -i2;
                    f2 = i4;
                } else {
                    float f3 = 1.0f - f;
                    interfaceC93414Zb.Cjt(c84343w1, f3 * 1.0f);
                    interfaceC93414Zb.Cjt(c84343w12, f3 * (-1.0f));
                    interfaceC93414Zb.Cjt(c84343w13, (-1.0f) * f);
                    interfaceC93414Zb.Cjt(c84343w14, f * 1.0f);
                    if (i > 0 || i2 > 0) {
                        f2 = ((-i) * f3) + (i2 * f);
                    }
                }
            }
            c84353w2A07.A00 = f2;
        }
        if (i3 != 8) {
            interfaceC93414Zb.Cjt(A08(i3), 1.0f);
            interfaceC93414Zb.Cjt(A08(i3), -1.0f);
        }
        A0C(c84353w2A07);
    }
}
