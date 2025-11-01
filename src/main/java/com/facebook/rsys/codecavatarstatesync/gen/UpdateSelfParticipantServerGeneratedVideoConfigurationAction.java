package com.facebook.rsys.codecavatarstatesync.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;

/* loaded from: classes10.dex */
public class UpdateSelfParticipantServerGeneratedVideoConfigurationAction {
    public final ServerGeneratedVideoConfiguration serverGenereatedVideoConfiguration;

    public UpdateSelfParticipantServerGeneratedVideoConfigurationAction(ServerGeneratedVideoConfiguration serverGeneratedVideoConfiguration) {
        C1RM.A00(serverGeneratedVideoConfiguration);
        this.serverGenereatedVideoConfiguration = serverGeneratedVideoConfiguration;
    }

    public static native UpdateSelfParticipantServerGeneratedVideoConfigurationAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateSelfParticipantServerGeneratedVideoConfigurationAction) {
            return this.serverGenereatedVideoConfiguration.equals(((UpdateSelfParticipantServerGeneratedVideoConfigurationAction) obj).serverGenereatedVideoConfiguration);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.serverGenereatedVideoConfiguration, 527);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UpdateSelfParticipantServerGeneratedVideoConfigurationAction{serverGenereatedVideoConfiguration=");
        return AbstractC165637oT.A0v(this.serverGenereatedVideoConfiguration, sbA0k);
    }
}
