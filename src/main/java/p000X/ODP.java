package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.location.providers.FbLocationStatusMonitor;

/* loaded from: classes9.dex */
public final class ODP implements Runnable {
    public static final String __redex_internal_original_name = "FbLocationStatusMonitor$3";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C112915Rb A01;
    public final /* synthetic */ FbLocationStatusMonitor A02;

    public ODP(FbUserSession fbUserSession, C112915Rb c112915Rb, FbLocationStatusMonitor fbLocationStatusMonitor) {
        this.A02 = fbLocationStatusMonitor;
        this.A00 = fbUserSession;
        this.A01 = c112915Rb;
    }

    @Override // java.lang.Runnable
    public void run() {
        FbLocationStatusMonitor fbLocationStatusMonitor = this.A02;
        FbLocationStatusMonitor.A01(this.A01, fbLocationStatusMonitor);
        fbLocationStatusMonitor.A02 = null;
    }
}
