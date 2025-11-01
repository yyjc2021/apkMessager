package p000X;

import android.graphics.RectF;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.RTh */
/* loaded from: classes10.dex */
public final class RunnableC54928RTh implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceTransformer$1";
    public final /* synthetic */ RectF A00;
    public final /* synthetic */ VideoPlayerParams A01;
    public final /* synthetic */ C51068OjV A02;

    public RunnableC54928RTh(RectF rectF, VideoPlayerParams videoPlayerParams, C51068OjV c51068OjV) {
        this.A02 = c51068OjV;
        this.A00 = rectF;
        this.A01 = videoPlayerParams;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51068OjV.A00(this.A00, this.A01, this.A02);
    }
}
