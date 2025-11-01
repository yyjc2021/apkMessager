package com.facebook.presence.note.p096ui.nux.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22364AkP;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes6.dex */
public final class NuxStatus extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(12);
    public final String A00;
    public final boolean A01;
    public final Integer A02;

    public NuxStatus(Integer num, String str, boolean z) {
        this.A00 = str;
        this.A01 = z;
        this.A02 = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NuxStatus) {
                NuxStatus nuxStatus = (NuxStatus) obj;
                if (!C24750yX.areEqual(this.A00, nuxStatus.A00) || this.A01 != nuxStatus.A01 || !C24750yX.areEqual(this.A02, nuxStatus.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(C18P.A05(this.A00) * 31, this.A01) + AbstractC93734aB.A02(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A02));
    }
}
