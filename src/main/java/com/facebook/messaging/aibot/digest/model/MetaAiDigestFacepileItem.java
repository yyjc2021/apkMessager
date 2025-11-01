package com.facebook.messaging.aibot.digest.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes6.dex */
public final class MetaAiDigestFacepileItem extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(35);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiDigestFacepileItem) {
                MetaAiDigestFacepileItem metaAiDigestFacepileItem = (MetaAiDigestFacepileItem) obj;
                if (!C24750yX.areEqual(this.A00, metaAiDigestFacepileItem.A00) || !C24750yX.areEqual(this.A01, metaAiDigestFacepileItem.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
