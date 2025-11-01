package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bht, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24568Bht extends C1H4 {
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public C2YN A02;
    public List A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2Sd c2SdA05 = C2SV.A05(c41681s6A0I);
        AbstractC22352AkD.A1I(c41681s6A0I);
        C25616BzU c25616BzU = new C25616BzU();
        c25616BzU.A00 = this.A01;
        c25616BzU.A02 = this.A03;
        c25616BzU.A01 = this.A02;
        c25616BzU.A03 = this.A04;
        c2SdA05.A2W(c25616BzU);
        c2SdA05.A2a(true);
        c2SdA05.A2R(this.A00);
        return c2SdA05.A2N();
    }
}
