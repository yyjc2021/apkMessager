package p000X;

import android.app.Activity;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.HTm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36452HTm implements C4KZ {

    /* renamed from: $t */
    public final int f2113$t;
    public final Object A00;
    public final Object A01;

    public C36452HTm(Object obj, Object obj2, int i) {
        this.f2113$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4KZ
    public void CRb() {
        int i = this.f2113$t;
        Object obj = this.A00;
        if (i == 0) {
            JUX.A00((FbUserSession) this.A01, (JUX) obj);
        } else {
            Window window = ((Activity) this.A01).getWindow();
            AnonymousClass066.A00(window);
            C36453HTn.A00(window, (C36453HTn) obj);
        }
    }
}
