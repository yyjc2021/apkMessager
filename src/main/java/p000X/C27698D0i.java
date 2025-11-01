package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0i */
/* loaded from: classes6.dex */
public final class C27698D0i {
    @NeverInline
    public static CX4 A00(FbUserSession fbUserSession, C2DT c2dt, ExecutorService executorService) {
        C18Q.A0W(fbUserSession, c2dt, executorService);
        CX4 cx4 = new CX4();
        cx4.A00 = fbUserSession;
        cx4.A02 = c2dt;
        cx4.A03 = executorService;
        cx4.A01 = CallerContext.A0B("MsysAdvancedCryptoImageForwardHelper");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cx4;
    }
}
