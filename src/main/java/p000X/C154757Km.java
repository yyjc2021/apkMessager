package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7Km */
/* loaded from: classes4.dex */
public final class C154757Km extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public CharSequence A02;
    public CharSequence A03;
    public CharSequence A04;
    public Integer A05;
    public Function1 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C49302Fg c49302FgA2N;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        Integer num = this.A05;
        if (num != null) {
            int iIntValue = num.intValue();
            C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
            c49312FhA05.A2R(iIntValue);
            c49312FhA05.A0z(3.0f);
            c49312FhA05.A0t(12.0f);
            c49312FhA05.A2Q();
            c49302FgA2N = c49312FhA05.A2N();
        } else {
            c49302FgA2N = null;
        }
        return new C25134Br1(fbUserSession, c49302FgA2N, null, null, new DSP(this, 6), migColorScheme, null, null, this.A04, this.A03, this.A02, null, false, true);
    }
}
