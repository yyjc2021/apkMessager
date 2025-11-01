package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.QNz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53558QNz {
    public final int A00;
    public final long A01;
    public final String A02;
    public final boolean A03;

    public C53558QNz(C118845ii c118845ii) {
        C131986Jb c131986Jb;
        C132016Je c132016Je = c118845ii.A1J;
        this.A01 = c118845ii.A0y;
        String str = XplatRemoteAsset.UNKNOWN;
        if (c132016Je != null && (c131986Jb = c132016Je.A0R) != null) {
            str = c131986Jb.A0K;
        }
        this.A02 = str;
        this.A03 = c118845ii.A1W;
        this.A00 = c118845ii.A1E;
    }

    public String toString() {
        return AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, AbstractC29301Ir.A03(AbstractC10760Rg.A0W("playerId=", this.A01), AbstractC10760Rg.A0Z("videoId=", this.A02), AbstractC10760Rg.A1D("isPlaying=", this.A03), AbstractC10760Rg.A0V("exoPlayerPlaybackState=", this.A00)));
    }
}
