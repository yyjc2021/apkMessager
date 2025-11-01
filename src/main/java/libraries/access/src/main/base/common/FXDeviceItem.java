package libraries.access.src.main.base.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC1081956b;
import p000X.MHI;

/* loaded from: classes7.dex */
public final class FXDeviceItem implements Parcelable {
    public static final C42123Jvq CREATOR = new C42123Jvq(89);
    public EnumC1081956b A00;
    public final Long A01;
    public final String A02;
    public final MHI A03;

    public FXDeviceItem(Long l, String str, EnumC1081956b enumC1081956b, MHI mhi) {
        this.A00 = enumC1081956b;
        this.A03 = mhi;
        this.A02 = str;
        this.A01 = l;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FXDeviceItem) {
                FXDeviceItem fXDeviceItem = (FXDeviceItem) obj;
                if (this.A00 != fXDeviceItem.A00 || this.A03 != fXDeviceItem.A03 || !C24750yX.areEqual(this.A02, fXDeviceItem.A02) || !C24750yX.areEqual(this.A01, fXDeviceItem.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FXDeviceItem(appSource=");
        sbA0k.append(this.A00);
        sbA0k.append(", idType=");
        sbA0k.append(this.A03);
        sbA0k.append(", id=");
        sbA0k.append(this.A02);
        sbA0k.append(", createdTimestamp=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        EnumC1081956b enumC1081956b = this.A00;
        parcel.writeString(enumC1081956b != null ? enumC1081956b.name() : null);
        MHI mhi = this.A03;
        parcel.writeString(mhi != null ? mhi.name() : null);
        parcel.writeString(this.A02);
        parcel.writeLong(AbstractC93754aD.A09(this.A01));
    }

    public FXDeviceItem() {
        this(null, null, null, null);
    }
}
