package com.facebook.expression.effect.interactive.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.C24750yX;
import p000X.C51270Op4;

/* loaded from: classes5.dex */
public final class InteractiveEffectMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(76);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InteractiveEffectMetadata)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return C24750yX.areEqual(this.A00, ((InteractiveEffectMetadata) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
