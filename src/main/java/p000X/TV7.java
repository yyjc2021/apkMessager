package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* loaded from: classes11.dex */
public final class TV7 {
    public C59779TxW A00;
    public C59779TxW A01;
    public C59779TxW A02;
    public AbstractC58722TbZ A03;
    public AbstractC58722TbZ A04;
    public S80 A05;
    public C58734Tbl A06;
    public TFC A07;
    public C56406S5a A08;
    public S7C A09;

    public static int A00(C58734Tbl c58734Tbl, int i) {
        return c58734Tbl.A0a.A03.A00 & i;
    }

    public static final AbstractC58722TbZ A01(UCB ucb, AbstractC58722TbZ abstractC58722TbZ) {
        AbstractC58722TbZ abstractC58722TbZ2;
        if (ucb instanceof AbstractC58639TaC) {
            AbstractC58722TbZ abstractC58722TbZA01 = ((AbstractC58639TaC) ucb).A01();
            abstractC58722TbZA01.A01 = TVb.A02(abstractC58722TbZA01);
            abstractC58722TbZ2 = abstractC58722TbZA01;
        } else {
            S61 s61 = new S61();
            ((AbstractC58722TbZ) s61).A01 = TVb.A00(ucb);
            s61.A00 = ucb;
            s61.A02 = AnonymousClass001.A0x();
            abstractC58722TbZ2 = s61;
        }
        if (abstractC58722TbZ2.A09) {
            AbstractC58463THh.A01("A ModifierNodeElement cannot return an already attached node from create() ");
            throw C0RU.createAndThrow();
        }
        abstractC58722TbZ2.A08 = true;
        AbstractC58722TbZ abstractC58722TbZ3 = abstractC58722TbZ.A02;
        if (abstractC58722TbZ3 != null) {
            abstractC58722TbZ3.A04 = abstractC58722TbZ2;
            abstractC58722TbZ2.A02 = abstractC58722TbZ3;
        }
        abstractC58722TbZ.A02 = abstractC58722TbZ2;
        abstractC58722TbZ2.A04 = abstractC58722TbZ;
        return abstractC58722TbZ2;
    }

    public static final AbstractC58722TbZ A02(AbstractC58722TbZ abstractC58722TbZ) {
        if (abstractC58722TbZ.A09) {
            TVb.A05(abstractC58722TbZ, -1, 2);
            abstractC58722TbZ.A0C();
            abstractC58722TbZ.A09();
        }
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A02;
        AbstractC58722TbZ abstractC58722TbZ3 = abstractC58722TbZ.A04;
        if (abstractC58722TbZ2 != null) {
            abstractC58722TbZ2.A04 = abstractC58722TbZ3;
            abstractC58722TbZ.A02 = null;
        }
        if (abstractC58722TbZ3 != null) {
            abstractC58722TbZ3.A02 = abstractC58722TbZ2;
            abstractC58722TbZ.A04 = null;
        }
        C24750yX.A0F(abstractC58722TbZ3);
        return abstractC58722TbZ3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static final UCY A03(AbstractC58722TbZ abstractC58722TbZ) {
        if ((abstractC58722TbZ.A01 & 2) != 0) {
            if (!(abstractC58722TbZ instanceof UCY)) {
                if (abstractC58722TbZ instanceof AbstractC56408S5c) {
                    loop0: while (true) {
                        abstractC58722TbZ = ((AbstractC56408S5c) abstractC58722TbZ).A00;
                        while (abstractC58722TbZ != 0) {
                            if (abstractC58722TbZ instanceof UCY) {
                                break loop0;
                            }
                            if (!(abstractC58722TbZ instanceof AbstractC56408S5c) || (abstractC58722TbZ.A01 & 2) == 0) {
                                abstractC58722TbZ = abstractC58722TbZ.A02;
                            }
                        }
                    }
                }
            }
            return (UCY) abstractC58722TbZ;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x00ed, code lost:
    
        r17 = p000X.AnonymousClass001.A1O(r19 & 1);
        r14 = -r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x00f6, code lost:
    
        if (r14 > r12) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00fa, code lost:
    
        if (r14 == r14) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x00fc, code lost:
    
        if (r14 == r12) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0108, code lost:
    
        if (r3[(r14 + 1) + r13] >= r3[(r14 - 1) + r13]) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x010a, code lost:
    
        r11 = r3[(r14 + 1) + r13];
        r10 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0110, code lost:
    
        r1 = r25 - ((r23 - r10) - r14);
        r16 = ((p000X.AnonymousClass001.A1N(r12) ? 1 : 0) & (p000X.AnonymousClass001.A1P(r10, r11) ? 1 : 0)) + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0123, code lost:
    
        if (r10 <= r22) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0127, code lost:
    
        if (r1 <= r24) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0131, code lost:
    
        if (r6.A00(r10 - 1, r1 - 1) == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0133, code lost:
    
        r10 = r10 - 1;
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0138, code lost:
    
        r3[r14 + r13] = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x013c, code lost:
    
        if (r17 == false) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x013e, code lost:
    
        r15 = r19 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0142, code lost:
    
        if (r15 < r14) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0144, code lost:
    
        if (r15 > r12) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0149, code lost:
    
        if (r8[r15 + r13] < r10) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x014b, code lost:
    
        r2[0] = r10;
        r2[1] = r1;
        r2[2] = r11;
        r2[3] = r16;
        r2[4] = 1;
        r17 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x015a, code lost:
    
        r14 = r14 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x015d, code lost:
    
        r11 = r3[(r14 - 1) + r13];
        r10 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x01d3, code lost:
    
        r12 = r12 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C59779TxW c59779TxW, C59779TxW c59779TxW2, AbstractC58722TbZ abstractC58722TbZ, TV7 tv7, int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        TFC tfc = tv7.A07;
        if (tfc == null) {
            tfc = new TFC(c59779TxW, c59779TxW2, abstractC58722TbZ, tv7, i, z);
            tv7.A07 = tfc;
        } else {
            tfc.A03 = abstractC58722TbZ;
            tfc.A00 = i;
            tfc.A02 = c59779TxW;
            tfc.A01 = c59779TxW2;
            tfc.A04 = z;
        }
        int i5 = c59779TxW.A00 - i;
        int i6 = c59779TxW2.A00 - i;
        int i7 = ((i5 + i6) + 1) / 2;
        C58429TFa c58429TFa = new C58429TFa();
        c58429TFa.A01 = new int[i7 * 3];
        C58429TFa c58429TFa2 = new C58429TFa();
        c58429TFa2.A01 = new int[i7 * 4];
        int i8 = 0;
        c58429TFa2.A02(0, i5, 0, i6);
        int i9 = (i7 * 2) + 1;
        int[] iArr = new int[i9];
        int[] iArr2 = new int[i9];
        int[] iArr3 = new int[5];
        while (true) {
            int i10 = c58429TFa2.A00;
            if (i10 == 0) {
                break;
            }
            int[] iArr4 = c58429TFa2.A01;
            int i11 = i10 - 1;
            c58429TFa2.A00 = i11;
            int i12 = iArr4[i11];
            int i13 = i11 - 1;
            c58429TFa2.A00 = i13;
            int i14 = iArr4[i13];
            int i15 = i13 - 1;
            c58429TFa2.A00 = i15;
            int i16 = iArr4[i15];
            int i17 = i15 - 1;
            c58429TFa2.A00 = i17;
            int i18 = iArr4[i17];
            int i19 = i16 - i18;
            int i20 = i12 - i14;
            if (i19 >= 1 && i20 >= 1) {
                int i21 = ((i19 + i20) + 1) / 2;
                int i22 = i9 / 2;
                int i23 = i22 + 1;
                iArr[i23] = i18;
                iArr2[i23] = i16;
                int i24 = 0;
                while (i24 < i21) {
                    int i25 = i19 - i20;
                    boolean zA1P = AnonymousClass001.A1P(Math.abs(i25) & 1, 1);
                    int i26 = -i24;
                    while (true) {
                        if (i26 > i24) {
                            break;
                        }
                        if (i26 == i26 || (i26 != i24 && iArr[i26 + 1 + i22] > iArr[(i26 - 1) + i22])) {
                            i2 = iArr[i26 + 1 + i22];
                            i3 = i2;
                        } else {
                            i2 = iArr[(i26 - 1) + i22];
                            i3 = i2 + 1;
                        }
                        int i27 = (i14 + (i3 - i18)) - i26;
                        int i28 = i27 - ((AnonymousClass001.A1N(i24) ? 1 : 0) & (AnonymousClass001.A1P(i3, i2) ? 1 : 0));
                        while (i3 < i16 && i27 < i12 && tfc.A00(i3, i27)) {
                            i3++;
                            i27++;
                        }
                        iArr[i26 + i22] = i3;
                        if (zA1P && (i4 = i25 - i26) >= i26 + 1 && i4 <= i24 - 1 && iArr2[i4 + i22] <= i3) {
                            iArr3[0] = i2;
                            iArr3[1] = i28;
                            iArr3[2] = i3;
                            iArr3[3] = i27;
                            iArr3[4] = 0;
                            z2 = false;
                            break;
                        }
                        i26 += 2;
                    }
                    int i29 = iArr3[2];
                    int i30 = iArr3[0];
                    int i31 = i29 - i30;
                    int i32 = iArr3[3];
                    int i33 = iArr3[1];
                    int i34 = i32 - i33;
                    int iMin = Math.min(i31, i34);
                    if (iMin > 0) {
                        int i35 = i31;
                        if (i34 != i31) {
                            i35 = iMin;
                            int i36 = z2 ? 1 : 0;
                            int i37 = i34 <= i31 ? 0 : 1;
                            i30 += (i36 | i37) ^ 1;
                            i33 += ((i37 ^ 1) | (z2 ? 1 : 0)) ^ 1;
                        }
                        c58429TFa.A01(i30, i33, i35);
                    }
                    c58429TFa2.A02(i18, iArr3[0], i14, iArr3[1]);
                    c58429TFa2.A02(iArr3[2], i16, iArr3[3], i12);
                }
            }
        }
        int i38 = c58429TFa.A00;
        if (i38 % 3 != 0) {
            AbstractC58463THh.A01("Array size not a multiple of 3");
            throw C0RU.createAndThrow();
        }
        if (i38 > 3) {
            C58429TFa.A00(c58429TFa, 0, i38 - 3);
        }
        c58429TFa.A01(i5, i6, 0);
        int i39 = 0;
        int i40 = 0;
        while (i39 < c58429TFa.A00) {
            int[] iArr5 = c58429TFa.A01;
            int i41 = iArr5[i39];
            int i42 = iArr5[i39 + 2];
            int i43 = i41 - i42;
            int i44 = iArr5[i39 + 1] - i42;
            i39 += 3;
            while (i40 < i43) {
                AbstractC58722TbZ abstractC58722TbZ2 = tfc.A03.A02;
                C24750yX.A0F(abstractC58722TbZ2);
                TV7 tv72 = tfc.A05;
                if ((abstractC58722TbZ2.A01 & 2) != 0) {
                    S7C s7c = abstractC58722TbZ2.A05;
                    C24750yX.A0F(s7c);
                    S7C s7c2 = s7c.A08;
                    S7C s7c3 = s7c.A07;
                    C24750yX.A0F(s7c3);
                    if (s7c2 != null) {
                        s7c2.A07 = s7c3;
                    }
                    s7c3.A08 = s7c2;
                    A06(tfc.A03, tv72, s7c3);
                }
                tfc.A03 = A02(abstractC58722TbZ2);
                i40++;
            }
            while (i8 < i44) {
                int i45 = tfc.A00 + i8;
                AbstractC58722TbZ abstractC58722TbZ3 = tfc.A03;
                TV7 tv73 = tfc.A05;
                AbstractC58722TbZ abstractC58722TbZA01 = A01((UCB) tfc.A01.A01[i45], abstractC58722TbZ3);
                tfc.A03 = abstractC58722TbZA01;
                if (tfc.A04) {
                    AbstractC58722TbZ abstractC58722TbZ4 = abstractC58722TbZA01.A02;
                    C24750yX.A0F(abstractC58722TbZ4);
                    S7C s7c4 = abstractC58722TbZ4.A05;
                    C24750yX.A0F(s7c4);
                    AbstractC58722TbZ abstractC58722TbZ5 = tfc.A03;
                    UCY ucyA03 = A03(abstractC58722TbZ5);
                    if (ucyA03 != null) {
                        S81 s81 = new S81(ucyA03, tv73.A06);
                        abstractC58722TbZ5 = tfc.A03;
                        abstractC58722TbZ5.A0E(s81);
                        A06(abstractC58722TbZ5, tv73, s81);
                        ((S7C) s81).A08 = s7c4.A08;
                        ((S7C) s81).A07 = s7c4;
                        s7c4.A08 = s81;
                    } else {
                        abstractC58722TbZ5.A0E(s7c4);
                    }
                    abstractC58722TbZ5.A08();
                    tfc.A03.A0B();
                    TVb.A03(tfc.A03);
                } else {
                    abstractC58722TbZA01.A08 = true;
                }
                i8++;
            }
            while (true) {
                int i46 = i42 - 1;
                if (i42 > 0) {
                    AbstractC58722TbZ abstractC58722TbZ6 = tfc.A03.A02;
                    C24750yX.A0F(abstractC58722TbZ6);
                    tfc.A03 = abstractC58722TbZ6;
                    C59779TxW c59779TxW3 = tfc.A02;
                    int i47 = tfc.A00;
                    UCB ucb = (UCB) c59779TxW3.A01[i47 + i40];
                    UCB ucb2 = (UCB) tfc.A01.A01[i47 + i8];
                    if (!C24750yX.areEqual(ucb, ucb2)) {
                        A05(ucb, ucb2, tfc.A03);
                    }
                    i40++;
                    i8++;
                    i42 = i46;
                }
            }
        }
        int i48 = 0;
        for (AbstractC58722TbZ abstractC58722TbZ7 = tv7.A04.A04; abstractC58722TbZ7 != null && abstractC58722TbZ7 != tv7.A08; abstractC58722TbZ7 = abstractC58722TbZ7.A04) {
            i48 |= abstractC58722TbZ7.A01;
            abstractC58722TbZ7.A00 = i48;
        }
    }

    public static final void A05(UCB ucb, UCB ucb2, AbstractC58722TbZ abstractC58722TbZ) {
        if ((ucb instanceof AbstractC58639TaC) && (ucb2 instanceof AbstractC58639TaC)) {
            C24750yX.A0K(abstractC58722TbZ, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((AbstractC58639TaC) ucb2).A02(abstractC58722TbZ);
        } else {
            if (!(abstractC58722TbZ instanceof S61)) {
                AbstractC58463THh.A01("Unknown Modifier.Node type");
                throw C0RU.createAndThrow();
            }
            S61 s61 = (S61) abstractC58722TbZ;
            if (s61.A09) {
                S61.A00(s61);
            }
            s61.A00 = ucb2;
            ((AbstractC58722TbZ) s61).A01 = TVb.A00(ucb2);
            if (s61.A09) {
                S61.A01(s61, false);
            }
        }
        if (abstractC58722TbZ.A09) {
            TVb.A04(abstractC58722TbZ);
        } else {
            abstractC58722TbZ.A0A = true;
        }
    }

    public static final void A06(AbstractC58722TbZ abstractC58722TbZ, TV7 tv7, S7C s7c) {
        while (true) {
            abstractC58722TbZ = abstractC58722TbZ.A04;
            if (abstractC58722TbZ == null) {
                return;
            }
            if (abstractC58722TbZ == tv7.A08) {
                C58734Tbl c58734TblA0F = tv7.A06.A0F();
                s7c.A08 = c58734TblA0F != null ? c58734TblA0F.A0a.A05 : null;
                tv7.A09 = s7c;
                return;
            } else if ((abstractC58722TbZ.A01 & 2) != 0) {
                return;
            } else {
                abstractC58722TbZ.A0E(s7c);
            }
        }
    }

    public final void A07() {
        for (AbstractC58722TbZ abstractC58722TbZ = this.A03; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
            abstractC58722TbZ.A0B();
            if (abstractC58722TbZ.A08) {
                TVb.A03(abstractC58722TbZ);
            }
            if (abstractC58722TbZ.A0A) {
                TVb.A04(abstractC58722TbZ);
            }
            abstractC58722TbZ.A08 = false;
            abstractC58722TbZ.A0A = false;
        }
    }

    public final void A08() {
        S7C s7c;
        S7C s7c2 = this.A05;
        AbstractC58722TbZ abstractC58722TbZ = this.A04;
        while (true) {
            abstractC58722TbZ = abstractC58722TbZ.A04;
            if (abstractC58722TbZ == null) {
                break;
            }
            UCY ucyA03 = A03(abstractC58722TbZ);
            if (ucyA03 != null) {
                S7C s7c3 = abstractC58722TbZ.A05;
                if (s7c3 != null) {
                    S81 s81 = (S81) s7c3;
                    UCY ucy = s81.A01;
                    s81.A0x(ucyA03);
                    s7c = s81;
                    if (ucy != abstractC58722TbZ) {
                        InterfaceC60142UAi interfaceC60142UAi = s81.A09;
                        s7c = s81;
                        if (interfaceC60142UAi != null) {
                            interfaceC60142UAi.invalidate();
                            s7c = s81;
                        }
                    }
                } else {
                    S7C s812 = new S81(ucyA03, this.A06);
                    abstractC58722TbZ.A0E(s812);
                    s7c = s812;
                }
                s7c2.A08 = s7c;
                s7c.A07 = s7c2;
                s7c2 = s7c;
            } else {
                abstractC58722TbZ.A0E(s7c2);
            }
        }
        C58734Tbl c58734TblA0F = this.A06.A0F();
        s7c2.A08 = c58734TblA0F != null ? c58734TblA0F.A0a.A05 : null;
        this.A09 = s7c2;
    }

    public final boolean A09(int i) {
        return (i & this.A03.A00) != 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        AbstractC58722TbZ abstractC58722TbZ = this.A03;
        AbstractC58722TbZ abstractC58722TbZ2 = this.A04;
        if (abstractC58722TbZ != abstractC58722TbZ2) {
            while (abstractC58722TbZ != null && abstractC58722TbZ != this.A04) {
                sbA0k.append(String.valueOf(abstractC58722TbZ));
                if (abstractC58722TbZ.A02 == abstractC58722TbZ2) {
                    sbA0k.append("]");
                    break;
                }
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                abstractC58722TbZ = abstractC58722TbZ.A02;
            }
        } else {
            sbA0k.append("]");
            break;
        }
        return C24750yX.A03(sbA0k);
    }
}
