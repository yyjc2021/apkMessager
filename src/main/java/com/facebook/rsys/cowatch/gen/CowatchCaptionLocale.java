package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchCaptionLocale {
    public static InterfaceC881448s CONVERTER = new C36502HVw(3);
    public static long sMcfTypeId;
    public final String captionsUrl;
    public final String locale;
    public final String localizedCountry;
    public final String localizedCreationMethod;
    public final String localizedLanguage;

    public CowatchCaptionLocale(String str, String str2, String str3, String str4, String str5) {
        C1RM.A00(str);
        this.locale = str;
        this.localizedLanguage = str2;
        this.localizedCountry = str3;
        this.localizedCreationMethod = str4;
        this.captionsUrl = str5;
    }

    public static native CowatchCaptionLocale createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchCaptionLocale) {
                CowatchCaptionLocale cowatchCaptionLocale = (CowatchCaptionLocale) obj;
                if (this.locale.equals(cowatchCaptionLocale.locale)) {
                    String str = this.localizedLanguage;
                    String str2 = cowatchCaptionLocale.localizedLanguage;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.localizedCountry;
                        String str4 = cowatchCaptionLocale.localizedCountry;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.localizedCreationMethod;
                        String str6 = cowatchCaptionLocale.localizedCreationMethod;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.captionsUrl;
                        String str8 = cowatchCaptionLocale.captionsUrl;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass001.A04(this.locale, 527) + C18P.A05(this.localizedLanguage)) * 31) + C18P.A05(this.localizedCountry)) * 31) + C18P.A05(this.localizedCreationMethod)) * 31) + AbstractC93734aB.A04(this.captionsUrl);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchCaptionLocale{locale=");
        sbA0k.append(this.locale);
        sbA0k.append(",localizedLanguage=");
        sbA0k.append(this.localizedLanguage);
        sbA0k.append(",localizedCountry=");
        sbA0k.append(this.localizedCountry);
        sbA0k.append(",localizedCreationMethod=");
        sbA0k.append(this.localizedCreationMethod);
        sbA0k.append(",captionsUrl=");
        return AbstractC165647oU.A0b(this.captionsUrl, sbA0k);
    }
}
