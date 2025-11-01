package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FeedbackSubmissionResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(67);
    public FRXEvidencePrompt A00;
    public FRXReportConfirmationPrompt A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public FeedbackSubmissionResult(FRXEvidencePrompt fRXEvidencePrompt, FRXReportConfirmationPrompt fRXReportConfirmationPrompt, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, String str, String str2, String str3, String str4, String str5, String str6) {
        C2N6.A07(immutableList, "additionalActions");
        this.A02 = immutableList;
        C2N6.A07(immutableList2, "customButtons");
        this.A03 = immutableList2;
        this.A00 = fRXEvidencePrompt;
        this.A01 = fRXReportConfirmationPrompt;
        this.A05 = str;
        this.A04 = immutableList3;
        C2N6.A07(str2, "promptTokenId");
        this.A06 = str2;
        this.A07 = str3;
        this.A08 = str4;
        this.A09 = str5;
        this.A0A = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackSubmissionResult) {
                FeedbackSubmissionResult feedbackSubmissionResult = (FeedbackSubmissionResult) obj;
                if (!C24750yX.areEqual(this.A02, feedbackSubmissionResult.A02) || !C24750yX.areEqual(this.A03, feedbackSubmissionResult.A03) || !C24750yX.areEqual(this.A00, feedbackSubmissionResult.A00) || !C24750yX.areEqual(this.A01, feedbackSubmissionResult.A01) || !C24750yX.areEqual(this.A05, feedbackSubmissionResult.A05) || !C24750yX.areEqual(this.A04, feedbackSubmissionResult.A04) || !C24750yX.areEqual(this.A06, feedbackSubmissionResult.A06) || !C24750yX.areEqual(this.A07, feedbackSubmissionResult.A07) || !C24750yX.areEqual(this.A08, feedbackSubmissionResult.A08) || !C24750yX.areEqual(this.A09, feedbackSubmissionResult.A09) || !C24750yX.areEqual(this.A0A, feedbackSubmissionResult.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A04, C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A03(this.A02)))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AdditionalAction) c4ggA0a.next(), i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A03);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((CustomButton) c4ggA0a2.next(), i);
        }
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        C18P.A10(parcel, this.A05);
        ImmutableList immutableList = this.A04;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((InfoItem) c4ggA16.next(), i);
            }
        }
        parcel.writeString(this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        String str = this.A0A;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
