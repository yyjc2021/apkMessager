package com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC27818D5t;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18Q;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.EnumC34131dQ;

/* loaded from: classes6.dex */
public final class CommunityTemplate extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(14);
    public int A00;
    public EnumC34131dQ A01;
    public Integer A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityTemplate) {
                CommunityTemplate communityTemplate = (CommunityTemplate) obj;
                if (this.A02 != communityTemplate.A02 || !C24750yX.areEqual(this.A04, communityTemplate.A04) || !C24750yX.areEqual(this.A03, communityTemplate.A03) || this.A01 != communityTemplate.A01 || this.A00 != communityTemplate.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A02;
        return AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A04, C18Q.A03(num, AbstractC27818D5t.A02(num)) * 31))) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(AbstractC27818D5t.A02(this.A02));
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        C18N.A1D(parcel, this.A01);
        parcel.writeInt(this.A00);
    }
}
