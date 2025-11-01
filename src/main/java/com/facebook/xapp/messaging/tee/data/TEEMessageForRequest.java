package com.facebook.xapp.messaging.tee.data;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class TEEMessageForRequest extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(60);
    public final long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final int A04;

    public TEEMessageForRequest(long j, String str, int i, String str2, String str3) {
        C18P.A1I(str, str2);
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A00 = j;
        this.A04 = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TEEMessageForRequest) {
                TEEMessageForRequest tEEMessageForRequest = (TEEMessageForRequest) obj;
                if (!C24750yX.areEqual(this.A03, tEEMessageForRequest.A03) || !C24750yX.areEqual(this.A01, tEEMessageForRequest.A01) || !C24750yX.areEqual(this.A02, tEEMessageForRequest.A02) || this.A00 != tEEMessageForRequest.A00 || this.A04 != tEEMessageForRequest.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A00, (AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A03)) + C18P.A05(this.A02)) * 31) + this.A04;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A04);
    }
}
