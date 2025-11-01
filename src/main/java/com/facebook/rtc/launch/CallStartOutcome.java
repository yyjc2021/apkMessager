package com.facebook.rtc.launch;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C51T;
import p000X.C8BI;

/* loaded from: classes5.dex */
public final class CallStartOutcome implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(87);
    public final C8BI A00;
    public final String A01;

    public CallStartOutcome(Parcel parcel) {
        Enum enumA06 = C51T.A06(parcel, C8BI.class);
        if (enumA06 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = (C8BI) enumA06;
        this.A01 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                CallStartOutcome callStartOutcome = (CallStartOutcome) obj;
                if (this.A00 != callStartOutcome.A00 || !C24750yX.areEqual(this.A01, callStartOutcome.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C51T.A0F(parcel, this.A00);
        parcel.writeString(this.A01);
    }

    public CallStartOutcome(C8BI c8bi, String str) {
        this.A00 = c8bi;
        this.A01 = str;
    }
}
