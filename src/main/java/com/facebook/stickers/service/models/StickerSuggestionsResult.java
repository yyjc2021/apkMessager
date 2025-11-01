package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36437HSs;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class StickerSuggestionsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(36);
    public ImmutableList A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StickerSuggestionsResult) {
                StickerSuggestionsResult stickerSuggestionsResult = (StickerSuggestionsResult) obj;
                if (!C24750yX.areEqual(this.A01, stickerSuggestionsResult.A01) || !C24750yX.areEqual(this.A02, stickerSuggestionsResult.A02) || !C24750yX.areEqual(this.A00, stickerSuggestionsResult.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A01, this.A02, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeList(this.A00);
    }
}
