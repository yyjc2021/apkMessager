package com.facebook.browser.lite.extensions.autofill.base.model.data.contact;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC18130li;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.L85;

/* loaded from: classes4.dex */
public final class ContactValuesModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L85(60);
    public String A00;
    public String A01;
    public String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;

    /* JADX WARN: Removed duplicated region for block: B:79:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ContactValuesModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22) {
        List listA0N;
        String str23;
        String str24;
        String str25;
        this.A0C = str;
        this.A01 = str2;
        this.A00 = str3;
        this.A02 = str4;
        this.A07 = str5;
        this.A08 = str6;
        this.A09 = str7;
        this.A03 = str8;
        this.A04 = str9;
        this.A05 = str10;
        this.A06 = str11;
        this.A0D = str12;
        this.A0E = str13;
        this.A0F = str14;
        this.A0G = str15;
        this.A0H = str16;
        this.A0I = str17;
        this.A0J = str18;
        this.A0K = str19;
        this.A0L = str20;
        this.A0A = str21;
        this.A0B = str22;
        if (str2 != null && !AbstractC18130li.A0Q(str2) && (str24 = this.A00) != null && !AbstractC18130li.A0Q(str24) && ((str25 = this.A02) == null || AbstractC18130li.A0Q(str25))) {
            this.A02 = AbstractC10760Rg.A0b(this.A01, this.A00, ' ');
            return;
        }
        String str26 = this.A02;
        if (str26 == null || AbstractC18130li.A0Q(str26)) {
            return;
        }
        String str27 = this.A01;
        if (str27 == null || AbstractC18130li.A0Q(str27)) {
            String str28 = this.A00;
            if (str28 == null || AbstractC18130li.A0Q(str28)) {
                String str29 = this.A02;
                if (str29 != null) {
                    listA0N = AbstractC18130li.A0N(str29, new String[]{" "}, 2);
                    str23 = listA0N != null ? (String) AbstractC12100Xa.A0a(listA0N, 0) : str23;
                    this.A01 = str23;
                    this.A00 = listA0N != null ? (String) AbstractC12100Xa.A0a(listA0N, 1) : null;
                }
                listA0N = null;
                str23 = null;
                this.A01 = str23;
                this.A00 = listA0N != null ? (String) AbstractC12100Xa.A0a(listA0N, 1) : null;
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ContactValuesModel) {
                ContactValuesModel contactValuesModel = (ContactValuesModel) obj;
                if (!C24750yX.areEqual(this.A0C, contactValuesModel.A0C) || !C24750yX.areEqual(this.A01, contactValuesModel.A01) || !C24750yX.areEqual(this.A00, contactValuesModel.A00) || !C24750yX.areEqual(this.A02, contactValuesModel.A02) || !C24750yX.areEqual(this.A07, contactValuesModel.A07) || !C24750yX.areEqual(this.A08, contactValuesModel.A08) || !C24750yX.areEqual(this.A09, contactValuesModel.A09) || !C24750yX.areEqual(this.A03, contactValuesModel.A03) || !C24750yX.areEqual(this.A04, contactValuesModel.A04) || !C24750yX.areEqual(this.A05, contactValuesModel.A05) || !C24750yX.areEqual(this.A06, contactValuesModel.A06) || !C24750yX.areEqual(this.A0D, contactValuesModel.A0D) || !C24750yX.areEqual(this.A0E, contactValuesModel.A0E) || !C24750yX.areEqual(this.A0F, contactValuesModel.A0F) || !C24750yX.areEqual(this.A0G, contactValuesModel.A0G) || !C24750yX.areEqual(this.A0H, contactValuesModel.A0H) || !C24750yX.areEqual(this.A0I, contactValuesModel.A0I) || !C24750yX.areEqual(this.A0J, contactValuesModel.A0J) || !C24750yX.areEqual(this.A0K, contactValuesModel.A0K) || !C24750yX.areEqual(this.A0L, contactValuesModel.A0L) || !C24750yX.areEqual(this.A0A, contactValuesModel.A0A) || !C24750yX.areEqual(this.A0B, contactValuesModel.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((C18P.A05(this.A0C) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0J)) * 31) + C18P.A05(this.A0K)) * 31) + C18P.A05(this.A0L)) * 31) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A04(this.A0B);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
    }

    public ContactValuesModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
