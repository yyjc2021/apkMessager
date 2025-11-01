package p000X;

/* renamed from: X.5vj */
/* loaded from: classes4.dex */
public final class C125635vj extends C4OE {
    public int A00 = 0;
    public boolean A02 = true;
    public int A01 = 0;
    public boolean A03 = false;

    /* JADX WARN: Removed duplicated region for block: B:175:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x007f A[SYNTHETIC] */
    @Override // p000X.C91044Mv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0L(C84333w0 c84333w0, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        C84343w1 c84343w1;
        C84293vw c84293vw;
        C84353w2 c84353w2A07;
        C84293vw c84293vw2;
        C84343w1 c84343w12;
        int i2;
        C84293vw[] c84293vwArr = this.A0y;
        C84293vw c84293vw3 = this.A0e;
        c84293vwArr[0] = c84293vw3;
        C84293vw c84293vw4 = this.A0g;
        c84293vwArr[2] = c84293vw4;
        C84293vw c84293vw5 = this.A0f;
        c84293vwArr[1] = c84293vw5;
        C84293vw c84293vw6 = this.A0a;
        c84293vwArr[3] = c84293vw6;
        for (C84293vw c84293vw7 : c84293vwArr) {
            c84293vw7.A03 = c84333w0.A09(c84293vw7);
        }
        int i3 = this.A00;
        if (i3 < 0 || i3 >= 4) {
            return;
        }
        C84293vw c84293vw8 = c84293vwArr[i3];
        if (!this.A03) {
            A0Y();
        }
        if (this.A03) {
            this.A03 = false;
            int i4 = this.A00;
            if (i4 == 0 || i4 == 1) {
                c84333w0.A0D(c84293vw3.A03, this.A0V);
                c84343w12 = c84293vw5.A03;
                i2 = this.A0V;
            } else {
                if (i4 != 2 && i4 != 3) {
                    return;
                }
                c84333w0.A0D(c84293vw4.A03, this.A0W);
                c84343w12 = c84293vw6.A03;
                i2 = this.A0W;
            }
            c84333w0.A0D(c84343w12, i2);
            return;
        }
        int i5 = 0;
        while (true) {
            if (i5 >= ((C4OE) this).A00) {
                z2 = false;
                break;
            }
            C91044Mv c91044Mv = ((C4OE) this).A01[i5];
            if (this.A02 || c91044Mv.A0P()) {
                int i6 = this.A00;
                if (i6 == 0 || i6 == 1) {
                    if (c91044Mv.A11[0] == C0RG.A0C && c91044Mv.A0e.A04 != null) {
                        c84293vw2 = c91044Mv.A0f;
                        if (c84293vw2.A04 == null) {
                            z2 = true;
                            break;
                        }
                    }
                } else if ((i6 == 2 || i6 == 3) && c91044Mv.A11[1] == C0RG.A0C && c91044Mv.A0g.A04 != null) {
                    c84293vw2 = c91044Mv.A0a;
                    if (c84293vw2.A04 == null) {
                    }
                }
            }
            i5++;
        }
        if (!c84293vw3.A06()) {
            z3 = c84293vw5.A06();
        }
        if (!c84293vw4.A06()) {
            z4 = c84293vw6.A06();
        }
        if (z2) {
            i = 4;
        } else {
            int i7 = this.A00;
            if (i7 == 0) {
                if (z3) {
                    i = 5;
                }
            } else if (i7 == 2) {
                if (!z4) {
                }
            } else if (i7 != 1) {
                if (i7 != 3 || !z4) {
                }
            }
        }
        for (int i8 = 0; i8 < ((C4OE) this).A00; i8++) {
            C91044Mv c91044Mv2 = ((C4OE) this).A01[i8];
            if (this.A02 || c91044Mv2.A0P()) {
                C84293vw[] c84293vwArr2 = c91044Mv2.A0y;
                C84343w1 c84343w1A09 = c84333w0.A09(c84293vwArr2[this.A00]);
                int i9 = this.A00;
                C84293vw c84293vw9 = c84293vwArr2[i9];
                c84293vw9.A03 = c84343w1A09;
                C84293vw c84293vw10 = c84293vw9.A04;
                int i10 = (c84293vw10 == null || c84293vw10.A07 != this) ? 0 : c84293vw9.A02;
                if (i9 == 0 || i9 == 2) {
                    C84343w1 c84343w13 = c84293vw8.A03;
                    int i11 = this.A01 - i10;
                    c84353w2A07 = c84333w0.A07();
                    C84343w1 c84343w1A01 = C84333w0.A01(c84333w0);
                    c84343w1A01.A04 = 0;
                    c84353w2A07.A07(c84343w13, c84343w1A09, c84343w1A01, i11);
                } else {
                    C84343w1 c84343w14 = c84293vw8.A03;
                    int i12 = this.A01 + i10;
                    c84353w2A07 = c84333w0.A07();
                    C84343w1 c84343w1A012 = C84333w0.A01(c84333w0);
                    c84343w1A012.A04 = 0;
                    c84353w2A07.A06(c84343w14, c84343w1A09, c84343w1A012, i12);
                }
                c84333w0.A0C(c84353w2A07);
                c84333w0.A0E(c84293vw8.A03, c84343w1A09, this.A01 + i10, i);
            }
        }
        int i13 = this.A00;
        if (i13 == 0) {
            c84333w0.A0E(c84293vw5.A03, c84293vw3.A03, 0, 8);
            c84333w0.A0E(c84293vw3.A03, this.A0h.A0f.A03, 0, 4);
            c84343w1 = c84293vw3.A03;
            c84293vw = this.A0h.A0e;
        } else if (i13 == 1) {
            c84333w0.A0E(c84293vw3.A03, c84293vw5.A03, 0, 8);
            c84333w0.A0E(c84293vw3.A03, this.A0h.A0e.A03, 0, 4);
            c84343w1 = c84293vw3.A03;
            c84293vw = this.A0h.A0f;
        } else if (i13 == 2) {
            c84333w0.A0E(c84293vw6.A03, c84293vw4.A03, 0, 8);
            c84333w0.A0E(c84293vw4.A03, this.A0h.A0a.A03, 0, 4);
            c84343w1 = c84293vw4.A03;
            c84293vw = this.A0h.A0g;
        } else {
            if (i13 != 3) {
                return;
            }
            c84333w0.A0E(c84293vw4.A03, c84293vw6.A03, 0, 8);
            c84333w0.A0E(c84293vw4.A03, this.A0h.A0g.A03, 0, 4);
            c84343w1 = c84293vw4.A03;
            c84293vw = this.A0h.A0a;
        }
        c84333w0.A0E(c84343w1, c84293vw.A03, 0, 0);
    }

    @Override // p000X.C91044Mv
    public boolean A0P() {
        return true;
    }

    @Override // p000X.C91044Mv
    public boolean A0T() {
        return this.A03;
    }

    @Override // p000X.C91044Mv
    public boolean A0U() {
        return this.A03;
    }

    public int A0X() {
        int i = this.A00;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    public boolean A0Y() {
        int i;
        Integer num;
        Integer num2;
        Integer num3;
        boolean zA0T;
        int i2 = 0;
        boolean z = true;
        while (true) {
            i = ((C4OE) this).A00;
            if (i2 >= i) {
                break;
            }
            C91044Mv c91044Mv = ((C4OE) this).A01[i2];
            if (this.A02 || c91044Mv.A0P()) {
                int i3 = this.A00;
                if (i3 == 0 || i3 == 1) {
                    zA0T = c91044Mv.A0T();
                } else if (i3 == 2 || i3 == 3) {
                    zA0T = c91044Mv.A0U();
                }
                if (!zA0T) {
                    z = false;
                }
            }
            i2++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i4 = 0; i4 < ((C4OE) this).A00; i4++) {
            C91044Mv c91044Mv2 = ((C4OE) this).A01[i4];
            if (this.A02 || c91044Mv2.A0P()) {
                if (!z2) {
                    int i5 = this.A00;
                    if (i5 == 0) {
                        num3 = C0RG.A01;
                    } else if (i5 == 1) {
                        num3 = C0RG.A0N;
                    } else if (i5 == 2) {
                        num3 = C0RG.A0C;
                    } else {
                        if (i5 == 3) {
                            num3 = C0RG.A0Y;
                        }
                        z2 = true;
                    }
                    iMax = c91044Mv2.A0A(num3).A01();
                    z2 = true;
                }
                int i6 = this.A00;
                if (i6 == 0) {
                    num2 = C0RG.A01;
                } else {
                    if (i6 == 1) {
                        num = C0RG.A0N;
                    } else if (i6 == 2) {
                        num2 = C0RG.A0C;
                    } else if (i6 == 3) {
                        num = C0RG.A0Y;
                    }
                    iMax = Math.max(iMax, c91044Mv2.A0A(num).A01());
                }
                iMax = Math.min(iMax, c91044Mv2.A0A(num2).A01());
            }
        }
        int i7 = iMax + this.A01;
        int i8 = this.A00;
        if (i8 == 0 || i8 == 1) {
            A0G(i7, i7);
        } else {
            A0H(i7, i7);
        }
        this.A03 = true;
        return true;
    }

    @Override // p000X.C91044Mv
    public String toString() {
        String strA0k = AbstractC10760Rg.A0k("[Barrier] ", this.A0n, " {");
        for (int i = 0; i < ((C4OE) this).A00; i++) {
            C91044Mv c91044Mv = ((C4OE) this).A01[i];
            if (i > 0) {
                strA0k = AbstractC10760Rg.A0Z(strA0k, ", ");
            }
            strA0k = AbstractC10760Rg.A0Z(strA0k, c91044Mv.A0n);
        }
        return AbstractC10760Rg.A0Z(strA0k, "}");
    }
}
