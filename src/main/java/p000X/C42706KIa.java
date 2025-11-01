package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.KIa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42706KIa implements InterfaceC44542KyO {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41622Jkc A02;
    public final /* synthetic */ String A03;

    public C42706KIa(FbUserSession fbUserSession, C41622Jkc c41622Jkc, String str, int i) {
        this.A02 = c41622Jkc;
        this.A00 = i;
        this.A01 = fbUserSession;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC44542KyO
    public void onCancel() {
        C0M4 c0m4 = this.A02.A02;
        AbstractC36440HSv.A12(c0m4, C18N.A0V(c0m4), "on_optin_callback_cancel_after_ca", this.A00);
    }

    @Override // p000X.InterfaceC44542KyO
    public void onFailure(Throwable th) {
        C0M4 c0m4 = this.A02.A02;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
        int i = this.A00;
        quickPerformanceLoggerA0V.markerPoint(238954909, i, "on_optin_callback_fail_after_ca", th.getMessage());
        C18N.A0V(c0m4).markerEnd(238954909, i, (short) 3);
    }

    @Override // p000X.InterfaceC44542KyO
    public void onSuccess() {
        C41622Jkc c41622Jkc = this.A02;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c41622Jkc.A02);
        int i = this.A00;
        quickPerformanceLoggerA0V.markerPoint(238954909, i, "on_optin_callback_success_after_ca");
        C41622Jkc.A00(this.A01, c41622Jkc, this.A03, i);
    }
}
