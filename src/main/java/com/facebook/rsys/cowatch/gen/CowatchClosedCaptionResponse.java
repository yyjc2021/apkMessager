package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;

/* loaded from: classes8.dex */
public class CowatchClosedCaptionResponse {
    public final long endTime;
    public final long startTime;
    public final String text;

    public CowatchClosedCaptionResponse(long j, long j2, String str) {
        AbstractC165647oU.A0m(j, j2);
        C1RM.A00(str);
        this.startTime = j;
        this.endTime = j2;
        this.text = str;
    }

    public static native CowatchClosedCaptionResponse createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchClosedCaptionResponse) {
                CowatchClosedCaptionResponse cowatchClosedCaptionResponse = (CowatchClosedCaptionResponse) obj;
                if (this.startTime != cowatchClosedCaptionResponse.startTime || this.endTime != cowatchClosedCaptionResponse.endTime || !this.text.equals(cowatchClosedCaptionResponse.text)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.text, AnonymousClass002.A01(this.endTime, AnonymousClass002.A01(this.startTime, 527)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchClosedCaptionResponse{startTime=");
        sbA0k.append(this.startTime);
        sbA0k.append(",endTime=");
        sbA0k.append(this.endTime);
        sbA0k.append(",text=");
        return AbstractC165647oU.A0b(this.text, sbA0k);
    }
}
