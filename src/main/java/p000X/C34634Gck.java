package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import java.util.concurrent.Executor;

/* renamed from: X.Gck */
/* loaded from: classes7.dex */
public final class C34634Gck implements CallerContextable {
    public static final String __redex_internal_original_name = "FilteredAudienceFetcherHelper";
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public Executor A03;

    public final C2AC A00(FbUserSession fbUserSession, InterfaceC36347HOy interfaceC36347HOy, String str, long j) {
        boolean zA1W = AbstractC93744aC.A1W(interfaceC36347HOy);
        C64352vo c64352voALi = interfaceC36347HOy.ALi(str, j);
        ((EEH) C273418w.A0D(this.A01)).A01(c64352voALi);
        C84793wt c84793wtA00 = C84793wt.A00(c64352voALi);
        c84793wtA00.A01 = AbstractC93744aC.A0C(this);
        AbstractC93754aD.A1B(c84793wtA00, zA1W);
        AbstractC93734aB.A1N(c84793wtA00, 353464328990974L);
        C273418w.A0G(this.A02);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA00, 353464328990974L);
        return C2AA.A00(new EL1(interfaceC36347HOy), AbstractC119455kA.A00(c1obA02.A06(c84793wtA00)), this.A03);
    }
}
