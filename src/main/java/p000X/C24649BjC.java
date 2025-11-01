package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import java.util.Collection;
import java.util.List;

/* renamed from: X.BjC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24649BjC extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Note A02;
    public BS3 A03;
    public C27046Cnx A04;
    public List A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29541DuK.A00);
        C2JI.A00(c479229a, C29679DwY.A00(this, c2jgA00, 46), new Object[]{this.A05});
        long jA07 = AbstractC22359AkK.A07();
        C23172AyO c23172AyO = new C23172AyO(this);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC22357AkI.A07());
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA07);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC16250gj.A1J((Collection) c2jgA00.A00()), C22663ApP.A01(c2jgA00, 34), new C22449Alp(20, c2jgA00, this));
        return new C120995n2(c23172AyO, null, null, null, null, c29xA00, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, c2h6A0f, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
