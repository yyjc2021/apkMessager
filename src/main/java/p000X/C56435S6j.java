package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.S6j */
/* loaded from: classes11.dex */
public final class C56435S6j extends THH {
    public AnonymousClass033 A00;
    public AbstractC58722TbZ A01;
    public TCs A02;
    public TFZ A03;
    public InterfaceC60153UAx A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.THH
    public void A02(C57245SjX c57245SjX) {
        super.A02(c57245SjX);
        TCs tCs = this.A02;
        if (tCs != null) {
            this.A07 = this.A06;
            List list = tCs.A03;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C57329SlT c57329SlTA0Y = AbstractC56225RyY.A0Y(list, i);
                boolean z = c57329SlTA0Y.A0D;
                boolean zA00 = c57245SjX.A00(c57329SlTA0Y.A02);
                boolean z2 = this.A06;
                if (!z && (!zA00 || !z2)) {
                    this.A03.A01(c57329SlTA0Y.A02);
                }
            }
            this.A06 = false;
            this.A05 = AnonymousClass001.A1P(tCs.A00, 5);
        }
    }

    @Override // p000X.THH
    public boolean A03(AnonymousClass033 anonymousClass033, C57245SjX c57245SjX, InterfaceC60153UAx interfaceC60153UAx, boolean z) {
        int i;
        Object obj;
        TCs tCs;
        boolean z2;
        int i2;
        int i3;
        boolean zA03 = super.A03(anonymousClass033, c57245SjX, interfaceC60153UAx, z);
        AbstractC58722TbZ abstractC58722TbZA00 = this.A01;
        boolean z3 = true;
        if (abstractC58722TbZA00.A09) {
            C59779TxW c59779TxWA0V = null;
            do {
                if (abstractC58722TbZA00 instanceof InterfaceC60170UCa) {
                    this.A04 = TVU.A03(abstractC58722TbZA00);
                } else if ((abstractC58722TbZA00.A01 & 16) != 0 && (abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                    int i4 = 0;
                    for (AbstractC58722TbZ abstractC58722TbZ = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
                        if ((abstractC58722TbZ.A01 & 16) != 0) {
                            i4++;
                            if (i4 == 1) {
                                abstractC58722TbZA00 = abstractC58722TbZ;
                            } else {
                                c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                if (abstractC58722TbZA00 != null) {
                                    c59779TxWA0V.A0E(abstractC58722TbZA00);
                                    abstractC58722TbZA00 = null;
                                }
                                c59779TxWA0V.A0E(abstractC58722TbZ);
                            }
                        }
                    }
                    if (i4 != 1) {
                    }
                    i = 0;
                }
                abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                i = 0;
            } while (abstractC58722TbZA00 != null);
            if (this.A04 != null) {
                int iA01 = anonymousClass033.A01();
                while (true) {
                    int i5 = i;
                    if (i5 >= iA01) {
                        break;
                    }
                    long jA03 = anonymousClass033.A03(i5);
                    C57329SlT c57329SlT = (C57329SlT) anonymousClass033.A05(i5);
                    TFZ tfz = this.A03;
                    int i6 = tfz.A00;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i6) {
                            break;
                        }
                        if (tfz.A01[i7] == jA03) {
                            long j = c57329SlT.A05;
                            long j2 = c57329SlT.A04;
                            if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                List list = c57329SlT.A0A;
                                if (list == null) {
                                    list = C17700kr.A00;
                                }
                                ArrayList arrayListA0r = C18O.A0r(list);
                                int size = list.size();
                                for (int i8 = 0; i8 < size; i8++) {
                                    C57250Sjf c57250Sjf = (C57250Sjf) list.get(i8);
                                    long j3 = c57250Sjf.A01;
                                    if ((((j3 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                        long j4 = c57250Sjf.A02;
                                        InterfaceC60153UAx interfaceC60153UAx2 = this.A04;
                                        C24750yX.A0F(interfaceC60153UAx2);
                                        long jBec = interfaceC60153UAx2.Bec(interfaceC60153UAx, j3);
                                        long j5 = c57250Sjf.A00;
                                        C57250Sjf c57250Sjf2 = new C57250Sjf();
                                        c57250Sjf2.A02 = j4;
                                        c57250Sjf2.A01 = jBec;
                                        c57250Sjf2.A00 = 0L;
                                        c57250Sjf2.A00 = j5;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0r.add(c57250Sjf2);
                                    }
                                }
                                AnonymousClass033 anonymousClass0332 = this.A00;
                                InterfaceC60153UAx interfaceC60153UAx3 = this.A04;
                                C24750yX.A0F(interfaceC60153UAx3);
                                long jBec2 = interfaceC60153UAx3.Bec(interfaceC60153UAx, j);
                                InterfaceC60153UAx interfaceC60153UAx4 = this.A04;
                                C24750yX.A0F(interfaceC60153UAx4);
                                long jBec3 = interfaceC60153UAx4.Bec(interfaceC60153UAx, j2);
                                long j6 = c57329SlT.A02;
                                long j7 = c57329SlT.A08;
                                boolean z4 = c57329SlT.A0D;
                                long j8 = c57329SlT.A06;
                                boolean z5 = c57329SlT.A0E;
                                int i9 = c57329SlT.A01;
                                long j9 = c57329SlT.A07;
                                float f = c57329SlT.A00;
                                long j10 = c57329SlT.A03;
                                C57329SlT c57329SlT2 = new C57329SlT();
                                c57329SlT2.A02 = j6;
                                c57329SlT2.A08 = j7;
                                c57329SlT2.A04 = jBec3;
                                c57329SlT2.A0D = z4;
                                c57329SlT2.A00 = f;
                                c57329SlT2.A06 = j8;
                                c57329SlT2.A05 = jBec2;
                                c57329SlT2.A0E = z5;
                                c57329SlT2.A01 = i9;
                                c57329SlT2.A07 = j9;
                                c57329SlT2.A03 = 0L;
                                c57329SlT2.A0B = false;
                                c57329SlT2.A0C = false;
                                c57329SlT2.A0A = arrayListA0r;
                                c57329SlT2.A03 = j10;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C57329SlT c57329SlT3 = c57329SlT.A09;
                                if (c57329SlT3 == null) {
                                    c57329SlT3 = c57329SlT;
                                }
                                c57329SlT2.A09 = c57329SlT3;
                                C57329SlT c57329SlT4 = c57329SlT.A09;
                                if (c57329SlT4 == null) {
                                    c57329SlT4 = c57329SlT;
                                }
                                c57329SlT2.A09 = c57329SlT4;
                                anonymousClass0332.A0D(jA03, c57329SlT2);
                            }
                        } else {
                            i7++;
                        }
                    }
                    i++;
                }
                AnonymousClass033 anonymousClass0333 = this.A00;
                if (anonymousClass0333.A01() == 0) {
                    this.A03.A00 = 0;
                    super.A01.A08();
                    return true;
                }
                TFZ tfz2 = this.A03;
                for (int i10 = tfz2.A00 - 1; -1 < i10; i10--) {
                    if (anonymousClass033.A02(tfz2.A01[i10]) < 0) {
                        int i11 = i10;
                        int i12 = tfz2.A00;
                        if (i10 < i12) {
                            int i13 = i12 - 1;
                            while (i11 < i13) {
                                long[] jArr = tfz2.A01;
                                int i14 = i11 + 1;
                                jArr[i11] = jArr[i14];
                                i11 = i14;
                            }
                            tfz2.A00 = i12 - 1;
                        }
                    }
                }
                ArrayList arrayListA0u = AnonymousClass001.A0u(anonymousClass0333.A01());
                int iA012 = anonymousClass0333.A01();
                for (int i15 = 0; i15 < iA012; i15++) {
                    arrayListA0u.add(anonymousClass0333.A05(i15));
                }
                TCs tCs2 = new TCs(c57245SjX, arrayListA0u);
                List list2 = tCs2.A03;
                int size2 = list2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = list2.get(i16);
                    if (c57245SjX.A00(((C57329SlT) obj).A02)) {
                        break;
                    }
                    i16++;
                }
                C57329SlT c57329SlT5 = (C57329SlT) obj;
                if (c57329SlT5 != null) {
                    if (z) {
                        z2 = this.A06;
                        if (!z2 && (c57329SlT5.A0D || c57329SlT5.A0E)) {
                            InterfaceC60153UAx interfaceC60153UAx5 = this.A04;
                            C24750yX.A0F(interfaceC60153UAx5);
                            long jBEH = interfaceC60153UAx5.BEH();
                            long j11 = c57329SlT5.A04;
                            float fA01 = AbstractC36439HSu.A01(j11);
                            float fA04 = AbstractC56224RyX.A04(j11, KeyPairVersion.UINT32MAX);
                            z2 = !(C18O.A1T((fA01 > ((int) (jBEH >> 32)) ? 1 : (fA01 == ((int) (jBEH >> 32)) ? 0 : -1))) | AbstractC93754aD.A1S((fA01 > 0.0f ? 1 : (fA01 == 0.0f ? 0 : -1))) | AbstractC93754aD.A1S((fA04 > 0.0f ? 1 : (fA04 == 0.0f ? 0 : -1))) | (fA04 > ((float) ((int) (jBEH & KeyPairVersion.UINT32MAX)))));
                            this.A06 = z2;
                        }
                    } else {
                        this.A06 = false;
                        z2 = false;
                    }
                    boolean z6 = this.A07;
                    if (z2 == z6 || !((i3 = tCs2.A00) == 3 || i3 == 4 || i3 == 5)) {
                        int i17 = tCs2.A00;
                        if (i17 != 4 ? !(i17 != 5 || !z2 || !c57329SlT5.A0D) : !(!z6 || this.A05)) {
                            i2 = 3;
                        }
                    } else {
                        i2 = 5;
                        if (z2) {
                            i2 = 4;
                        }
                    }
                    tCs2.A00 = i2;
                }
                if (!zA03 && tCs2.A00 == 3 && (tCs = this.A02) != null) {
                    List list3 = tCs.A03;
                    if (list3.size() == list2.size()) {
                        int size3 = list2.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size3) {
                                z3 = false;
                                break;
                            }
                            if (AbstractC56225RyY.A0Y(list3, i18).A04 != AbstractC56225RyY.A0Y(list2, i18).A04) {
                                break;
                            }
                            i18++;
                        }
                    }
                }
                this.A02 = tCs2;
            }
        }
        return z3;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Node(modifierNode=");
        sbA0k.append(this.A01);
        sbA0k.append(", children=");
        sbA0k.append(super.A01);
        sbA0k.append(", pointerIds=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
