package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bjj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24682Bjj extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public EnumC198219Yb A03;
    public C26153CUi A04;
    public MigColorScheme A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gb = (C1GB) C29680DwZ.A00(c479229a, this, AbstractC22355AkG.A1b(c479229a), 46);
        int i = this.A06 ? 2132033920 : this.A03.modeDescriptionId;
        int i2 = this.A01;
        int i3 = this.A00;
        MigColorScheme migColorScheme = this.A05;
        C24750yX.A0G(migColorScheme, 4);
        C24385Bew c24385Bew = new C24385Bew();
        c24385Bew.A00 = i2;
        c24385Bew.A01 = i3;
        c24385Bew.A02 = i;
        c24385Bew.A03 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6);
        c2h4A0O.A00(c24385Bew);
        return C2H5.A0M(c41681s6, c2h4A0O, null, enumC49622Gn);
    }
}
