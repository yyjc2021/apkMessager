package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECF;
import p000X.ECK;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FeedbackTag implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(68);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public FeedbackTag(ImmutableList immutableList, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        C2N6.A07(immutableList, "children");
        this.A00 = immutableList;
        this.A04 = z;
        this.A05 = z2;
        this.A06 = z3;
        this.A01 = str;
        C2N6.A07(str2, "tagType");
        this.A02 = str2;
        ECF.A1Y(str3);
        this.A03 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackTag) {
                FeedbackTag feedbackTag = (FeedbackTag) obj;
                if (!C24750yX.areEqual(this.A00, feedbackTag.A00) || this.A04 != feedbackTag.A04 || this.A05 != feedbackTag.A05 || this.A06 != feedbackTag.A06 || !C24750yX.areEqual(this.A01, feedbackTag.A01) || !C24750yX.areEqual(this.A02, feedbackTag.A02) || !C24750yX.areEqual(this.A03, feedbackTag.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A04), this.A05), this.A06))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((FeedbackTag) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        ECK.A1N(parcel, this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
