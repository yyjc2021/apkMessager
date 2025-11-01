package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Blh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24804Blh extends C1H4 {
    public FbUserSession A00;
    public BQM A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        C27464CvY c27464CvY = (C27464CvY) C2J4.A00(c479229a, C29228DpF.A00, AbstractC22352AkD.A1b(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvY.A00(c41681s6, migColorScheme);
        CJ8 cj8 = CJ8.REGULAR;
        Integer num = C0RG.A00;
        String strA082 = AbstractC480029j.A08(c479229a, 2132034495);
        BQM bqm = this.A01;
        if (bqm == null || (strA08 = bqm.A03) == null) {
            strA08 = AbstractC480029j.A08(c479229a, 2132034494);
        }
        C24750yX.A0G(strA08, 0);
        String strA083 = AbstractC480029j.A08(c479229a, 2132034493);
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        C24750yX.A0G(migColorScheme, 0);
        dbbA00.A0F(new C27378Ctr(null, null, DRS.A00(this, 22), AbstractC22601AoK.A01(enumC45771zl, migColorScheme, strA083), cj8, strA082, strA08, num, "android.widget.Button", null, 0L, true, false, false));
        if (this.A09) {
            DBB.A06(dbbA00, DRS.A00(this, 23), AbstractC480029j.A08(c479229a, 2132034356), AbstractC480029j.A08(c479229a, 2132034357), this.A07);
        }
        if (this.A0A) {
            DBB.A06(dbbA00, DRS.A00(this, 24), AbstractC480029j.A08(c479229a, 2132034352), AbstractC480029j.A08(c479229a, 2132034351), this.A08);
        }
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29960E3b.A00(this, 35));
        C29Y c29y = C29X.A02;
        return DBB.A00(c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC165627oS.A0Y(AbstractC22363AkO.A0Q(null, num, 100.0f, 0), num, function1A01), dbbA00);
    }
}
