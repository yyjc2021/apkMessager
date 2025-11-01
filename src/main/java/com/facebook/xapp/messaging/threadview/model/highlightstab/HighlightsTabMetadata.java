package com.facebook.xapp.messaging.threadview.model.highlightstab;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass636;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C5WO;
import p000X.EnumC140076h0;
import p000X.InterfaceC118405he;
import p000X.InterfaceC161617hP;
import p000X.InterfaceC21907AcR;

/* loaded from: classes4.dex */
public final class HighlightsTabMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public final EnumC140076h0 A00;
    public final AnonymousClass636 A01;
    public final InterfaceC161617hP A02;
    public final boolean A03;
    public static final Parcelable.Creator CREATOR = new C186168pY(29);
    public static final InterfaceC21907AcR A04 = C5WO.A00;

    public HighlightsTabMetadata(EnumC140076h0 enumC140076h0, AnonymousClass636 anonymousClass636, InterfaceC161617hP interfaceC161617hP, boolean z) {
        C24750yX.A0G(anonymousClass636, 2);
        this.A03 = z;
        this.A01 = anonymousClass636;
        this.A00 = enumC140076h0;
        this.A02 = interfaceC161617hP;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsTabMetadata) {
                HighlightsTabMetadata highlightsTabMetadata = (HighlightsTabMetadata) obj;
                if (this.A03 != highlightsTabMetadata.A03 || this.A01 != highlightsTabMetadata.A01 || this.A00 != highlightsTabMetadata.A00 || !C24750yX.areEqual(this.A02, highlightsTabMetadata.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((AbstractC56782gY.A02(this.A03) * 31) + this.A01.hashCode()) * 31;
        EnumC140076h0 enumC140076h0 = this.A00;
        int iHashCode = (iA02 + (enumC140076h0 == null ? 0 : enumC140076h0.hashCode())) * 31;
        InterfaceC161617hP interfaceC161617hP = this.A02;
        return iHashCode + (interfaceC161617hP != null ? interfaceC161617hP.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        C18N.A1D(parcel, this.A01);
        EnumC140076h0 enumC140076h0 = this.A00;
        if (enumC140076h0 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC140076h0);
        }
        parcel.writeValue(this.A02);
    }

    public HighlightsTabMetadata() {
        this(null, AnonymousClass636.A09, null, false);
    }
}
