package com.facebook.rsys.audio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AudioStream {
    public static InterfaceC881448s CONVERTER = new C187028r1(10);
    public static long sMcfTypeId;
    public final int channelState;
    public final String codec;
    public final Float playbackVolumeDesiredDeprecated;
    public final AudioSource source;
    public final String streamId;
    public final McfReference streamSource;
    public final int streamState;
    public final int streamStateDesired;
    public final int type;

    public AudioStream(AudioSource audioSource, McfReference mcfReference, int i, String str, int i2, int i3, int i4, Float f, String str2) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null || (numValueOf = Integer.valueOf(i2)) == null || (numValueOf = Integer.valueOf(i3)) == null || (numValueOf = Integer.valueOf(i4)) == null) {
            C1RM.A00(numValueOf);
            throw C0RU.createAndThrow();
        }
        this.source = audioSource;
        this.streamSource = mcfReference;
        this.type = i;
        this.streamId = str;
        this.streamState = i2;
        this.streamStateDesired = i3;
        this.channelState = i4;
        this.playbackVolumeDesiredDeprecated = f;
        this.codec = str2;
    }

    public static native AudioStream createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioStream) {
                AudioStream audioStream = (AudioStream) obj;
                AudioSource audioSource = this.source;
                AudioSource audioSource2 = audioStream.source;
                if (audioSource != null ? audioSource.equals(audioSource2) : audioSource2 == null) {
                    McfReference mcfReference = this.streamSource;
                    McfReference mcfReference2 = audioStream.streamSource;
                    if (mcfReference == null) {
                        if (mcfReference2 != null) {
                            return false;
                        }
                    } else if (mcfReference.equals(mcfReference2)) {
                    }
                    if (this.type == audioStream.type) {
                        String str = this.streamId;
                        String str2 = audioStream.streamId;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        if (this.streamState == audioStream.streamState && this.streamStateDesired == audioStream.streamStateDesired && this.channelState == audioStream.channelState) {
                            Float f = this.playbackVolumeDesiredDeprecated;
                            Float f2 = audioStream.playbackVolumeDesiredDeprecated;
                            if (f == null) {
                                if (f2 != null) {
                                    return false;
                                }
                            } else if (f.equals(f2)) {
                            }
                            String str3 = this.codec;
                            String str4 = audioStream.codec;
                            if (str3 == null) {
                                if (str4 != null) {
                                    return false;
                                }
                            } else if (str3.equals(str4)) {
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
        return ((((((((((((((((527 + AnonymousClass001.A00(this.source)) * 31) + AnonymousClass001.A00(this.streamSource)) * 31) + this.type) * 31) + C18P.A05(this.streamId)) * 31) + this.streamState) * 31) + this.streamStateDesired) * 31) + this.channelState) * 31) + AnonymousClass001.A00(this.playbackVolumeDesiredDeprecated)) * 31) + AbstractC93734aB.A04(this.codec);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioStream{source=");
        sbA0k.append(this.source);
        sbA0k.append(",streamSource=");
        sbA0k.append(this.streamSource);
        sbA0k.append(",type=");
        sbA0k.append(this.type);
        sbA0k.append(",streamId=");
        sbA0k.append(this.streamId);
        sbA0k.append(",streamState=");
        sbA0k.append(this.streamState);
        sbA0k.append(",streamStateDesired=");
        sbA0k.append(this.streamStateDesired);
        sbA0k.append(",channelState=");
        sbA0k.append(this.channelState);
        sbA0k.append(",playbackVolumeDesiredDeprecated=");
        sbA0k.append(this.playbackVolumeDesiredDeprecated);
        sbA0k.append(",codec=");
        return AbstractC165647oU.A0b(this.codec, sbA0k);
    }
}
