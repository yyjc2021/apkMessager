package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bjs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24691Bjs extends C1H4 {
    public FbUserSession A00;
    public E82 A01;
    public E85 A02;
    public MigColorScheme A03;
    public ImmutableList A04;
    public Function0 A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, Double.doubleToRawLongBits(108.0d));
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA00, num, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_EVENLY;
        long jA0B = AbstractC165627oS.A0B();
        long jA03 = AbstractC22363AkO.A03();
        Integer num2 = C0RG.A0G;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, jA0B), zA1b ? 1 : 0, jA03);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA0Y, num, c28u, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator<E> it = this.A04.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C24750yX.A0F(strA0h);
            c2h4A0V2.A00(new C25190Brv(fbUserSession, C61682qx.A00(null, num2, zA1b ? 1 : 0, AbstractC26651ChL.A00), this.A02, strA0h, E1G.A00, AbstractC165627oS.A0D(), zA1b, zA1b));
        }
        MigColorScheme migColorScheme = this.A03;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22819AsD(this, 4));
        int iA04 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
        C24955Bo8 c24955Bo8 = new C24955Bo8();
        c24955Bo8.A00 = fbUserSession;
        c24955Bo8.A03 = migColorScheme;
        c24955Bo8.A01 = c49332FjA0b;
        c24955Bo8.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24955Bo8);
        c2h4A0V.A00(C2H5.A0o(c41681s62, c2h4A0V2, c29xA01, enumC49622Gn));
        C29X c29xA0K = AbstractC165637oT.A0K(C61692qy.A01(null, num, C28u.STRETCH, 1), AbstractC165607oQ.A0r(zA1b ? 1 : 0, jA03), zA1b ? 1 : 0, jA03);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA012 = C61692qy.A01(null, num, c28u, 1);
        MigColorScheme migColorScheme2 = this.A03;
        boolean z = this.A06;
        E82 e82 = this.A01;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme2, iA04);
        C24997Boo c24997Boo = new C24997Boo();
        c24997Boo.A00 = fbUserSession;
        c24997Boo.A03 = migColorScheme2;
        c24997Boo.A04 = z;
        c24997Boo.A01 = c29xA012;
        c24997Boo.A02 = e82;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c24997Boo, c41681s62, c2h4A0V3, c2h4A0V, c29xA0K);
        AbstractC22356AkH.A1F(c2h4A0V, null, this.A03, zA1b ? 1 : 0);
        return C2H5.A0C(c41681s6, c2h4A0V, c29xA0P);
    }
}
