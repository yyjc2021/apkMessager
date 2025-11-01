package com.facebook.rsys.outgoingcallconfig.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Arrays;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class StateSyncMessage {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(61);
    public static long sMcfTypeId;
    public final byte[] data;
    public final String topic;

    public StateSyncMessage(String str, byte[] bArr) {
        C1RM.A00(str);
        C1RM.A00(bArr);
        this.topic = str;
        this.data = bArr;
    }

    public static native StateSyncMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StateSyncMessage) {
                StateSyncMessage stateSyncMessage = (StateSyncMessage) obj;
                if (!this.topic.equals(stateSyncMessage.topic) || !Arrays.equals(this.data, stateSyncMessage.data)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.topic, 527) + Arrays.hashCode(this.data);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StateSyncMessage{topic=");
        sbA0k.append(this.topic);
        sbA0k.append(",data=");
        return AbstractC165637oT.A0v(this.data, sbA0k);
    }
}
