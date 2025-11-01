package com.meta.foa.cds;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC42008Jth;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.InterfaceC50493OVg;

/* loaded from: classes9.dex */
public final class CdsOpenScreenCallerDismissCallback implements CdsOpenScreenDismissCallback {
    public static final Parcelable.Creator CREATOR = new C42123Jvq(17);
    public final InterfaceC50493OVg A00;

    public CdsOpenScreenCallerDismissCallback(InterfaceC50493OVg interfaceC50493OVg) {
        this.A00 = interfaceC50493OVg;
    }

    @Override // com.meta.foa.cds.CdsOpenScreenDismissCallback
    public void C0y(int i) {
        this.A00.Csx(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(AbstractC42008Jth.A00(this.A00));
    }
}
