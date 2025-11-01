package com.facebook.xapp.messaging.aibot.getinfo.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.PhD;
import p000X.PhH;

/* loaded from: classes6.dex */
public final class AiBotGetInfoModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(25);
    public final PhH A00;
    public final PhD A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public AiBotGetInfoModel(PhH phH, PhD phD, Integer num, String str, String str2, String str3, String str4) {
        C18Q.A0W(str, str2, str3);
        this.A05 = str;
        this.A06 = str2;
        this.A03 = str3;
        this.A04 = str4;
        this.A02 = num;
        this.A01 = phD;
        this.A00 = phH;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiBotGetInfoModel) {
                AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) obj;
                if (!C24750yX.areEqual(this.A05, aiBotGetInfoModel.A05) || !C24750yX.areEqual(this.A06, aiBotGetInfoModel.A06) || !C24750yX.areEqual(this.A03, aiBotGetInfoModel.A03) || !C24750yX.areEqual(this.A04, aiBotGetInfoModel.A04) || !C24750yX.areEqual(this.A02, aiBotGetInfoModel.A02) || this.A01 != aiBotGetInfoModel.A01 || this.A00 != aiBotGetInfoModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A06, AbstractC93734aB.A03(this.A05))) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        C18P.A0y(parcel, this.A02);
        PhD phD = this.A01;
        if (phD == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, phD);
        }
        PhH phH = this.A00;
        if (phH == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, phH);
        }
    }
}
