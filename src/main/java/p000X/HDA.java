package p000X;

import com.facebook.stash.core.Stash;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class HDA implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewVideoPreparationUtil$maybeSaveWatchedVideoIdAsync$1";
    public final /* synthetic */ Stash A00;
    public final /* synthetic */ VideoPlayerParams A01;

    public HDA(Stash stash, VideoPlayerParams videoPlayerParams) {
        this.A00 = stash;
        this.A01 = videoPlayerParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Stash stash = this.A00;
            String str = this.A01.A0u;
            stash.write(str, AbstractC93744aC.A1Z(str, AnonymousClass062.A05));
        } catch (IOException e) {
            C18960nH.A05(C138256dh.class, "Failed to write to cache", e);
        }
    }
}
