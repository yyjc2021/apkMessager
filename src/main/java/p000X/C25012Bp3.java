package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bp3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25012Bp3 extends C1H4 {
    public E8Q A00;
    public MigColorScheme A01;
    public Integer A02;
    public List A03;
    public List A04;
    public static final long A07 = AbstractC22357AkI.A07();
    public static final long A06 = AbstractC165627oS.A0D();
    public static final float A05 = AbstractC165607oQ.A02(EnumC45451zD.A06);

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0173  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String str;
        AnonymousClass271 anonymousClass271A0c;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22377Akd(this, 11));
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(0), 2));
        Integer num2 = C0RG.A01;
        C29X c29xA0K = AbstractC165637oT.A0K(C61692qy.A01(c29xA0d, num2, "android.widget.AbsListView", 0), AbstractC165607oQ.A0r(0, AbstractC165627oS.A0E()), 0, AbstractC22359AkK.A06());
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = this.A04;
        Iterator it = AbstractC16250gj.A1J(list).iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            List list2 = (List) c2jgA00.A00();
            boolean zA1U = list2 != null ? AnonymousClass001.A1U(list2.get(iA03)) : false;
            long j = A07;
            Integer num3 = C0RG.A0C;
            C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0s(num3, 0, j), num, 0);
            int iIntValue = this.A02.intValue();
            if (iIntValue == 1) {
                str = "android.widget.RadioButton";
            } else if (iIntValue == 2) {
                str = "android.widget.CompoundButton";
            } else {
                if (iIntValue != 0) {
                    throw C18N.A16();
                }
                str = "android.widget.Button";
            }
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(C61692qy.A01(c29xA0a, num2, str, 0), num2, 2, true), new C29726DxJ(iA03, 0, this, c2jgA00, zA1U), 2);
            C41681s6 c41681s62 = c2h4A0V.A00;
            Object objA03 = list.get(iA03);
            if (this.A02 == num) {
                if (objA03 != null) {
                }
                C29X c29xA01 = C61692qy.A01(c29xA0W, C0RG.A15, new C22409Al9(17, this, zA1U), 0);
                C28u c28u = C28u.CENTER;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                if (this.A03 == null) {
                    C41681s6 c41681s63 = c2h4A0V2.A00;
                    C29X c29xA0U = AbstractC22360AkL.A0U(null, num3, 1);
                    long j2 = A06;
                    C29X c29xA0N = AbstractC165637oT.A0N(C61682qx.A00(c29xA0U, num3, 0, j2), AbstractC165607oQ.A0s(num, 0, j2), num, c28u, 1);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                    C22976Aun c22976Aun = new C22976Aun(c41681s63, new C22975Aum());
                    C22975Aum c22975Aum = c22976Aun.A01;
                    c22975Aum.A00 = fbUserSessionA0G;
                    BitSet bitSet = c22976Aun.A02;
                    bitSet.set(0);
                    Integer num4 = this.A02;
                    EnumC34131dQ enumC34131dQ = (num4 == num2 && zA1U) ? EnumC34131dQ.A20 : (num4 == num3 && zA1U) ? EnumC34131dQ.A1p : EnumC34131dQ.A1z;
                    EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
                    EnumC45781zm enumC45781zm = zA1U ? EnumC45781zm.A02 : EnumC45781zm.A0K;
                    MigColorScheme migColorScheme = this.A01;
                    C24750yX.A0G(migColorScheme, 0);
                    c22975Aum.A01 = new C57C(enumC34131dQ, enumC45771zl, enumC45781zm, migColorScheme, "", 0);
                    bitSet.set(1);
                    anonymousClass271A0c = AbstractC165607oQ.A0c(c22976Aun.A2N(), c41681s63, c2h4A0V3, c29xA0N);
                } else {
                    anonymousClass271A0c = null;
                }
                c2h4A0V2.A00(anonymousClass271A0c);
                MigColorScheme migColorScheme2 = this.A01;
                String strA0w = C18N.A0w(this.A04, iA03);
                float f = this.A03 == null ? A05 : 0.0f;
                C24750yX.A0G(migColorScheme2, 1);
                C24750yX.A0G(strA0w, 2);
                C33E c33e = new C33E();
                c33e.A01 = migColorScheme2;
                c33e.A02 = strA0w;
                c33e.A00 = f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22359AkK.A1J(c33e, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
            } else {
                String strA0A = AbstractC480029j.A0A(c2h4A0V, new Object[]{objA03, String.valueOf(iA03 + 1), String.valueOf(this.A04.size())}, 2132024715);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AbstractC49542Gf.A08(strA0A, sbA0k, true);
                objA03 = C24750yX.A03(sbA0k);
            }
            c29xA0W = AbstractC165637oT.A0U(c29xA0W, objA03, 0);
            C29X c29xA012 = C61692qy.A01(c29xA0W, C0RG.A15, new C22409Al9(17, this, zA1U), 0);
            C28u c28u2 = C28u.CENTER;
            C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s62);
            if (this.A03 == null) {
            }
            c2h4A0V22.A00(anonymousClass271A0c);
            MigColorScheme migColorScheme22 = this.A01;
            String strA0w2 = C18N.A0w(this.A04, iA03);
            if (this.A03 == null) {
            }
            C24750yX.A0G(migColorScheme22, 1);
            C24750yX.A0G(strA0w2, 2);
            C33E c33e2 = new C33E();
            c33e2.A01 = migColorScheme22;
            c33e2.A02 = strA0w2;
            c33e2.A00 = f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22359AkK.A1J(c33e2, c41681s62, c2h4A0V22, c2h4A0V, c29xA012);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0K);
    }
}
