package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class SourceItem extends C0JW {

    @SerializedName("favicon_url")
    public final String faviconUrl;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName("title")
    public final String title;

    @SerializedName("url")
    public final String url;

    public SourceItem(String str, String str2, String str3, String str4) {
        C18Q.A0W(str, str2, str3);
        this.url = str;
        this.title = str2;
        this.subtitle = str3;
        this.faviconUrl = str4;
    }

    public static /* synthetic */ SourceItem copy$default(SourceItem sourceItem, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sourceItem.url;
        }
        if ((i & 2) != 0) {
            str2 = sourceItem.title;
        }
        if ((i & 4) != 0) {
            str3 = sourceItem.subtitle;
        }
        if ((i & 8) != 0) {
            str4 = sourceItem.faviconUrl;
        }
        AbstractC93764aE.A13(str, str2, str3);
        return new SourceItem(str, str2, str3, str4);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.subtitle;
    }

    public final String component4() {
        return this.faviconUrl;
    }

    public final SourceItem copy(String str, String str2, String str3, String str4) {
        AbstractC93764aE.A13(str, str2, str3);
        return new SourceItem(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SourceItem) {
                SourceItem sourceItem = (SourceItem) obj;
                if (!C24750yX.areEqual(this.url, sourceItem.url) || !C24750yX.areEqual(this.title, sourceItem.title) || !C24750yX.areEqual(this.subtitle, sourceItem.subtitle) || !C24750yX.areEqual(this.faviconUrl, sourceItem.faviconUrl)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getFaviconUrl() {
        return this.faviconUrl;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.subtitle, AnonymousClass001.A04(this.title, AbstractC93734aB.A03(this.url))) + C18P.A05(this.faviconUrl);
    }

    public String toString() {
        return AbstractC10760Rg.A17("SourceItem(url=", this.url, ", title=", this.title, ", subtitle=", this.subtitle, AbstractC165597oP.A00(248), this.faviconUrl);
    }
}
