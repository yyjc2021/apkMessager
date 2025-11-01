package com.facebook.messaging.aibot.digest.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes6.dex */
public final class MetaAiDigestItem extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(36);
    public MetaAiDigestAction A00;
    public MetaAiDigestBackgroundMedia A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public List A07;
    public List A08;
    public List A09;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SUMMARY";
            case 2:
                return "POST";
            case 3:
                return "TRENDING";
            default:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiDigestItem) {
                MetaAiDigestItem metaAiDigestItem = (MetaAiDigestItem) obj;
                if (!C24750yX.areEqual(this.A01, metaAiDigestItem.A01) || !C24750yX.areEqual(this.A08, metaAiDigestItem.A08) || !C24750yX.areEqual(this.A05, metaAiDigestItem.A05) || !C24750yX.areEqual(this.A04, metaAiDigestItem.A04) || !C24750yX.areEqual(this.A06, metaAiDigestItem.A06) || !C24750yX.areEqual(this.A09, metaAiDigestItem.A09) || this.A02 != metaAiDigestItem.A02 || !C24750yX.areEqual(this.A00, metaAiDigestItem.A00) || !C24750yX.areEqual(this.A07, metaAiDigestItem.A07) || !C24750yX.areEqual(this.A03, metaAiDigestItem.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A06, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A05, AnonymousClass002.A03(this.A08, AnonymousClass001.A00(this.A01) * 31)))));
        Integer num = this.A02;
        return AbstractC93734aB.A05(this.A03, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A00, (iA03 + C18Q.A03(num, A00(num))) * 31)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        MetaAiDigestBackgroundMedia metaAiDigestBackgroundMedia = this.A01;
        if (metaAiDigestBackgroundMedia == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            metaAiDigestBackgroundMedia.writeToParcel(parcel, i);
        }
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A08);
        while (itA12.hasNext()) {
            ((MetaAiDigestMedia) itA12.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        Iterator itA122 = AbstractC22359AkK.A12(parcel, this.A06);
        while (itA122.hasNext()) {
            ((MetaAiDigestContentRow) itA122.next()).writeToParcel(parcel, i);
        }
        Iterator itA123 = AbstractC22359AkK.A12(parcel, this.A09);
        while (itA123.hasNext()) {
            ((MetaAiDigestSuggestedAction) itA123.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(A00(this.A02));
        this.A00.writeToParcel(parcel, i);
        Iterator itA124 = AbstractC22359AkK.A12(parcel, this.A07);
        while (itA124.hasNext()) {
            ((MetaAiDigestFacepileItem) itA124.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A03);
    }
}
