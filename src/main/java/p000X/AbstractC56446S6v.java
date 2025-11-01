package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import java.lang.ref.Reference;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.S6v */
/* loaded from: classes11.dex */
public abstract class AbstractC56446S6v extends TUX implements UCG, InterfaceC60092U7m {
    public static final Function1 A09 = U2N.A00;
    public C42121sv A00;
    public TDU A01;
    public Function1 A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public C58715TbS A06;
    public C58726Tbd A07;
    public final AbstractC58758TcA A08;

    public AbstractC56446S6v() {
        C56439S6o c56439S6o = new C56439S6o();
        c56439S6o.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c56439S6o;
    }

    public static final C58715TbS A00(AbstractC56446S6v abstractC56446S6v) {
        C58715TbS c58715TbS = abstractC56446S6v.A06;
        if (c58715TbS != null) {
            return c58715TbS;
        }
        C58715TbS c58715TbS2 = new C58715TbS(abstractC56446S6v);
        abstractC56446S6v.A06 = c58715TbS2;
        return c58715TbS2;
    }

    public static final void A01(C2JQ c2jq, AbstractC56446S6v abstractC56446S6v) {
        C58734Tbl c58734Tbl;
        Object[] objArr = c2jq.A03;
        long[] jArr = c2jq.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128 && (c58734Tbl = (C58734Tbl) ((Reference) AbstractC56224RyX.A0g(objArr, i, i2)).get()) != null) {
                        if (abstractC56446S6v.BZ2()) {
                            c58734Tbl.A0c(false);
                        } else {
                            c58734Tbl.A0d(false);
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x008b A[EDGE_INSN: B:109:0x008b->B:143:0x0090 BREAK  A[LOOP:2: B:94:0x004f->B:110:0x008d]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(AbstractC57232SjJ abstractC57232SjJ, C58734Tbl c58734Tbl, AbstractC56446S6v abstractC56446S6v) {
        int i;
        C42121sv c42121sv = abstractC56446S6v.A00;
        if (c42121sv != null) {
            Object[] objArr = c42121sv.A04;
            long[] jArr = c42121sv.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA09 = AbstractC56224RyX.A09(i2, length);
                        for (int i3 = 0; i3 < iA09; i3++) {
                            if ((j & 255) < 128) {
                                C2JQ c2jq = (C2JQ) AbstractC56224RyX.A0g(objArr, i2, i3);
                                Object[] objArr2 = c2jq.A03;
                                long[] jArr2 = c2jq.A02;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    while (true) {
                                        long j2 = jArr2[i];
                                        if ((AbstractC56224RyX.A0N(j2, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int iA092 = AbstractC56224RyX.A09(i, length2);
                                            for (int i4 = 0; i4 < iA092; i4++) {
                                                if ((j2 & 255) < 128) {
                                                    int i5 = (i << 3) + i4;
                                                    C58734Tbl c58734Tbl2 = (C58734Tbl) ((Reference) objArr2[i5]).get();
                                                    if (c58734Tbl2 == null || c58734Tbl2.A0F == null) {
                                                        c2jq.A07(i5);
                                                    }
                                                }
                                                j2 >>= 8;
                                            }
                                            if (iA092 == 8) {
                                                i = i != length2 ? i + 1 : 0;
                                            }
                                        }
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (iA09 != 8) {
                            break;
                        } else if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                int i6 = 0;
                while (true) {
                    long j3 = jArr[i6];
                    if ((((j3 ^ (-1)) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA093 = AbstractC56224RyX.A09(i6, length);
                        for (int i7 = 0; i7 < iA093; i7++) {
                            if ((j3 & 255) < 128) {
                                int i8 = (i6 << 3) + i7;
                                if (((AbstractC56240Ryp) objArr[i8]).A01 == 0) {
                                    c42121sv.A09(i8);
                                }
                            }
                            j3 >>= 8;
                        }
                        if (iA093 != 8) {
                            break;
                        } else if (i6 == length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
        } else {
            c42121sv = new C42121sv(6);
            abstractC56446S6v.A00 = c42121sv;
        }
        Object objA04 = c42121sv.A04(abstractC57232SjJ);
        if (objA04 == null) {
            objA04 = AbstractC56240Ryp.A04();
            c42121sv.A0E(abstractC57232SjJ, objA04);
        }
        ((C2JQ) objA04).A0A(new C59893TzR(c58734Tbl));
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(AbstractC56446S6v abstractC56446S6v, C58726Tbd c58726Tbd, long j, long j2) {
        C58734Tbl c58734Tbl;
        AbstractC56446S6v abstractC56446S6vA0d;
        C2JQ c2jq;
        C57268Sk1 c57268Sk1;
        C42121sv c42121sv = abstractC56446S6v.A00;
        TDU tdu = abstractC56446S6v.A01;
        if (tdu == null) {
            tdu = new TDU();
            abstractC56446S6v.A01 = tdu;
        }
        UCE uce = abstractC56446S6v.A0c().A0F;
        if (uce != null && (c57268Sk1 = ((AndroidComposeView) uce).A0j) != null) {
            c57268Sk1.A00(c58726Tbd, new C43380KeS(0, j, j2, abstractC56446S6v, c58726Tbd), A09);
        }
        boolean zBZ2 = abstractC56446S6v.BZ2();
        int i = tdu.A00;
        for (int i2 = 0; i2 < i; i2++) {
            byte b = tdu.A02[i2];
            if (b == 3) {
                C2JQ c2jq2 = tdu.A05;
                AbstractC57232SjJ abstractC57232SjJ = tdu.A04[i2];
                C24750yX.A0F(abstractC57232SjJ);
                c2jq2.A0A(abstractC57232SjJ);
            } else if (b != 0 && c42121sv != null) {
                AbstractC57232SjJ abstractC57232SjJ2 = tdu.A04[i2];
                C24750yX.A0F(abstractC57232SjJ2);
                AbstractC56240Ryp abstractC56240Ryp = (AbstractC56240Ryp) c42121sv.A0A(abstractC57232SjJ2);
                if (abstractC56240Ryp != null) {
                    tdu.A01.A08(abstractC56240Ryp);
                }
            }
        }
        int i3 = tdu.A00;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            byte[] bArr = tdu.A02;
            if (bArr[i5] == 2) {
                i4++;
            } else if (i4 > 0) {
                AbstractC57232SjJ[] abstractC57232SjJArr = tdu.A04;
                abstractC57232SjJArr[i5 - i4] = abstractC57232SjJArr[i5];
            }
            bArr[i5] = 2;
        }
        int i6 = i3 - i4;
        while (i6 < i3) {
            tdu.A04[i6] = null;
            i6++;
        }
        tdu.A00 = i6;
        AbstractC56446S6v abstractC56446S6vA0d2 = abstractC56446S6v.A0d();
        C2JQ c2jq3 = tdu.A05;
        Object[] objArr = c2jq3.A03;
        long[] jArr = c2jq3.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j3 = jArr[i7];
                if ((AbstractC56224RyX.A0N(j3, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA09 = AbstractC56224RyX.A09(i7, length);
                    for (int i8 = 0; i8 < iA09; i8++) {
                        if ((j3 & 255) < 128) {
                            Object objA0g = AbstractC56224RyX.A0g(objArr, i7, i8);
                            AbstractC56446S6v abstractC56446S6v2 = abstractC56446S6vA0d2;
                            if (abstractC56446S6vA0d2 == null) {
                                abstractC56446S6v2 = abstractC56446S6v;
                            }
                            AbstractC56446S6v abstractC56446S6v3 = abstractC56446S6v2;
                            while (true) {
                                TDU tdu2 = abstractC56446S6v3.A01;
                                if ((tdu2 != null && AbstractC061004r.A0I(objA0g, tdu2.A04)) || (abstractC56446S6vA0d = abstractC56446S6v3.A0d()) == null) {
                                    break;
                                } else {
                                    abstractC56446S6v3 = abstractC56446S6vA0d;
                                }
                            }
                            C42121sv c42121sv2 = abstractC56446S6v3.A00;
                            if (c42121sv2 != null && (c2jq = (C2JQ) c42121sv2.A0A(objA0g)) != null) {
                                A01(c2jq, abstractC56446S6v2);
                            }
                        }
                        j3 >>= 8;
                    }
                    if (iA09 != 8) {
                        break;
                    } else if (i7 == length) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
        }
        c2jq3.A06();
        C2JQ c2jq4 = tdu.A01;
        Object[] objArr2 = c2jq4.A03;
        long[] jArr2 = c2jq4.A02;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i9 = 0;
            while (true) {
                long j4 = jArr2[i9];
                if ((((j4 ^ (-1)) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA092 = AbstractC56224RyX.A09(i9, length2);
                    for (int i10 = 0; i10 < iA092; i10++) {
                        if ((j4 & 255) < 128 && (c58734Tbl = (C58734Tbl) ((Reference) AbstractC56224RyX.A0g(objArr2, i9, i10)).get()) != null) {
                            if (zBZ2) {
                                c58734Tbl.A0c(false);
                            } else {
                                c58734Tbl.A0d(false);
                            }
                        }
                        j4 >>= 8;
                    }
                    if (iA092 != 8) {
                        break;
                    } else if (i9 == length2) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
        }
        c2jq4.A06();
    }

    public static final void A04(S7C s7c) {
        TH1 th1AYX;
        S7C s7c2 = s7c.A07;
        C58734Tbl c58734Tbl = s7c2 != null ? s7c2.A0K : null;
        C58734Tbl c58734Tbl2 = s7c.A0K;
        boolean zAreEqual = C24750yX.areEqual(c58734Tbl, c58734Tbl2);
        C56445S6u c56445S6u = c58734Tbl2.A0Y.A06;
        if (zAreEqual) {
            UCH uchB4P = c56445S6u.B4P();
            if (uchB4P == null || (th1AYX = uchB4P.AYX()) == null) {
                return;
            }
        } else {
            th1AYX = c56445S6u.A0B;
        }
        th1AYX.A02();
    }

    private int A0Y(AbstractC57098Sdp abstractC57098Sdp) {
        int iIntValue;
        if (this instanceof S81) {
            S81 s81 = (S81) this;
            S7F s7f = s81.A02;
            return s7f != null ? s7f.A03.A06(abstractC57098Sdp, Integer.MIN_VALUE) : AbstractC57408Smm.A00(abstractC57098Sdp, s81);
        }
        if (this instanceof S80) {
            S80 s80 = (S80) this;
            S7F s7f2 = s80.A00;
            if (s7f2 != null) {
                return s7f2.A0Y(abstractC57098Sdp);
            }
            C56445S6u c56445S6u = s80.A0K.A0Y.A06;
            Integer num = c56445S6u.A0C.A07;
            Integer num2 = C0RG.A00;
            TH1 th1 = c56445S6u.A0B;
            if (num == num2) {
                th1.A05 = true;
                if (th1.A03) {
                    c56445S6u.A0O = true;
                    c56445S6u.A0P = true;
                }
            } else {
                th1.A04 = true;
            }
            S80 s80AtB = c56445S6u.AtB();
            ((AbstractC56446S6v) s80AtB).A04 = true;
            c56445S6u.Bdc();
            ((AbstractC56446S6v) s80AtB).A04 = false;
            Number numberA0m = C18N.A0m(abstractC57098Sdp, th1.A02);
            if (numberA0m != null) {
                return numberA0m.intValue();
            }
            return Integer.MIN_VALUE;
        }
        S7F s7f3 = (S7F) this;
        if (this instanceof S7E) {
            iIntValue = AbstractC57408Smm.A00(abstractC57098Sdp, s7f3);
        } else {
            C56444S6t c56444S6t = s7f3.A05.A0K.A0Y.A05;
            C24750yX.A0F(c56444S6t);
            C58452TGr c58452TGr = c56444S6t.A06;
            Integer num3 = c58452TGr.A07;
            Integer num4 = C0RG.A01;
            TH1 th12 = c56444S6t.A05;
            if (num3 == num4) {
                th12.A05 = true;
                if (th12.A03) {
                    c58452TGr.A0E = true;
                    c58452TGr.A0F = true;
                }
            } else {
                th12.A04 = true;
            }
            S80 s80AtB2 = c56444S6t.AtB();
            S7F s7fA0j = s80AtB2.A0j();
            if (s7fA0j != null) {
                ((AbstractC56446S6v) s7fA0j).A04 = true;
            }
            c56444S6t.Bdc();
            S7F s7fA0j2 = s80AtB2.A0j();
            if (s7fA0j2 != null) {
                ((AbstractC56446S6v) s7fA0j2).A04 = false;
            }
            Number numberA0m2 = C18N.A0m(abstractC57098Sdp, th12.A02);
            iIntValue = numberA0m2 != null ? numberA0m2.intValue() : Integer.MIN_VALUE;
        }
        s7f3.A03.A08(abstractC57098Sdp, iIntValue);
        return iIntValue;
    }

    public final int A0Z(AbstractC57098Sdp abstractC57098Sdp) {
        int iA0Y;
        if (!(this instanceof S7C ? AnonymousClass001.A1S(((S7C) this).A06) : AnonymousClass001.A1S(((S7F) this).A01)) || (iA0Y = A0Y(abstractC57098Sdp)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return iA0Y + AbstractC36437HSs.A07(super.A02);
    }

    public InterfaceC60153UAx A0a() {
        return this instanceof S7C ? (S7C) this : ((S7F) this).A04;
    }

    public InterfaceC60141UAh A0b() {
        InterfaceC60141UAh interfaceC60141UAh;
        if (this instanceof S7C) {
            interfaceC60141UAh = ((S7C) this).A06;
            if (interfaceC60141UAh == null) {
                throw AnonymousClass001.A0P("Asking for measurement result of unmeasured layout modifier");
            }
        } else {
            interfaceC60141UAh = ((S7F) this).A01;
            if (interfaceC60141UAh == null) {
                throw AnonymousClass001.A0P("LookaheadDelegate has not been measured yet when measureResult is requested.");
            }
        }
        return interfaceC60141UAh;
    }

    public C58734Tbl A0c() {
        return (this instanceof S7C ? (S7C) this : ((S7F) this).A05).A0K;
    }

    public AbstractC56446S6v A0d() {
        if (this instanceof S7C) {
            return ((S7C) this).A08;
        }
        S7C s7c = ((S7F) this).A05.A08;
        if (s7c != null) {
            return s7c.A0j();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0e(InterfaceC60141UAh interfaceC60141UAh) {
        long jA00;
        long jBEH;
        C42121sv c42121sv = this.A00;
        if (this.A04) {
            return;
        }
        Function1 function1BBU = interfaceC60141UAh.BBU();
        if (function1BBU != null) {
            if (this.A02 != function1BBU) {
                jA00 = 9223372034707292159L;
                jBEH = 0;
            } else {
                if (!A00(this).A02) {
                    return;
                }
                InterfaceC60153UAx interfaceC60153UAxA0a = A0a();
                jA00 = AbstractC57428Sn7.A00(interfaceC60153UAxA0a.Beg(0L));
                jBEH = interfaceC60153UAxA0a.BEH();
                if (jA00 == A00(this).A00 && jBEH == A00(this).A01) {
                    return;
                }
            }
            C58726Tbd c58726Tbd = this.A07;
            if (c58726Tbd != null) {
                c58726Tbd.A00 = interfaceC60141UAh;
            } else {
                c58726Tbd = new C58726Tbd();
                c58726Tbd.A00 = interfaceC60141UAh;
                c58726Tbd.A01 = this;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A07 = c58726Tbd;
            }
            A03(this, c58726Tbd, jA00, jBEH);
            this.A02 = function1BBU;
            return;
        }
        if (c42121sv != null) {
            Object[] objArr = c42121sv.A04;
            long[] jArr = c42121sv.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA09 = AbstractC56224RyX.A09(i, length);
                        for (int i2 = 0; i2 < iA09; i2++) {
                            if ((j & 255) < 128) {
                                A01((C2JQ) AbstractC56224RyX.A0g(objArr, i, i2), this);
                            }
                            j >>= 8;
                        }
                        if (iA09 != 8) {
                            break;
                        } else if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            c42121sv.A0B();
        }
    }

    @Override // p000X.InterfaceC60176UCg
    public boolean BZ2() {
        return this instanceof S7F;
    }

    @Override // p000X.UCG
    public /* synthetic */ InterfaceC60141UAh BdY(Map map, Function1 function1, int i, int i2) {
        return BdZ(map, null, function1, i, i2);
    }

    @Override // p000X.UCG
    public InterfaceC60141UAh BdZ(Map map, Function1 function1, Function1 function12, int i, int i2) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C58708TbK(i, i2, 1, this, function12, function1, map);
        }
        AbstractC58463THh.A00(i, i2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ int Csv(float f) {
        return AbstractC58547TNg.A01(this, f);
    }

    @Override // p000X.UAA
    public /* synthetic */ float DF4(long j) {
        return AbstractC58469THq.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF5(float f) {
        return f / AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF9(long j) {
        return AbstractC58547TNg.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DFA(float f) {
        return f * AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFD(long j) {
        return AbstractC58547TNg.A02(this, j);
    }

    @Override // p000X.UAA
    public /* synthetic */ long DFE(float f) {
        return AbstractC58469THq.A01(this, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFF(float f) {
        return InterfaceC60178UCi.A00(this, f);
    }

    @Override // p000X.InterfaceC60092U7m
    public void DIm(boolean z) {
        AbstractC56446S6v abstractC56446S6vA0d = A0d();
        C58734Tbl c58734TblA0c = abstractC56446S6vA0d != null ? abstractC56446S6vA0d.A0c() : null;
        if (!C24750yX.areEqual(c58734TblA0c, A0c())) {
            if ((c58734TblA0c != null ? c58734TblA0c.A0Y.A07 : null) != C0RG.A0C) {
                if ((c58734TblA0c != null ? c58734TblA0c.A0Y.A07 : null) != C0RG.A0N) {
                    return;
                }
            }
        }
        this.A03 = z;
    }
}
