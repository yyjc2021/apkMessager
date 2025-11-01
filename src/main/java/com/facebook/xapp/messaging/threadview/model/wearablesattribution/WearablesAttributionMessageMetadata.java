package com.facebook.xapp.messaging.threadview.model.wearablesattribution;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC118405he;

/* loaded from: classes5.dex */
public final class WearablesAttributionMessageMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C36455HTq(81);
    public final int A00;
    public final String A01;
    public final boolean A02;

    @NeverInline
    public WearablesAttributionMessageMetadata(int i, String str, boolean z) {
        C24750yX.A0G(str, 3);
        this.A00 = i;
        this.A02 = z;
        this.A01 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof WearablesAttributionMessageMetadata) {
                WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = (WearablesAttributionMessageMetadata) obj;
                if (this.A00 != wearablesAttributionMessageMetadata.A00 || this.A02 != wearablesAttributionMessageMetadata.A02 || !C24750yX.areEqual(this.A01, wearablesAttributionMessageMetadata.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC56782gY.A01(this.A00 * 31, this.A02));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
