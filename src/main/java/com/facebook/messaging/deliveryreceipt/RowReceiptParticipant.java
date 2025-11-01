package com.facebook.messaging.deliveryreceipt;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import p000X.C186178pZ;
import p000X.C187398ri;

/* loaded from: classes5.dex */
public final class RowReceiptParticipant implements Parcelable {
    public static final Comparator A02 = new C187398ri(5);
    public static final Parcelable.Creator CREATOR = new C186178pZ(22);
    public final long A00;
    public final ParticipantInfo A01;

    public RowReceiptParticipant(Parcel parcel) {
        Object value = parcel.readValue(ParticipantInfo.class.getClassLoader());
        Preconditions.checkNotNull(value);
        this.A01 = (ParticipantInfo) value;
        this.A00 = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(RowReceiptParticipant.class);
        stringHelper.add("participantInfo", this.A01);
        stringHelper.add("readTimestampMs", this.A00);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.A01);
        parcel.writeLong(this.A00);
    }

    public RowReceiptParticipant(ParticipantInfo participantInfo, long j) {
        this.A01 = participantInfo;
        this.A00 = j;
    }
}
