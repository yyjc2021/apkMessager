package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.C186178pZ;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class MontageMessageReaction implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(43);
    public final long A00;
    public final long A01;
    public final String A02;

    @NeverInline
    public MontageMessageReaction(String str, long j, long j2) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            MontageMessageReaction montageMessageReaction = obj instanceof MontageMessageReaction ? (MontageMessageReaction) obj : null;
            if (montageMessageReaction == null || this.A00 != montageMessageReaction.A00 || this.A01 != montageMessageReaction.A01 || !C24750yX.areEqual(this.A02, montageMessageReaction.A02)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, Long.valueOf(this.A00), Long.valueOf(this.A01)});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("emoji", this.A02);
        stringHelper.add("offset", this.A00);
        stringHelper.add("timestamp", this.A01);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
    }
}
