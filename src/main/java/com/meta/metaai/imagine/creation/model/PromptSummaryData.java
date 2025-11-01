package com.meta.metaai.imagine.creation.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class PromptSummaryData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(29);
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public PromptSummaryData(String str, String str2, Integer num, String str3) {
        C18P.A1I(num, str);
        this.A00 = num;
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "GENERATED";
            case 1:
                return "CREATOR";
            default:
                return "GENERIC";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PromptSummaryData) {
                PromptSummaryData promptSummaryData = (PromptSummaryData) obj;
                if (this.A00 != promptSummaryData.A00 || !C24750yX.areEqual(this.A03, promptSummaryData.A03) || !C24750yX.areEqual(this.A01, promptSummaryData.A01) || !C24750yX.areEqual(this.A02, promptSummaryData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return ((AnonymousClass001.A04(this.A03, C18Q.A03(num, A00(num)) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        return AbstractC10760Rg.A17("PromptSummaryData(summaryType=", A00(this.A00), ", summaryText=", this.A03, ", requestId=", this.A01, ", responseId=", this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(A00(this.A00));
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
