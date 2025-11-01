package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.1ND */
/* loaded from: classes2.dex */
public final class C1ND {
    public final C1NE A00;

    public C1ND(C1MQ c1mq, InterfaceC882349d interfaceC882349d) {
        this.A00 = new C1NE(c1mq, interfaceC882349d);
    }

    public static C1PK A00(FbUserSession fbUserSession) {
        ViewerContext viewerContextB4H;
        ViewerContext viewerContextA00 = C1CL.A00(fbUserSession);
        AnonymousClass066.A00(viewerContextA00);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        String str = fbUserSessionImpl.A00;
        String str2 = viewerContextA00.A00;
        String str3 = fbUserSessionImpl.A01;
        return (str3.equals(str) && ((viewerContextB4H = ((AnonymousClass497) C272118f.A01(65648)).B4H()) == null || (str3 = viewerContextB4H.mUserId) == null)) ? new C1PK(str, str, str2, false) : new C30N(str3, str, str2, false);
    }
}
