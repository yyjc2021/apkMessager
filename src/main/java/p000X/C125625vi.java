package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.5vi */
/* loaded from: classes4.dex */
public final class C125625vi extends C91044Mv {
    public int A01;
    public C84293vw A04;
    public boolean A05;
    public float A00 = -1.0f;
    public int A02 = -1;
    public int A03 = -1;

    public C125625vi() {
        C84293vw c84293vw = this.A0g;
        this.A04 = c84293vw;
        this.A01 = 0;
        ArrayList arrayList = this.A0o;
        arrayList.clear();
        arrayList.add(c84293vw);
        C84293vw[] c84293vwArr = this.A0y;
        int length = c84293vwArr.length;
        for (int i = 0; i < length; i++) {
            c84293vwArr[i] = c84293vw;
        }
    }

    @Override // p000X.C91044Mv
    public C84293vw A0A(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1 || iIntValue == 3) {
            if (this.A01 != 1) {
                return null;
            }
        } else if ((iIntValue != 2 && iIntValue != 4) || this.A01 != 0) {
            return null;
        }
        return this.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x001d  */
    @Override // p000X.C91044Mv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0L(C84333w0 c84333w0, boolean z) {
        boolean z2;
        C84343w1 c84343w1A09;
        C84343w1 c84343w1A092;
        C84343w1 c84343w1A093;
        C91044Mv c91044Mv = this.A0h;
        if (c91044Mv != null) {
            Integer num = C0RG.A01;
            Object objA0A = c91044Mv.A0A(num);
            Object objA0A2 = c91044Mv.A0A(C0RG.A0N);
            C91044Mv c91044Mv2 = this.A0h;
            if (c91044Mv2 != null) {
                z2 = c91044Mv2.A11[0] == num;
            }
            if (this.A01 == 0) {
                objA0A = c91044Mv.A0A(C0RG.A0C);
                objA0A2 = c91044Mv.A0A(C0RG.A0Y);
                C91044Mv c91044Mv3 = this.A0h;
                z2 = c91044Mv3 != null && c91044Mv3.A11[1] == num;
            }
            if (this.A05) {
                C84293vw c84293vw = this.A04;
                if (c84293vw.A06) {
                    C84343w1 c84343w1A094 = c84333w0.A09(c84293vw);
                    c84333w0.A0D(c84343w1A094, this.A04.A01());
                    if (this.A02 != -1) {
                        if (z2) {
                            c84343w1A093 = c84333w0.A09(objA0A2);
                            c84333w0.A0F(c84343w1A093, c84343w1A094, 0, 5);
                        }
                    } else if (this.A03 != -1 && z2) {
                        c84343w1A093 = c84333w0.A09(objA0A2);
                        c84333w0.A0F(c84343w1A094, c84333w0.A09(objA0A), 0, 5);
                        c84333w0.A0F(c84343w1A093, c84343w1A094, 0, 5);
                    }
                    this.A05 = false;
                    return;
                }
            }
            if (this.A02 != -1) {
                c84343w1A09 = c84333w0.A09(this.A04);
                c84333w0.A0E(c84343w1A09, c84333w0.A09(objA0A), this.A02, 8);
                if (!z2) {
                    return;
                } else {
                    c84343w1A092 = c84333w0.A09(objA0A2);
                }
            } else {
                if (this.A03 == -1) {
                    if (this.A00 != -1.0f) {
                        C84343w1 c84343w1A095 = c84333w0.A09(this.A04);
                        C84343w1 c84343w1A096 = c84333w0.A09(objA0A2);
                        float f = this.A00;
                        C84353w2 c84353w2A07 = c84333w0.A07();
                        InterfaceC93414Zb interfaceC93414Zb = c84353w2A07.A01;
                        interfaceC93414Zb.Cjt(c84343w1A095, -1.0f);
                        interfaceC93414Zb.Cjt(c84343w1A096, f);
                        c84333w0.A0C(c84353w2A07);
                        return;
                    }
                    return;
                }
                c84343w1A09 = c84333w0.A09(this.A04);
                c84343w1A092 = c84333w0.A09(objA0A2);
                c84333w0.A0E(c84343w1A09, c84343w1A092, -this.A03, 8);
                if (!z2) {
                    return;
                } else {
                    c84333w0.A0F(c84343w1A09, c84333w0.A09(objA0A), 0, 5);
                }
            }
            c84333w0.A0F(c84343w1A092, c84343w1A09, 0, 5);
        }
    }

    @Override // p000X.C91044Mv
    public void A0N(boolean z) {
        C91044Mv c91044Mv = this.A0h;
        if (c91044Mv != null) {
            int iA00 = C84333w0.A00(this.A04);
            if (this.A01 == 1) {
                this.A0V = iA00;
                this.A0W = 0;
                A0E(c91044Mv.A06());
                A0F(0);
                return;
            }
            this.A0V = 0;
            this.A0W = iA00;
            A0F(c91044Mv.A07());
            A0E(0);
        }
    }

    @Override // p000X.C91044Mv
    public boolean A0P() {
        return true;
    }

    @Override // p000X.C91044Mv
    public boolean A0T() {
        return this.A05;
    }

    @Override // p000X.C91044Mv
    public boolean A0U() {
        return this.A05;
    }

    @NeverInline
    public void A0W(int i) {
        if (this.A01 != i) {
            this.A01 = i;
            ArrayList arrayList = this.A0o;
            arrayList.clear();
            C84293vw c84293vw = i == 1 ? this.A0e : this.A0g;
            this.A04 = c84293vw;
            arrayList.add(c84293vw);
            C84293vw[] c84293vwArr = this.A0y;
            int length = c84293vwArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                c84293vwArr[i2] = c84293vw;
            }
        }
    }
}
