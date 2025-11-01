package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.ELt;
import p000X.HHJ;

@Serializable
/* loaded from: classes7.dex */
public final class HighlightsReplyMessageContent extends C0JW implements Parcelable {
    public long A00;
    public long A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Long A05;
    public Long A06;
    public Long A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public boolean A0Q;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = ELt.A00(48);

    public final class Companion {
        public final C47R serializer() {
            return HHJ.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsReplyMessageContent) {
                HighlightsReplyMessageContent highlightsReplyMessageContent = (HighlightsReplyMessageContent) obj;
                if (!C24750yX.areEqual(this.A0M, highlightsReplyMessageContent.A0M) || !C24750yX.areEqual(this.A0P, highlightsReplyMessageContent.A0P) || this.A01 != highlightsReplyMessageContent.A01 || !C24750yX.areEqual(this.A0C, highlightsReplyMessageContent.A0C) || !C24750yX.areEqual(this.A0L, highlightsReplyMessageContent.A0L) || this.A00 != highlightsReplyMessageContent.A00 || !C24750yX.areEqual(this.A0N, highlightsReplyMessageContent.A0N) || !C24750yX.areEqual(this.A0O, highlightsReplyMessageContent.A0O) || this.A0Q != highlightsReplyMessageContent.A0Q || !C24750yX.areEqual(this.A0D, highlightsReplyMessageContent.A0D) || !C24750yX.areEqual(this.A0E, highlightsReplyMessageContent.A0E) || !C24750yX.areEqual(this.A0I, highlightsReplyMessageContent.A0I) || !C24750yX.areEqual(this.A0F, highlightsReplyMessageContent.A0F) || !C24750yX.areEqual(this.A04, highlightsReplyMessageContent.A04) || !C24750yX.areEqual(this.A03, highlightsReplyMessageContent.A03) || !C24750yX.areEqual(this.A0J, highlightsReplyMessageContent.A0J) || !C24750yX.areEqual(this.A07, highlightsReplyMessageContent.A07) || !C24750yX.areEqual(this.A0K, highlightsReplyMessageContent.A0K) || !C24750yX.areEqual(this.A0G, highlightsReplyMessageContent.A0G) || !C24750yX.areEqual(this.A0H, highlightsReplyMessageContent.A0H) || !C24750yX.areEqual(this.A06, highlightsReplyMessageContent.A06) || !C24750yX.areEqual(this.A08, highlightsReplyMessageContent.A08) || !C24750yX.areEqual(this.A02, highlightsReplyMessageContent.A02) || !C24750yX.areEqual(this.A05, highlightsReplyMessageContent.A05) || !C24750yX.areEqual(this.A0B, highlightsReplyMessageContent.A0B) || !C24750yX.areEqual(this.A0A, highlightsReplyMessageContent.A0A) || !C24750yX.areEqual(this.A09, highlightsReplyMessageContent.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((AbstractC56782gY.A01((((AnonymousClass002.A01(this.A00, (((AnonymousClass002.A01(this.A01, ((C18P.A05(this.A0M) * 31) + C18P.A05(this.A0P)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0L)) * 31) + C18P.A05(this.A0N)) * 31) + C18P.A05(this.A0O)) * 31, this.A0Q) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0F)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A0J)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + C18P.A05(this.A0K)) * 31) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0H)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A04(this.A09);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0P);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0L);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0O);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0F);
        C18P.A0y(parcel, this.A04);
        C18P.A0y(parcel, this.A03);
        parcel.writeString(this.A0J);
        C18P.A0z(parcel, this.A07);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0H);
        C18P.A0z(parcel, this.A06);
        parcel.writeString(this.A08);
        C18P.A0y(parcel, this.A02);
        C18P.A0z(parcel, this.A05);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
    }
}
