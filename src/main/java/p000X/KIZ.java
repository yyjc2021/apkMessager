package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes8.dex */
public final class KIZ implements InterfaceC44542KyO {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JX2 A02;
    public final /* synthetic */ String A03;

    public KIZ(FbUserSession fbUserSession, JX2 jx2, String str, int i) {
        this.A02 = jx2;
        this.A00 = i;
        this.A01 = fbUserSession;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC44542KyO
    public void onCancel() {
        C0M4 c0m4 = this.A02.A03;
        AbstractC36440HSv.A12(c0m4, C18N.A0V(c0m4), "cancel_optin_callback", this.A00);
    }

    @Override // p000X.InterfaceC44542KyO
    public void onFailure(Throwable th) {
        C0M4 c0m4 = this.A02.A03;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
        int i = this.A00;
        quickPerformanceLoggerA0V.markerPoint(238954909, i, "fail_optin_callback", th.getMessage());
        C18N.A0V(c0m4).markerEnd(238954909, i, (short) 3);
    }

    @Override // p000X.InterfaceC44542KyO
    public void onSuccess() {
        JX2 jx2 = this.A02;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(jx2.A03);
        int i = this.A00;
        quickPerformanceLoggerA0V.markerPoint(238954909, i, "success_optin_callback");
        ((C41704Jm7) jx2.A00.get()).A01(this.A01, this.A03, i);
    }
}
