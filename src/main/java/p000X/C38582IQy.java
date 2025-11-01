package p000X;

import android.text.TextUtils;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IQy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38582IQy extends C1H4 {
    public static final long A06 = Double.doubleToRawLongBits(17.0d);
    public static final long A07 = AbstractC22357AkI.A05();
    public final EnumC40032Iyw A00;
    public final String A01;
    public final String A02;
    public final Function0 A03;
    public final boolean A04;
    public final boolean A05;

    public C38582IQy(EnumC40032Iyw enumC40032Iyw, String str, String str2, Function0 function0, boolean z, boolean z2) {
        C24750yX.A0G(str2, 2);
        this.A01 = str;
        this.A02 = str2;
        this.A05 = z;
        this.A04 = z2;
        this.A00 = enumC40032Iyw;
        this.A03 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA05 = AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A1O);
        Integer num = C0RG.A0C;
        C29X c29xA0P = AbstractC22361AkM.A0P(C61682qx.A00(null, num, zA1b ? 1 : 0, jA05), C43982KoZ.A00(this, 13));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C28u c28u = C28u.CENTER;
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num2, c28u, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A01;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0a;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V2.A00(new IQY(truncateAt, null, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str, null, null, null, 1, zA1b ? 1 : 0, zA1b));
        boolean z = this.A05;
        if (z) {
            String str2 = this.A02;
            c2h4A0V2.A00(new IQY(null, null, enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0i, c39687ItF, str2, null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b));
        }
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A0F(c41681s62, c2h4A0V2, c29xA01), c41681s62, c2h4A0V);
        if (!z) {
            c2h4A0P.A00(new IQY(null, null, enumC65342xb, null, EnumC40033Iyx.A2w, enumC40028Iys, c39687ItF, this.A02, null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b));
        }
        if (this.A04) {
            EnumC40032Iyw enumC40032Iyw = this.A00;
            Integer numA0B = AbstractC42038JuL.A0B(c2h4A0P, EnumC40033Iyx.A2w, null);
            long j = A06;
            AbstractC36440HSv.A16(c2h4A0P, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num, zA1b ? 1 : 0, j), num2, zA1b ? 1 : 0, j), C0RG.A09, zA1b ? 1 : 0, A07), enumC40032Iyw, numA0B);
        }
        c2h4A0V.A00(C2H5.A0V(c41681s62, c2h4A0P));
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0P);
    }
}
