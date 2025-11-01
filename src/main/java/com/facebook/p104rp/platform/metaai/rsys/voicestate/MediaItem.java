package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class MediaItem extends C0JW {

    @SerializedName("url")
    public final String url;

    @SerializedName("url_fallback")
    public final String urlFallback;

    public MediaItem(String str, String str2) {
        C24750yX.A0G(str, 1);
        this.url = str;
        this.urlFallback = str2;
    }

    public static /* synthetic */ MediaItem copy$default(MediaItem mediaItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mediaItem.url;
        }
        if ((i & 2) != 0) {
            str2 = mediaItem.urlFallback;
        }
        C24750yX.A0G(str, 0);
        return new MediaItem(str, str2);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.urlFallback;
    }

    public final MediaItem copy(String str, String str2) {
        C24750yX.A0G(str, 0);
        return new MediaItem(str, str2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaItem) {
                MediaItem mediaItem = (MediaItem) obj;
                if (!C24750yX.areEqual(this.url, mediaItem.url) || !C24750yX.areEqual(this.urlFallback, mediaItem.urlFallback)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlFallback() {
        return this.urlFallback;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.url) + C18P.A05(this.urlFallback);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("MediaItem(url=", this.url, ", urlFallback=", this.urlFallback, ')');
    }
}
