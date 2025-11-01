package libraries.access.src.main.base.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes9.dex */
public final class FXAccessLibraryDeviceRequest implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C42123Jvq(87);
    public List A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeTypedList(this.A00);
    }
}
