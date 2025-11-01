package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.33P */
/* loaded from: classes2.dex */
public final class C33P extends C1H4 {
    public final float A00;
    public final float A01;
    public final float A02;
    public final FbUserSession A03;
    public final C29X A04;
    public final U9Q A05;
    public final MigColorScheme A06;
    public final CharSequence A07;

    public C33P(FbUserSession fbUserSession, C29X c29x, U9Q u9q, MigColorScheme migColorScheme, CharSequence charSequence, float f, float f2, float f3) {
        C24750yX.A0J(migColorScheme, charSequence);
        this.A03 = fbUserSession;
        this.A06 = migColorScheme;
        this.A07 = charSequence;
        this.A05 = u9q;
        this.A02 = f;
        this.A00 = f2;
        this.A01 = f3;
        this.A04 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2HW c2hwA05 = C2HO.A05(c479229a.A06);
        FbUserSession fbUserSession = this.A03;
        C2HO c2ho = c2hwA05.A01;
        c2ho.A0K = fbUserSession;
        c2hwA05.A2Q(this.A07);
        c2hwA05.A2P(this.A06.CsG(this.A05));
        c2ho.A0G = Typeface.MONOSPACE;
        c2ho.A03 = this.A02;
        c2ho.A00 = ((AbstractC88894Cm) c2hwA05).A02.A02(this.A00);
        c2ho.A07 = this.A01;
        AbstractC49322Fi.A00(c2hwA05, this.A04);
        return c2hwA05.A2N();
    }
}
