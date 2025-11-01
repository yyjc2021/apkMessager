package com.meta.foa.cds;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes9.dex */
public abstract class CdsBottomSheetTopSpan implements Parcelable {

    /* renamed from: com.meta.foa.cds.CdsBottomSheetTopSpan$Dp */
    /* loaded from: classes8.dex */
    public final class C0493Dp extends CdsBottomSheetTopSpan {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(15);
        public int A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof C0493Dp) && this.A00 == ((C0493Dp) obj).A00);
        }

        public int hashCode() {
            return this.A00;
        }

        public String toString() {
            return AbstractC36439HSu.A0r("Dp(dp=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeInt(this.A00);
        }
    }

    /* loaded from: classes8.dex */
    public final class ScreenPercent extends CdsBottomSheetTopSpan {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(16);
        public float A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof ScreenPercent) && Float.compare(this.A00, ((ScreenPercent) obj).A00) == 0);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.A00);
        }

        public String toString() {
            float f = this.A00;
            StringBuilder sbA0n = AnonymousClass001.A0n("ScreenPercent(percent=");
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
