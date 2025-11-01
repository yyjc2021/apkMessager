package com.facebook.rsys.media.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class UserStreamInfo {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(19);
    public static long sMcfTypeId;
    public final StreamInfo streamInfo;
    public final String userId;

    public UserStreamInfo(String str, StreamInfo streamInfo) {
        C1RM.A00(str);
        C1RM.A00(streamInfo);
        this.userId = str;
        this.streamInfo = streamInfo;
    }

    public static native UserStreamInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UserStreamInfo) {
                UserStreamInfo userStreamInfo = (UserStreamInfo) obj;
                if (!this.userId.equals(userStreamInfo.userId) || !this.streamInfo.equals(userStreamInfo.streamInfo)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.streamInfo, AnonymousClass001.A04(this.userId, 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UserStreamInfo{userId=");
        sbA0k.append(this.userId);
        sbA0k.append(AbstractC165597oP.A00(267));
        return AbstractC165637oT.A0v(this.streamInfo, sbA0k);
    }
}
