package com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public abstract class ViewState implements Parcelable {

    public final class Loading extends ViewState {
        public static final Loading A00 = new Loading();
        public static final Parcelable.Creator CREATOR = C22441Alg.A01(91);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class LockedOutError extends ViewState {
        public static final Parcelable.Creator CREATOR = C22441Alg.A01(92);
        public String A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof LockedOutError) && C24750yX.areEqual(this.A00, ((LockedOutError) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return AbstractC93764aE.A0b("LockedOutError(message=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
        }
    }

    public final class NoError extends ViewState {
        public static final NoError A00 = new NoError();
        public static final Parcelable.Creator CREATOR = C22441Alg.A01(93);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class RequestLimitError extends ViewState {
        public static final Parcelable.Creator CREATOR = C22441Alg.A01(94);
        public int A00;
        public long A01;
        public String A02;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof RequestLimitError) {
                    RequestLimitError requestLimitError = (RequestLimitError) obj;
                    if (!C24750yX.areEqual(this.A02, requestLimitError.A02) || this.A00 != requestLimitError.A00 || this.A01 != requestLimitError.A01) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return ((AbstractC93734aB.A03(this.A02) + this.A00) * 31) + C18O.A00(this.A01);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("RequestLimitError(message=");
            sbA0k.append(this.A02);
            sbA0k.append(", attemptsLeft=");
            sbA0k.append(this.A00);
            sbA0k.append(", backoffIntervalMillis=");
            sbA0k.append(this.A01);
            return C18P.A0o(sbA0k);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A02);
            parcel.writeInt(this.A00);
            parcel.writeLong(this.A01);
        }
    }

    public final class SomeError extends ViewState {
        public static final Parcelable.Creator CREATOR = C22441Alg.A01(95);
        public String A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof SomeError) && C24750yX.areEqual(this.A00, ((SomeError) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return AbstractC93764aE.A0b("SomeError(message=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
        }
    }
}
