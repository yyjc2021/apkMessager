package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bps, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25063Bps extends C1H4 {
    public static final long A07 = AbstractC22357AkI.A07();
    public static final long A08;
    public static final long A09;
    public static final long A0A;
    public MigColorScheme A00;
    public Set A01;
    public Set A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    static {
        long jA0B = AbstractC165627oS.A0B();
        A08 = jA0B;
        A0A = AbstractC165617oR.A06();
        A09 = jA0B;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, A07);
        long j = A08;
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A07, zA1b ? 1 : 0, j);
        long j2 = A0A;
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(A09), AbstractC22352AkD.A0f(j2), AbstractC22352AkD.A0f(j2));
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(j);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        if (this.A06) {
            AnonymousClass655.A00(new C25081BqA(null, EnumC34131dQ.A1r, null, this.A00, !this.A02.isEmpty() ? C0RG.A01 : C0RG.A00, C0RG.A00, AbstractC480029j.A08(anonymousClass655A0Y, 2132033052), C22605AoO.A01(this, 40), Integer.MAX_VALUE), anonymousClass655A0Y, Integer.valueOf(zA1b ? 1 : 0), zA1b);
        }
        if (this.A05) {
            MigColorScheme migColorScheme = this.A00;
            String strA08 = AbstractC480029j.A08(anonymousClass655A0Y, 2132030471);
            Set set = this.A01;
            CJ6 cj6 = CJ6.A02;
            EnumC34131dQ enumC34131dQ = set.contains(cj6) ? EnumC34131dQ.A2J : null;
            Integer numA0t = AbstractC22354AkF.A0t(set.contains(cj6) ? 1 : 0);
            C22605AoO c22605AoOA01 = C22605AoO.A01(this, 41);
            Integer num = C0RG.A00;
            AnonymousClass655.A00(new C25081BqA(null, enumC34131dQ, null, migColorScheme, numA0t, num, strA08, c22605AoOA01, Integer.MAX_VALUE), anonymousClass655A0Y, 1, zA1b);
            String strA082 = AbstractC480029j.A08(anonymousClass655A0Y, 2132035258);
            CJ6 cj62 = CJ6.A03;
            AnonymousClass655.A00(new C25081BqA(null, set.contains(cj62) ? EnumC34131dQ.A2J : null, null, migColorScheme, set.contains(cj62) ? C0RG.A01 : num, num, strA082, C22605AoO.A01(this, 42), Integer.MAX_VALUE), anonymousClass655A0Y, AbstractC22354AkF.A0s(), zA1b);
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA002, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, c2h6A0f, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
    }
}
