package com.facebook.xapp.messaging.polls.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class PollVoter implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(50);
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollVoter) {
                PollVoter pollVoter = (PollVoter) obj;
                if (this.A00 != pollVoter.A00 || !C24750yX.areEqual(this.A04, pollVoter.A04) || this.A01 != pollVoter.A01 || this.A02 != pollVoter.A02 || !C24750yX.areEqual(this.A05, pollVoter.A05) || this.A03 != pollVoter.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A05, C2N6.A01(C2N6.A01(C2N6.A04(this.A04, C18O.A00(this.A00) + 31), this.A01), this.A02)), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        C18P.A10(parcel, this.A04);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        C18P.A10(parcel, this.A05);
        parcel.writeLong(this.A03);
    }
}
