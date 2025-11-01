package com.facebook.rsys.call.datamessage.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import java.util.Arrays;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class DataMessage {
    public static InterfaceC881448s CONVERTER = new C187028r1(13);
    public static long sMcfTypeId;
    public final byte[] payload;
    public final ArrayList recipients;
    public final String topic;

    public DataMessage(ArrayList arrayList, String str, byte[] bArr) {
        if (arrayList == null) {
            C1RM.A00(arrayList);
        } else if (str == null) {
            C1RM.A00(str);
        } else {
            if (bArr != null) {
                this.recipients = arrayList;
                this.topic = str;
                this.payload = bArr;
                return;
            }
            C1RM.A00(bArr);
        }
        throw C0RU.createAndThrow();
    }

    public static native DataMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DataMessage) {
                DataMessage dataMessage = (DataMessage) obj;
                if (!this.recipients.equals(dataMessage.recipients) || !this.topic.equals(dataMessage.topic) || !Arrays.equals(this.payload, dataMessage.payload)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.topic, AnonymousClass002.A03(this.recipients, 527)) + Arrays.hashCode(this.payload);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DataMessage{recipients=");
        sbA0k.append(this.recipients);
        sbA0k.append(",topic=");
        sbA0k.append(this.topic);
        sbA0k.append(",payload=");
        return AbstractC165637oT.A0v(this.payload, sbA0k);
    }
}
