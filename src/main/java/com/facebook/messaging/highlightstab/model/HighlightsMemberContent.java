package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.ELt;
import p000X.HHH;

@Serializable
/* loaded from: classes7.dex */
public final class HighlightsMemberContent extends C0JW implements Parcelable {
    public long A00;
    public Integer A01;
    public Integer A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = ELt.A00(46);

    public final class Companion {
        public final C47R serializer() {
            return HHH.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsMemberContent) {
                HighlightsMemberContent highlightsMemberContent = (HighlightsMemberContent) obj;
                if (!C24750yX.areEqual(this.A04, highlightsMemberContent.A04) || this.A00 != highlightsMemberContent.A00 || !C24750yX.areEqual(this.A07, highlightsMemberContent.A07) || !C24750yX.areEqual(this.A06, highlightsMemberContent.A06) || !C24750yX.areEqual(this.A03, highlightsMemberContent.A03) || !C24750yX.areEqual(this.A05, highlightsMemberContent.A05) || !C24750yX.areEqual(this.A08, highlightsMemberContent.A08) || !C24750yX.areEqual(this.A09, highlightsMemberContent.A09) || !C24750yX.areEqual(this.A01, highlightsMemberContent.A01) || !C24750yX.areEqual(this.A02, highlightsMemberContent.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((AnonymousClass001.A04(this.A07, AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A04))) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HighlightsMemberContent(contentId=");
        sbA0k.append(this.A04);
        sbA0k.append(", userId=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC22351AkC.A00(16));
        sbA0k.append(this.A07);
        sbA0k.append(", profilePictureFallbackUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC22351AkC.A00(214));
        sbA0k.append(this.A03);
        sbA0k.append(", name=");
        sbA0k.append(this.A05);
        sbA0k.append(", shortName=");
        sbA0k.append(this.A08);
        sbA0k.append(AbstractC93724aA.A00(224));
        sbA0k.append(this.A09);
        sbA0k.append(", age=");
        sbA0k.append(this.A01);
        sbA0k.append(", friendshipStatus=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        C18P.A0z(parcel, this.A03);
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        C18P.A0y(parcel, this.A01);
        Integer num = this.A02;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }
}
