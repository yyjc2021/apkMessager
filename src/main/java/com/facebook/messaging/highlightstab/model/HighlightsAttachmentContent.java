package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.ELt;
import p000X.HHC;

@Serializable
/* loaded from: classes7.dex */
public final class HighlightsAttachmentContent extends C0JW implements Parcelable {
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Long A05;
    public String A06;
    public String A07;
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
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = ELt.A00(41);

    public final class Companion {
        public final C47R serializer() {
            return HHC.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsAttachmentContent) {
                HighlightsAttachmentContent highlightsAttachmentContent = (HighlightsAttachmentContent) obj;
                if (!C24750yX.areEqual(this.A0B, highlightsAttachmentContent.A0B) || !C24750yX.areEqual(this.A06, highlightsAttachmentContent.A06) || !C24750yX.areEqual(this.A0C, highlightsAttachmentContent.A0C) || !C24750yX.areEqual(this.A0E, highlightsAttachmentContent.A0E) || !C24750yX.areEqual(this.A0D, highlightsAttachmentContent.A0D) || !C24750yX.areEqual(this.A04, highlightsAttachmentContent.A04) || !C24750yX.areEqual(this.A01, highlightsAttachmentContent.A01) || !C24750yX.areEqual(this.A03, highlightsAttachmentContent.A03) || !C24750yX.areEqual(this.A08, highlightsAttachmentContent.A08) || !C24750yX.areEqual(this.A0I, highlightsAttachmentContent.A0I) || !C24750yX.areEqual(this.A0H, highlightsAttachmentContent.A0H) || !C24750yX.areEqual(this.A0F, highlightsAttachmentContent.A0F) || !C24750yX.areEqual(this.A07, highlightsAttachmentContent.A07) || !C24750yX.areEqual(this.A0G, highlightsAttachmentContent.A0G) || !C24750yX.areEqual(this.A05, highlightsAttachmentContent.A05) || !C24750yX.areEqual(this.A02, highlightsAttachmentContent.A02) || !C24750yX.areEqual(this.A0A, highlightsAttachmentContent.A0A) || !C24750yX.areEqual(this.A09, highlightsAttachmentContent.A09) || !C24750yX.areEqual(this.A00, highlightsAttachmentContent.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((AnonymousClass001.A04(this.A0F, (((((((((((((((((AnonymousClass001.A04(this.A06, AbstractC93734aB.A03(this.A0B)) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A0G)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A09)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0D);
        C18P.A0y(parcel, this.A04);
        C18P.A0y(parcel, this.A01);
        C18P.A0y(parcel, this.A03);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0G);
        C18P.A0z(parcel, this.A05);
        C18P.A0y(parcel, this.A02);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }
}
