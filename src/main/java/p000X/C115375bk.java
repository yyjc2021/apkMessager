package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.Serializable;

/* renamed from: X.5bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115375bk implements Serializable {
    public static final long serialVersionUID = 6345249807662078707L;
    public final boolean allowJoiningOnSetVolume;
    public final long allowJoiningTimeMs;
    public final boolean fixClockSwitchJump;
    public final boolean fixClockSwitchJumpEnableFbEnded;
    public final int maxLoadTimeBeforeStallMs;

    public C115375bk() {
        this.maxLoadTimeBeforeStallMs = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        this.allowJoiningTimeMs = 0L;
        this.allowJoiningOnSetVolume = false;
        this.fixClockSwitchJump = false;
        this.fixClockSwitchJumpEnableFbEnded = false;
    }

    public C115375bk(C115495bw c115495bw) {
        this.maxLoadTimeBeforeStallMs = c115495bw.A00;
        this.allowJoiningTimeMs = 0L;
        this.allowJoiningOnSetVolume = false;
        this.fixClockSwitchJump = false;
        this.fixClockSwitchJumpEnableFbEnded = false;
    }
}
