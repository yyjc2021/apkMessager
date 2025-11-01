package com.facebook.wearable.common.comms.hera.shared.intf;

import p000X.AbstractC56782gY;
import p000X.C0JW;

/* loaded from: classes10.dex */
public final class CallStartInfo extends C0JW {
    public final boolean startWithVideo;

    public CallStartInfo(boolean z) {
        this.startWithVideo = z;
    }

    public static /* synthetic */ CallStartInfo copy$default(CallStartInfo callStartInfo, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = callStartInfo.startWithVideo;
        }
        return new CallStartInfo(z);
    }

    public final boolean component1() {
        return this.startWithVideo;
    }

    public final CallStartInfo copy(boolean z) {
        return new CallStartInfo(z);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CallStartInfo) && this.startWithVideo == ((CallStartInfo) obj).startWithVideo);
    }

    public final boolean getStartWithVideo() {
        return this.startWithVideo;
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.startWithVideo);
    }

    public String toString() {
        return super.toString();
    }
}
