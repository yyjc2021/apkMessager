package com.facebook.p116ui.emoji.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class BasicEmoji extends Emoji {
    public static final Parcelable.Creator CREATOR = new C61592qo(71);
    public final String A00;

    @NeverInline
    public BasicEmoji(Parcel parcel) {
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = string;
    }

    @Override // com.facebook.p116ui.emoji.model.Emoji
    public String A00() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BasicEmoji) && C24750yX.areEqual(this.A00, ((BasicEmoji) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }

    public BasicEmoji(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }
}
