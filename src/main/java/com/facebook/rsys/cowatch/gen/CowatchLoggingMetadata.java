package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchLoggingMetadata {
    public static InterfaceC881448s CONVERTER = S1J.A00(26);
    public static long sMcfTypeId;
    public final String promotionSource;
    public final int sectionItemRenderingStyle;
    public final int sectionRenderingStyle;
    public final String tabLoggingName;

    public CowatchLoggingMetadata(String str, String str2, int i, int i2) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        this.tabLoggingName = str;
        this.promotionSource = str2;
        this.sectionRenderingStyle = i;
        this.sectionItemRenderingStyle = i2;
    }

    public static native CowatchLoggingMetadata createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchLoggingMetadata) {
                CowatchLoggingMetadata cowatchLoggingMetadata = (CowatchLoggingMetadata) obj;
                String str = this.tabLoggingName;
                String str2 = cowatchLoggingMetadata.tabLoggingName;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.promotionSource;
                    String str4 = cowatchLoggingMetadata.promotionSource;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.sectionRenderingStyle != cowatchLoggingMetadata.sectionRenderingStyle || this.sectionItemRenderingStyle != cowatchLoggingMetadata.sectionItemRenderingStyle) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((527 + C18P.A05(this.tabLoggingName)) * 31) + AbstractC93734aB.A04(this.promotionSource)) * 31) + this.sectionRenderingStyle) * 31) + this.sectionItemRenderingStyle;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchLoggingMetadata{tabLoggingName=");
        sbA0k.append(this.tabLoggingName);
        sbA0k.append(",promotionSource=");
        sbA0k.append(this.promotionSource);
        sbA0k.append(",sectionRenderingStyle=");
        sbA0k.append(this.sectionRenderingStyle);
        sbA0k.append(",sectionItemRenderingStyle=");
        sbA0k.append(this.sectionItemRenderingStyle);
        return C18O.A0n(sbA0k);
    }
}
