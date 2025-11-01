package com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public abstract class BottomSheetState implements Parcelable {

    public final class Error extends BottomSheetState {
        public static final Parcelable.Creator CREATOR = new ELt(4);
        public int A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Error) && this.A00 == ((Error) obj).A00);
        }

        public int hashCode() {
            return this.A00;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeInt(this.A00);
        }
    }

    public final class Hidden extends BottomSheetState {
        public static final Hidden A00 = new Hidden();
        public static final Parcelable.Creator CREATOR = new ELt(5);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class LoadingDeviceList extends BottomSheetState {
        public static final LoadingDeviceList A00 = new LoadingDeviceList();
        public static final Parcelable.Creator CREATOR = new ELt(6);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class Visible extends BottomSheetState {
        public static final Parcelable.Creator CREATOR = new ELt(7);
        public List A00;
        public boolean A01;
        public boolean A02;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof Visible) {
                    Visible visible = (Visible) obj;
                    if (!C24750yX.areEqual(this.A00, visible.A00) || this.A02 != visible.A02 || this.A01 != visible.A01) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return AbstractC93734aB.A00(AbstractC56782gY.A01(C18N.A06(this.A00), this.A02), this.A01);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A00);
            while (itA12.hasNext()) {
                AbstractC22356AkH.A14(parcel, itA12, i);
            }
            parcel.writeInt(this.A02 ? 1 : 0);
            parcel.writeInt(this.A01 ? 1 : 0);
        }
    }
}
