package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import java.util.UUID;
import p000X.AnonymousClass001;
import p000X.C101854pJ;
import p000X.C18N;
import p000X.C48760NRu;
import p000X.C5KP;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ParcelableWorkerParameters implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(43);
    public int A00;
    public int A01;
    public C101854pJ A02;
    public C5KP A03;
    public Set A04;
    public UUID A05;

    public ParcelableWorkerParameters(Parcel parcel) {
        this.A05 = UUID.fromString(parcel.readString());
        this.A02 = new ParcelableData(parcel).A00;
        this.A04 = C18N.A0y(parcel.createStringArrayList());
        this.A03 = new ParcelableRuntimeExtras(parcel).A00;
        this.A01 = parcel.readInt();
        this.A00 = parcel.readInt();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05.toString());
        new ParcelableData(this.A02).writeToParcel(parcel, i);
        parcel.writeStringList(AnonymousClass001.A0v(this.A04));
        C5KP c5kp = this.A03;
        ParcelableRuntimeExtras parcelableRuntimeExtras = new ParcelableRuntimeExtras();
        parcelableRuntimeExtras.A00 = c5kp;
        parcelableRuntimeExtras.writeToParcel(parcel, i);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
