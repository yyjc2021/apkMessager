package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AOB implements C4AA {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CallerContext A01;
    public final /* synthetic */ C2CD A02;
    public final /* synthetic */ C183398k4 A03;
    public final /* synthetic */ C183388k3 A04;
    public final /* synthetic */ String A05;

    public AOB(FbUserSession fbUserSession, CallerContext callerContext, C2CD c2cd, C183398k4 c183398k4, C183388k3 c183388k3, String str) {
        this.A04 = c183388k3;
        this.A00 = fbUserSession;
        this.A02 = c2cd;
        this.A01 = callerContext;
        this.A03 = c183398k4;
        this.A05 = str;
    }

    @Override // p000X.C4AA
    public ListenableFuture ADF() {
        C183388k3 c183388k3 = this.A04;
        FbUserSession fbUserSession = this.A00;
        C2CD c2cd = this.A02;
        CallerContext callerContext = this.A01;
        C183398k4 c183398k4 = this.A03;
        String str = this.A05;
        C2F8 c2f8A02 = C2F8.A02(c2cd);
        c2f8A02.A0B = EnumC49242Fa.DISK_CACHE;
        C4AG c4agA0A = ((C2DT) c183398k4.A00.A01.get()).A0A(c2f8A02.A04(), callerContext);
        C207959tx c207959tx = new C207959tx(fbUserSession, callerContext, c2cd, c183398k4, c183388k3, str);
        C9XU c9xu = new C9XU();
        c9xu.A00 = c4agA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4agA0A.DDv(new AAO(c9xu, c207959tx), C1E5.A01);
        return c9xu;
    }
}
