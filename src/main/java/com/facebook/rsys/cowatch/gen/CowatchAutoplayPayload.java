package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchAutoplayPayload {
    public static InterfaceC881448s CONVERTER = new C36502HVw(1);
    public static long sMcfTypeId;
    public final String mediaId;
    public final String mediaSource;
    public final long previewDurationMs;
    public final String sourceMediaId;
    public final String sourceMediaSource;

    public CowatchAutoplayPayload(String str, String str2, long j, String str3, String str4) {
        C1RM.A00(str);
        C1RM.A00(str2);
        AbstractC165617oR.A1Y(Long.valueOf(j), str3, str4);
        this.mediaId = str;
        this.mediaSource = str2;
        this.previewDurationMs = j;
        this.sourceMediaId = str3;
        this.sourceMediaSource = str4;
    }

    public static native CowatchAutoplayPayload createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAutoplayPayload) {
                CowatchAutoplayPayload cowatchAutoplayPayload = (CowatchAutoplayPayload) obj;
                if (!this.mediaId.equals(cowatchAutoplayPayload.mediaId) || !this.mediaSource.equals(cowatchAutoplayPayload.mediaSource) || this.previewDurationMs != cowatchAutoplayPayload.previewDurationMs || !this.sourceMediaId.equals(cowatchAutoplayPayload.sourceMediaId) || !this.sourceMediaSource.equals(cowatchAutoplayPayload.sourceMediaSource)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.sourceMediaSource, AnonymousClass001.A04(this.sourceMediaId, AbstractC22364AkP.A00(this.previewDurationMs, AnonymousClass001.A04(this.mediaSource, AnonymousClass001.A04(this.mediaId, 527)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAutoplayPayload{mediaId=");
        sbA0k.append(this.mediaId);
        sbA0k.append(",mediaSource=");
        sbA0k.append(this.mediaSource);
        sbA0k.append(",previewDurationMs=");
        sbA0k.append(this.previewDurationMs);
        sbA0k.append(",sourceMediaId=");
        sbA0k.append(this.sourceMediaId);
        sbA0k.append(",sourceMediaSource=");
        return AbstractC165647oU.A0b(this.sourceMediaSource, sbA0k);
    }
}
