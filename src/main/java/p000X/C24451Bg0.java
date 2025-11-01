package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Bg0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24451Bg0 extends C1H4 {
    public int A00;
    public int A01;
    public C29X A02;
    public CZE A03;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0137 A[LOOP:0: B:19:0x00cc->B:39:0x0137, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016a A[EDGE_INSN: B:53:0x016a->B:51:0x016a BREAK  A[LOOP:0: B:19:0x00cc->B:39:0x0137], SYNTHETIC] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        C49302Fg c49302FgA0e;
        int i2;
        int i3;
        int i4;
        int i5;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29659DwE.A00);
        int i6 = this.A01;
        int i7 = i6 - 1;
        boolean zA1W = AbstractC165627oS.A1W(i6, 2);
        C123285rG c123285rG = new C123285rG();
        c123285rG.A02 = new C51912Ru(200.0d, 20.0d);
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "dot_container");
        c51932RwA00.A03(C2IU.A07);
        AbstractC165607oQ.A1R(c51932RwA00, MapboxConstants.ANIMATION_DURATION);
        C2S1.A00(c479229a, new C123295rH(c123285rG, c51932RwA00));
        C2JI.A00(c479229a, new C43763Kkl(15, c2jgA00, this), AnonymousClass001.A1Z(this.A00));
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        C29X c29x = this.A02;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A01, 0.0f, 1);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0q);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 0.0f, 1);
        int i8 = 8;
        if (zA1W) {
            if (iA08 == 1) {
                CZE cze = this.A03;
                i4 = cze.A05 + 8 + cze.A04;
                i5 = cze.A01 * 2;
            } else if (iA08 == 2) {
                CZE cze2 = this.A03;
                i4 = cze2.A05 + 8;
                i5 = cze2.A01;
            }
            i8 = i4 + i5;
        }
        long jA05 = AbstractC22352AkD.A05(i8);
        int i9 = 8;
        if (zA1W) {
            int i10 = i7 - 2;
            if (iA08 == i7 - 1) {
                CZE cze3 = this.A03;
                i2 = cze3.A05 + 8 + cze3.A04;
                i3 = cze3.A01 * 2;
            } else if (iA08 == i10) {
                CZE cze4 = this.A03;
                i2 = cze4.A05 + 8;
                i3 = cze4.A01;
            }
            i9 = i2 + i3;
        }
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA00, AbstractC165607oQ.A0s(C0RG.A1G, 0, jA05), 0, AbstractC22352AkD.A05(i9));
        C28u c28u = C28u.FLEX_START;
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0U, num2, c28u, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, c29xA01, enumC51922Rv, "dot_container");
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (i7 >= 0) {
            int i11 = 0;
            while (true) {
                if (!zA1W) {
                    i = this.A03.A03;
                    if (i != 0) {
                        c49302FgA0e = null;
                    } else if (zA1W) {
                        boolean z = i11 - iA08 > 2;
                        String strA0V = AbstractC10760Rg.A0V("dot_", i11);
                        int i12 = this.A00;
                        CZE cze5 = this.A03;
                        int i13 = i11 == i12 ? cze5.A00 : cze5.A02;
                        C62O c62oA0T = AbstractC22353AkE.A0T();
                        c62oA0T.setShape(1);
                        c62oA0T.setColor(i13);
                        long jA052 = AbstractC22352AkD.A05(i);
                        C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num, 0, jA052), num2, 0, jA052), C0RG.A0B, 0, (i11 == i7 || z) ? AbstractC165617oR.A04() : AbstractC22352AkD.A05(cze5.A01));
                        C41681s6 c41681s62 = c2h4A0V.A00;
                        c49302FgA0e = AbstractC22354AkF.A0e(AbstractC165627oS.A0X(c41681s62, c29xA002, enumC51922Rv, strA0V), AbstractC165637oT.A0X(c62oA0T, c41681s62));
                    }
                    c2h4A0V.A00(c49302FgA0e);
                    if (i11 == i7) {
                        break;
                    }
                    i11++;
                } else {
                    int iAbs = Math.abs(i11 - iA08);
                    if (iAbs > 1) {
                        if (iAbs == 2) {
                            i = this.A03.A04;
                        } else {
                            if (iAbs <= 3) {
                                i = this.A03.A05;
                            }
                            c49302FgA0e = null;
                            c2h4A0V.A00(c49302FgA0e);
                            if (i11 == i7) {
                            }
                        }
                    }
                    if (i != 0) {
                    }
                    c2h4A0V.A00(c49302FgA0e);
                    if (i11 == i7) {
                    }
                }
            }
        }
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0X);
    }
}
