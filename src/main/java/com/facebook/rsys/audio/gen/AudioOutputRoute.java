package com.facebook.rsys.audio.gen;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AudioOutputRoute {
    public static long sMcfTypeId;
    public final String identifier;
    public final String name;
    public static final AudioOutputRoute UNKNOWN = new AudioOutputRoute("unknown_device", XplatRemoteAsset.UNKNOWN);
    public static final AudioOutputRoute EARPIECE = new AudioOutputRoute("earpiece_device", "earpiece");
    public static final AudioOutputRoute SPEAKER = new AudioOutputRoute("speaker_device", "speaker");
    public static final AudioOutputRoute HEADSET = new AudioOutputRoute("headset_device", "headset");
    public static final AudioOutputRoute BLUETOOTH = new AudioOutputRoute("bluetooth_device", "bluetooth");
    public static final AudioOutputRoute BLUETOOTH_A2DP = new AudioOutputRoute("bluetooth_device", "BluetoothA2DPOutput");
    public static final AudioOutputRoute BLUETOOTH_LE = new AudioOutputRoute("bluetooth_device", "BluetoothLE");
    public static final AudioOutputRoute BLUETOOTH_HFP = new AudioOutputRoute("bluetooth_device", "BluetoothHFP");
    public static InterfaceC881448s CONVERTER = new C187028r1(8);

    public AudioOutputRoute(String str, String str2) {
        if (str == null) {
            C1RM.A00(str);
        } else {
            if (str2 != null) {
                this.identifier = str;
                this.name = str2;
                return;
            }
            C1RM.A00(str2);
        }
        throw C0RU.createAndThrow();
    }

    public static native AudioOutputRoute createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioOutputRoute) {
                AudioOutputRoute audioOutputRoute = (AudioOutputRoute) obj;
                if (!this.identifier.equals(audioOutputRoute.identifier) || !this.name.equals(audioOutputRoute.name)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.name, AnonymousClass001.A04(this.identifier, 527));
    }

    public String toString() {
        return AbstractC10760Rg.A12("AudioOutputRoute{identifier=", this.identifier, ",name=", this.name, "}");
    }
}
