package com.facebook.rsys.audio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AudioModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(7);
    public static long sMcfTypeId;
    public final AudioInputRoute activeAudioInputRoute;
    public final AudioOutputRoute activeAudioOutputRoute;
    public final int audioActivationState;
    public final boolean audioBufferingStarted;
    public final boolean hasUsedBluetoothAudioOutputRoute;
    public final boolean isInitialModel;
    public final boolean micOn;
    public final boolean micOnDesired;
    public final boolean noiseSuppressionOn;
    public final boolean shouldResetNsAecAlgorithms;

    public AudioModel(int i, boolean z, boolean z2, boolean z3, boolean z4, AudioInputRoute audioInputRoute, boolean z5, AudioOutputRoute audioOutputRoute, boolean z6, boolean z7) {
        AbstractC165627oS.A1S(Integer.valueOf(i), z);
        AbstractC165627oS.A1S(Boolean.valueOf(z2), z3);
        AbstractC165607oQ.A1W(z4);
        AbstractC165627oS.A1S(audioInputRoute, z5);
        AbstractC165627oS.A1S(audioOutputRoute, z6);
        AbstractC165607oQ.A1W(z7);
        this.audioActivationState = i;
        this.micOnDesired = z;
        this.micOn = z2;
        this.noiseSuppressionOn = z3;
        this.shouldResetNsAecAlgorithms = z4;
        this.activeAudioInputRoute = audioInputRoute;
        this.hasUsedBluetoothAudioOutputRoute = z5;
        this.activeAudioOutputRoute = audioOutputRoute;
        this.audioBufferingStarted = z6;
        this.isInitialModel = z7;
    }

    public static native AudioModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioModel) {
                AudioModel audioModel = (AudioModel) obj;
                if (this.audioActivationState != audioModel.audioActivationState || this.micOnDesired != audioModel.micOnDesired || this.micOn != audioModel.micOn || this.noiseSuppressionOn != audioModel.noiseSuppressionOn || this.shouldResetNsAecAlgorithms != audioModel.shouldResetNsAecAlgorithms || !this.activeAudioInputRoute.equals(audioModel.activeAudioInputRoute) || this.hasUsedBluetoothAudioOutputRoute != audioModel.hasUsedBluetoothAudioOutputRoute || !this.activeAudioOutputRoute.equals(audioModel.activeAudioOutputRoute) || this.audioBufferingStarted != audioModel.audioBufferingStarted || this.isInitialModel != audioModel.isInitialModel) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.activeAudioOutputRoute, (AnonymousClass002.A03(this.activeAudioInputRoute, (((((((((527 + this.audioActivationState) * 31) + (this.micOnDesired ? 1 : 0)) * 31) + (this.micOn ? 1 : 0)) * 31) + (this.noiseSuppressionOn ? 1 : 0)) * 31) + (this.shouldResetNsAecAlgorithms ? 1 : 0)) * 31) + (this.hasUsedBluetoothAudioOutputRoute ? 1 : 0)) * 31) + (this.audioBufferingStarted ? 1 : 0)) * 31) + (this.isInitialModel ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioModel{audioActivationState=");
        sbA0k.append(this.audioActivationState);
        sbA0k.append(",micOnDesired=");
        sbA0k.append(this.micOnDesired);
        sbA0k.append(",micOn=");
        sbA0k.append(this.micOn);
        sbA0k.append(",noiseSuppressionOn=");
        sbA0k.append(this.noiseSuppressionOn);
        sbA0k.append(",shouldResetNsAecAlgorithms=");
        sbA0k.append(this.shouldResetNsAecAlgorithms);
        sbA0k.append(",activeAudioInputRoute=");
        sbA0k.append(this.activeAudioInputRoute);
        sbA0k.append(",hasUsedBluetoothAudioOutputRoute=");
        sbA0k.append(this.hasUsedBluetoothAudioOutputRoute);
        sbA0k.append(",activeAudioOutputRoute=");
        sbA0k.append(this.activeAudioOutputRoute);
        sbA0k.append(",audioBufferingStarted=");
        sbA0k.append(this.audioBufferingStarted);
        sbA0k.append(",isInitialModel=");
        return AbstractC165647oU.A0c(sbA0k, this.isInitialModel);
    }
}
