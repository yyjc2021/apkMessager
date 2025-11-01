package com.facebook.messaging.integrity.frx.proactivewarning.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ProactiveWarningInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(74);
    public int A00;
    public QuickPromotionDefinition A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public ProactiveWarningInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        C2N6.A07(str4, "promptTokenId");
        this.A05 = str4;
        this.A01 = null;
        this.A06 = str5;
        C2N6.A07(str6, "subtitle");
        this.A07 = str6;
        this.A08 = str7;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ProactiveWarningInfo) {
                ProactiveWarningInfo proactiveWarningInfo = (ProactiveWarningInfo) obj;
                if (!C24750yX.areEqual(this.A02, proactiveWarningInfo.A02) || !C24750yX.areEqual(this.A03, proactiveWarningInfo.A03) || !C24750yX.areEqual(this.A04, proactiveWarningInfo.A04) || !C24750yX.areEqual(this.A05, proactiveWarningInfo.A05) || !C24750yX.areEqual(this.A01, proactiveWarningInfo.A01) || !C24750yX.areEqual(this.A06, proactiveWarningInfo.A06) || !C24750yX.areEqual(this.A07, proactiveWarningInfo.A07) || !C24750yX.areEqual(this.A08, proactiveWarningInfo.A08) || this.A00 != proactiveWarningInfo.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02)))))))) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        QuickPromotionDefinition quickPromotionDefinition = this.A01;
        if (quickPromotionDefinition == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            quickPromotionDefinition.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A00);
    }
}
