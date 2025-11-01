package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class MemoryNotificationsData extends C0JW {

    @SerializedName("admin_text")
    public final String adminText;

    @SerializedName("cta_text")
    public final String ctaText;

    @SerializedName("cta_url")
    public final String ctaUrl;

    @SerializedName("identifier")
    public final String identifier;

    public MemoryNotificationsData(String str, String str2, String str3, String str4) {
        this.adminText = str;
        this.ctaText = str2;
        this.ctaUrl = str3;
        this.identifier = str4;
    }

    public static /* synthetic */ MemoryNotificationsData copy$default(MemoryNotificationsData memoryNotificationsData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memoryNotificationsData.adminText;
        }
        if ((i & 2) != 0) {
            str2 = memoryNotificationsData.ctaText;
        }
        if ((i & 4) != 0) {
            str3 = memoryNotificationsData.ctaUrl;
        }
        if ((i & 8) != 0) {
            str4 = memoryNotificationsData.identifier;
        }
        return new MemoryNotificationsData(str, str2, str3, str4);
    }

    public final String component1() {
        return this.adminText;
    }

    public final String component2() {
        return this.ctaText;
    }

    public final String component3() {
        return this.ctaUrl;
    }

    public final String component4() {
        return this.identifier;
    }

    public final MemoryNotificationsData copy(String str, String str2, String str3, String str4) {
        return new MemoryNotificationsData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MemoryNotificationsData) {
                MemoryNotificationsData memoryNotificationsData = (MemoryNotificationsData) obj;
                if (!C24750yX.areEqual(this.adminText, memoryNotificationsData.adminText) || !C24750yX.areEqual(this.ctaText, memoryNotificationsData.ctaText) || !C24750yX.areEqual(this.ctaUrl, memoryNotificationsData.ctaUrl) || !C24750yX.areEqual(this.identifier, memoryNotificationsData.identifier)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getAdminText() {
        return this.adminText;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getCtaUrl() {
        return this.ctaUrl;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public int hashCode() {
        return (((((C18P.A05(this.adminText) * 31) + C18P.A05(this.ctaText)) * 31) + C18P.A05(this.ctaUrl)) * 31) + AbstractC93734aB.A04(this.identifier);
    }

    public String toString() {
        return AbstractC10760Rg.A17("MemoryNotificationsData(adminText=", this.adminText, ", ctaText=", this.ctaText, ", ctaUrl=", this.ctaUrl, ", identifier=", this.identifier);
    }
}
