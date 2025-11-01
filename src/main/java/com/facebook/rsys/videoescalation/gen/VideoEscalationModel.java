package com.facebook.rsys.videoescalation.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.tigon.tigonhuc.HucClient;
import p000X.AbstractC165627oS;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class VideoEscalationModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
    public static long sMcfTypeId;
    public final int alternatePromptState;
    public final boolean doesDecliningVideoEscalationKeepRemoteCameraOn;
    public final int messageToSend;
    public final int state;
    public final int status;

    public VideoEscalationModel(int i, int i2, int i3, boolean z, int i4) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        AbstractC56225RyY.A15(i3);
        AbstractC165627oS.A1Q(Boolean.valueOf(z), i4);
        this.state = i;
        this.messageToSend = i2;
        this.status = i3;
        this.doesDecliningVideoEscalationKeepRemoteCameraOn = z;
        this.alternatePromptState = i4;
    }

    public static native VideoEscalationModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoEscalationModel) {
                VideoEscalationModel videoEscalationModel = (VideoEscalationModel) obj;
                if (this.state != videoEscalationModel.state || this.messageToSend != videoEscalationModel.messageToSend || this.status != videoEscalationModel.status || this.doesDecliningVideoEscalationKeepRemoteCameraOn != videoEscalationModel.doesDecliningVideoEscalationKeepRemoteCameraOn || this.alternatePromptState != videoEscalationModel.alternatePromptState) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((527 + this.state) * 31) + this.messageToSend) * 31) + this.status) * 31) + (this.doesDecliningVideoEscalationKeepRemoteCameraOn ? 1 : 0)) * 31) + this.alternatePromptState;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoEscalationModel{state=");
        sbA0k.append(this.state);
        sbA0k.append(",messageToSend=");
        sbA0k.append(this.messageToSend);
        sbA0k.append(",status=");
        sbA0k.append(this.status);
        sbA0k.append(",doesDecliningVideoEscalationKeepRemoteCameraOn=");
        sbA0k.append(this.doesDecliningVideoEscalationKeepRemoteCameraOn);
        sbA0k.append(",alternatePromptState=");
        sbA0k.append(this.alternatePromptState);
        return C18O.A0n(sbA0k);
    }
}
