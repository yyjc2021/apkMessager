package com.facebook.rsys.dtmf.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class DtmfModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(41);
    public static long sMcfTypeId;
    public final boolean dialpadEnabled;
    public final String dtmfReceived;
    public final Map senderFbidToDtmfMap;

    public DtmfModel(String str, Map map, boolean z) {
        C1RM.A00(str);
        AbstractC165627oS.A1S(map, z);
        this.dtmfReceived = str;
        this.senderFbidToDtmfMap = map;
        this.dialpadEnabled = z;
    }

    public static native DtmfModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DtmfModel) {
                DtmfModel dtmfModel = (DtmfModel) obj;
                if (!this.dtmfReceived.equals(dtmfModel.dtmfReceived) || !this.senderFbidToDtmfMap.equals(dtmfModel.senderFbidToDtmfMap) || this.dialpadEnabled != dtmfModel.dialpadEnabled) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.dtmfReceived, 527) + this.senderFbidToDtmfMap.hashCode()) * 31) + (this.dialpadEnabled ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DtmfModel{dtmfReceived=");
        sbA0k.append(this.dtmfReceived);
        sbA0k.append(",senderFbidToDtmfMap=");
        sbA0k.append(this.senderFbidToDtmfMap);
        sbA0k.append(",dialpadEnabled=");
        return AbstractC165647oU.A0c(sbA0k, this.dialpadEnabled);
    }
}
