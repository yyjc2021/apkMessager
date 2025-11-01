package com.facebook.rsys.media.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class StreamInfo {
    public static InterfaceC881448s CONVERTER = new C187028r1(53);
    public static long sMcfTypeId;
    public final String streamName;
    public final int streamType;

    public StreamInfo(int i, String str) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            C1RM.A00(numValueOf);
            throw C0RU.createAndThrow();
        }
        this.streamType = i;
        this.streamName = str;
    }

    public static native StreamInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StreamInfo) {
                StreamInfo streamInfo = (StreamInfo) obj;
                if (this.streamType == streamInfo.streamType) {
                    String str = this.streamName;
                    String str2 = streamInfo.streamName;
                    if (str != null ? !str.equals(str2) : str2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + this.streamType) * 31) + C18P.A05(this.streamName);
    }

    public String toString() {
        return AbstractC10760Rg.A0I(this.streamType, "StreamInfo{streamType=", ",streamName=", this.streamName, "}");
    }
}
