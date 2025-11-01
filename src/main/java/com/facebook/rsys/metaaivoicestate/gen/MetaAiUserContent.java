package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.DIA;
import p000X.InterfaceC881448s;

/* loaded from: classes6.dex */
public class MetaAiUserContent {
    public static InterfaceC881448s CONVERTER = new DIA(3);
    public static long sMcfTypeId;
    public final MetaAiCaption caption;
    public final String otid;

    public MetaAiUserContent(MetaAiCaption metaAiCaption, String str) {
        this.caption = metaAiCaption;
        this.otid = str;
    }

    public static native MetaAiUserContent createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiUserContent) {
                MetaAiUserContent metaAiUserContent = (MetaAiUserContent) obj;
                MetaAiCaption metaAiCaption = this.caption;
                MetaAiCaption metaAiCaption2 = metaAiUserContent.caption;
                if (metaAiCaption != null ? metaAiCaption.equals(metaAiCaption2) : metaAiCaption2 == null) {
                    String str = this.otid;
                    String str2 = metaAiUserContent.otid;
                    if (str == null) {
                        if (str2 != null) {
                            return false;
                        }
                    } else if (str.equals(str2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + AnonymousClass001.A00(this.caption)) * 31) + AbstractC93734aB.A04(this.otid);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiUserContent{caption=");
        sbA0k.append(this.caption);
        sbA0k.append(",otid=");
        return AbstractC165647oU.A0b(this.otid, sbA0k);
    }
}
