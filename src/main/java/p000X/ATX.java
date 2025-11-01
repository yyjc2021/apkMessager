package p000X;

import android.content.pm.PackageManager;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class ATX implements Runnable {
    public static final String __redex_internal_original_name = "ScreenSharingViewCoordinatorImpl$init$2";
    public final /* synthetic */ MediaProjectionManager A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C21155AAl A02;

    public ATX(MediaProjectionManager mediaProjectionManager, FbUserSession fbUserSession, C21155AAl c21155AAl) {
        this.A02 = c21155AAl;
        this.A00 = mediaProjectionManager;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException, SecurityException {
        C21155AAl c21155AAl = this.A02;
        c21155AAl.A01++;
        MediaProjection mediaProjectionA01 = C21155AAl.A01(c21155AAl.A06, this.A00, c21155AAl, c21155AAl.A00);
        c21155AAl.A09 = mediaProjectionA01;
        if (mediaProjectionA01 == null) {
            C21155AAl.A06(c21155AAl);
        } else {
            C21155AAl.A05(this.A01, c21155AAl);
        }
    }
}
