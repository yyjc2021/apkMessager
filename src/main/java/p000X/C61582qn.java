package p000X;

import android.os.Process;
import com.facebook.common.callercontext.CallerContext;
import org.apache.http.protocol.HttpContext;

/* renamed from: X.2qn */
/* loaded from: classes2.dex */
public final class C61582qn {
    public final CallerContext A00;
    public final String A01;
    public final String A02;

    public C61582qn(CallerContext callerContext, EnumC61472qa enumC61472qa, String str, String str2) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(enumC61472qa, 7);
        this.A01 = str;
        this.A02 = str2;
        this.A00 = callerContext;
        Process.getElapsedCpuTime();
    }

    public static final C61582qn A00(HttpContext httpContext) {
        C24750yX.A0G(httpContext, 0);
        Object attribute = httpContext.getAttribute("fb_http_request_context");
        if (attribute != null) {
            return (C61582qn) attribute;
        }
        C24750yX.A0K(attribute, "null cannot be cast to non-null type com.facebook.http.observer.RequestContext");
        throw C0RU.createAndThrow();
    }

    public final void A01(HttpContext httpContext) {
        if (httpContext.getAttribute("fb_http_request_context") != null) {
            throw AnonymousClass001.A0T("The HttpContext instance already has an RequestContext object attached to it.");
        }
        httpContext.setAttribute("fb_http_request_context", this);
    }
}
