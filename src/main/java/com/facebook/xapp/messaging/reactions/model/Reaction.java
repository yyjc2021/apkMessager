package com.facebook.xapp.messaging.reactions.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC131246Fo;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class Reaction extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(18);
    public final Integer A00;
    public final String A01;

    public Reaction(String str, Integer num) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(num, 2);
        this.A01 = str;
        this.A00 = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Reaction) {
                Reaction reaction = (Reaction) obj;
                if (!C24750yX.areEqual(this.A01, reaction.A01) || this.A00 != reaction.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.A01.hashCode() * 31;
        Integer num = this.A00;
        return iHashCode + AbstractC131246Fo.A01(num).hashCode() + num.intValue();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(AbstractC131246Fo.A01(this.A00));
    }
}
