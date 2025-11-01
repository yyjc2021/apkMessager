package com.facebook.wearable.companion.connectivity.interfaces.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.pairingmanager.api.SimplePairedStateData;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C36455HTq;
import p000X.C47R;
import p000X.C50246OIh;
import p000X.C5IV;

@Serializable
/* loaded from: classes9.dex */
public final class DeviceRecord extends C0JW implements Parcelable {
    public int A00;
    public int A01;
    public SimplePairedStateData A02;
    public CustomDeviceInfo A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public boolean A08;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C36455HTq(15);
    public static final C47R[] A09 = {null, null, null, new C2WP(C5IV.A01), null, null, null, (C47R) CustomDeviceInfo.A00.getValue(), null};

    public final class Companion {
        public final C47R serializer() {
            return C50246OIh.A00;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        DeviceRecord deviceRecord = (DeviceRecord) obj;
        return C24750yX.areEqual(this.A05, deviceRecord.A05) && this.A01 == deviceRecord.A01;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A05) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DeviceRecord(identifier=");
        sbA0k.append(this.A05);
        sbA0k.append(", name=");
        sbA0k.append(this.A06);
        sbA0k.append(", type=");
        sbA0k.append(this.A01);
        sbA0k.append(", userData=");
        sbA0k.append(this.A07);
        sbA0k.append(", pairedStateData=");
        sbA0k.append(this.A02);
        sbA0k.append(", observingPresence=");
        sbA0k.append(this.A08);
        sbA0k.append(", customName=");
        sbA0k.append(this.A04);
        sbA0k.append(", customDeviceInfo=");
        sbA0k.append(this.A03);
        sbA0k.append(", productRegistry=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A01);
        parcel.writeStringList(this.A07);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A00);
    }
}
