package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.C18N;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AccountRecoverySendConfirmationCodeMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(68);
    public int A00;
    public Boolean A01;
    public Boolean A02;
    public Boolean A03;
    public Boolean A04;
    public String A05;
    public String A06;
    public String A07 = null;
    public String A08;
    public String A09;
    public String A0A;
    public List A0B;

    public AccountRecoverySendConfirmationCodeMethod$Params(String str, List list, String str2) {
        this.A08 = str;
        this.A0B = list;
        this.A0A = str2;
        Boolean boolA0g = C18N.A0g();
        this.A01 = boolA0g;
        this.A03 = boolA0g;
        this.A09 = "";
        this.A04 = boolA0g;
        this.A05 = null;
        this.A06 = "";
        this.A02 = boolA0g;
        this.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A08);
        parcel.writeStringList(this.A0B);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A07);
        AbstractC44814L6t.A15(parcel, this.A01);
        AbstractC44814L6t.A15(parcel, this.A03);
        parcel.writeString(this.A09);
        AbstractC44814L6t.A15(parcel, this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        AbstractC44814L6t.A15(parcel, this.A02);
        parcel.writeInt(this.A00);
    }
}
