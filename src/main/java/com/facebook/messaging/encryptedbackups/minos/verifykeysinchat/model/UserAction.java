package com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public final class UserAction extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(0);
    public final Action A00;
    public final User A01;

    public interface Action extends Parcelable {

        public final class Edit extends C0JW implements Action {
            public static final Parcelable.Creator CREATOR = C22441Alg.A01(97);
            public Long A00;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || ((obj instanceof Edit) && C24750yX.areEqual(this.A00, ((Edit) obj).A00));
            }

            public int hashCode() {
                Long l = this.A00;
                if (l == null) {
                    return 0;
                }
                return l.hashCode();
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                C24750yX.A0G(parcel, 0);
                Long l = this.A00;
                if (l == null) {
                    parcel.writeInt(0);
                } else {
                    AbstractC22360AkL.A10(parcel, l);
                }
            }
        }

        public final class Reaction implements Action {
            public static final Reaction A00 = new Reaction();
            public static final Parcelable.Creator CREATOR = C22441Alg.A01(98);

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Reaction);
            }

            public int hashCode() {
                return -92117879;
            }

            public String toString() {
                return "Reaction";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                AbstractC22360AkL.A0y(parcel);
            }
        }

        public final class TopLevelMessage implements Action {
            public static final TopLevelMessage A00 = new TopLevelMessage();
            public static final Parcelable.Creator CREATOR = C22441Alg.A01(99);

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TopLevelMessage);
            }

            public int hashCode() {
                return -1687713928;
            }

            public String toString() {
                return "TopLevelMessage";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                AbstractC22360AkL.A0y(parcel);
            }
        }
    }

    public interface User extends Parcelable {

        public final class Other extends C0JW implements User {
            public static final Parcelable.Creator CREATOR = new ELt(1);
            public final String A00;
            public final String A01;

            public Other(String str, String str2) {
                C18P.A1I(str, str2);
                this.A01 = str;
                this.A00 = str2;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this != obj) {
                    if (obj instanceof Other) {
                        Other other = (Other) obj;
                        if (!C24750yX.areEqual(this.A01, other.A01) || !C24750yX.areEqual(this.A00, other.A00)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                C24750yX.A0G(parcel, 0);
                parcel.writeString(this.A01);
                parcel.writeString(this.A00);
            }
        }

        public final class Self extends C0JW implements User {
            public static final Parcelable.Creator CREATOR = new ELt(2);
            public String A00;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || ((obj instanceof Self) && C24750yX.areEqual(this.A00, ((Self) obj).A00));
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                C24750yX.A0G(parcel, 0);
                parcel.writeString(this.A00);
            }
        }
    }

    public UserAction(Action action, User user) {
        C18P.A1I(action, user);
        this.A00 = action;
        this.A01 = user;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UserAction) {
                UserAction userAction = (UserAction) obj;
                if (!C24750yX.areEqual(this.A00, userAction.A00) || !C24750yX.areEqual(this.A01, userAction.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }
}
