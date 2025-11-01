package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchAutoplaySimpleModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(2);
    public static long sMcfTypeId;
    public final String mediaId;
    public final String mediaSource;
    public final long previewDurationMs;

    public CowatchAutoplaySimpleModel(String str, String str2, long j) {
        C1RM.A00(str);
        C1RM.A00(str2);
        C1RM.A00(Long.valueOf(j));
        this.mediaId = str;
        this.mediaSource = str2;
        this.previewDurationMs = j;
    }

    public static native CowatchAutoplaySimpleModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAutoplaySimpleModel) {
                CowatchAutoplaySimpleModel cowatchAutoplaySimpleModel = (CowatchAutoplaySimpleModel) obj;
                if (!this.mediaId.equals(cowatchAutoplaySimpleModel.mediaId) || !this.mediaSource.equals(cowatchAutoplaySimpleModel.mediaSource) || this.previewDurationMs != cowatchAutoplaySimpleModel.previewDurationMs) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.mediaSource, AnonymousClass001.A04(this.mediaId, 527)) + C18O.A00(this.previewDurationMs);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAutoplaySimpleModel{mediaId=");
        sbA0k.append(this.mediaId);
        sbA0k.append(",mediaSource=");
        sbA0k.append(this.mediaSource);
        sbA0k.append(",previewDurationMs=");
        sbA0k.append(this.previewDurationMs);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
