package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes6.dex */
public final class Reaction extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(1);
    public final int A00;
    public final String A01;

    public Reaction(String str, int i) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = i;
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
        return AbstractC93734aB.A03(this.A01) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0p("Reaction(emoji=", this.A01, ", timestamp=", ')', this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
    }
}
