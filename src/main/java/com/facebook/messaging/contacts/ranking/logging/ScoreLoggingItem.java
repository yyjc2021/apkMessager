package com.facebook.messaging.contacts.ranking.logging;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4M6;
import p000X.C82463s6;

/* loaded from: classes3.dex */
public final class ScoreLoggingItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C4M6(8);
    public final float A00;
    public final int A01;
    public final String A02;

    public ScoreLoggingItem(Parcel parcel) {
        getClass().getClassLoader();
        this.A01 = parcel.readInt();
        this.A00 = parcel.readFloat();
        this.A02 = parcel.readString();
    }

    public ScoreLoggingItem(String str, int i, float f) {
        this.A01 = i;
        this.A00 = f;
        this.A02 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ScoreLoggingItem) {
                ScoreLoggingItem scoreLoggingItem = (ScoreLoggingItem) obj;
                if (this.A01 != scoreLoggingItem.A01 || this.A00 != scoreLoggingItem.A00 || !C24750yX.areEqual(this.A02, scoreLoggingItem.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, ((this.A01 + 31) * 31) + Float.floatToIntBits(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeFloat(this.A00);
        parcel.writeString(this.A02);
    }

    public ScoreLoggingItem(C82463s6 c82463s6) {
        this.A01 = c82463s6.A01;
        this.A00 = c82463s6.A00;
        String str = c82463s6.A02;
        if (str != null) {
            this.A02 = str;
        } else {
            C2N6.A07(str, "scoreTypeName");
            throw C0RU.createAndThrow();
        }
    }
}
