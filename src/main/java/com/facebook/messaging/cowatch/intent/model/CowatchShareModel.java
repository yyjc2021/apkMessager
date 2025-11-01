package com.facebook.messaging.cowatch.intent.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC26357Cc9;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C18Q;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CowatchShareModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(74);
    public CowatchShareSheetOptions A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchShareModel) {
                CowatchShareModel cowatchShareModel = (CowatchShareModel) obj;
                if (!C24750yX.areEqual(this.A03, cowatchShareModel.A03) || this.A01 != cowatchShareModel.A01 || !C24750yX.areEqual(this.A00, cowatchShareModel.A00) || !C24750yX.areEqual(this.A02, cowatchShareModel.A02) || !C24750yX.areEqual(this.A04, cowatchShareModel.A04) || !C24750yX.areEqual(this.A05, cowatchShareModel.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A03);
        Integer num = this.A01;
        return ((((((((iA03 + C18Q.A03(num, AbstractC26357Cc9.A00(num))) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A05);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(AbstractC26357Cc9.A00(this.A01));
        CowatchShareSheetOptions cowatchShareSheetOptions = this.A00;
        if (cowatchShareSheetOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cowatchShareSheetOptions.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
    }
}
