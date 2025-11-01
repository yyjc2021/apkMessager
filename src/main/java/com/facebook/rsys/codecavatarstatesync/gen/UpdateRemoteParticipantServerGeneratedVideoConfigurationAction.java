package com.facebook.rsys.codecavatarstatesync.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;

/* loaded from: classes10.dex */
public class UpdateRemoteParticipantServerGeneratedVideoConfigurationAction {
    public final ServerGeneratedVideoConfiguration serverGenereatedVideoConfiguration;
    public final String userId;

    public UpdateRemoteParticipantServerGeneratedVideoConfigurationAction(ServerGeneratedVideoConfiguration serverGeneratedVideoConfiguration, String str) {
        C1RM.A00(serverGeneratedVideoConfiguration);
        C1RM.A00(str);
        this.serverGenereatedVideoConfiguration = serverGeneratedVideoConfiguration;
        this.userId = str;
    }

    public static native UpdateRemoteParticipantServerGeneratedVideoConfigurationAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UpdateRemoteParticipantServerGeneratedVideoConfigurationAction) {
                UpdateRemoteParticipantServerGeneratedVideoConfigurationAction updateRemoteParticipantServerGeneratedVideoConfigurationAction = (UpdateRemoteParticipantServerGeneratedVideoConfigurationAction) obj;
                if (!this.serverGenereatedVideoConfiguration.equals(updateRemoteParticipantServerGeneratedVideoConfigurationAction.serverGenereatedVideoConfiguration) || !this.userId.equals(updateRemoteParticipantServerGeneratedVideoConfigurationAction.userId)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.userId, AnonymousClass002.A03(this.serverGenereatedVideoConfiguration, 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UpdateRemoteParticipantServerGeneratedVideoConfigurationAction{serverGenereatedVideoConfiguration=");
        sbA0k.append(this.serverGenereatedVideoConfiguration);
        sbA0k.append(",userId=");
        return AbstractC165647oU.A0b(this.userId, sbA0k);
    }
}
