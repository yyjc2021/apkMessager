package com.facebook.rsys.clienttransportmonitor.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187158rI;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class RetinaStats {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(25);
    public static long sMcfTypeId;
    public final boolean configEngineEnabled;
    public final ArrayList edgerayIps;
    public final String relayIp;
    public final String uuid;
    public final boolean wasCallConnected;

    public RetinaStats(boolean z, boolean z2, ArrayList arrayList, String str, String str2) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null || (boolValueOf = Boolean.valueOf(z2)) == null) {
            C1RM.A00(boolValueOf);
        } else if (arrayList == null) {
            C1RM.A00(arrayList);
        } else if (str == null) {
            C1RM.A00(str);
        } else {
            if (str2 != null) {
                this.configEngineEnabled = z;
                this.wasCallConnected = z2;
                this.edgerayIps = arrayList;
                this.relayIp = str;
                this.uuid = str2;
                return;
            }
            C1RM.A00(str2);
        }
        throw C0RU.createAndThrow();
    }

    public static native RetinaStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RetinaStats) {
                RetinaStats retinaStats = (RetinaStats) obj;
                if (this.configEngineEnabled != retinaStats.configEngineEnabled || this.wasCallConnected != retinaStats.wasCallConnected || !this.edgerayIps.equals(retinaStats.edgerayIps) || !this.relayIp.equals(retinaStats.relayIp) || !this.uuid.equals(retinaStats.uuid)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.uuid, AnonymousClass001.A04(this.relayIp, AnonymousClass002.A03(this.edgerayIps, (((527 + (this.configEngineEnabled ? 1 : 0)) * 31) + (this.wasCallConnected ? 1 : 0)) * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RetinaStats{configEngineEnabled=");
        sbA0k.append(this.configEngineEnabled);
        sbA0k.append(",wasCallConnected=");
        sbA0k.append(this.wasCallConnected);
        sbA0k.append(",edgerayIps=");
        sbA0k.append(this.edgerayIps);
        sbA0k.append(",relayIp=");
        sbA0k.append(this.relayIp);
        sbA0k.append(",uuid=");
        return AbstractC165647oU.A0b(this.uuid, sbA0k);
    }
}
