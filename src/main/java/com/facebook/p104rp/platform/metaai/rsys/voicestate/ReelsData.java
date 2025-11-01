package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class ReelsData extends C0JW {

    @SerializedName("author")
    public final String author;

    @SerializedName("avatar_url")
    public final String profilePictureUrl;

    @SerializedName("reels_url")
    public final String reelsUrl;

    @SerializedName("thumbnail_url")
    public final String thumbnailUrl;

    public ReelsData(String str, String str2, String str3, String str4) {
        this.reelsUrl = str;
        this.thumbnailUrl = str2;
        this.author = str3;
        this.profilePictureUrl = str4;
    }

    public static /* synthetic */ ReelsData copy$default(ReelsData reelsData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reelsData.reelsUrl;
        }
        if ((i & 2) != 0) {
            str2 = reelsData.thumbnailUrl;
        }
        if ((i & 4) != 0) {
            str3 = reelsData.author;
        }
        if ((i & 8) != 0) {
            str4 = reelsData.profilePictureUrl;
        }
        return new ReelsData(str, str2, str3, str4);
    }

    public final String component1() {
        return this.reelsUrl;
    }

    public final String component2() {
        return this.thumbnailUrl;
    }

    public final String component3() {
        return this.author;
    }

    public final String component4() {
        return this.profilePictureUrl;
    }

    public final ReelsData copy(String str, String str2, String str3, String str4) {
        return new ReelsData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReelsData) {
                ReelsData reelsData = (ReelsData) obj;
                if (!C24750yX.areEqual(this.reelsUrl, reelsData.reelsUrl) || !C24750yX.areEqual(this.thumbnailUrl, reelsData.thumbnailUrl) || !C24750yX.areEqual(this.author, reelsData.author) || !C24750yX.areEqual(this.profilePictureUrl, reelsData.profilePictureUrl)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getProfilePictureUrl() {
        return this.profilePictureUrl;
    }

    public final String getReelsUrl() {
        return this.reelsUrl;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public int hashCode() {
        return (((((C18P.A05(this.reelsUrl) * 31) + C18P.A05(this.thumbnailUrl)) * 31) + C18P.A05(this.author)) * 31) + AbstractC93734aB.A04(this.profilePictureUrl);
    }

    public String toString() {
        return AbstractC10760Rg.A17("ReelsData(reelsUrl=", this.reelsUrl, ", thumbnailUrl=", this.thumbnailUrl, ", author=", this.author, ", profilePictureUrl=", this.profilePictureUrl);
    }
}
