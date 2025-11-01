package com.facebook.rsys.codecavatarstatesync.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18M;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class ServerGeneratedVideoConfigurationsModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(5);
    public static long sMcfTypeId;
    public final boolean isCustomMediaRoutingSet;
    public final Map remoteParticipants;
    public final ServerGeneratedVideoConfiguration selfParticipant;

    public ServerGeneratedVideoConfigurationsModel(Map map, ServerGeneratedVideoConfiguration serverGeneratedVideoConfiguration, boolean z) {
        C1RM.A00(map);
        AbstractC165627oS.A1S(serverGeneratedVideoConfiguration, z);
        this.remoteParticipants = map;
        this.selfParticipant = serverGeneratedVideoConfiguration;
        this.isCustomMediaRoutingSet = z;
    }

    public static native ServerGeneratedVideoConfigurationsModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ServerGeneratedVideoConfigurationsModel) {
                ServerGeneratedVideoConfigurationsModel serverGeneratedVideoConfigurationsModel = (ServerGeneratedVideoConfigurationsModel) obj;
                if (!this.remoteParticipants.equals(serverGeneratedVideoConfigurationsModel.remoteParticipants) || !this.selfParticipant.equals(serverGeneratedVideoConfigurationsModel.selfParticipant) || this.isCustomMediaRoutingSet != serverGeneratedVideoConfigurationsModel.isCustomMediaRoutingSet) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.selfParticipant, (527 + this.remoteParticipants.hashCode()) * 31) + (this.isCustomMediaRoutingSet ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ServerGeneratedVideoConfigurationsModel{remoteParticipants=");
        sbA0k.append(this.remoteParticipants);
        sbA0k.append(C18M.A00(658));
        sbA0k.append(this.selfParticipant);
        sbA0k.append(",isCustomMediaRoutingSet=");
        return AbstractC165647oU.A0c(sbA0k, this.isCustomMediaRoutingSet);
    }
}
