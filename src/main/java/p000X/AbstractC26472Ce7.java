package p000X;

import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ce7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26472Ce7 {
    public static C23889BPq A00(IFB ifb) {
        C23889BPq c23889BPq;
        int iIntValue;
        C24750yX.A0G(ifb, 0);
        Integer num = C0RG.A00;
        C4EY c4eyA00 = C41051qp.A00(num);
        if (ifb.A07 || (iIntValue = ifb.A02.intValue()) == 0) {
            long jA0B = AbstractC165627oS.A0B();
            int i = c4eyA00.AGq(EnumC41031qn.A1a).A01;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(17.0d);
            c4eyA00.AGq(EnumC41031qn.A16);
            long jA0G = AbstractC165627oS.A0G();
            long jA0E = AbstractC165627oS.A0E();
            long jA07 = AbstractC22358AkJ.A07();
            C29T c29t = C29T.A03;
            int i2 = c4eyA00.AGq(EnumC41031qn.A25).A01;
            long jA05 = AbstractC22352AkD.A05(c4eyA00.AIj(num));
            long jA04 = AbstractC165617oR.A04();
            c23889BPq = new C23889BPq();
            c23889BPq.A02 = C01882._name_removed__res_0x7f190026;
            c23889BPq.A06 = jA0B;
            c23889BPq.A00 = i;
            c23889BPq.A0C = jDoubleToRawLongBits;
            c23889BPq.A0D = jA0G;
            c23889BPq.A0B = jA0G;
            c23889BPq.A0A = jA0B;
            c23889BPq.A07 = jA0E;
            c23889BPq.A08 = jA0G;
            c23889BPq.A04 = jA07;
            c23889BPq.A0E = c29t;
            c23889BPq.A01 = i2;
            c23889BPq.A03 = jA05;
            c23889BPq.A09 = jA04;
            c23889BPq.A05 = jA0G;
            c23889BPq.A0F = false;
            c23889BPq.A0G = false;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            long jA06 = AbstractC165617oR.A06();
            int i3 = c4eyA00.AGq(EnumC41031qn.A1a).A01;
            long jA08 = AbstractC22358AkJ.A08();
            c4eyA00.AGq(EnumC41031qn.A16);
            long jA052 = AbstractC22357AkI.A05();
            long jA0G2 = AbstractC165627oS.A0G();
            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(22.0d);
            long jA0D = AbstractC165627oS.A0D();
            C29T c29t2 = C29T.A05;
            long jA042 = AbstractC165617oR.A04();
            long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(-6.0d);
            c23889BPq = new C23889BPq();
            c23889BPq.A02 = C01882._name_removed__res_0x7f190126;
            c23889BPq.A06 = jA06;
            c23889BPq.A00 = i3;
            c23889BPq.A0C = jA08;
            c23889BPq.A0D = jA052;
            c23889BPq.A0B = jA0G2;
            c23889BPq.A0A = jA0G2;
            c23889BPq.A07 = jDoubleToRawLongBits2;
            c23889BPq.A08 = jA0G2;
            c23889BPq.A04 = jA0D;
            c23889BPq.A0E = c29t2;
            c23889BPq.A01 = 0;
            c23889BPq.A03 = jA042;
            c23889BPq.A09 = jDoubleToRawLongBits3;
            c23889BPq.A05 = jA042;
            c23889BPq.A0F = true;
            c23889BPq.A0G = true;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23889BPq;
    }
}
