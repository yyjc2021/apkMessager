package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bku, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24755Bku extends C1H4 {
    public FbUserSession A00;
    public TriState A01;
    public TriState A02;
    public C2CD A03;
    public C27102Cot A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A05;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        C2CD c2cd = this.A03;
        boolean z = this.A07;
        C24750yX.A0G(migColorScheme, 3);
        C1089559q c1089559q = new C1089559q();
        c1089559q.A00 = c2cd;
        c1089559q.A02 = z;
        c1089559q.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DBB.A08(dbbA00, c1089559q);
        dbbA00.A0G(DRS.A00(this, 28), AbstractC480029j.A08(c479229a, this.A06 ? 2132019000 : 2132018999));
        if (this.A08) {
            dbbA00.A0G(DRS.A00(this, 29), AbstractC480029j.A08(c479229a, 2132019005));
        }
        TriState triState = this.A01;
        if (triState.isSet()) {
            dbbA00.A0J(DRS.A00(this, 30), AbstractC480029j.A08(c479229a, 2132018998), triState.asBoolean());
            dbbA00.A0C(2132018997);
        }
        TriState triState2 = this.A02;
        if (triState2.isSet()) {
            dbbA00.A0J(DRS.A00(this, 31), AbstractC480029j.A08(c479229a, 2132019003), triState2.asBoolean());
            dbbA00.A0C(2132019002);
        }
        return dbbA00.A0A();
    }
}
