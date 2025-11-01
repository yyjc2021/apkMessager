package com.facebook.expression.effect.profilecard.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.model.art.EffectItem;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C51270Op4;

/* loaded from: classes5.dex */
public final class EffectProfileCardParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(77);
    public EffectItem A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EffectProfileCardParams) {
                EffectProfileCardParams effectProfileCardParams = (EffectProfileCardParams) obj;
                if (!C24750yX.areEqual(this.A01, effectProfileCardParams.A01) || !C24750yX.areEqual(this.A00, effectProfileCardParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        EffectItem effectItem = this.A00;
        if (effectItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(effectItem, i);
        }
    }
}
