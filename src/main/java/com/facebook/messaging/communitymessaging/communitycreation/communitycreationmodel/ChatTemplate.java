package com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class ChatTemplate extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(12);
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChatTemplate) {
                ChatTemplate chatTemplate = (ChatTemplate) obj;
                if (this.A00 != chatTemplate.A00 || !C24750yX.areEqual(this.A02, chatTemplate.A02) || !C24750yX.areEqual(this.A01, chatTemplate.A01) || !C24750yX.areEqual(this.A03, chatTemplate.A03) || this.A04 != chatTemplate.A04 || this.A05 != chatTemplate.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC22358AkJ.A03(this.A00)))), this.A04), this.A05);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
