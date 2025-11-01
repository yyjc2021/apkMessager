package com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93764aE;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public abstract class ViewState implements Parcelable {

    /* loaded from: classes7.dex */
    public final class Error extends ViewState {
        public static final Parcelable.Creator CREATOR = ELt.A00(11);
        public final Integer A00;

        public Error(Integer num) {
            C24750yX.A0G(num, 1);
            this.A00 = num;
        }

        public static String A00(Integer num) {
            switch (num.intValue()) {
                case 1:
                    return "RetryCountReached";
                case 2:
                    return "SessionExpired";
                case 3:
                    return "NoSession";
                case 4:
                    return "NoValidDevices";
                case 5:
                    return "Unknown";
                default:
                    return "WrongCode";
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Error) && this.A00 == ((Error) obj).A00);
        }

        public int hashCode() {
            Integer num = this.A00;
            return C18Q.A03(num, A00(num));
        }

        public String toString() {
            String strA00 = AbstractC56223RyW.A00(6);
            Integer num = this.A00;
            return AbstractC93764aE.A0b(strA00, num != null ? A00(num) : StrictModeDI.empty);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(A00(this.A00));
        }
    }

    public final class Init extends ViewState {
        public static final Init A00 = new Init();
        public static final Parcelable.Creator CREATOR = new ELt(12);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class Loading extends ViewState {
        public static final Loading A00 = new Loading();
        public static final Parcelable.Creator CREATOR = new ELt(13);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class Success extends ViewState {
        public static final Success A00 = new Success();
        public static final Parcelable.Creator CREATOR = new ELt(14);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }
}
