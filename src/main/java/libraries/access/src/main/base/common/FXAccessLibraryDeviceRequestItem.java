package libraries.access.src.main.base.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC1081956b;
import p000X.MHI;

/* loaded from: classes8.dex */
public final class FXAccessLibraryDeviceRequestItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(88);
    public String A00;
    public EnumC1081956b A01;
    public MHI A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01.toString());
        parcel.writeString(this.A02.toString());
        parcel.writeString(this.A00);
    }
}
