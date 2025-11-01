package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes8.dex */
public final class KIM implements InterfaceC44474KxG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JY0 A02;

    public KIM(FbUserSession fbUserSession, JY0 jy0, int i) {
        this.A02 = jy0;
        this.A00 = i;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC44474KxG
    public void onFailure(Throwable th) {
        JY0 jy0 = this.A02;
        ((C40943JYy) jy0.A00.get()).A00("optout_save_failed");
        C18N.A0V(jy0.A01).markerPoint(238954909, this.A00, "optin_state_change_to_out_failed", th.getMessage());
    }

    @Override // p000X.InterfaceC44474KxG
    public void onSuccess(String str) {
        JY0 jy0 = this.A02;
        C0M4 c0m4 = jy0.A01;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
        int i = this.A00;
        quickPerformanceLoggerA0V.markerPoint(238954909, i, "optin_state_changed_to_out_successfully");
        C18N.A0V(c0m4).markerEnd(238954909, i, (short) 2);
        ((C40943JYy) jy0.A00.get()).A00("optout_save_success");
    }
}
