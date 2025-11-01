package com.facebook.rsys.videoeffectcommunication.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoEffectCommunicationModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(85);
    public static long sMcfTypeId;
    public final VideoEffectCommunicationCallLayoutRemovingState callLayoutRemovingState;
    public final long confirmationPromptEffectId;
    public final int confirmationPromptState;
    public final boolean effectReadyForSplitScreen;
    public final VideoEffectCommunicationGroupEffectSharingState effectReceivingState;
    public final VideoEffectCommunicationGroupEffectSharingState effectSendingState;
    public final long multipeerListeningEffectId;
    public final long participantModuleEffectId;
    public final Long updatedCallLayoutEffectId;
    public final int updatedGroupEffectStatus;

    public VideoEffectCommunicationModel(VideoEffectCommunicationGroupEffectSharingState videoEffectCommunicationGroupEffectSharingState, VideoEffectCommunicationGroupEffectSharingState videoEffectCommunicationGroupEffectSharingState2, int i, long j, long j2, long j3, Long l, int i2, VideoEffectCommunicationCallLayoutRemovingState videoEffectCommunicationCallLayoutRemovingState, boolean z) {
        C1RM.A00(Integer.valueOf(i));
        AbstractC165647oU.A0m(j, j2);
        AbstractC165627oS.A1Q(Long.valueOf(j3), i2);
        AbstractC165607oQ.A1W(z);
        this.effectReceivingState = videoEffectCommunicationGroupEffectSharingState;
        this.effectSendingState = videoEffectCommunicationGroupEffectSharingState2;
        this.confirmationPromptState = i;
        this.confirmationPromptEffectId = j;
        this.multipeerListeningEffectId = j2;
        this.participantModuleEffectId = j3;
        this.updatedCallLayoutEffectId = l;
        this.updatedGroupEffectStatus = i2;
        this.callLayoutRemovingState = videoEffectCommunicationCallLayoutRemovingState;
        this.effectReadyForSplitScreen = z;
    }

    public static native VideoEffectCommunicationModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoEffectCommunicationModel) {
                VideoEffectCommunicationModel videoEffectCommunicationModel = (VideoEffectCommunicationModel) obj;
                VideoEffectCommunicationGroupEffectSharingState videoEffectCommunicationGroupEffectSharingState = this.effectReceivingState;
                VideoEffectCommunicationGroupEffectSharingState videoEffectCommunicationGroupEffectSharingState2 = videoEffectCommunicationModel.effectReceivingState;
                if (videoEffectCommunicationGroupEffectSharingState != null ? videoEffectCommunicationGroupEffectSharingState.equals(videoEffectCommunicationGroupEffectSharingState2) : videoEffectCommunicationGroupEffectSharingState2 == null) {
                    VideoEffectCommunicationGroupEffectSharingState videoEffectCommunicationGroupEffectSharingState3 = this.effectSendingState;
                    VideoEffectCommunicationGroupEffectSharingState videoEffectCommunicationGroupEffectSharingState4 = videoEffectCommunicationModel.effectSendingState;
                    if (videoEffectCommunicationGroupEffectSharingState3 == null) {
                        if (videoEffectCommunicationGroupEffectSharingState4 != null) {
                            return false;
                        }
                    } else if (videoEffectCommunicationGroupEffectSharingState3.equals(videoEffectCommunicationGroupEffectSharingState4)) {
                    }
                    if (this.confirmationPromptState == videoEffectCommunicationModel.confirmationPromptState && this.confirmationPromptEffectId == videoEffectCommunicationModel.confirmationPromptEffectId && this.multipeerListeningEffectId == videoEffectCommunicationModel.multipeerListeningEffectId && this.participantModuleEffectId == videoEffectCommunicationModel.participantModuleEffectId) {
                        Long l = this.updatedCallLayoutEffectId;
                        Long l2 = videoEffectCommunicationModel.updatedCallLayoutEffectId;
                        if (l == null) {
                            if (l2 != null) {
                                return false;
                            }
                        } else if (l.equals(l2)) {
                        }
                        if (this.updatedGroupEffectStatus == videoEffectCommunicationModel.updatedGroupEffectStatus) {
                            VideoEffectCommunicationCallLayoutRemovingState videoEffectCommunicationCallLayoutRemovingState = this.callLayoutRemovingState;
                            VideoEffectCommunicationCallLayoutRemovingState videoEffectCommunicationCallLayoutRemovingState2 = videoEffectCommunicationModel.callLayoutRemovingState;
                            if (videoEffectCommunicationCallLayoutRemovingState == null) {
                                if (videoEffectCommunicationCallLayoutRemovingState2 != null) {
                                    return false;
                                }
                            } else if (videoEffectCommunicationCallLayoutRemovingState.equals(videoEffectCommunicationCallLayoutRemovingState2)) {
                            }
                            if (this.effectReadyForSplitScreen == videoEffectCommunicationModel.effectReadyForSplitScreen) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A01(this.participantModuleEffectId, AnonymousClass002.A01(this.multipeerListeningEffectId, AnonymousClass002.A01(this.confirmationPromptEffectId, (((((527 + AnonymousClass001.A00(this.effectReceivingState)) * 31) + AnonymousClass001.A00(this.effectSendingState)) * 31) + this.confirmationPromptState) * 31))) + AnonymousClass001.A00(this.updatedCallLayoutEffectId)) * 31) + this.updatedGroupEffectStatus) * 31) + AbstractC93734aB.A02(this.callLayoutRemovingState)) * 31) + (this.effectReadyForSplitScreen ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoEffectCommunicationModel{effectReceivingState=");
        sbA0k.append(this.effectReceivingState);
        sbA0k.append(",effectSendingState=");
        sbA0k.append(this.effectSendingState);
        sbA0k.append(",confirmationPromptState=");
        sbA0k.append(this.confirmationPromptState);
        sbA0k.append(",confirmationPromptEffectId=");
        sbA0k.append(this.confirmationPromptEffectId);
        sbA0k.append(",multipeerListeningEffectId=");
        sbA0k.append(this.multipeerListeningEffectId);
        sbA0k.append(",participantModuleEffectId=");
        sbA0k.append(this.participantModuleEffectId);
        sbA0k.append(",updatedCallLayoutEffectId=");
        sbA0k.append(this.updatedCallLayoutEffectId);
        sbA0k.append(",updatedGroupEffectStatus=");
        sbA0k.append(this.updatedGroupEffectStatus);
        sbA0k.append(",callLayoutRemovingState=");
        sbA0k.append(this.callLayoutRemovingState);
        sbA0k.append(",effectReadyForSplitScreen=");
        return AbstractC165647oU.A0c(sbA0k, this.effectReadyForSplitScreen);
    }
}
