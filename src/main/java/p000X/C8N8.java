package p000X;

import com.facebook.rsys.audio.gen.AudioOutputRoute;

/* renamed from: X.8N8, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8N8 {
    public static final AudioOutputRoute A00(C8C9 c8c9) {
        AudioOutputRoute audioOutputRoute;
        C24750yX.A0G(c8c9, 0);
        int iOrdinal = c8c9.ordinal();
        if (iOrdinal == 0) {
            audioOutputRoute = AudioOutputRoute.EARPIECE;
        } else if (iOrdinal == 1) {
            audioOutputRoute = AudioOutputRoute.SPEAKER;
        } else if (iOrdinal == 2) {
            audioOutputRoute = AudioOutputRoute.BLUETOOTH;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            audioOutputRoute = AudioOutputRoute.HEADSET;
        }
        C24750yX.A0D(audioOutputRoute);
        return audioOutputRoute;
    }

    public static final boolean A01(AudioOutputRoute audioOutputRoute) {
        return audioOutputRoute.equals(AudioOutputRoute.BLUETOOTH) || audioOutputRoute.equals(AudioOutputRoute.BLUETOOTH_A2DP) || audioOutputRoute.equals(AudioOutputRoute.BLUETOOTH_LE) || audioOutputRoute.equals(AudioOutputRoute.BLUETOOTH_HFP);
    }
}
