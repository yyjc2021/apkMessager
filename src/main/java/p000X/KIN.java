package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes8.dex */
public final class KIN implements InterfaceC44474KxG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ JY0 A03;

    public KIN(Context context, FbUserSession fbUserSession, JY0 jy0, int i) {
        this.A03 = jy0;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC44474KxG
    public void onFailure(Throwable th) {
        JY0 jy0 = this.A03;
        ((C40943JYy) jy0.A00.get()).A00("optin_save_failed");
        C0M4 c0m4 = jy0.A01;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
        int i = this.A00;
        quickPerformanceLoggerA0V.markerPoint(238954909, i, "state_mutation_failed", th.getMessage());
        C18N.A0V(c0m4).markerEnd(238954909, i, (short) 3);
    }

    @Override // p000X.InterfaceC44474KxG
    public void onSuccess(String str) {
        Bundle bundleA0E = AbstractC36440HSv.A0E();
        Intent intent = new Intent();
        AbstractC36436HSr.A12(intent, "dialtone://switch_to_dialtone");
        intent.putExtras(bundleA0E);
        intent.setFlags(335544320);
        AbstractC10200Or.A09(this.A01, intent);
        ((C40943JYy) this.A03.A00.get()).A00("optin_save_success");
    }
}
