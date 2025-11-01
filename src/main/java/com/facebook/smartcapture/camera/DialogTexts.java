package com.facebook.smartcapture.camera;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165617oR;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes10.dex */
public final class DialogTexts implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(72);
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public DialogTexts(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        AbstractC22363AkO.A1U(str, str2, str3, str4);
        AbstractC93754aD.A1M(str5, str6);
        AbstractC165617oR.A1U(str7, 7, str8);
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A00 = str4;
        this.A07 = str5;
        this.A06 = str6;
        this.A05 = str7;
        this.A04 = str8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DialogTexts) {
                DialogTexts dialogTexts = (DialogTexts) obj;
                if (!C24750yX.areEqual(this.A03, dialogTexts.A03) || !C24750yX.areEqual(this.A02, dialogTexts.A02) || !C24750yX.areEqual(this.A01, dialogTexts.A01) || !C24750yX.areEqual(this.A00, dialogTexts.A00) || !C24750yX.areEqual(this.A07, dialogTexts.A07) || !C24750yX.areEqual(this.A06, dialogTexts.A06) || !C24750yX.areEqual(this.A05, dialogTexts.A05) || !C24750yX.areEqual(this.A04, dialogTexts.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A04, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03))))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DialogTexts(rationaleTitle=");
        sbA0k.append(this.A03);
        sbA0k.append(", rationaleText=");
        sbA0k.append(this.A02);
        sbA0k.append(", rationaleOk=");
        sbA0k.append(this.A01);
        sbA0k.append(", rationaleCancel=");
        sbA0k.append(this.A00);
        sbA0k.append(", toSettingsTitle=");
        sbA0k.append(this.A07);
        sbA0k.append(", toSettingsText=");
        sbA0k.append(this.A06);
        sbA0k.append(", toSettingsOk=");
        sbA0k.append(this.A05);
        sbA0k.append(", toSettingsCancel=");
        return AbstractC22360AkL.A0t(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
    }

    public DialogTexts() {
        this("", "", "", "", "", "", "", "");
    }
}
