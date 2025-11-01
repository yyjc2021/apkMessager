package com.facebook.messaging.stickers.keyboardopenparams;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class StickerSuggestionsOpenParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(72);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof StickerSuggestionsOpenParams) && C24750yX.areEqual(this.A00, ((StickerSuggestionsOpenParams) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
