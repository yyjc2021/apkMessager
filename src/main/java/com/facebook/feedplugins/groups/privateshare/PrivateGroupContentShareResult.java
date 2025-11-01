package com.facebook.feedplugins.groups.privateshare;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class PrivateGroupContentShareResult extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(87);
    public String A00;
    public Set A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PrivateGroupContentShareResult) {
                PrivateGroupContentShareResult privateGroupContentShareResult = (PrivateGroupContentShareResult) obj;
                if (!C24750yX.areEqual(this.A01, privateGroupContentShareResult.A01) || !C24750yX.areEqual(this.A00, privateGroupContentShareResult.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, C18N.A06(this.A01));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A01);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
        parcel.writeString(this.A00);
    }
}
