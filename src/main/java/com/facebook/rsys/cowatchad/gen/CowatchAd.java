package com.facebook.rsys.cowatchad.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchAd {
    public static InterfaceC881448s CONVERTER = new C36502HVw(13);
    public static long sMcfTypeId;
    public final float adAspectRatio;
    public final String adHelpUri;
    public final String adHideUri;
    public final String adPreferenceUri;
    public final String adReportingUri;
    public final String clientToken;
    public final long durationMs;
    public final boolean isSponsored;
    public final String pageId;
    public final long startTimeMs;
    public final int status;
    public final String url;
    public final long urlExpirationMs;
    public final String videoId;

    public CowatchAd(String str, String str2, String str3, long j, long j2, long j3, int i, float f, boolean z, String str4, String str5, String str6, String str7, String str8) {
        AbstractC165617oR.A1Y(str, str2, str3);
        AbstractC165647oU.A0m(j, j2);
        AbstractC165627oS.A1Q(Long.valueOf(j3), i);
        AbstractC165627oS.A1S(Float.valueOf(f), z);
        this.clientToken = str;
        this.videoId = str2;
        this.url = str3;
        this.urlExpirationMs = j;
        this.startTimeMs = j2;
        this.durationMs = j3;
        this.status = i;
        this.adAspectRatio = f;
        this.isSponsored = z;
        this.adPreferenceUri = str4;
        this.adReportingUri = str5;
        this.adHideUri = str6;
        this.adHelpUri = str7;
        this.pageId = str8;
    }

    public static native CowatchAd createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAd) {
                CowatchAd cowatchAd = (CowatchAd) obj;
                if (this.clientToken.equals(cowatchAd.clientToken) && this.videoId.equals(cowatchAd.videoId) && this.url.equals(cowatchAd.url) && this.urlExpirationMs == cowatchAd.urlExpirationMs && this.startTimeMs == cowatchAd.startTimeMs && this.durationMs == cowatchAd.durationMs && this.status == cowatchAd.status && this.adAspectRatio == cowatchAd.adAspectRatio && this.isSponsored == cowatchAd.isSponsored) {
                    String str = this.adPreferenceUri;
                    String str2 = cowatchAd.adPreferenceUri;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.adReportingUri;
                        String str4 = cowatchAd.adReportingUri;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.adHideUri;
                        String str6 = cowatchAd.adHideUri;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.adHelpUri;
                        String str8 = cowatchAd.adHelpUri;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        String str9 = this.pageId;
                        String str10 = cowatchAd.pageId;
                        if (str9 == null) {
                            if (str10 != null) {
                                return false;
                            }
                        } else if (str9.equals(str10)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((C18N.A01((AnonymousClass002.A01(this.durationMs, AnonymousClass002.A01(this.startTimeMs, AnonymousClass002.A01(this.urlExpirationMs, AnonymousClass001.A04(this.url, AnonymousClass001.A04(this.videoId, AnonymousClass001.A04(this.clientToken, 527)))))) + this.status) * 31, this.adAspectRatio) + (this.isSponsored ? 1 : 0)) * 31) + C18P.A05(this.adPreferenceUri)) * 31) + C18P.A05(this.adReportingUri)) * 31) + C18P.A05(this.adHideUri)) * 31) + C18P.A05(this.adHelpUri)) * 31) + AbstractC93734aB.A04(this.pageId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAd{clientToken=");
        sbA0k.append(this.clientToken);
        sbA0k.append(",videoId=");
        sbA0k.append(this.videoId);
        sbA0k.append(",url=");
        sbA0k.append(this.url);
        sbA0k.append(",urlExpirationMs=");
        sbA0k.append(this.urlExpirationMs);
        sbA0k.append(",startTimeMs=");
        sbA0k.append(this.startTimeMs);
        sbA0k.append(",durationMs=");
        sbA0k.append(this.durationMs);
        sbA0k.append(AbstractC56223RyW.A00(19));
        sbA0k.append(this.status);
        sbA0k.append(",adAspectRatio=");
        sbA0k.append(this.adAspectRatio);
        sbA0k.append(",isSponsored=");
        sbA0k.append(this.isSponsored);
        sbA0k.append(",adPreferenceUri=");
        sbA0k.append(this.adPreferenceUri);
        sbA0k.append(",adReportingUri=");
        sbA0k.append(this.adReportingUri);
        sbA0k.append(",adHideUri=");
        sbA0k.append(this.adHideUri);
        sbA0k.append(",adHelpUri=");
        sbA0k.append(this.adHelpUri);
        sbA0k.append(",pageId=");
        return AbstractC165647oU.A0b(this.pageId, sbA0k);
    }
}
