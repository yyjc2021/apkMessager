package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.snippet.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.C186178pZ;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class MessageRequestsSnippet implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(71);
    public String A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final String A05;

    public MessageRequestsSnippet(Parcel parcel) {
        this.A02 = parcel.readInt();
        this.A04 = parcel.readInt();
        this.A05 = parcel.readString();
        this.A01 = parcel.readInt();
        this.A03 = parcel.readInt();
        this.A00 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MessageRequestsSnippet)) {
            return false;
        }
        MessageRequestsSnippet messageRequestsSnippet = (MessageRequestsSnippet) obj;
        return this.A02 == messageRequestsSnippet.A02 && this.A04 == messageRequestsSnippet.A04 && C24750yX.areEqual(this.A05, messageRequestsSnippet.A05) && this.A01 == messageRequestsSnippet.A01 && this.A03 == messageRequestsSnippet.A03 && C24750yX.areEqual(this.A00, messageRequestsSnippet.A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A02), Integer.valueOf(this.A04), this.A05, Integer.valueOf(this.A01), Integer.valueOf(this.A03), this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A03);
        parcel.writeString(this.A00);
    }

    @NeverInline
    public MessageRequestsSnippet(int i, int i2, int i3, int i4, String str) {
        this.A02 = i;
        this.A04 = i2;
        this.A05 = str;
        this.A01 = i3;
        this.A03 = i4;
    }
}
