package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BfA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24399BfA extends C1H4 {
    public FbUserSession A00;
    public C27158Cpp A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A02;
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        boolean z = this.A03;
        AbstractC22354AkF.A1U(c1083656wA0c, c479229a, z ? 2132026083 : 2132026081);
        c1083656wA0c.A04(z ? EnumC1083756x.DESTRUCTIVE : EnumC1083756x.REGULAR);
        c1083656wA0c.A05(migColorScheme);
        DRS.A02(c1083656wA0c, this, 139);
        InterfaceC163557ke interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0c);
        int iA03 = AbstractC22355AkG.A03(migColorScheme, 0);
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) interfaceC163557keA0W, (Object) D9Y.A00(C29V.A0B, C29T.A02, migColorScheme, AbstractC480029j.A08(c479229a, this.A03 ? 2132026082 : 2132026080), iA03, AbstractC22353AkE.A01(), AbstractC22353AkE.A00(), -1L, false));
        C24750yX.A0C(immutableListM412of);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c479229a.A06);
        c22957AuUA05.A2O(immutableListM412of);
        AbstractC22353AkE.A1G(c22957AuUA05, migColorScheme);
        c22957AuUA05.A0K();
        return C22957AuU.A06(c22957AuUA05);
    }
}
