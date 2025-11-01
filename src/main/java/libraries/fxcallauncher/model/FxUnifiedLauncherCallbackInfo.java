package libraries.fxcallauncher.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.C17700kr;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class FxUnifiedLauncherCallbackInfo implements Parcelable {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;

    public FxUnifiedLauncherCallbackInfo() {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 2);
        this.A02 = "";
        this.A04 = c17700kr;
        this.A03 = "";
        this.A01 = "";
        this.A00 = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeParcelableArray((Parcelable[]) this.A04.toArray(new FxUnifiedLauncherAddedAccount[0]), i);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
