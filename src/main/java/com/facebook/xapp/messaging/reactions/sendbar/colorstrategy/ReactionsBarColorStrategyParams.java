package com.facebook.xapp.messaging.reactions.sendbar.colorstrategy;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class ReactionsBarColorStrategyParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(57);
    public int A00;
    public int A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReactionsBarColorStrategyParams) {
                ReactionsBarColorStrategyParams reactionsBarColorStrategyParams = (ReactionsBarColorStrategyParams) obj;
                if (this.A00 != reactionsBarColorStrategyParams.A00 || this.A01 != reactionsBarColorStrategyParams.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
