package p000X;

import android.os.Handler;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.OiA */
/* loaded from: classes10.dex */
public final class C50990OiA {
    public final Handler A00;
    public final C50991OiB A01;
    public final HeroPlayerSetting A02;
    public final Runnable A03;
    public volatile long A04;
    public volatile long A05;

    public C50990OiA(Handler handler, C50991OiB c50991OiB, HeroPlayerSetting heroPlayerSetting) {
        C24750yX.A0G(handler, 2);
        this.A02 = heroPlayerSetting;
        this.A00 = handler;
        this.A01 = c50991OiB;
        this.A05 = -1L;
        this.A04 = -1L;
        this.A03 = new RunnableC50989Oi9(this);
    }

    public final void A00() {
        if (this.A02.enableBlackscreenDetector) {
            this.A00.removeCallbacks(this.A03);
        }
    }
}
