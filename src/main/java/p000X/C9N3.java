package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9N3 */
/* loaded from: classes5.dex */
public final class C9N3 extends C1H4 {
    public FbUserSession A00;
    public C7JN A01;
    public C4H5 A02;
    public C9HI A03;

    public C9N3(FbUserSession fbUserSession, C7JN c7jn, C4H5 c4h5, C9HI c9hi) {
        C18O.A1M(fbUserSession, 1, c4h5);
        this.A00 = fbUserSession;
        this.A01 = c7jn;
        this.A03 = c9hi;
        this.A02 = c4h5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C187458rp(this, 27));
        C9HI c9hi = this.A03;
        C1GB c1gb = c9hi.A0J;
        C24750yX.A0K(c1gb, C18M.A00(1921));
        AnonymousClass205 anonymousClass205 = ((AbstractC63432tz) c1gb).A00;
        if (anonymousClass205 != null) {
            anonymousClass205.A0U(AbstractC165607oQ.A0b(new C187458rp(this, 26)));
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (c9hi.A0K) {
            C29Y c29y = C29X.A02;
            C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A00, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C1287564u c1287564u = new C1287564u(c41681s62);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            c1287564u.A07(anonymousClass277, 1.0f);
            c1287564u.A08(anonymousClass277, c9hi.A01);
            c2h4A0V.A00(C2H5.A0Y(c41681s62, AbstractC165627oS.A0V(c41681s62), AbstractC165637oT.A0S(c29xA0P, C0RG.A01, c1287564u.A01())));
        }
        FbUserSession fbUserSession = this.A00;
        Drawable drawable = c9hi.A0I;
        C7JN c7jn = this.A01;
        int i = c9hi.A06;
        long j = c9hi.A0E;
        Typeface typeface = c9hi.A0H;
        int i2 = c9hi.A03;
        long j2 = c9hi.A0C;
        Typeface typeface2 = c9hi.A0G;
        int i3 = c9hi.A02;
        long j3 = c9hi.A07;
        Typeface typeface3 = c9hi.A0F;
        long j4 = c9hi.A09;
        long j5 = c9hi.A0A;
        int i4 = c9hi.A04;
        long j6 = c9hi.A0D;
        long j7 = c9hi.A08;
        long j8 = c9hi.A0B;
        float f = c9hi.A00;
        C49332Fj c49332Fj = c7jn.A03 == C0RG.A01 ? c49332FjA0b : null;
        long j9 = C196539Nw.A0M;
        C18O.A1O(fbUserSession, 1, typeface);
        C24750yX.A0G(typeface2, 9);
        AbstractC165617oR.A1X(typeface3, 14, c1gb);
        C196539Nw c196539Nw = new C196539Nw();
        c196539Nw.A0H = fbUserSession;
        c196539Nw.A0G = drawable;
        c196539Nw.A0I = c7jn;
        c196539Nw.A04 = i;
        c196539Nw.A0C = j;
        c196539Nw.A0F = typeface;
        c196539Nw.A02 = i2;
        c196539Nw.A0A = j2;
        c196539Nw.A0E = typeface2;
        c196539Nw.A08 = j4;
        c196539Nw.A09 = j5;
        c196539Nw.A01 = i3;
        c196539Nw.A05 = j3;
        c196539Nw.A0D = typeface3;
        c196539Nw.A0J = c1gb;
        c196539Nw.A03 = i4;
        c196539Nw.A0B = j6;
        c196539Nw.A07 = j7;
        c196539Nw.A06 = j8;
        c196539Nw.A00 = f;
        c196539Nw.A0K = c49332Fj;
        c196539Nw.A0L = new AnonymousClass154();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c196539Nw, c41681s6, c2h4A0V);
    }
}
