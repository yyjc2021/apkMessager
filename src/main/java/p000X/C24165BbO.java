package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.BbO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24165BbO extends C1H4 {
    public FbUserSession A00;
    public C5DA A01;
    public C79793nF A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C41731sB c41731sB = c41681s6A0I.A0E;
        C24750yX.A0C(c41731sB);
        C22736Aqj c22736AqjA06 = C22735Aqi.A06(c41681s6A0I);
        FbUserSession fbUserSession = this.A00;
        c22736AqjA06.A2R(fbUserSession);
        C5DA c5da = this.A01;
        c22736AqjA06.A2T(c5da.A04);
        C5CP c5cpA05 = C5CO.A05(c41681s6A0I);
        c5cpA05.A2P(fbUserSession);
        c5cpA05.A2Q(((AbstractC22658ApK) c5da).A00);
        c5cpA05.A2R(this.A02);
        c22736AqjA06.A2S(c5cpA05.A2N());
        c22736AqjA06.A2U(c5da.A05);
        int i = c5da.A00;
        C22735Aqi c22735Aqi = c22736AqjA06.A01;
        c22735Aqi.A00 = i;
        c22735Aqi.A05 = c5da.A03;
        c22735Aqi.A02 = C2H6.A00(c41731sB, c5da.A01);
        c22736AqjA06.A02.set(4);
        c22735Aqi.A01 = C2H6.A00(c41731sB, c5da.A02);
        return c22736AqjA06.A2N();
    }
}
