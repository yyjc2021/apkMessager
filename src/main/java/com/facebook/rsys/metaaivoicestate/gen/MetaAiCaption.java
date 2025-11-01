package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class MetaAiCaption {
    public static InterfaceC881448s CONVERTER = S1J.A00(63);
    public static long sMcfTypeId;
    public final String captionTimestamps;
    public final String language;
    public final String text;

    public MetaAiCaption(String str, String str2, String str3) {
        AbstractC165617oR.A1Y(str, str2, str3);
        this.text = str;
        this.language = str2;
        this.captionTimestamps = str3;
    }

    public static native MetaAiCaption createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiCaption) {
                MetaAiCaption metaAiCaption = (MetaAiCaption) obj;
                if (!this.text.equals(metaAiCaption.text) || !this.language.equals(metaAiCaption.language) || !this.captionTimestamps.equals(metaAiCaption.captionTimestamps)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.captionTimestamps, AnonymousClass001.A04(this.language, AnonymousClass001.A04(this.text, 527)));
    }

    public String toString() {
        return AbstractC10760Rg.A15("MetaAiCaption{text=", this.text, ",language=", this.language, ",captionTimestamps=", this.captionTimestamps, "}");
    }
}
