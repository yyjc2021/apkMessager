package p000X;

import android.content.Intent;

/* renamed from: X.MYe */
/* loaded from: classes9.dex */
public final class C46960MYe {
    public LZJ A00;
    public C28291Dn A01;

    public void A00() {
        AbstractC44811L6q.A0z(this.A01, "com.facebook.orca.login.AuthStateMachineMonitor.AUTH_COMPLETE");
        this.A00.A04(new C49288NlO());
    }

    public void A01() {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.login.AuthStateMachineMonitor.LOGOUT_COMPLETE");
        intentA08.putExtra(C18M.A00(2079), false);
        this.A01.A02(intentA08);
        this.A00.A04(new C49289NlP());
    }
}
