package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.facebook.common.hiddenapis2.ApiExemption;
import com.facebook.fixie.fixes.common.MediaSessionANRFixer$1;

/* renamed from: X.4dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95604dm extends AbstractC23570vN {
    public static final boolean A06;
    public static final boolean A07;
    public final Application.ActivityLifecycleCallbacks A00;
    public final Context A01;
    public final Handler A02;
    public final C17170jr A03;
    public final C0N1 A04;
    public final boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    static {
        boolean z;
        String str = Build.BRAND;
        if (!"lenovo".equals(str)) {
            z = "motorola".equals(str);
        }
        A07 = z;
        A06 = Build.VERSION.SDK_INT >= 30;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95604dm(C0LY c0ly) {
        boolean z;
        super(c0ly);
        this.A00 = new MediaSessionANRFixer$1(this);
        this.A04 = new C50886OgN(this, 7);
        this.A01 = ((C0K2) c0ly).A01;
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        if (A07 && A06 && c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z = true;
            if (!C18N.A1X(C1CO.A08(), 36316787465858701L)) {
            }
        } else {
            z = false;
        }
        this.A05 = z;
        this.A02 = c0ly.Aav();
        this.A03 = z ? new C17170jr("media_session", "mService", "android.media.session.ISessionManager") : null;
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "MediaSessionANRFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() throws IllegalAccessException, IllegalArgumentException {
        C17170jr c17170jr;
        Application application;
        if (this.A05 && (c17170jr = this.A03) != null && ApiExemption.removeRestriction_DO_NOT_USE()) {
            AbstractC057302p.A01(this.A04);
            if (AnonymousClass001.A1U(C70613Mg.A04.get())) {
                C70613Mg.A01();
                Activity activityA00 = C70613Mg.A00();
                if (activityA00 != null) {
                    C17170jr.A00(activityA00, C058002x.A00(), c17170jr, false);
                }
            }
            Context applicationContext = this.A01;
            if (((applicationContext instanceof Application) || ((applicationContext = applicationContext.getApplicationContext()) != null && (applicationContext instanceof Application))) && (application = (Application) applicationContext) != null) {
                application.registerActivityLifecycleCallbacks(this.A00);
            }
        }
    }
}
