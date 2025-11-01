package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.io.IOException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;

/* renamed from: X.2qg */
/* loaded from: classes2.dex */
public final class C61512qg extends AbstractC62102rf {
    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
    public void C3T(IOException iOException, String str, HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(httpRequest, 1);
        C24750yX.A0G(httpContext, 3);
        C24750yX.A0G(iOException, 4);
        super.C3T(iOException, str, httpRequest, httpResponse, httpContext);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
    }

    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
    public void ClJ(HttpResponse httpResponse, HttpContext httpContext) {
        C24750yX.A0G(httpResponse, 0);
        C24750yX.A0G(httpContext, 1);
        super.ClJ(httpResponse, httpContext);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
    }
}
