package p000X;

import android.os.Handler;
import java.util.TimerTask;

/* renamed from: X.KcM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43292KcM extends TimerTask {
    public static final String __redex_internal_original_name = "FrescoVitoSlideshowComponentSpec$onMount$timerTask$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ Runnable A01;

    public C43292KcM(Handler handler, Runnable runnable) {
        this.A00 = handler;
        this.A01 = runnable;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.A00.post(this.A01);
    }
}
