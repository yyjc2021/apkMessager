package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC103324sN;
import p000X.AnonymousClass001;
import p000X.C101824pG;
import p000X.C101884pM;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C48760NRu;
import p000X.C79V;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ParcelableWorkRequest implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(41);
    public C79V A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        int i3;
        C79V c79v = this.A00;
        parcel.writeString(C24750yX.A03(c79v.A02));
        parcel.writeStringList(AnonymousClass001.A0v(c79v.A01));
        C101824pG c101824pG = c79v.A00;
        parcel.writeString(c101824pG.A0J);
        parcel.writeString(c101824pG.A0H);
        parcel.writeInt(AbstractC103324sN.A00(c101824pG.A0E));
        new ParcelableData(c101824pG.A0C).writeToParcel(parcel, i);
        new ParcelableData(c101824pG.A0D).writeToParcel(parcel, i);
        parcel.writeLong(c101824pG.A05);
        parcel.writeLong(c101824pG.A06);
        parcel.writeLong(c101824pG.A04);
        parcel.writeInt(c101824pG.A02);
        C101884pM c101884pM = c101824pG.A0B;
        ParcelableConstraints parcelableConstraints = new ParcelableConstraints();
        parcelableConstraints.A00 = c101884pM;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        parcel.writeParcelable(parcelableConstraints, i);
        int iIntValue = c101824pG.A0F.intValue();
        if (iIntValue == 0) {
            i2 = 0;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            i2 = 1;
        }
        parcel.writeInt(i2);
        parcel.writeLong(c101824pG.A03);
        parcel.writeLong(c101824pG.A08);
        parcel.writeLong(c101824pG.A0A);
        parcel.writeInt(c101824pG.A0K ? 1 : 0);
        int iIntValue2 = c101824pG.A0G.intValue();
        if (iIntValue2 == 0) {
            i3 = 0;
        } else {
            if (iIntValue2 != 1) {
                throw C18N.A16();
            }
            i3 = 1;
        }
        parcel.writeInt(i3);
        parcel.writeString(c101824pG.A0I);
    }
}
