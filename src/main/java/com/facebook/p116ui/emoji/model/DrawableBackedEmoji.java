package com.facebook.p116ui.emoji.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class DrawableBackedEmoji extends Emoji {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(55);
    public int A00;
    public String A01;

    @Override // com.facebook.p116ui.emoji.model.Emoji
    public String A00() {
        return this.A01;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DrawableBackedEmoji) {
                DrawableBackedEmoji drawableBackedEmoji = (DrawableBackedEmoji) obj;
                if (this.A00 != drawableBackedEmoji.A00 || !C24750yX.areEqual(this.A01, drawableBackedEmoji.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, this.A00 * 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
    }
}
