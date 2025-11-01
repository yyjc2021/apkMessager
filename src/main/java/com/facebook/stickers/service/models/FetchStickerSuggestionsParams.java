package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class FetchStickerSuggestionsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(22);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FetchStickerSuggestionsParams) {
                FetchStickerSuggestionsParams fetchStickerSuggestionsParams = (FetchStickerSuggestionsParams) obj;
                if (!C24750yX.areEqual(this.A00, fetchStickerSuggestionsParams.A00) || !C24750yX.areEqual(this.A01, fetchStickerSuggestionsParams.A01)) {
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
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
