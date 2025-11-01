package com.facebook.rsys.grid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class GridOrderingParameters {
    public static InterfaceC881448s CONVERTER = new C187028r1(50);
    public static long sMcfTypeId;
    public final boolean considerPinnedPeers;
    public final boolean considerRecentDominantSpeakers;
    public final boolean considerRecentlyConnectedPeers;
    public final boolean considerScreensharingPeers;
    public final boolean considerVideoStreamingPeers;
    public final GridDisplayEligibleStates displayEligibleStates;
    public final int maxPeersVisible;
    public final int orderingPreset;

    public GridOrderingParameters(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, GridDisplayEligibleStates gridDisplayEligibleStates, int i, int i2) {
        Object objValueOf = Boolean.valueOf(z);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z2)) == null || (objValueOf = Boolean.valueOf(z3)) == null || (objValueOf = Boolean.valueOf(z4)) == null || (objValueOf = Boolean.valueOf(z5)) == null) {
            C1RM.A00(objValueOf);
        } else if (gridDisplayEligibleStates != null) {
            objValueOf = Integer.valueOf(i);
            if (objValueOf != null && (objValueOf = Integer.valueOf(i2)) != null) {
                this.considerRecentlyConnectedPeers = z;
                this.considerRecentDominantSpeakers = z2;
                this.considerScreensharingPeers = z3;
                this.considerPinnedPeers = z4;
                this.considerVideoStreamingPeers = z5;
                this.displayEligibleStates = gridDisplayEligibleStates;
                this.maxPeersVisible = i;
                this.orderingPreset = i2;
                return;
            }
            C1RM.A00(objValueOf);
        } else {
            C1RM.A00(gridDisplayEligibleStates);
        }
        throw C0RU.createAndThrow();
    }

    public static native GridOrderingParameters createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GridOrderingParameters) {
                GridOrderingParameters gridOrderingParameters = (GridOrderingParameters) obj;
                if (this.considerRecentlyConnectedPeers != gridOrderingParameters.considerRecentlyConnectedPeers || this.considerRecentDominantSpeakers != gridOrderingParameters.considerRecentDominantSpeakers || this.considerScreensharingPeers != gridOrderingParameters.considerScreensharingPeers || this.considerPinnedPeers != gridOrderingParameters.considerPinnedPeers || this.considerVideoStreamingPeers != gridOrderingParameters.considerVideoStreamingPeers || !this.displayEligibleStates.equals(gridOrderingParameters.displayEligibleStates) || this.maxPeersVisible != gridOrderingParameters.maxPeersVisible || this.orderingPreset != gridOrderingParameters.orderingPreset) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.displayEligibleStates, (((((((((527 + (this.considerRecentlyConnectedPeers ? 1 : 0)) * 31) + (this.considerRecentDominantSpeakers ? 1 : 0)) * 31) + (this.considerScreensharingPeers ? 1 : 0)) * 31) + (this.considerPinnedPeers ? 1 : 0)) * 31) + (this.considerVideoStreamingPeers ? 1 : 0)) * 31) + this.maxPeersVisible) * 31) + this.orderingPreset;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridOrderingParameters{considerRecentlyConnectedPeers=");
        sbA0k.append(this.considerRecentlyConnectedPeers);
        sbA0k.append(",considerRecentDominantSpeakers=");
        sbA0k.append(this.considerRecentDominantSpeakers);
        sbA0k.append(",considerScreensharingPeers=");
        sbA0k.append(this.considerScreensharingPeers);
        sbA0k.append(",considerPinnedPeers=");
        sbA0k.append(this.considerPinnedPeers);
        sbA0k.append(",considerVideoStreamingPeers=");
        sbA0k.append(this.considerVideoStreamingPeers);
        sbA0k.append(",displayEligibleStates=");
        sbA0k.append(this.displayEligibleStates);
        sbA0k.append(",maxPeersVisible=");
        sbA0k.append(this.maxPeersVisible);
        sbA0k.append(",orderingPreset=");
        sbA0k.append(this.orderingPreset);
        return C18O.A0n(sbA0k);
    }
}
