package com.facebook.messaging.groups.create.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import p000X.C18N;
import p000X.ELt;
import p000X.EnumC36031h3;
import p000X.FKD;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CreateGroupFragmentParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(33);
    public EnumC36031h3 A00;
    public FKD A02;
    public ImmutableList A04;
    public ImmutableList A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0E;
    public String A0F;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0G = null;
    public EnumC36031h3 A01 = null;
    public String A0D = null;
    public boolean A0L = false;
    public boolean A0M = true;
    public String A0H = null;
    public MediaResource A03 = null;

    public CreateGroupFragmentParams(EnumC36031h3 enumC36031h3, FKD fkd, ImmutableList.Builder builder, ImmutableList.Builder builder2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.A07 = str;
        this.A0C = str2;
        this.A0E = str8;
        this.A0A = str6;
        this.A09 = str5;
        this.A04 = builder.build();
        this.A05 = builder2.build();
        this.A02 = fkd;
        this.A06 = str3;
        this.A0F = str9;
        this.A0B = str7;
        this.A0I = str10;
        this.A0K = str12;
        this.A0J = str11;
        this.A08 = str4;
        this.A00 = enumC36031h3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A07);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A08);
        parcel.writeArray(this.A04.toArray());
        parcel.writeArray(this.A05.toArray());
        C18N.A1D(parcel, this.A02);
        C18N.A1D(parcel, this.A00);
        EnumC36031h3 enumC36031h3 = this.A01;
        parcel.writeString(enumC36031h3 != null ? enumC36031h3.name() : null);
        parcel.writeString(this.A0D);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeString(this.A0H);
        parcel.writeParcelable(this.A03, i);
    }
}
