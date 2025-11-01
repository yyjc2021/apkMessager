package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.ELt;
import p000X.HHD;

@Serializable
/* loaded from: classes7.dex */
public final class HighlightsEventContent extends C0JW implements Parcelable {
    public long A00;
    public long A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = ELt.A00(42);

    public final class Companion {
        public final C47R serializer() {
            return HHD.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsEventContent) {
                HighlightsEventContent highlightsEventContent = (HighlightsEventContent) obj;
                if (!C24750yX.areEqual(this.A04, highlightsEventContent.A04) || !C24750yX.areEqual(this.A05, highlightsEventContent.A05) || this.A00 != highlightsEventContent.A00 || this.A01 != highlightsEventContent.A01 || !C24750yX.areEqual(this.A06, highlightsEventContent.A06) || !C24750yX.areEqual(this.A02, highlightsEventContent.A02) || !C24750yX.areEqual(this.A03, highlightsEventContent.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, (((AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A00, AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A04)))) + C18P.A05(this.A06)) * 31) + AbstractC93734aB.A02(this.A02)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A06);
        Long l = this.A02;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        parcel.writeString(this.A03);
    }
}
