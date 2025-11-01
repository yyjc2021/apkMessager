package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRV extends C0JW {
    public BRV() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof BRV);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VvpPlaybackStatistics(overallStuckTime=");
        sbA0k.append((Object) null);
        sbA0k.append(", largeStuckFrameCount=");
        sbA0k.append((Object) null);
        sbA0k.append(", extraLargeStuckFrameCount=");
        sbA0k.append((Object) null);
        sbA0k.append(", overallPlaybackTime=");
        sbA0k.append((Object) null);
        sbA0k.append(", avgFrameRenderingTimeMs=");
        sbA0k.append((String) null);
        sbA0k.append(", avgMediaCompositionUpdateTimeMs=");
        sbA0k.append((String) null);
        sbA0k.append(", avgTimeToSeekMs=");
        sbA0k.append((String) null);
        sbA0k.append(", seekFps=");
        sbA0k.append((String) null);
        sbA0k.append(", avgTimeRenderFirstFrameDuringSeekMs=");
        sbA0k.append((String) null);
        sbA0k.append(", maxTimeRenderFirstFrameDuringSeekMs=");
        sbA0k.append((String) null);
        sbA0k.append(", badSeekCount=");
        sbA0k.append((Object) null);
        sbA0k.append(", veryBadSeekCount=");
        sbA0k.append((Object) null);
        sbA0k.append(", avgReleasePlayerResourcesTimeMs=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
