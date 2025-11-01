package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bit, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24630Bit extends C1H4 {
    public int A00;
    public EnumC25946CKs A01;
    public MigColorScheme A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        boolean z;
        AnonymousClass271 anonymousClass271A0J;
        EnumC34131dQ enumC34131dQ;
        int i2;
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C22690Apq.A01(this, 0));
        C29Y c29y = C29X.A02;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.RadioButton", 0)), C0RG.A08, 0, true);
        boolean z2 = this.A05;
        int i3 = z2 ? 2132029529 : 2132029530;
        int iOrdinal = this.A01.ordinal();
        if (iOrdinal == 1) {
            i = 2132029533;
        } else {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            i = 2132029534;
        }
        C29X c29xA0U = AbstractC165637oT.A0U(c29xA0R, AbstractC480029j.A09(c479229a, AbstractC480029j.A08(c479229a, i), i3), 0);
        boolean z3 = this.A04;
        if (!z3) {
            z = z2 ? false : true;
        }
        Integer num = C0RG.A1G;
        if (!z) {
            function1A01 = null;
        }
        C29X c29xA0R2 = AbstractC165637oT.A0R(C61692qy.A01(c29xA0U, num, function1A01, 2), C0RG.A0F, 2, !z3);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A00 == 0) {
            anonymousClass271A0J = null;
        } else {
            Integer num2 = C0RG.A00;
            C29X c29xA00 = C61672qw.A00(null, num2, 100.0f, 0);
            long jA07 = AbstractC22356AkH.A07();
            Integer num3 = C0RG.A0C;
            C29X c29xA0O = AbstractC165637oT.A0O(C61682qx.A00(c29xA00, num3, 0, jA07), num, 60.0d, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            anonymousClass271A0J = AbstractC165617oR.A0J(C2H5.A0q(c2h4A0V2.A00, AbstractC165637oT.A0Q(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num3, 0, jA07), num2, 100.0f, 0), num2, this.A02.Aw9(), 2)), c41681s62, c2h4A0V2, c29xA0O);
        }
        c2h4A0V.A00(anonymousClass271A0J);
        int iOrdinal2 = this.A01.ordinal();
        if (iOrdinal2 == 1) {
            enumC34131dQ = EnumC34131dQ.A3e;
        } else {
            if (iOrdinal2 != 0) {
                throw C18N.A16();
            }
            enumC34131dQ = EnumC34131dQ.A47;
        }
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        boolean z4 = this.A04;
        EnumC45781zm enumC45781zm = z4 ? EnumC45781zm.A0G : EnumC45781zm.A0J;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 0);
        C57C c57c = new C57C(enumC34131dQ, enumC45771zl, enumC45781zm, migColorScheme, null, 2);
        boolean z5 = this.A05;
        EnumC34131dQ enumC34131dQ2 = z5 ? EnumC34131dQ.A1p : EnumC34131dQ.A1z;
        EnumC45781zm enumC45781zm2 = z4 ? EnumC45781zm.A0G : z5 ? EnumC45781zm.A02 : EnumC45781zm.A0K;
        C1083556v c1083556v = new C1083556v();
        c1083556v.A01 = enumC34131dQ2;
        c1083556v.A02 = enumC45771zl;
        c1083556v.A03 = enumC45781zm2;
        c1083556v.A05 = null;
        c1083556v.A00 = 2;
        c1083556v.A04 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
        c58hA0X.A0Z(0.0f);
        c58hA0X.A0Y(0.0f);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = this.A00;
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A0C = !z4;
        int iOrdinal3 = this.A01.ordinal();
        if (iOrdinal3 == 1) {
            i2 = 2132029533;
        } else {
            if (iOrdinal3 != 0) {
                throw C18N.A16();
            }
            i2 = 2132029534;
        }
        AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V, i2);
        c1083656wA0c.A01();
        c1083656wA0c.A03 = c57c;
        AbstractC22355AkG.A1S(c1083656wA0c, c1083556v);
        AbstractC22359AkK.A1L(c2h4A0V, c1083656wA0c.A00(), c58hA0X);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0R2);
    }
}
