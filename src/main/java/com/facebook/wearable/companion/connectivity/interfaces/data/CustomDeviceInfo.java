package com.facebook.wearable.companion.connectivity.interfaces.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.C47R;
import p000X.C50244OIf;
import p000X.C55300Rez;
import p000X.C55301Rf0;

@Serializable
/* loaded from: classes10.dex */
public abstract class CustomDeviceInfo implements Parcelable {
    public static final Companion Companion = new Companion();
    public static final C0K4 A00 = AnonymousClass016.A00(C0RG.A01, C55300Rez.A00);

    public final class Companion {
        public final C47R serializer() {
            return (C47R) CustomDeviceInfo.A00.getValue();
        }
    }

    @Serializable
    public final class MockDevice extends CustomDeviceInfo {
        public static final MockDevice A00 = new MockDevice();
        public static final /* synthetic */ C0K4 A01 = AnonymousClass016.A00(C0RG.A01, C55301Rf0.A00);
        public static final Parcelable.Creator CREATOR = new C36455HTq(13);

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MockDevice";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    @Serializable
    /* loaded from: classes9.dex */
    public final class WiredDevice extends CustomDeviceInfo {
        public int A00;
        public int A01;
        public int A02;
        public int A03;
        public String A04;
        public static final Companion Companion = new Companion();
        public static final Parcelable.Creator CREATOR = new C36455HTq(14);

        public final class Companion {
            public final C47R serializer() {
                return C50244OIf.A00;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof WiredDevice) {
                    WiredDevice wiredDevice = (WiredDevice) obj;
                    if (!C24750yX.areEqual(this.A04, wiredDevice.A04) || this.A02 != wiredDevice.A02 || this.A00 != wiredDevice.A00 || this.A01 != wiredDevice.A01 || this.A03 != wiredDevice.A03) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return ((((((AbstractC93734aB.A03(this.A04) + this.A02) * 31) + this.A00) * 31) + this.A01) * 31) + this.A03;
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("WiredDevice(address=");
            sbA0k.append(this.A04);
            sbA0k.append(", port=");
            sbA0k.append(this.A02);
            sbA0k.append(", blePort=");
            sbA0k.append(this.A00);
            sbA0k.append(", btcPort=");
            sbA0k.append(this.A01);
            sbA0k.append(", wifiPort=");
            return AbstractC36440HSv.A0h(sbA0k, this.A03);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A04);
            parcel.writeInt(this.A02);
            parcel.writeInt(this.A00);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A03);
        }
    }
}
