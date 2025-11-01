package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bdq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24317Bdq extends C1H4 {
    public FbUserSession A00;
    public BQY A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        C24750yX.A0G(c479229a, 0);
        C51982Sb c51982SbA0Q = AbstractC22364AkP.A0Q();
        C22957AuU c22957AuUA05 = C22945AuI.A05(c479229a.A06);
        c22957AuUA05.A15(this.A02.AlR());
        c22957AuUA05.A01.A02 = c51982SbA0Q;
        c22957AuUA05.A0Y(1.0f);
        c22957AuUA05.A0Z(1.0f);
        c22957AuUA05.A0T();
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A05(this.A02);
        AbstractC22354AkF.A1U(c1083656wA0c, c479229a, 2132018222);
        BQY bqy = this.A01;
        Integer num = bqy.A01;
        Integer num2 = C0RG.A00;
        c1083656wA0c.A07(((num != num2 || (l2 = bqy.A02) == null) && (num != C0RG.A01 || (l2 = bqy.A03) == null)) ? (num != C0RG.A0C || (l = bqy.A04) == null) ? null : D9S.A00(l.longValue()).A01 : D9S.A02("h:mm a", D9S.A03(l2.longValue())));
        c1083656wA0c.A01();
        InterfaceC163557ke interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0c);
        Integer num3 = this.A01.A01;
        Integer num4 = C0RG.A0C;
        String strA08 = AbstractC480029j.A08(c479229a, num3 == num4 ? 2132018202 : 2132018217);
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        c1083656wA0c2.A05(this.A02);
        c1083656wA0c2.A08(strA08);
        BQY bqy2 = this.A01;
        Integer num5 = bqy2.A01;
        c1083656wA0c2.A07((num5 != num2 || bqy2.A02 == null) ? (num5 != C0RG.A01 || (l4 = bqy2.A03) == null) ? (num5 != num4 || (l3 = bqy2.A04) == null) ? null : D9S.A00(l3.longValue()).A00 : AbstractC480029j.A09(c479229a, D9S.A01(l4.longValue()).A00, 2132018219) : AbstractC480029j.A08(c479229a, 2132018218));
        c1083656wA0c2.A01();
        InterfaceC163557ke interfaceC163557keA0W2 = AbstractC22353AkE.A0W(c1083656wA0c2);
        FbUserSession fbUserSession = this.A00;
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        String strA082 = AbstractC480029j.A08(c479229a, 2132018214);
        C29T c29t = C29T.A09;
        C29V c29v = C29V.A06;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 0);
        C57A c57aA01 = C5Z0.A01(new C22959AuW(7, fbUserSession, c479229a, this), migColorScheme);
        AnonymousClass578 anonymousClass578 = new AnonymousClass578();
        anonymousClass578.A03 = -1L;
        anonymousClass578.A07 = strA082;
        anonymousClass578.A05 = c29t;
        anonymousClass578.A04 = c29v;
        anonymousClass578.A01 = i;
        anonymousClass578.A02 = i2;
        anonymousClass578.A00 = i2;
        anonymousClass578.A06 = migColorScheme;
        anonymousClass578.A08 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22957AuUA05.A2O(ImmutableList.m413of((Object) interfaceC163557keA0W, (Object) interfaceC163557keA0W2, (Object) new AnonymousClass575(anonymousClass578, c57aA01)));
        return C22957AuU.A06(c22957AuUA05);
    }
}
