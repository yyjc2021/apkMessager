package p000X;

import java.util.ArrayList;

/* renamed from: X.4NZ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4NZ {
    /* JADX WARN: Removed duplicated region for block: B:106:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x042a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0178 A[PHI: r26
      0x0178: PHI (r26v1 boolean) = (r26v0 boolean), (r26v5 boolean) binds: [B:92:0x0170, B:94:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017e A[PHI: r25 r26
      0x017e: PHI (r25v3 boolean) = (r25v0 boolean), (r25v4 boolean) binds: [B:96:0x017c, B:94:0x0176] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r26v4 boolean) = (r26v1 boolean), (r26v5 boolean) binds: [B:96:0x017c, B:94:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C84333w0 c84333w0, C84273vu c84273vu, ArrayList arrayList, int i) {
        int i2;
        C84413w8[] c84413w8Arr;
        int i3;
        Integer num;
        int i4;
        C91044Mv c91044Mv;
        C84293vw c84293vw;
        C84343w1 c84343w1;
        C84343w1 c84343w12;
        int iA02;
        int i5;
        C91044Mv c91044Mv2;
        C84293vw c84293vw2;
        C84343w1 c84343w13;
        int size;
        C84343w1 c84343w14;
        C84343w1 c84343w15;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        if (i == 0) {
            i2 = c84273vu.A00;
            c84413w8Arr = c84273vu.A0J;
            i3 = 0;
        } else {
            i2 = c84273vu.A05;
            c84413w8Arr = c84273vu.A0K;
            i3 = 2;
        }
        for (int i12 = 0; i12 < i2; i12++) {
            C84413w8 c84413w8 = c84413w8Arr[i12];
            if (!c84413w8.A0F) {
                int i13 = c84413w8.A01;
                int i14 = i13 * 2;
                C91044Mv c91044Mv3 = c84413w8.A07;
                C91044Mv c91044Mv4 = c91044Mv3;
                while (true) {
                    c84413w8.A05++;
                    c91044Mv3.A10[i13] = null;
                    c91044Mv3.A0z[i13] = null;
                    if (c91044Mv3.A0R != 8) {
                        c84413w8.A04++;
                        Integer num2 = i13 == 0 ? c91044Mv3.A11[0] : c91044Mv3.A11[1];
                        Integer num3 = C0RG.A0C;
                        if (num2 != num3) {
                            c84413w8.A03 += i13 == 0 ? c91044Mv3.A07() : c91044Mv3.A06();
                        }
                        int i15 = c84413w8.A03;
                        C84293vw[] c84293vwArr = c91044Mv3.A0y;
                        int iA022 = c84293vwArr[i14].A02();
                        int i16 = i15 + iA022;
                        c84413w8.A03 = i16;
                        int iA023 = c84293vwArr[i14 + 1].A02();
                        c84413w8.A03 = i16 + iA023;
                        int i17 = c84413w8.A02 + iA022;
                        c84413w8.A02 = i17;
                        c84413w8.A02 = i17 + iA023;
                        if (c84413w8.A09 == null) {
                            c84413w8.A09 = c91044Mv3;
                        }
                        c84413w8.A0D = c91044Mv3;
                        if (c91044Mv3.A11[i13] == num3 && ((i11 = c91044Mv3.A0x[i13]) == 0 || i11 == 3 || i11 == 2)) {
                            c84413w8.A06++;
                            float f = c91044Mv3.A0v[i13];
                            if (f > 0.0f) {
                                c84413w8.A00 += f;
                            }
                            if (c91044Mv3.A0R != 8 && (i11 == 0 || i11 == 3)) {
                                if (f < 0.0f) {
                                    c84413w8.A0I = true;
                                } else {
                                    c84413w8.A0H = true;
                                }
                                ArrayList arrayList2 = c84413w8.A0E;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    c84413w8.A0E = arrayList2;
                                }
                                arrayList2.add(c91044Mv3);
                            }
                            if (c84413w8.A08 == null) {
                                c84413w8.A08 = c91044Mv3;
                            }
                            C91044Mv c91044Mv5 = c84413w8.A0C;
                            if (c91044Mv5 != null) {
                                c91044Mv5.A0z[i13] = c91044Mv3;
                            }
                            c84413w8.A0C = c91044Mv3;
                        }
                    }
                    if (c91044Mv4 != c91044Mv3) {
                        c91044Mv4.A10[i13] = c91044Mv3;
                    }
                    i10 = i14 + 1;
                    C84293vw c84293vw3 = c91044Mv3.A0y[i10].A04;
                    if (c84293vw3 == null) {
                        break;
                    }
                    C91044Mv c91044Mv6 = c84293vw3.A07;
                    C84293vw c84293vw4 = c91044Mv6.A0y[i14].A04;
                    if (c84293vw4 == null || c84293vw4.A07 != c91044Mv3) {
                        break;
                    }
                    c91044Mv4 = c91044Mv3;
                    c91044Mv3 = c91044Mv6;
                }
                C91044Mv c91044Mv7 = c84413w8.A09;
                if (c91044Mv7 != null) {
                    c84413w8.A03 -= c91044Mv7.A0y[i14].A02();
                }
                C91044Mv c91044Mv8 = c84413w8.A0D;
                if (c91044Mv8 != null) {
                    c84413w8.A03 -= c91044Mv8.A0y[i10].A02();
                }
                c84413w8.A0B = c91044Mv3;
                if (i13 == 0 && c84413w8.A0J) {
                    c84413w8.A0A = c91044Mv3;
                } else {
                    c84413w8.A0A = c91044Mv3;
                }
                c84413w8.A0G = c84413w8.A0H && c84413w8.A0I;
            }
            c84413w8.A0F = true;
            if (arrayList == null || arrayList.contains(c84413w8.A07)) {
                C91044Mv c91044Mv9 = c84413w8.A07;
                C91044Mv c91044Mv10 = c84413w8.A0B;
                C91044Mv c91044Mv11 = c84413w8.A09;
                C91044Mv c91044Mv12 = c84413w8.A0D;
                C91044Mv c91044Mv13 = c84413w8.A0A;
                float f2 = c84413w8.A00;
                boolean z = c84273vu.A11[i] == C0RG.A01;
                int i18 = i == 0 ? c91044Mv13.A0C : c91044Mv13.A0P;
                boolean z2 = true;
                if (i18 != 0) {
                    z2 = false;
                    boolean z3 = true;
                    if (i18 != 1) {
                        z3 = false;
                        boolean z4 = i18 == 2;
                        C91044Mv c91044Mv14 = c91044Mv9;
                        while (true) {
                            C84293vw c84293vw5 = c91044Mv14.A0y[i3];
                            int i19 = z4 ? 1 : 4;
                            int iA024 = c84293vw5.A02();
                            Integer num4 = c91044Mv14.A11[i];
                            num = C0RG.A0C;
                            if (num4 == num) {
                                boolean z5 = c91044Mv14.A0x[i] == 0;
                                C84293vw c84293vw6 = c84293vw5.A04;
                                if (c84293vw6 != null && c91044Mv14 != c91044Mv9) {
                                    iA024 += c84293vw6.A02();
                                }
                                if (z4 && c91044Mv14 != c91044Mv9 && c91044Mv14 != c91044Mv11) {
                                    i19 = 8;
                                }
                                C84293vw c84293vw7 = c84293vw5.A04;
                                if (c84293vw7 != null) {
                                    c84333w0.A0F(c84293vw5.A03, c84293vw7.A03, iA024, c91044Mv14 == c91044Mv11 ? 6 : 8);
                                    if (z5 && !z4) {
                                        i19 = 5;
                                    }
                                    if (c91044Mv14 == c91044Mv11 && z4) {
                                        i9 = 5;
                                        if (!c91044Mv14.A13[i]) {
                                        }
                                        c84333w0.A0E(c84293vw5.A03, c84293vw5.A04.A03, iA024, i9);
                                    } else {
                                        i9 = i19;
                                        c84333w0.A0E(c84293vw5.A03, c84293vw5.A04.A03, iA024, i9);
                                    }
                                }
                                if (z) {
                                    if (c91044Mv14.A0R == 8 || c91044Mv14.A11[i] != num) {
                                        i8 = 0;
                                    } else {
                                        C84293vw[] c84293vwArr2 = c91044Mv14.A0y;
                                        i8 = 0;
                                        c84333w0.A0F(c84293vwArr2[i3 + 1].A03, c84293vwArr2[i3].A03, 0, 5);
                                    }
                                    c84333w0.A0F(c91044Mv14.A0y[i3].A03, c84273vu.A0y[i3].A03, i8, 8);
                                }
                                i4 = i3 + 1;
                                C84293vw c84293vw8 = c91044Mv14.A0y[i4].A04;
                                if (c84293vw8 == null) {
                                    break;
                                }
                                C91044Mv c91044Mv15 = c84293vw8.A07;
                                C84293vw c84293vw9 = c91044Mv15.A0y[i3].A04;
                                if (c84293vw9 == null || c84293vw9.A07 != c91044Mv14) {
                                    break;
                                } else {
                                    c91044Mv14 = c91044Mv15;
                                }
                            }
                        }
                        C84343w1 c84343w16 = null;
                        if (c91044Mv12 != null) {
                            C84293vw[] c84293vwArr3 = c91044Mv10.A0y;
                            if (c84293vwArr3[i4].A04 != null) {
                                C84293vw c84293vw10 = c91044Mv12.A0y[i4];
                                if (c91044Mv12.A11[i] != num || c91044Mv12.A0x[i] != 0) {
                                    if (z4) {
                                        C84293vw c84293vw11 = c84293vw10.A04;
                                        if (c84293vw11.A07 == c84273vu) {
                                            c84343w14 = c84293vw10.A03;
                                            c84343w15 = c84293vw11.A03;
                                            i6 = -c84293vw10.A02();
                                            i7 = 4;
                                            c84333w0.A0E(c84343w14, c84343w15, i6, i7);
                                        }
                                    }
                                    c84333w0.A0G(c84293vw10.A03, c84293vwArr3[i4].A04.A03, -c84293vw10.A02(), 6);
                                } else if (!z4) {
                                    C84293vw c84293vw12 = c84293vw10.A04;
                                    if (c84293vw12.A07 == c84273vu) {
                                        c84343w14 = c84293vw10.A03;
                                        c84343w15 = c84293vw12.A03;
                                        i6 = -c84293vw10.A02();
                                        i7 = 5;
                                        c84333w0.A0E(c84343w14, c84343w15, i6, i7);
                                    }
                                    c84333w0.A0G(c84293vw10.A03, c84293vwArr3[i4].A04.A03, -c84293vw10.A02(), 6);
                                }
                            }
                        }
                        if (z) {
                            C84343w1 c84343w17 = c84273vu.A0y[i4].A03;
                            C84293vw c84293vw13 = c91044Mv10.A0y[i4];
                            c84333w0.A0F(c84343w17, c84293vw13.A03, c84293vw13.A02(), 8);
                        }
                        ArrayList arrayList3 = c84413w8.A0E;
                        if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                            if (c84413w8.A0I && !c84413w8.A0G) {
                                f2 = c84413w8.A06;
                            }
                            C91044Mv c91044Mv16 = null;
                            int i20 = 0;
                            float f3 = 0.0f;
                            do {
                                C91044Mv c91044Mv17 = (C91044Mv) arrayList3.get(i20);
                                float f4 = c91044Mv17.A0v[i];
                                if (f4 >= 0.0f) {
                                    if (f4 == 0.0f) {
                                        C84293vw[] c84293vwArr4 = c91044Mv17.A0y;
                                        c84333w0.A0E(c84293vwArr4[i4].A03, c84293vwArr4[i3].A03, 0, 8);
                                    } else {
                                        if (c91044Mv16 != null) {
                                        }
                                        c91044Mv16 = c91044Mv17;
                                        f3 = f4;
                                    }
                                    i20++;
                                } else if (c84413w8.A0G) {
                                    C84293vw[] c84293vwArr5 = c91044Mv17.A0y;
                                    c84333w0.A0E(c84293vwArr5[i4].A03, c84293vwArr5[i3].A03, 0, 4);
                                    i20++;
                                } else {
                                    f4 = 1.0f;
                                    if (c91044Mv16 != null) {
                                        C84293vw[] c84293vwArr6 = c91044Mv16.A0y;
                                        C84343w1 c84343w18 = c84293vwArr6[i3].A03;
                                        C84343w1 c84343w19 = c84293vwArr6[i4].A03;
                                        C84293vw[] c84293vwArr7 = c91044Mv17.A0y;
                                        C84343w1 c84343w110 = c84293vwArr7[i3].A03;
                                        C84343w1 c84343w111 = c84293vwArr7[i4].A03;
                                        C84353w2 c84353w2A07 = c84333w0.A07();
                                        c84353w2A07.A00 = 0.0f;
                                        if (f2 == 0.0f || f3 == f4) {
                                            InterfaceC93414Zb interfaceC93414Zb = c84353w2A07.A01;
                                            interfaceC93414Zb.Cjt(c84343w18, 1.0f);
                                            interfaceC93414Zb.Cjt(c84343w19, -1.0f);
                                            interfaceC93414Zb.Cjt(c84343w111, 1.0f);
                                            interfaceC93414Zb.Cjt(c84343w110, -1.0f);
                                        } else if (f3 == 0.0f) {
                                            InterfaceC93414Zb interfaceC93414Zb2 = c84353w2A07.A01;
                                            interfaceC93414Zb2.Cjt(c84343w18, 1.0f);
                                            interfaceC93414Zb2.Cjt(c84343w19, -1.0f);
                                        } else if (f4 == 0.0f) {
                                            InterfaceC93414Zb interfaceC93414Zb3 = c84353w2A07.A01;
                                            interfaceC93414Zb3.Cjt(c84343w110, 1.0f);
                                            interfaceC93414Zb3.Cjt(c84343w111, -1.0f);
                                        } else {
                                            float f5 = (f3 / f2) / (f4 / f2);
                                            InterfaceC93414Zb interfaceC93414Zb4 = c84353w2A07.A01;
                                            interfaceC93414Zb4.Cjt(c84343w18, 1.0f);
                                            interfaceC93414Zb4.Cjt(c84343w19, -1.0f);
                                            interfaceC93414Zb4.Cjt(c84343w111, f5);
                                            interfaceC93414Zb4.Cjt(c84343w110, -f5);
                                        }
                                        c84333w0.A0C(c84353w2A07);
                                    }
                                    c91044Mv16 = c91044Mv17;
                                    f3 = f4;
                                    i20++;
                                }
                            } while (i20 < size);
                        }
                        if (c91044Mv11 != null && (c91044Mv11 == c91044Mv12 || z4)) {
                            C84293vw c84293vw14 = c91044Mv9.A0y[i3];
                            C84293vw c84293vw15 = c91044Mv10.A0y[i4];
                            C84293vw c84293vw16 = c84293vw14.A04;
                            C84343w1 c84343w112 = c84293vw16 != null ? c84293vw16.A03 : null;
                            C84293vw c84293vw17 = c84293vw15.A04;
                            C84343w1 c84343w113 = c84293vw17 != null ? c84293vw17.A03 : null;
                            C84293vw c84293vw18 = c91044Mv11.A0y[i3];
                            if (c91044Mv12 != null) {
                                c84293vw15 = c91044Mv12.A0y[i4];
                            }
                            if (c84343w112 != null && c84343w113 != null) {
                                c84333w0.A0H(c84293vw18.A03, c84343w112, c84343w113, c84293vw15.A03, i == 0 ? c91044Mv13.A02 : c91044Mv13.A06, c84293vw18.A02(), c84293vw15.A02(), 7);
                            }
                        } else if (z2 && c91044Mv11 != null) {
                            int i21 = c84413w8.A06;
                            if (i21 > 0) {
                                boolean z6 = c84413w8.A05 == i21;
                                C91044Mv c91044Mv18 = c91044Mv11;
                                C91044Mv c91044Mv19 = c91044Mv11;
                                do {
                                    c91044Mv2 = c91044Mv19.A10[i];
                                    while (true) {
                                        if (c91044Mv2 == null) {
                                            if (c91044Mv19 == c91044Mv12) {
                                                break;
                                            }
                                        } else if (c91044Mv2.A0R != 8) {
                                            break;
                                        } else {
                                            c91044Mv2 = c91044Mv2.A10[i];
                                        }
                                    }
                                    C84293vw c84293vw19 = c91044Mv19.A0y[i3];
                                    C84343w1 c84343w114 = c84293vw19.A03;
                                    C84343w1 c84343w115 = c84293vw19.A04 != null ? c84293vw19.A04.A03 : null;
                                    if (c91044Mv18 != c91044Mv19) {
                                        c84343w115 = c91044Mv18.A0y[i4].A03;
                                    } else if (c91044Mv19 == c91044Mv11) {
                                        C84293vw c84293vw20 = c91044Mv9.A0y[i3].A04;
                                        c84343w115 = c84293vw20 != null ? c84293vw20.A03 : null;
                                    }
                                    int iA025 = c84293vw19.A02();
                                    int iA026 = c91044Mv19.A0y[i4].A02();
                                    if (c91044Mv2 != null) {
                                        c84293vw2 = c91044Mv2.A0y[i3];
                                        c84343w13 = c84293vw2.A03;
                                    } else {
                                        c84293vw2 = c91044Mv10.A0y[i4].A04;
                                        c84343w13 = c84293vw2 != null ? c84293vw2.A03 : null;
                                    }
                                    C84343w1 c84343w116 = c91044Mv19.A0y[i4].A03;
                                    if (c84293vw2 != null) {
                                        iA026 += c84293vw2.A02();
                                    }
                                    int iA027 = iA025 + c91044Mv18.A0y[i4].A02();
                                    if (c84343w114 != null && c84343w115 != null && c84343w13 != null && c84343w116 != null) {
                                        if (c91044Mv19 == c91044Mv11) {
                                            iA027 = c91044Mv11.A0y[i3].A02();
                                        }
                                        if (c91044Mv19 == c91044Mv12) {
                                            iA026 = c91044Mv12.A0y[i4].A02();
                                        }
                                        c84333w0.A0H(c84343w114, c84343w115, c84343w13, c84343w116, 0.5f, iA027, iA026, z6 ? 8 : 5);
                                    }
                                    if (c91044Mv19.A0R != 8) {
                                        c91044Mv18 = c91044Mv19;
                                    }
                                    c91044Mv19 = c91044Mv2;
                                } while (c91044Mv2 != null);
                                if (c91044Mv11 == c91044Mv12) {
                                    C84293vw[] c84293vwArr8 = c91044Mv11.A0y;
                                    C84293vw c84293vw21 = c84293vwArr8[i3];
                                    if (c91044Mv12 == null) {
                                        c91044Mv12 = c91044Mv11;
                                    }
                                    C84293vw c84293vw22 = c91044Mv12.A0y[i4];
                                    C84293vw c84293vw23 = c84293vw21.A04;
                                    C84343w1 c84343w117 = c84293vw23 != null ? c84293vw23.A03 : null;
                                    C84293vw c84293vw24 = c84293vw22.A04;
                                    C84343w1 c84343w118 = c84293vw24 != null ? c84293vw24.A03 : null;
                                    if (c91044Mv10 != c91044Mv12) {
                                        C84293vw c84293vw25 = c91044Mv10.A0y[i4].A04;
                                        if (c84293vw25 != null) {
                                            c84343w16 = c84293vw25.A03;
                                        }
                                    } else {
                                        c84343w16 = c84343w118;
                                    }
                                    if (c91044Mv11 == c91044Mv12) {
                                        c84293vw22 = c84293vwArr8[i4];
                                    }
                                    if (c84343w117 != null && c84343w16 != null) {
                                        c84333w0.A0H(c84293vw21.A03, c84343w117, c84343w16, c84293vw22.A03, 0.5f, c84293vw21.A02(), c84293vw22.A02(), 5);
                                    }
                                }
                            }
                        } else if (z3 && c91044Mv11 != null) {
                            int i22 = c84413w8.A06;
                            if (i22 > 0) {
                                boolean z7 = c84413w8.A05 == i22;
                                C91044Mv c91044Mv20 = c91044Mv11;
                                C91044Mv c91044Mv21 = c91044Mv11;
                                do {
                                    c91044Mv = c91044Mv21.A10[i];
                                    while (c91044Mv != null && c91044Mv.A0R == 8) {
                                        c91044Mv = c91044Mv.A10[i];
                                    }
                                    if (c91044Mv21 != c91044Mv11 && c91044Mv21 != c91044Mv12 && c91044Mv != null) {
                                        if (c91044Mv == c91044Mv12) {
                                            c91044Mv = null;
                                        }
                                        C84293vw[] c84293vwArr9 = c91044Mv21.A0y;
                                        C84293vw c84293vw26 = c84293vwArr9[i3];
                                        C84343w1 c84343w119 = c84293vw26.A03;
                                        C84343w1 c84343w120 = c91044Mv20.A0y[i4].A03;
                                        int iA028 = c84293vw26.A02();
                                        C84293vw c84293vw27 = c84293vwArr9[i4];
                                        int iA029 = c84293vw27.A02();
                                        if (c91044Mv != null) {
                                            c84293vw = c91044Mv.A0y[i3];
                                            c84343w1 = c84293vw.A03;
                                            C84293vw c84293vw28 = c84293vw.A04;
                                            c84343w12 = c84293vw28 != null ? c84293vw28.A03 : null;
                                        } else {
                                            c84293vw = c91044Mv12.A0y[i3];
                                            c84343w1 = c84293vw != null ? c84293vw.A03 : null;
                                            c84343w12 = c84293vw27.A03;
                                            if (c84293vw != null) {
                                            }
                                            iA02 = c91044Mv20.A0y[i4].A02() + iA028;
                                            i5 = z7 ? 8 : 4;
                                            if (c84343w119 != null && c84343w120 != null && c84343w1 != null && c84343w12 != null) {
                                                c84333w0.A0H(c84343w119, c84343w120, c84343w1, c84343w12, 0.5f, iA02, iA029, i5);
                                            }
                                        }
                                        iA029 += c84293vw.A02();
                                        iA02 = c91044Mv20.A0y[i4].A02() + iA028;
                                        if (z7) {
                                        }
                                        if (c84343w119 != null) {
                                            c84333w0.A0H(c84343w119, c84343w120, c84343w1, c84343w12, 0.5f, iA02, iA029, i5);
                                        }
                                    }
                                    if (c91044Mv21.A0R != 8) {
                                        c91044Mv20 = c91044Mv21;
                                    }
                                    c91044Mv21 = c91044Mv;
                                } while (c91044Mv != null);
                                C84293vw c84293vw29 = c91044Mv11.A0y[i3];
                                C84293vw c84293vw30 = c91044Mv9.A0y[i3].A04;
                                C84293vw c84293vw31 = c91044Mv12.A0y[i4];
                                C84293vw c84293vw32 = c91044Mv10.A0y[i4].A04;
                                if (c84293vw30 == null) {
                                    if (c84293vw32 != null) {
                                        if (c91044Mv11 != c91044Mv12) {
                                            c84333w0.A0E(c84293vw31.A03, c84293vw32.A03, -c84293vw31.A02(), 5);
                                        }
                                    }
                                } else if (c91044Mv11 != c91044Mv12) {
                                    c84333w0.A0E(c84293vw29.A03, c84293vw30.A03, c84293vw29.A02(), 5);
                                    if (c84293vw32 != null) {
                                    }
                                } else if (c84293vw32 != null) {
                                    c84333w0.A0H(c84293vw29.A03, c84293vw30.A03, c84293vw31.A03, c84293vw32.A03, 0.5f, c84293vw29.A02(), c84293vw31.A02(), 5);
                                    if (c91044Mv11 != c91044Mv12) {
                                    }
                                }
                            }
                        }
                        if ((z2 || z3) && c91044Mv11 != null) {
                            if (c91044Mv11 == c91044Mv12) {
                            }
                        }
                    }
                }
            }
        }
    }
}
