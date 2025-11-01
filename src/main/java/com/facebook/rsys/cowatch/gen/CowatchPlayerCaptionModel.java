package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchPlayerCaptionModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(28);
    public static long sMcfTypeId;
    public final String captionText;
    public final long endTimeMs;
    public final long startTimeMs;

    public CowatchPlayerCaptionModel(long j, long j2, String str) {
        AbstractC165647oU.A0m(j, j2);
        C1RM.A00(str);
        this.startTimeMs = j;
        this.endTimeMs = j2;
        this.captionText = str;
    }

    public static native CowatchPlayerCaptionModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchPlayerCaptionModel) {
                CowatchPlayerCaptionModel cowatchPlayerCaptionModel = (CowatchPlayerCaptionModel) obj;
                if (this.startTimeMs != cowatchPlayerCaptionModel.startTimeMs || this.endTimeMs != cowatchPlayerCaptionModel.endTimeMs || !this.captionText.equals(cowatchPlayerCaptionModel.captionText)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.captionText, AnonymousClass002.A01(this.endTimeMs, AnonymousClass002.A01(this.startTimeMs, 527)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchPlayerCaptionModel{startTimeMs=");
        sbA0k.append(this.startTimeMs);
        sbA0k.append(",endTimeMs=");
        sbA0k.append(this.endTimeMs);
        sbA0k.append(",captionText=");
        return AbstractC165647oU.A0b(this.captionText, sbA0k);
    }
}
