package com.facebook.pairingmanager.api;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WV;
import p000X.C47R;
import p000X.C50243OIe;
import p000X.L8J;

@Serializable
/* loaded from: classes9.dex */
public final class SimplePairedStateData implements Parcelable {
    public BluetoothDeviceState A00;
    public BluetoothPairingType A01;
    public PairingType A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = L8J.A00(42);
    public static final C47R[] A06 = {null, C2WV.A00("com.facebook.pairingmanager.api.PairingType", PairingType.values()), null, null, C2WV.A00("com.facebook.pairingmanager.api.BluetoothPairingType", BluetoothPairingType.values()), C2WV.A00("com.facebook.pairingmanager.api.BluetoothDeviceState", BluetoothDeviceState.values())};

    public final class Companion {
        public final C47R serializer() {
            return C50243OIe.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SimplePairedStateData) {
                SimplePairedStateData simplePairedStateData = (SimplePairedStateData) obj;
                if (!C24750yX.areEqual(this.A03, simplePairedStateData.A03) || this.A02 != simplePairedStateData.A02 || this.A05 != simplePairedStateData.A05 || this.A04 != simplePairedStateData.A04 || this.A01 != simplePairedStateData.A01 || this.A00 != simplePairedStateData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A03)), this.A05), this.A04)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SimplePairedStateData(address=");
        sbA0k.append(this.A03);
        sbA0k.append(", type=");
        sbA0k.append(this.A02);
        sbA0k.append(", pairingComplete=");
        sbA0k.append(this.A05);
        sbA0k.append(", grantedDozeExemption=");
        sbA0k.append(this.A04);
        sbA0k.append(", bluetoothPairingType=");
        sbA0k.append(this.A01);
        sbA0k.append(", bluetoothDeviceState=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        C18N.A1D(parcel, this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        C18N.A1D(parcel, this.A01);
        C18N.A1D(parcel, this.A00);
    }
}
