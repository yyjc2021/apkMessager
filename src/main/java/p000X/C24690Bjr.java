package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bjr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24690Bjr extends C1H4 {
    public FbUserSession A00;
    public UBW A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        String strA08 = AbstractC480029j.A08(c479229a, 2132034274);
        UBW ubw = this.A01;
        C24750yX.A0G(ubw, 0);
        boolean z = this.A06;
        DBB.A06(dbbA00, ubw, "", strA08, z);
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        int i3 = z ? 2132034273 : 2132034272;
        String str = this.A03;
        String strA09 = AbstractC480029j.A09(c479229a, str, i3);
        int iA00 = EnumC45451zD.A07.A00();
        C24750yX.A0G(migColorScheme, 0);
        AnonymousClass578 anonymousClass578A01 = D9Y.A01(migColorScheme, strA09, iA00, i, i2);
        ImmutableList.Builder builder = dbbA00.A03;
        builder.add((Object) anonymousClass578A01);
        if (!z && this.A05 && this.A04) {
            LightColorScheme.A00();
            builder.add((Object) D9Y.A01(migColorScheme, AbstractC480029j.A09(c479229a, str, 2132034271), i2, i, AbstractC22353AkE.A00()));
        }
        return dbbA00.A0A();
    }
}
