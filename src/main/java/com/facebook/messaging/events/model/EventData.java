package com.facebook.messaging.events.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C2N6;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EventData implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(19);
    public long A00;
    public long A01;

    public EventData(long j, long j2) {
        this.A00 = j;
        this.A01 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EventData) {
                EventData eventData = (EventData) obj;
                if (this.A00 != eventData.A00 || this.A01 != eventData.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C18O.A00(this.A00) + 31, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
    }
}
