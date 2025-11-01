package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.C51248OoS;
import p000X.EnumC28211Dd;

/* loaded from: classes10.dex */
public final class DownloadStickerSuggestionsRuleModelParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(10);
    public EnumC28211Dd A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DownloadStickerSuggestionsRuleModelParams) {
                DownloadStickerSuggestionsRuleModelParams downloadStickerSuggestionsRuleModelParams = (DownloadStickerSuggestionsRuleModelParams) obj;
                if (!Objects.equal(this.A01, downloadStickerSuggestionsRuleModelParams.A01) || !Objects.equal(this.A00, downloadStickerSuggestionsRuleModelParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00.toString());
        parcel.writeString(this.A01);
    }
}
