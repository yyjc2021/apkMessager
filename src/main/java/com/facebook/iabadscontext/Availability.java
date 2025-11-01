package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class Availability extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(3);
    public List A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Availability) {
                Availability availability = (Availability) obj;
                if (this.A01 != availability.A01 || !C24750yX.areEqual(this.A00, availability.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A02(this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Availability(isAvailable=");
        sbA0k.append(this.A01);
        sbA0k.append(", availabilityConditions=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeStringList(this.A00);
    }
}
