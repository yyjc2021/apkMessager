package com.meta.foa.cds;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C42123Jvq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class CdsBottomSheetDimmingBehaviour implements Parcelable {

    public final class Default extends CdsBottomSheetDimmingBehaviour {
        public static final Default A00 = new Default();
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(13);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Default);
        }

        public int hashCode() {
            return -1522220413;
        }

        public String toString() {
            return ServerW3CShippingAddressConstants.DEFAULT;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class FixedAlpha extends CdsBottomSheetDimmingBehaviour {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(14);
        public float A00 = 0.5f;

        public FixedAlpha() {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof FixedAlpha) && Float.compare(this.A00, ((FixedAlpha) obj).A00) == 0);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.A00);
        }

        public String toString() {
            float f = this.A00;
            StringBuilder sbA0n = AnonymousClass001.A0n("FixedAlpha(alpha=");
            sbA0n.append(f);
            return AnonymousClass001.A0g(sbA0n, ')');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeFloat(this.A00);
        }
    }
}
