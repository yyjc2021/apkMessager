package com.facebook.xapp.messaging.matchedmessage;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MessageMatchRange implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(46);
    public int A00;
    public int A01;

    public MessageMatchRange(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageMatchRange) {
                MessageMatchRange messageMatchRange = (MessageMatchRange) obj;
                if (this.A00 != messageMatchRange.A00 || this.A01 != messageMatchRange.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A00 + 31) * 31) + this.A01;
    }

    public String toString() {
        return AbstractC10760Rg.A0q("MessageMatchRange{length=", ", offset=", "}", this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
