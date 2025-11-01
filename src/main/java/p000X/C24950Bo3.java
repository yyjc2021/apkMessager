package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bo3 */
/* loaded from: classes6.dex */
public final class C24950Bo3 extends C1H4 {
    public final Function0 A00;
    public final int A01;
    public final FbUserSession A02;
    public final C29X A03;

    public C24950Bo3(FbUserSession fbUserSession, C29X c29x, Function0 function0, int i) {
        this.A02 = fbUserSession;
        this.A03 = c29x;
        this.A00 = function0;
        this.A01 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C29959E3a(this, 46));
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        C29X c29x = this.A03;
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2ggA05, c29x.A00(AbstractC165637oT.A0V(C0RG.A1G, function1A01, 2)));
        c2ggA05.A2P(this.A01);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A70, c45761zkA0K);
        return AbstractC165617oR.A0C(c2ggA05);
    }
}
