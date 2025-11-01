package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes6.dex */
public final class LightweightInteractions extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(95);
    public User A00;
    public List A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LightweightInteractions) {
                LightweightInteractions lightweightInteractions = (LightweightInteractions) obj;
                if (!C24750yX.areEqual(this.A00, lightweightInteractions.A00) || !C24750yX.areEqual(this.A01, lightweightInteractions.A01)) {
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
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A01);
        while (itA12.hasNext()) {
            ((Reaction) itA12.next()).writeToParcel(parcel, i);
        }
    }
}
