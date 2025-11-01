package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1CL */
/* loaded from: classes2.dex */
public abstract class C1CL {
    public static final ViewerContext A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl.A04) {
            return A03(fbUserSessionImpl.A00, "loggedInAccount");
        }
        ViewerContext viewerContext = ViewerContext.A01;
        C24750yX.A0D(viewerContext);
        return viewerContext;
    }

    @NeverInline
    public static final ViewerContext A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl.A04) {
            return A03(fbUserSessionImpl.A01, "underlyingAccount");
        }
        ViewerContext viewerContext = ViewerContext.A01;
        C24750yX.A0D(viewerContext);
        return viewerContext;
    }

    public static final ViewerContext A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl.A04) {
            return A03(fbUserSessionImpl.A02, "sessionAccount");
        }
        ViewerContext viewerContext = ViewerContext.A01;
        C24750yX.A0D(viewerContext);
        return viewerContext;
    }

    public static final ViewerContext A03(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = ((C27821Bd) C272118f.A01(16461)).A00;
        ViewerContext viewerContext = (ViewerContext) concurrentHashMap.get(str);
        if (viewerContext != null) {
            return viewerContext;
        }
        AbstractC056702i.A00();
        throw AnonymousClass001.A0R(AbstractC10760Rg.A13("Missing ViewerContext in ViewerContextCache for userId: ", str, ", type: ", str2, ", Cache: ", concurrentHashMap.toString()));
    }
}
