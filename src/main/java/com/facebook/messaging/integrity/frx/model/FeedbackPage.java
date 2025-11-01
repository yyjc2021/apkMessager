package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FeedbackPage implements Parcelable {
    public static volatile Integer A0B;
    public static final Parcelable.Creator CREATOR = ELt.A00(66);
    public ImmutableList A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Set A08;
    public boolean A09;
    public boolean A0A;

    public FeedbackPage(ImmutableList immutableList, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Set set, boolean z, boolean z2) {
        this.A02 = str;
        this.A03 = str2;
        C2N6.A07(immutableList, "feedbackTags");
        this.A00 = immutableList;
        this.A09 = z;
        this.A0A = z2;
        this.A04 = str3;
        this.A01 = num;
        this.A05 = str4;
        this.A06 = str5;
        this.A07 = str6;
        this.A08 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int A00() {
        Integer num;
        if (this.A08.contains("pageTitleResId")) {
            num = this.A01;
        } else {
            if (A0B == null) {
                synchronized (this) {
                    if (A0B == null) {
                        A0B = 2132026220;
                    }
                }
            }
            num = A0B;
        }
        return num.intValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackPage) {
                FeedbackPage feedbackPage = (FeedbackPage) obj;
                if (!C24750yX.areEqual(this.A02, feedbackPage.A02) || !C24750yX.areEqual(this.A03, feedbackPage.A03) || !C24750yX.areEqual(this.A00, feedbackPage.A00) || this.A09 != feedbackPage.A09 || this.A0A != feedbackPage.A0A || !C24750yX.areEqual(this.A04, feedbackPage.A04) || A00() != feedbackPage.A00() || !C24750yX.areEqual(this.A05, feedbackPage.A05) || !C24750yX.areEqual(this.A06, feedbackPage.A06) || !C24750yX.areEqual(this.A07, feedbackPage.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, (C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A03(this.A02))), this.A09), this.A0A)) * 31) + A00())));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((FeedbackTag) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A10(parcel, this.A04);
        C18P.A0y(parcel, this.A01);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
