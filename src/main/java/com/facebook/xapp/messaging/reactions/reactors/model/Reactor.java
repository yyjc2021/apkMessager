package com.facebook.xapp.messaging.reactions.reactors.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC56782gY;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class Reactor extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(21);
    public final String A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public Reactor(String str, String str2, String str3, boolean z) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(str3, 3);
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
        this.A03 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Reactor) {
                Reactor reactor = (Reactor) obj;
                if (!C24750yX.areEqual(this.A01, reactor.A01) || !C24750yX.areEqual(this.A00, reactor.A00) || !C24750yX.areEqual(this.A02, reactor.A02) || this.A03 != reactor.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A01.hashCode() * 31) + this.A00.hashCode()) * 31) + this.A02.hashCode()) * 31) + AbstractC56782gY.A02(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
