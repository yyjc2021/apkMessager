package p000X;

import android.widget.ImageView;

/* renamed from: X.KVk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43036KVk implements Runnable {
    public static final String __redex_internal_original_name = "MetaAiVideoPlayerView$setPlaceholder$1$onVideoPrepared$1";
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ C51388OsG A01;

    public RunnableC43036KVk(ImageView imageView, C51388OsG c51388OsG) {
        this.A01 = c51388OsG;
        this.A00 = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.removeView(this.A00);
    }
}
