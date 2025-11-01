package com.facebook.rsys.devxcallagent.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.audio.gen.AudioProxy;
import com.facebook.rsys.camera.gen.CameraProxy;
import com.facebook.rsys.screenshare.gen.ScreenShareProxy;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class DevXAgentCallConfig {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(39);
    public static long sMcfTypeId;
    public final AudioProxy audioProxy;
    public final CameraProxy cameraProxy;
    public final ArrayList features;
    public final ScreenShareProxy screenShareProxy;

    public DevXAgentCallConfig(CameraProxy cameraProxy, AudioProxy audioProxy, ScreenShareProxy screenShareProxy, ArrayList arrayList) {
        this.cameraProxy = cameraProxy;
        this.audioProxy = audioProxy;
        this.screenShareProxy = screenShareProxy;
        this.features = arrayList;
    }

    public static native DevXAgentCallConfig createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DevXAgentCallConfig) {
                DevXAgentCallConfig devXAgentCallConfig = (DevXAgentCallConfig) obj;
                CameraProxy cameraProxy = this.cameraProxy;
                CameraProxy cameraProxy2 = devXAgentCallConfig.cameraProxy;
                if (cameraProxy != null ? cameraProxy.equals(cameraProxy2) : cameraProxy2 == null) {
                    AudioProxy audioProxy = this.audioProxy;
                    AudioProxy audioProxy2 = devXAgentCallConfig.audioProxy;
                    if (audioProxy == null) {
                        if (audioProxy2 != null) {
                            return false;
                        }
                    } else if (audioProxy.equals(audioProxy2)) {
                    }
                    ScreenShareProxy screenShareProxy = this.screenShareProxy;
                    ScreenShareProxy screenShareProxy2 = devXAgentCallConfig.screenShareProxy;
                    if (screenShareProxy == null) {
                        if (screenShareProxy2 != null) {
                            return false;
                        }
                    } else if (screenShareProxy.equals(screenShareProxy2)) {
                    }
                    ArrayList arrayList = this.features;
                    ArrayList arrayList2 = devXAgentCallConfig.features;
                    if (arrayList == null) {
                        if (arrayList2 != null) {
                            return false;
                        }
                    } else if (arrayList.equals(arrayList2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((527 + AnonymousClass001.A00(this.cameraProxy)) * 31) + AnonymousClass001.A00(this.audioProxy)) * 31) + AnonymousClass001.A00(this.screenShareProxy)) * 31) + AbstractC93734aB.A02(this.features);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DevXAgentCallConfig{cameraProxy=");
        sbA0k.append(this.cameraProxy);
        sbA0k.append(",audioProxy=");
        sbA0k.append(this.audioProxy);
        sbA0k.append(",screenShareProxy=");
        sbA0k.append(this.screenShareProxy);
        sbA0k.append(",features=");
        return AbstractC165637oT.A0v(this.features, sbA0k);
    }
}
