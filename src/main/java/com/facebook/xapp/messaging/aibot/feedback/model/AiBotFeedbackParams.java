package com.facebook.xapp.messaging.aibot.feedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class AiBotFeedbackParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(24);
    public final Integer A00;
    public final String A01;
    public final String A02;

    public AiBotFeedbackParams(String str, Integer num, String str2) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = num;
        this.A01 = str2;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "MESSAGE_MENU";
            case 2:
                return "IMAGINED_FOR_YOU";
            case 3:
                return "WRITE_WITH_AI";
            case 4:
                return "MSGR_UNIVERSAL_SEARCH";
            case 5:
                return "MEMORY";
            case 6:
                return "IGD_AI_SUMMARY";
            case 7:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            default:
                return "INLINE_FEEDBACK";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiBotFeedbackParams) {
                AiBotFeedbackParams aiBotFeedbackParams = (AiBotFeedbackParams) obj;
                if (!C24750yX.areEqual(this.A02, aiBotFeedbackParams.A02) || this.A00 != aiBotFeedbackParams.A00 || !C24750yX.areEqual(this.A01, aiBotFeedbackParams.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A02);
        Integer num = this.A00;
        return ((iA03 + (num == null ? 0 : C18Q.A03(num, A00(num)))) * 31) + AbstractC93734aB.A04(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A00(num));
        }
        parcel.writeString(this.A01);
    }
}
