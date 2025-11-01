package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1Ko */
/* loaded from: classes2.dex */
public abstract class AbstractC29731Ko {
    public static volatile C29721Kn A00;

    public static final ReqContext A00(Object obj) {
        if (A00 == null || obj == null || !(obj instanceof ReqContext)) {
            return null;
        }
        ReqContext reqContext = (ReqContext) obj;
        return C03H.A01(reqContext, reqContext.getTag(), ReqContextTypeResolver.sProvider == null ? 0 : 6);
    }

    public static final ReqContext A01(String str) {
        if (A00 == null) {
            return null;
        }
        ReqContext reqContextA04 = C03H.A04(str, ReqContextTypeResolver.sProvider == null ? 0 : 6);
        reqContextA04.close();
        return reqContextA04;
    }

    public static final Runnable A02(Runnable runnable, String str) {
        if (A00 == null || runnable == null) {
            return runnable;
        }
        if (str == null) {
            str = "";
        }
        return C0w1.A01(runnable, str, ReqContextTypeResolver.sProvider == null ? 0 : 6);
    }

    public static final void A03(Object obj) {
        if (A00 == null || obj == null || !(obj instanceof ReqContext)) {
            return;
        }
        ((ReqContext) obj).close();
    }

    @NeverInline
    public static final void A04(Object obj, Throwable th) {
        if (A00 == null || obj == null || !(obj instanceof ReqContext)) {
            return;
        }
        C03H.A05((ReqContext) obj, th);
    }
}
