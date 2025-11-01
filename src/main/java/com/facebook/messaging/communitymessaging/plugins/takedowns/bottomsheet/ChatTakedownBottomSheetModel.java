package com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes6.dex */
public final class ChatTakedownBottomSheetModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(59);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChatTakedownBottomSheetModel) {
                ChatTakedownBottomSheetModel chatTakedownBottomSheetModel = (ChatTakedownBottomSheetModel) obj;
                if (!C24750yX.areEqual(this.A00, chatTakedownBottomSheetModel.A00) || !C24750yX.areEqual(this.A01, chatTakedownBottomSheetModel.A01) || !C24750yX.areEqual(this.A02, chatTakedownBottomSheetModel.A02) || this.A05 != chatTakedownBottomSheetModel.A05 || !C24750yX.areEqual(this.A03, chatTakedownBottomSheetModel.A03) || !C24750yX.areEqual(this.A04, chatTakedownBottomSheetModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A05)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A03);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
