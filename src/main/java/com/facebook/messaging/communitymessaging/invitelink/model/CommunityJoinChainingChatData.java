package com.facebook.messaging.communitymessaging.invitelink.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes6.dex */
public final class CommunityJoinChainingChatData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(26);
    public double A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityJoinChainingChatData) {
                CommunityJoinChainingChatData communityJoinChainingChatData = (CommunityJoinChainingChatData) obj;
                if (this.A03 != communityJoinChainingChatData.A03 || !C24750yX.areEqual(this.A05, communityJoinChainingChatData.A05) || this.A00 != communityJoinChainingChatData.A00 || this.A01 != communityJoinChainingChatData.A01 || !C24750yX.areEqual(this.A06, communityJoinChainingChatData.A06) || !C24750yX.areEqual(this.A07, communityJoinChainingChatData.A07) || this.A04 != communityJoinChainingChatData.A04 || !C24750yX.areEqual(this.A08, communityJoinChainingChatData.A08) || !C24750yX.areEqual(this.A09, communityJoinChainingChatData.A09) || this.A02 != communityJoinChainingChatData.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A01(C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A00(this.A00, C2N6.A04(this.A05, C18O.A00(this.A03) + 31)) * 31) + this.A01)), this.A04))) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A03);
        C18P.A10(parcel, this.A05);
        parcel.writeDouble(this.A00);
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A06);
        parcel.writeString(this.A07);
        parcel.writeLong(this.A04);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeInt(this.A02);
    }
}
