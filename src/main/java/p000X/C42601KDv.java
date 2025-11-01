package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.KDv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42601KDv implements InterfaceC162457il {
    public final /* synthetic */ C41958JsT A00;

    public C42601KDv(C41958JsT c41958JsT) {
        this.A00 = c41958JsT;
    }

    @Override // p000X.InterfaceC162457il
    public void CRk() {
        C41958JsT c41958JsT = this.A00;
        C7TC c7tc = c41958JsT.A0L;
        if (c7tc == null || c7tc.A00().A04 == null) {
            return;
        }
        C138226de c138226de = (C138226de) c41958JsT.A0C.get();
        FbUserSession fbUserSession = c41958JsT.A03;
        String str = c41958JsT.A0L.A00().A04;
        C24750yX.A0I(fbUserSession, str);
        C138226de.A00(fbUserSession, c138226de, str, "SCREENSHOT");
    }
}
