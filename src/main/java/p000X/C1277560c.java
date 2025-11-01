package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.60c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1277560c implements InterfaceC164257lq {
    public long A00;
    public Runnable A01;
    public Runnable A02;
    public final C1277460b A03;
    public final Handler A04;
    public final HandlerThread A05;
    public final FbUserSession A06;

    public C1277560c(FbUserSession fbUserSession, C1277460b c1277460b) {
        this.A06 = fbUserSession;
        this.A03 = c1277460b;
        HandlerThread handlerThread = new HandlerThread("RowItem_Calculation", (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36597489343991643L));
        AbstractC11190Tg.A00(handlerThread);
        handlerThread.start();
        this.A05 = handlerThread;
        this.A04 = new Handler(handlerThread.getLooper());
    }

    @Override // p000X.InterfaceC164257lq
    public void Ctr(FbUserSession fbUserSession, final C60U c60u, final C180688eh c180688eh, boolean z) {
        C24750yX.A0G(c60u, 1);
        if (z) {
            this.A03.A00(c60u, c180688eh);
            this.A00 = SystemClock.uptimeMillis();
            return;
        }
        clear();
        Runnable runnable = new Runnable() { // from class: X.8kd
            public static final String __redex_internal_original_name = "BackgroundThreadRowItemCalculationScheduler$calculateRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C1277560c c1277560c = this;
                c1277560c.A03.A00(c60u, c180688eh);
                c1277560c.A00 = SystemClock.uptimeMillis();
            }
        };
        this.A02 = runnable;
        Handler handler = this.A04;
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36597489343926106L);
        long jUptimeMillis = (this.A00 + jAxI) - SystemClock.uptimeMillis();
        if (jUptimeMillis < 0) {
            jUptimeMillis = 0;
        }
        handler.postDelayed(runnable, jUptimeMillis);
    }

    @Override // p000X.InterfaceC164257lq
    public void Cty(C60U c60u, C180688eh c180688eh) {
        if (!C18N.A1X(C1CO.A0A(c60u), 36316014367156741L)) {
            this.A03.A01(c60u, c180688eh);
            return;
        }
        Runnable runnable = this.A01;
        if (runnable != null) {
            this.A04.removeCallbacks(runnable);
        }
        AU2 au2 = new AU2(c60u, this, c180688eh);
        this.A01 = au2;
        this.A04.post(au2);
    }

    @Override // p000X.InterfaceC164257lq
    public void clear() {
        Runnable runnable = this.A02;
        if (runnable != null) {
            this.A04.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.A01;
        if (runnable2 != null) {
            this.A04.removeCallbacks(runnable2);
        }
        this.A02 = null;
        this.A01 = null;
    }
}
