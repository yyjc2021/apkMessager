package com.facebook.rsys.audio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C187158rI;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class PlaybackVolumeParametersDeprecated {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(8);
    public static long sMcfTypeId;
    public final int streamType;
    public final String userID;
    public final float volume;

    public PlaybackVolumeParametersDeprecated(String str, int i, float f) {
        AbstractC165627oS.A1Q(str, i);
        C1RM.A00(Float.valueOf(f));
        this.userID = str;
        this.streamType = i;
        this.volume = f;
    }

    public static native PlaybackVolumeParametersDeprecated createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PlaybackVolumeParametersDeprecated) {
                PlaybackVolumeParametersDeprecated playbackVolumeParametersDeprecated = (PlaybackVolumeParametersDeprecated) obj;
                if (!this.userID.equals(playbackVolumeParametersDeprecated.userID) || this.streamType != playbackVolumeParametersDeprecated.streamType || this.volume != playbackVolumeParametersDeprecated.volume) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.userID, 527) + this.streamType) * 31) + Float.floatToIntBits(this.volume);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PlaybackVolumeParametersDeprecated{userID=");
        sbA0k.append(this.userID);
        sbA0k.append(",streamType=");
        sbA0k.append(this.streamType);
        sbA0k.append(",volume=");
        sbA0k.append(this.volume);
        return C18O.A0n(sbA0k);
    }
}
