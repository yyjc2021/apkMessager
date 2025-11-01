package p000X;

import androidx.media3.common.Timeline;

/* renamed from: X.Pkh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52326Pkh extends IllegalStateException {
    public final long positionMs;
    public final Timeline timeline;
    public final int windowIndex;

    public C52326Pkh(Timeline timeline, int i, long j) {
        this.timeline = timeline;
        this.windowIndex = i;
        this.positionMs = j;
    }
}
