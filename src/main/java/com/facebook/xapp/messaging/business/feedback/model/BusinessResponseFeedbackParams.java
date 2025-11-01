package com.facebook.xapp.messaging.business.feedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes7.dex */
public final class BusinessResponseFeedbackParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(34);
    public final Integer A00;
    public final String A01;
    public final String A02;

    public BusinessResponseFeedbackParams(String str, Integer num, String str2) {
        C24750yX.A0G(num, 3);
        this.A01 = str;
        this.A02 = str2;
        this.A00 = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BusinessResponseFeedbackParams) {
                BusinessResponseFeedbackParams businessResponseFeedbackParams = (BusinessResponseFeedbackParams) obj;
                if (!C24750yX.areEqual(this.A01, businessResponseFeedbackParams.A01) || !C24750yX.areEqual(this.A02, businessResponseFeedbackParams.A02) || this.A00 != businessResponseFeedbackParams.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = ((C18P.A05(this.A01) * 31) + AbstractC93734aB.A04(this.A02)) * 31;
        int iIntValue = this.A00.intValue();
        return iA05 + (1 != iIntValue ? "POSITIVE" : "NEGATIVE").hashCode() + iIntValue;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(1 - this.A00.intValue() != 0 ? "POSITIVE" : "NEGATIVE");
    }
}
