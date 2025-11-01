package com.facebook.rsys.stream.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.media.gen.StreamInfo;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18O;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class LocalVideoStream {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(37);
    public static long sMcfTypeId;
    public final StreamInfo streamInfo;
    public final int streamState;

    public LocalVideoStream(StreamInfo streamInfo, int i) {
        AbstractC165627oS.A1Q(streamInfo, i);
        this.streamInfo = streamInfo;
        this.streamState = i;
    }

    public static native LocalVideoStream createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LocalVideoStream) {
                LocalVideoStream localVideoStream = (LocalVideoStream) obj;
                if (!this.streamInfo.equals(localVideoStream.streamInfo) || this.streamState != localVideoStream.streamState) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.streamInfo, 527) + this.streamState;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocalVideoStream{streamInfo=");
        sbA0k.append(this.streamInfo);
        sbA0k.append(AbstractC165597oP.A00(268));
        sbA0k.append(this.streamState);
        return C18O.A0n(sbA0k);
    }
}
