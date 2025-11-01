package com.facebook.messaging.inbox.units;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C5om;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class StaticUnitConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(25);
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public StaticUnitConfig(Parcel parcel) {
        getClass().getClassLoader();
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        this.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A05 = parcel.readInt() == 1;
        this.A03 = parcel.readString();
        this.A04 = C18P.A0j(parcel);
        this.A00 = C0RG.A00(38)[parcel.readInt()];
    }

    @NeverInline
    public StaticUnitConfig(Integer num, String str, String str2, boolean z) {
        this.A01 = null;
        this.A02 = null;
        this.A05 = z;
        this.A03 = str;
        this.A04 = str2;
        this.A00 = num;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StaticUnitConfig) {
                StaticUnitConfig staticUnitConfig = (StaticUnitConfig) obj;
                if (!C24750yX.areEqual(this.A01, staticUnitConfig.A01) || !C24750yX.areEqual(this.A02, staticUnitConfig.A02) || this.A05 != staticUnitConfig.A05 || !C24750yX.areEqual(this.A03, staticUnitConfig.A03) || !C24750yX.areEqual(this.A04, staticUnitConfig.A04) || this.A00 != staticUnitConfig.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C2N6.A03(this.A01)), this.A05)));
        Integer num = this.A00;
        return (iA04 * 31) + (num == null ? -1 : num.intValue());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A00.intValue());
    }

    public StaticUnitConfig(C5om c5om) {
        this.A01 = c5om.A01;
        this.A02 = c5om.A02;
        this.A05 = c5om.A05;
        this.A03 = c5om.A03;
        this.A04 = c5om.A04;
        Integer num = c5om.A00;
        if (num != null) {
            this.A00 = num;
        } else {
            C2N6.A07(num, "unitType");
            throw C0RU.createAndThrow();
        }
    }
}
