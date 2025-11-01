package com.facebook.messaging.encryptedbackups.utils.lce;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public interface Lce extends Parcelable {

    public final class Content extends C0JW implements Lce {
        public static final Parcelable.Creator CREATOR = new ELt(15);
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

    public final class Error extends C0JW implements Lce {
        public static final Parcelable.Creator CREATOR = new ELt(16);
        public Object A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Error) && C24750yX.areEqual(this.A00, ((Error) obj).A00));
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
        public static final Parcelable.Creator CREATOR = new ELt(17);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public int hashCode() {
            return 936149283;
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
