package com.facebook.rsys.cowatchad.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class AdInfo {
    public static InterfaceC881448s CONVERTER = new C36502HVw(12);
    public static long sMcfTypeId;
    public final int adIndex;
    public final float aspectRatio;
    public final String clientToken;
    public final int durationMs;
    public final String helpUrl;
    public final String hideUrl;
    public final boolean isSponsored;
    public final String playbackUrl;
    public final long playbackUrlExpirationTimestampMs;
    public final String preferenceUrl;
    public final String reportUrl;
    public final int totalAdCount;
    public final String videoId;

    public AdInfo(String str, String str2, String str3, long j, int i, int i2, int i3, float f, boolean z, String str4, String str5, String str6, String str7) {
        AbstractC165617oR.A1Y(str, str2, str3);
        AbstractC165627oS.A1Q(Long.valueOf(j), i);
        AbstractC165627oS.A1Q(Integer.valueOf(i2), i3);
        AbstractC165627oS.A1S(Float.valueOf(f), z);
        this.clientToken = str;
        this.videoId = str2;
        this.playbackUrl = str3;
        this.playbackUrlExpirationTimestampMs = j;
        this.durationMs = i;
        this.adIndex = i2;
        this.totalAdCount = i3;
        this.aspectRatio = f;
        this.isSponsored = z;
        this.reportUrl = str4;
        this.hideUrl = str5;
        this.preferenceUrl = str6;
        this.helpUrl = str7;
    }

    public static native AdInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdInfo) {
                AdInfo adInfo = (AdInfo) obj;
                if (this.clientToken.equals(adInfo.clientToken) && this.videoId.equals(adInfo.videoId) && this.playbackUrl.equals(adInfo.playbackUrl) && this.playbackUrlExpirationTimestampMs == adInfo.playbackUrlExpirationTimestampMs && this.durationMs == adInfo.durationMs && this.adIndex == adInfo.adIndex && this.totalAdCount == adInfo.totalAdCount && this.aspectRatio == adInfo.aspectRatio && this.isSponsored == adInfo.isSponsored) {
                    String str = this.reportUrl;
                    String str2 = adInfo.reportUrl;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.hideUrl;
                        String str4 = adInfo.hideUrl;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.preferenceUrl;
                        String str6 = adInfo.preferenceUrl;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.helpUrl;
                        String str8 = adInfo.helpUrl;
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
        return ((((((((C18N.A01((((((AbstractC22364AkP.A00(this.playbackUrlExpirationTimestampMs, AnonymousClass001.A04(this.playbackUrl, AnonymousClass001.A04(this.videoId, AnonymousClass001.A04(this.clientToken, 527)))) + this.durationMs) * 31) + this.adIndex) * 31) + this.totalAdCount) * 31, this.aspectRatio) + (this.isSponsored ? 1 : 0)) * 31) + C18P.A05(this.reportUrl)) * 31) + C18P.A05(this.hideUrl)) * 31) + C18P.A05(this.preferenceUrl)) * 31) + AbstractC93734aB.A04(this.helpUrl);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AdInfo{clientToken=");
        sbA0k.append(this.clientToken);
        sbA0k.append(",videoId=");
        sbA0k.append(this.videoId);
        sbA0k.append(",playbackUrl=");
        sbA0k.append(this.playbackUrl);
        sbA0k.append(",playbackUrlExpirationTimestampMs=");
        sbA0k.append(this.playbackUrlExpirationTimestampMs);
        sbA0k.append(",durationMs=");
        sbA0k.append(this.durationMs);
        sbA0k.append(",adIndex=");
        sbA0k.append(this.adIndex);
        sbA0k.append(",totalAdCount=");
        sbA0k.append(this.totalAdCount);
        sbA0k.append(",aspectRatio=");
        sbA0k.append(this.aspectRatio);
        sbA0k.append(",isSponsored=");
        sbA0k.append(this.isSponsored);
        sbA0k.append(",reportUrl=");
        sbA0k.append(this.reportUrl);
        sbA0k.append(",hideUrl=");
        sbA0k.append(this.hideUrl);
        sbA0k.append(",preferenceUrl=");
        sbA0k.append(this.preferenceUrl);
        sbA0k.append(",helpUrl=");
        return AbstractC165647oU.A0b(this.helpUrl, sbA0k);
    }
}
