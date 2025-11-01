package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22359AkK;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.ELt;
import p000X.HHC;
import p000X.HHG;
import p000X.HHI;

@Serializable
/* loaded from: classes7.dex */
public final class HighlightsImmersiveMessageContent extends C0JW implements Parcelable {
    public static final C47R[] A0C;
    public long A00;
    public long A01;
    public Double A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public List A08;
    public List A09;
    public List A0A;
    public boolean A0B;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = ELt.A00(45);

    public final class Companion {
        public final C47R serializer() {
            return HHG.A00;
        }
    }

    static {
        C2WP c2wp = new C2WP(HHI.A00);
        HHC hhc = HHC.A00;
        A0C = new C47R[]{null, null, null, null, null, null, null, null, null, c2wp, new C2WP(hhc), new C2WP(hhc)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsImmersiveMessageContent) {
                HighlightsImmersiveMessageContent highlightsImmersiveMessageContent = (HighlightsImmersiveMessageContent) obj;
                if (!C24750yX.areEqual(this.A05, highlightsImmersiveMessageContent.A05) || this.A01 != highlightsImmersiveMessageContent.A01 || !C24750yX.areEqual(this.A03, highlightsImmersiveMessageContent.A03) || !C24750yX.areEqual(this.A04, highlightsImmersiveMessageContent.A04) || this.A00 != highlightsImmersiveMessageContent.A00 || !C24750yX.areEqual(this.A06, highlightsImmersiveMessageContent.A06) || !C24750yX.areEqual(this.A07, highlightsImmersiveMessageContent.A07) || this.A0B != highlightsImmersiveMessageContent.A0B || !C24750yX.areEqual(this.A02, highlightsImmersiveMessageContent.A02) || !C24750yX.areEqual(this.A09, highlightsImmersiveMessageContent.A09) || !C24750yX.areEqual(this.A0A, highlightsImmersiveMessageContent.A0A) || !C24750yX.areEqual(this.A08, highlightsImmersiveMessageContent.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A08, AnonymousClass002.A03(this.A0A, AnonymousClass002.A03(this.A09, (AbstractC56782gY.A01((((AnonymousClass002.A01(this.A00, (((AnonymousClass002.A01(this.A01, C18P.A05(this.A05) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31, this.A0B) + AbstractC93734aB.A02(this.A02)) * 31)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0B ? 1 : 0);
        Double d = this.A02;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A09);
        while (itA12.hasNext()) {
            ((HighlightsReactionContent) itA12.next()).writeToParcel(parcel, i);
        }
        Iterator itA122 = AbstractC22359AkK.A12(parcel, this.A0A);
        while (itA122.hasNext()) {
            ((HighlightsAttachmentContent) itA122.next()).writeToParcel(parcel, i);
        }
        Iterator itA123 = AbstractC22359AkK.A12(parcel, this.A08);
        while (itA123.hasNext()) {
            ((HighlightsAttachmentContent) itA123.next()).writeToParcel(parcel, i);
        }
    }
}
