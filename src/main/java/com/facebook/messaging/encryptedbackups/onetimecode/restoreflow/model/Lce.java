package com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public interface Lce extends Parcelable {

    public final class Content extends C0JW implements Lce {
        public static final Parcelable.Creator CREATOR = new ELt(8);
        public Object A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Content) && C24750yX.areEqual(this.A00, ((Content) obj).A00));
        }

        public int hashCode() {
            Object obj = this.A00;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeValue(this.A00);
        }
    }

    public final class Failure extends C0JW implements Lce {
        public static final Parcelable.Creator CREATOR = new ELt(9);
        public Object A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Failure) && C24750yX.areEqual(this.A00, ((Failure) obj).A00));
        }

        public int hashCode() {
            Object obj = this.A00;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeValue(this.A00);
        }
    }

    public final class Loading implements Lce {
        public static final Loading A00 = new Loading();
        public static final Parcelable.Creator CREATOR = new ELt(10);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public int hashCode() {
            return -819952709;
        }

        public String toString() {
            return "Loading";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }
}
