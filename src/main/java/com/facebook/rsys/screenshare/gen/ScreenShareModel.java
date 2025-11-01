package com.facebook.rsys.screenshare.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.HashSet;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class ScreenShareModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(75);
    public static long sMcfTypeId;
    public final boolean audioFeatureEnabled;
    public final boolean isSctpEnabled;
    public final long maxParticipants;
    public final PeerScreenShareStates peerStates;
    public final int screenShareAvailability;
    public final boolean screenShareInitiateSharing;
    public final boolean screenShareIntendedOn;
    public final int screenSharePlayerCurrentIndex;
    public final int screenSharePlayerMediaQueueCount;
    public final int screenShareSourceType;
    public final int screenShareState;
    public final boolean screenShareStopSharing;
    public final int screenShareStopSharingActionSource;
    public final HashSet selfRemoteScreenShareChannelIds;

    public ScreenShareModel(boolean z, int i, boolean z2, int i2, int i3, boolean z3, int i4, PeerScreenShareStates peerScreenShareStates, long j, boolean z4, int i5, int i6, HashSet hashSet, boolean z5) {
        Object objValueOf = Boolean.valueOf(z);
        if (objValueOf == null || (objValueOf = Integer.valueOf(i)) == null || (objValueOf = Boolean.valueOf(z2)) == null || (objValueOf = Integer.valueOf(i2)) == null || (objValueOf = Integer.valueOf(i3)) == null || (objValueOf = Boolean.valueOf(z3)) == null || (objValueOf = Integer.valueOf(i4)) == null || (objValueOf = Long.valueOf(j)) == null || (objValueOf = Boolean.valueOf(z4)) == null || (objValueOf = Integer.valueOf(i5)) == null || (objValueOf = Integer.valueOf(i6)) == null) {
            C1RM.A00(objValueOf);
        } else if (hashSet != null) {
            Boolean boolValueOf = Boolean.valueOf(z5);
            if (boolValueOf != null) {
                this.screenShareInitiateSharing = z;
                this.screenShareState = i;
                this.screenShareIntendedOn = z2;
                this.screenShareSourceType = i2;
                this.screenShareAvailability = i3;
                this.screenShareStopSharing = z3;
                this.screenShareStopSharingActionSource = i4;
                this.peerStates = peerScreenShareStates;
                this.maxParticipants = j;
                this.audioFeatureEnabled = z4;
                this.screenSharePlayerMediaQueueCount = i5;
                this.screenSharePlayerCurrentIndex = i6;
                this.selfRemoteScreenShareChannelIds = hashSet;
                this.isSctpEnabled = z5;
                return;
            }
            C1RM.A00(boolValueOf);
        } else {
            C1RM.A00(hashSet);
        }
        throw C0RU.createAndThrow();
    }

    public static native ScreenShareModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ScreenShareModel) {
                ScreenShareModel screenShareModel = (ScreenShareModel) obj;
                if (this.screenShareInitiateSharing == screenShareModel.screenShareInitiateSharing && this.screenShareState == screenShareModel.screenShareState && this.screenShareIntendedOn == screenShareModel.screenShareIntendedOn && this.screenShareSourceType == screenShareModel.screenShareSourceType && this.screenShareAvailability == screenShareModel.screenShareAvailability && this.screenShareStopSharing == screenShareModel.screenShareStopSharing && this.screenShareStopSharingActionSource == screenShareModel.screenShareStopSharingActionSource) {
                    PeerScreenShareStates peerScreenShareStates = this.peerStates;
                    PeerScreenShareStates peerScreenShareStates2 = screenShareModel.peerStates;
                    if (peerScreenShareStates != null ? peerScreenShareStates.equals(peerScreenShareStates2) : peerScreenShareStates2 == null) {
                        if (this.maxParticipants != screenShareModel.maxParticipants || this.audioFeatureEnabled != screenShareModel.audioFeatureEnabled || this.screenSharePlayerMediaQueueCount != screenShareModel.screenSharePlayerMediaQueueCount || this.screenSharePlayerCurrentIndex != screenShareModel.screenSharePlayerCurrentIndex || !this.selfRemoteScreenShareChannelIds.equals(screenShareModel.selfRemoteScreenShareChannelIds) || this.isSctpEnabled != screenShareModel.isSctpEnabled) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.selfRemoteScreenShareChannelIds, (((((AnonymousClass002.A01(this.maxParticipants, (((((((((((((((527 + (this.screenShareInitiateSharing ? 1 : 0)) * 31) + this.screenShareState) * 31) + (this.screenShareIntendedOn ? 1 : 0)) * 31) + this.screenShareSourceType) * 31) + this.screenShareAvailability) * 31) + (this.screenShareStopSharing ? 1 : 0)) * 31) + this.screenShareStopSharingActionSource) * 31) + AnonymousClass001.A00(this.peerStates)) * 31) + (this.audioFeatureEnabled ? 1 : 0)) * 31) + this.screenSharePlayerMediaQueueCount) * 31) + this.screenSharePlayerCurrentIndex) * 31) + (this.isSctpEnabled ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ScreenShareModel{screenShareInitiateSharing=");
        sbA0k.append(this.screenShareInitiateSharing);
        sbA0k.append(",screenShareState=");
        sbA0k.append(this.screenShareState);
        sbA0k.append(",screenShareIntendedOn=");
        sbA0k.append(this.screenShareIntendedOn);
        sbA0k.append(",screenShareSourceType=");
        sbA0k.append(this.screenShareSourceType);
        sbA0k.append(",screenShareAvailability=");
        sbA0k.append(this.screenShareAvailability);
        sbA0k.append(",screenShareStopSharing=");
        sbA0k.append(this.screenShareStopSharing);
        sbA0k.append(",screenShareStopSharingActionSource=");
        sbA0k.append(this.screenShareStopSharingActionSource);
        sbA0k.append(",peerStates=");
        sbA0k.append(this.peerStates);
        sbA0k.append(",maxParticipants=");
        sbA0k.append(this.maxParticipants);
        sbA0k.append(",audioFeatureEnabled=");
        sbA0k.append(this.audioFeatureEnabled);
        sbA0k.append(",screenSharePlayerMediaQueueCount=");
        sbA0k.append(this.screenSharePlayerMediaQueueCount);
        sbA0k.append(",screenSharePlayerCurrentIndex=");
        sbA0k.append(this.screenSharePlayerCurrentIndex);
        sbA0k.append(",selfRemoteScreenShareChannelIds=");
        sbA0k.append(this.selfRemoteScreenShareChannelIds);
        sbA0k.append(",isSctpEnabled=");
        return AbstractC165647oU.A0c(sbA0k, this.isSctpEnabled);
    }
}
