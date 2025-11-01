package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;

/* renamed from: X.2pv */
/* loaded from: classes2.dex */
public final class C61152pv extends AbstractC62102rf {
    public InterfaceC76673fl A00;

    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
    public void ClK(HttpResponse httpResponse, HttpContext httpContext) {
        super.ClK(httpResponse, httpContext);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (httpResponse == null || !httpResponse.containsHeader("X-FB-Trigger-Flow")) {
            return;
        }
        C3JE c3je = (C3JE) C1C7.A01(null, this.A00, fbUserSessionA06, 82109);
        String value = httpResponse.getFirstHeader("X-FB-Trigger-Flow").getValue();
        String value2 = httpResponse.containsHeader("X-FB-Trigger-Flow-User") ? httpResponse.getFirstHeader("X-FB-Trigger-Flow-User").getValue() : null;
        if (!c3je.A00) {
            C0M4 c0m4 = c3je.A01;
            if (((C4BJ) c0m4.get()).BYw() && (value2 == null || (((C4BJ) c0m4.get()).Awz() != null && AbstractC62102rf.A02(c0m4) != null && AbstractC62102rf.A02(c0m4).getId() != null && AbstractC62102rf.A02(c0m4).getId().equalsIgnoreCase(value2)))) {
                C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65619);
                c3je.A00(true, C0RG.A00);
                c49y.Cur(new Intent().setAction("com.facebook.businessintegrity.gdpr.triggers.USER_IN_CONSENTS_FLOW").putExtra("com.facebook.businessintegrity.gdpr.triggers.URL", value));
                return;
            }
        }
        if (c3je.A00) {
            ((G6E) AbstractC272018e.A05(100735)).A00(fbUserSessionA06, value);
        }
    }
}
