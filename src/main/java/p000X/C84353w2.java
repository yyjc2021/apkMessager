package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;

/* renamed from: X.3w2 */
/* loaded from: classes3.dex */
public class C84353w2 implements InterfaceC93204Yg {
    public float A00;
    public InterfaceC93414Zb A01;
    public C84343w1 A02;
    public ArrayList A03;
    public boolean A04;

    public C84353w2(C84363w3 c84363w3) {
        this.A02 = null;
        this.A00 = 0.0f;
        this.A03 = new ArrayList();
        this.A04 = false;
        this.A01 = new C84393w6(this, c84363w3);
    }

    public static C84343w1 A00(C84353w2 c84353w2, C84343w1 c84343w1, boolean[] zArr) {
        Integer num;
        InterfaceC93414Zb interfaceC93414Zb = c84353w2.A01;
        int i = ((C84393w6) interfaceC93414Zb).A00;
        C84343w1 c84343w12 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            float fBMs = interfaceC93414Zb.BMs(i2);
            if (fBMs < 0.0f) {
                C84343w1 c84343w1BMr = interfaceC93414Zb.BMr(i2);
                if ((zArr == null || !zArr[c84343w1BMr.A01]) && c84343w1BMr != c84343w1 && (((num = c84343w1BMr.A06) == C0RG.A0C || num == C0RG.A0N) && fBMs < f)) {
                    f = fBMs;
                    c84343w12 = c84343w1BMr;
                }
            }
        }
        return c84343w12;
    }

    public void A03(C84353w2 c84353w2, C84333w0 c84333w0, boolean z) {
        if (!(this instanceof C84383w5)) {
            C84393w6 c84393w6 = (C84393w6) this.A01;
            C84343w1 c84343w1 = c84353w2.A02;
            float fAVt = c84393w6.AVt(c84343w1);
            c84393w6.Cnt(c84343w1, z);
            InterfaceC93414Zb interfaceC93414Zb = c84353w2.A01;
            int i = ((C84393w6) interfaceC93414Zb).A00;
            for (int i2 = 0; i2 < i; i2++) {
                C84343w1 c84343w1BMr = interfaceC93414Zb.BMr(i2);
                c84393w6.A4u(c84343w1BMr, interfaceC93414Zb.AVt(c84343w1BMr) * fAVt, z);
            }
            this.A00 += c84353w2.A00 * fAVt;
            if (z) {
                c84353w2.A02.A02(this);
            }
            if (this.A02 == null || c84393w6.A00 != 0) {
                return;
            }
            this.A04 = true;
            c84333w0.A04 = true;
            return;
        }
        C84383w5 c84383w5 = (C84383w5) this;
        C84343w1 c84343w12 = c84353w2.A02;
        if (c84343w12 != null) {
            InterfaceC93414Zb interfaceC93414Zb2 = c84353w2.A01;
            int i3 = ((C84393w6) interfaceC93414Zb2).A00;
            for (int i4 = 0; i4 < i3; i4++) {
                C84343w1 c84343w1BMr2 = interfaceC93414Zb2.BMr(i4);
                float fBMs = interfaceC93414Zb2.BMs(i4);
                C84403w7 c84403w7 = c84383w5.A02;
                c84403w7.A01 = c84343w1BMr2;
                boolean z2 = true;
                int i5 = 0;
                if (c84343w1BMr2.A07) {
                    do {
                        float[] fArr = c84343w1BMr2.A09;
                        float f = fArr[i5] + (c84343w12.A09[i5] * fBMs);
                        fArr[i5] = f;
                        if (Math.abs(f) < 1.0E-4f) {
                            fArr[i5] = 0.0f;
                        } else {
                            z2 = false;
                        }
                        i5++;
                    } while (i5 < 9);
                    if (z2) {
                        C84383w5.A02(c84403w7.A02, c84343w1BMr2);
                    }
                } else {
                    do {
                        float f2 = c84343w12.A09[i5];
                        if (f2 != 0.0f) {
                            float f3 = f2 * fBMs;
                            if (Math.abs(f3) < 1.0E-4f) {
                                f3 = 0.0f;
                            }
                            c84343w1BMr2.A09[i5] = f3;
                        } else {
                            c84343w1BMr2.A09[i5] = 0.0f;
                        }
                        i5++;
                    } while (i5 < 9);
                    C84383w5.A01(c84383w5, c84343w1BMr2);
                }
                ((C84353w2) c84383w5).A00 += c84353w2.A00 * fBMs;
            }
            C84383w5.A02(c84383w5, c84343w12);
        }
    }

    public void A04(C84333w0 c84333w0, C84343w1 c84343w1, boolean z) {
        if (c84343w1.A08) {
            InterfaceC93414Zb interfaceC93414Zb = this.A01;
            this.A00 += c84343w1.A00 * interfaceC93414Zb.AVt(c84343w1);
            interfaceC93414Zb.Cnt(c84343w1, z);
            if (z) {
                c84343w1.A02(this);
            }
            if (((C84393w6) interfaceC93414Zb).A00 == 0) {
                this.A04 = true;
                c84333w0.A04 = true;
            }
        }
    }

    public void A05(C84343w1 c84343w1) {
        C84343w1 c84343w12 = this.A02;
        if (c84343w12 != null) {
            this.A01.Cjt(c84343w12, -1.0f);
            this.A02.A03 = -1;
            this.A02 = null;
        }
        InterfaceC93414Zb interfaceC93414Zb = this.A01;
        float fCnt = interfaceC93414Zb.Cnt(c84343w1, true) * (-1.0f);
        this.A02 = c84343w1;
        if (fCnt != 1.0f) {
            this.A00 /= fCnt;
            C84393w6 c84393w6 = (C84393w6) interfaceC93414Zb;
            int i = c84393w6.A01;
            for (int i2 = 0; i != -1 && i2 < c84393w6.A00; i2++) {
                float[] fArr = c84393w6.A02;
                fArr[i] = fArr[i] / fCnt;
                i = c84393w6.A04[i];
            }
        }
    }

    public void A06(C84343w1 c84343w1, C84343w1 c84343w12, C84343w1 c84343w13, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            }
            this.A00 = i;
        }
        InterfaceC93414Zb interfaceC93414Zb = this.A01;
        if (z) {
            interfaceC93414Zb.Cjt(c84343w1, 1.0f);
            interfaceC93414Zb.Cjt(c84343w12, -1.0f);
            interfaceC93414Zb.Cjt(c84343w13, -1.0f);
        } else {
            interfaceC93414Zb.Cjt(c84343w1, -1.0f);
            interfaceC93414Zb.Cjt(c84343w12, 1.0f);
            interfaceC93414Zb.Cjt(c84343w13, 1.0f);
        }
    }

    public void A07(C84343w1 c84343w1, C84343w1 c84343w12, C84343w1 c84343w13, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            }
            this.A00 = i;
        }
        InterfaceC93414Zb interfaceC93414Zb = this.A01;
        if (z) {
            interfaceC93414Zb.Cjt(c84343w1, 1.0f);
            interfaceC93414Zb.Cjt(c84343w12, -1.0f);
            interfaceC93414Zb.Cjt(c84343w13, 1.0f);
        } else {
            interfaceC93414Zb.Cjt(c84343w1, -1.0f);
            interfaceC93414Zb.Cjt(c84343w12, 1.0f);
            interfaceC93414Zb.Cjt(c84343w13, -1.0f);
        }
    }

    @Override // p000X.InterfaceC93204Yg
    public boolean isEmpty() {
        if (this instanceof C84383w5) {
            if (((C84383w5) this).A00 != 0) {
                return false;
            }
        } else if (this.A02 != null || this.A00 != 0.0f || ((C84393w6) this.A01).A00 != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        StringBuilder sbA0k;
        String str;
        StringBuilder sbA0n;
        C84343w1 c84343w1 = this.A02;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        if (c84343w1 == null) {
            sbA0k2.append("");
            sbA0k2.append(ConstantsKt.CAMERA_ID_FRONT);
        } else {
            sbA0k2.append("");
            sbA0k2.append(c84343w1);
        }
        String strA0Z = AbstractC10760Rg.A0Z(sbA0k2.toString(), " = ");
        float f = this.A00;
        if (f != 0.0f) {
            strA0Z = AbstractC10760Rg.A0U(strA0Z, f);
            z = true;
        } else {
            z = false;
        }
        InterfaceC93414Zb interfaceC93414Zb = this.A01;
        int i = ((C84393w6) interfaceC93414Zb).A00;
        for (int i2 = 0; i2 < i; i2++) {
            C84343w1 c84343w1BMr = interfaceC93414Zb.BMr(i2);
            if (c84343w1BMr != null) {
                float fBMs = interfaceC93414Zb.BMs(i2);
                if (fBMs != 0.0f) {
                    String string = c84343w1BMr.toString();
                    if (z) {
                        sbA0k = AnonymousClass001.A0k();
                        if (fBMs > 0.0f) {
                            sbA0k.append(strA0Z);
                            sbA0k.append(" + ");
                            strA0Z = AbstractC10760Rg.A0Z(strA0Z, " + ");
                            if (fBMs == 1.0f) {
                            }
                            strA0Z = C18P.A0n(strA0Z, string, sbA0n);
                            z = true;
                        } else {
                            sbA0k.append(strA0Z);
                            str = " - ";
                            strA0Z = AnonymousClass001.A0e(str, sbA0k);
                            fBMs *= -1.0f;
                            if (fBMs == 1.0f) {
                            }
                            strA0Z = C18P.A0n(strA0Z, string, sbA0n);
                            z = true;
                        }
                    } else {
                        if (fBMs < 0.0f) {
                            sbA0k = AnonymousClass001.A0n(strA0Z);
                            str = "- ";
                            strA0Z = AnonymousClass001.A0e(str, sbA0k);
                            fBMs *= -1.0f;
                        }
                        if (fBMs == 1.0f) {
                            sbA0n = AnonymousClass001.A0k();
                        } else {
                            sbA0n = AnonymousClass001.A0n(strA0Z);
                            sbA0n.append(fBMs);
                            strA0Z = " ";
                        }
                        strA0Z = C18P.A0n(strA0Z, string, sbA0n);
                        z = true;
                    }
                }
            }
        }
        return !z ? AbstractC10760Rg.A0Z(strA0Z, "0.0") : strA0Z;
    }

    public C84353w2() {
        this.A02 = null;
        this.A00 = 0.0f;
        this.A03 = AnonymousClass001.A0t();
        this.A04 = false;
    }
}
