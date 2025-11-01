package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Bb6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24147Bb6 extends C1H4 {
    public FbUserSession A00;
    public C5C9 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C22736Aqj c22736AqjA06 = C22735Aqi.A06(c41681s6A0I);
        FbUserSession fbUserSession = this.A00;
        c22736AqjA06.A2R(fbUserSession);
        C5C9 c5c9 = this.A01;
        c22736AqjA06.A2T(c5c9.A04);
        c22736AqjA06.A2U(c5c9.A05);
        C109215Aq c109215AqA05 = C109205Ap.A05(c41681s6A0I);
        c109215AqA05.A2P(fbUserSession);
        c109215AqA05.A2Q(((AbstractC158997cu) c5c9).A00);
        c22736AqjA06.A2S(c109215AqA05.A2N());
        int i = c5c9.A00;
        C22735Aqi c22735Aqi = c22736AqjA06.A01;
        c22735Aqi.A00 = i;
        c22735Aqi.A01 = AbstractC165617oR.A02(c479229a, c5c9.A02);
        c22735Aqi.A02 = AbstractC165617oR.A02(c479229a, c5c9.A01);
        c22736AqjA06.A02.set(4);
        c22735Aqi.A05 = c5c9.A03;
        return c22736AqjA06.A2N();
    }
}
