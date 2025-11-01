package com.facebook.xapp.messaging.activation.messagepostauthor.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class MessagePostAuthorItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(23);
    public MessageFetchedXMAData A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessagePostAuthorItem) {
                MessagePostAuthorItem messagePostAuthorItem = (MessagePostAuthorItem) obj;
                if (!C24750yX.areEqual(this.A01, messagePostAuthorItem.A01) || !C24750yX.areEqual(this.A02, messagePostAuthorItem.A02) || !C24750yX.areEqual(this.A03, messagePostAuthorItem.A03) || !C24750yX.areEqual(this.A04, messagePostAuthorItem.A04) || this.A0A != messagePostAuthorItem.A0A || !C24750yX.areEqual(this.A05, messagePostAuthorItem.A05) || !C24750yX.areEqual(this.A00, messagePostAuthorItem.A00) || !C24750yX.areEqual(this.A06, messagePostAuthorItem.A06) || !C24750yX.areEqual(this.A07, messagePostAuthorItem.A07) || !C24750yX.areEqual(this.A08, messagePostAuthorItem.A08) || !C24750yX.areEqual(this.A09, messagePostAuthorItem.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A00, C2N6.A04(this.A05, C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))), this.A0A)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A10(parcel, this.A05);
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A06);
        parcel.writeString(this.A07);
        C18P.A10(parcel, this.A08);
        parcel.writeString(this.A09);
    }
}
