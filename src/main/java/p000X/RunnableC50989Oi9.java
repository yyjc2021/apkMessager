package p000X;

import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.Oi9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC50989Oi9 implements Runnable {
    public static final String __redex_internal_original_name = "BlackscreenDetector$runnable$1";
    public final /* synthetic */ C50990OiA A00;

    public RunnableC50989Oi9(C50990OiA c50990OiA) {
        this.A00 = c50990OiA;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Handler handler;
        Runnable runnableC54789RNh;
        long j;
        View view;
        C50990OiA c50990OiA = this.A00;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c50990OiA) {
            if (c50990OiA.A04 != -1) {
                long j2 = jElapsedRealtime - c50990OiA.A04;
                HeroPlayerSetting heroPlayerSetting = c50990OiA.A02;
                if (j2 > heroPlayerSetting.blackscreenNoSampleThresholdMs) {
                    z = jElapsedRealtime - c50990OiA.A05 > heroPlayerSetting.blackscreenNoSampleThresholdMs;
                }
            }
        }
        if (z) {
            Log.w("BackscreenDetector", AbstractC10760Rg.A0W("detected blackscreen. Last frame ms: ", jElapsedRealtime - c50990OiA.A05));
            C50905Ogl c50905Ogl = c50990OiA.A01.A00;
            c50905Ogl.A0Z.set(true);
            HeroPlayerSetting heroPlayerSetting2 = c50905Ogl.A0W;
            if (heroPlayerSetting2.gen.notify_black_screen_warning) {
                c50905Ogl.A0Q.Cei(new C53860QhX(EnumC51000OiK.A1P, EnumC51121OkR.A0I, "Surface not updated after play"));
                return;
            }
            if (!heroPlayerSetting2.fixBlackscreenByRecreatingSurface || (view = c50905Ogl.A05) == null) {
                return;
            }
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.removeView(view);
            viewGroup.addView(view);
            handler = C50905Ogl.A0o;
            runnableC54789RNh = new RunnableC54789RNh(c50905Ogl);
            j = 200;
        } else {
            HeroPlayerSetting heroPlayerSetting3 = c50990OiA.A02;
            if (heroPlayerSetting3.blackscreenDetectOnce || !heroPlayerSetting3.enableBlackscreenDetector) {
                return;
            }
            c50990OiA.A00();
            handler = c50990OiA.A00;
            runnableC54789RNh = c50990OiA.A03;
            j = heroPlayerSetting3.blackscreenSampleIntervalMs;
        }
        handler.postDelayed(runnableC54789RNh, j);
    }
}
