package com.facebook.messaging.communitymessaging.events.extension.eventrsvp;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes6.dex */
public final class EventRsvpInputParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(23);
    public long A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EventRsvpInputParams) {
                EventRsvpInputParams eventRsvpInputParams = (EventRsvpInputParams) obj;
                if (!C24750yX.areEqual(this.A02, eventRsvpInputParams.A02) || this.A00 != eventRsvpInputParams.A00 || !C24750yX.areEqual(this.A03, eventRsvpInputParams.A03) || !C24750yX.areEqual(this.A04, eventRsvpInputParams.A04) || this.A01 != eventRsvpInputParams.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A01(C2N6.A03(this.A02), this.A00))), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
        parcel.writeLong(this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A01);
    }
}
