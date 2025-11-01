package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.Bqx */
/* loaded from: classes6.dex */
public final class C25130Bqx extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final long A0A;
    public final C4H5 A0B;
    public final ImmutableList A0C;

    public /* synthetic */ C25130Bqx(C4H5 c4h5, ImmutableList immutableList, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        long jA07 = AbstractC22357AkI.A07();
        long jA0G = AbstractC165627oS.A0G();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(53.0d);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(28.0d);
        this.A01 = i;
        this.A00 = i2;
        this.A02 = i3;
        this.A07 = jA07;
        this.A03 = i4;
        this.A04 = i5;
        this.A05 = i6;
        this.A0C = immutableList;
        this.A06 = i7;
        this.A08 = jA0G;
        this.A09 = jDoubleToRawLongBits;
        this.A0A = jDoubleToRawLongBits2;
        this.A0B = c4h5;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA0k = AbstractC22357AkI.A0k(c479229a, this, new Object[]{Integer.valueOf(this.A02), AbstractC22352AkD.A0f(this.A07)}, 17);
        Object objA0k2 = AbstractC22357AkI.A0k(c479229a, this, new Object[]{Integer.valueOf(this.A05), AbstractC22352AkD.A0f(this.A09)}, 18);
        C29Y c29y = C29X.A02;
        int i = this.A03;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(i), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(null, num2, "android.widget.Button", 0);
        long j = this.A0A;
        Integer num3 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA01, num3, 0, j);
        Integer num4 = C0RG.A06;
        AbstractC49322Fi.A00(c2ggA05, C61682qx.A00(AbstractC22360AkL.A0U(AbstractC22361AkM.A0L(AbstractC165637oT.A0R(c29xA00, num4, 2, false), 1), C0RG.A0u, 1), C0RG.A09, 0, this.A08));
        int i2 = this.A04;
        c2ggA05.A2P(i2);
        c2ggA05.A2S(this.A06);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C29X c29xA012 = C61692qy.A01(null, num, objA0k2, 2);
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        C29X c29xA002 = C61682qx.A00(AbstractC22362AkN.A0c(c29xA012, enumC45451zD, num4, 0), C0RG.A07, 0, C18O.A05(enumC45451zD));
        Integer num5 = C0RG.A0N;
        C29X c29xA003 = C61672qw.A00(c29xA002, num5, 63.3f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator<E> it = this.A0C.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            AnonymousClass700 anonymousClass700 = (AnonymousClass700) next;
            int i5 = anonymousClass700.A00;
            if (i5 == 0) {
                throw AnonymousClass001.A0L("Failed requirement.");
            }
            boolean zA1P = AnonymousClass001.A1P(i3, this.A01);
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V2);
            AbstractC22361AkM.A1D(c2ggA0K, AbstractC22360AkL.A0W(C61682qx.A00(AbstractC22361AkM.A0O(C61692qy.A01(C61692qy.A01(C61692qy.A01(null, num2, "android.widget.Button", 0), num, zA1P ? objA0k : null, 2), num5, AbstractC480029j.A08(c2h4A0V2, anonymousClass700.A01), 0), num2, 1), num3, 0, j), new C22393Akt(19, anonymousClass700, this), 2), num4, Boolean.valueOf(zA1P), 2);
            c2ggA0K.A2P(zA1P ? this.A00 : i2);
            c2ggA0K.A2S(i5);
            AbstractC165617oR.A17(c2ggA0K, c2h4A0V2);
            i3 = i4;
        }
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0d);
    }
}
