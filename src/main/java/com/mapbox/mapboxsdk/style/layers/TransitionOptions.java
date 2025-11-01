package com.mapbox.mapboxsdk.style.layers;

import p000X.AnonymousClass001;
import p000X.AnonymousClass002;

/* loaded from: classes10.dex */
public class TransitionOptions {
    public long delay;
    public long duration;
    public boolean enablePlacementTransitions;

    public TransitionOptions(long j, long j2) {
        this(j, j2, true);
    }

    @Deprecated
    public static TransitionOptions fromTransitionOptions(long j, long j2) {
        return new TransitionOptions(j, j2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                TransitionOptions transitionOptions = (TransitionOptions) obj;
                if (this.duration != transitionOptions.duration || this.delay != transitionOptions.delay || this.enablePlacementTransitions != transitionOptions.enablePlacementTransitions) {
                }
            }
            return false;
        }
        return true;
    }

    public long getDelay() {
        return this.delay;
    }

    public long getDuration() {
        return this.duration;
    }

    public int hashCode() {
        long j = this.duration;
        return AnonymousClass002.A01(this.delay, ((int) (j ^ (j >>> 32))) * 31) + (this.enablePlacementTransitions ? 1 : 0);
    }

    public boolean isEnablePlacementTransitions() {
        return this.enablePlacementTransitions;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TransitionOptions{duration=");
        sbA0k.append(this.duration);
        sbA0k.append(", delay=");
        sbA0k.append(this.delay);
        sbA0k.append(", enablePlacementTransitions=");
        sbA0k.append(this.enablePlacementTransitions);
        return AnonymousClass001.A0f(sbA0k);
    }

    public TransitionOptions(long j, long j2, boolean z) {
        this.duration = j;
        this.delay = j2;
        this.enablePlacementTransitions = z;
    }

    public static TransitionOptions fromTransitionOptions(long j, long j2, boolean z) {
        return new TransitionOptions(j, j2, z);
    }
}
