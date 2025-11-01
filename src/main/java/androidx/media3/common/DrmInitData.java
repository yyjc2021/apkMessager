package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p000X.AbstractC116205dI;
import p000X.AbstractC116985ea;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC51151Ol2;
import p000X.AbstractC57752iI;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class DrmInitData implements Comparator, Parcelable {
    public static final Parcelable.Creator CREATOR = new C48760NRu(17);
    public int A00;
    public String A01;
    public SchemeData[] A02;
    public int A03;

    public final class SchemeData implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C48760NRu(18);
        public String A00;
        public String A01;
        public UUID A02;
        public byte[] A03;
        public int A04;

        public SchemeData(String str, String str2, UUID uuid, byte[] bArr) {
            AbstractC116205dI.A01(uuid);
            this.A02 = uuid;
            this.A00 = str;
            AbstractC116205dI.A01(str2);
            this.A01 = AbstractC116985ea.A03(str2);
            this.A03 = bArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        public boolean A00(UUID uuid) {
            UUID uuid2 = AbstractC51151Ol2.A03;
            UUID uuid3 = this.A02;
            return uuid2.equals(uuid3) || uuid.equals(uuid3);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (obj instanceof SchemeData) {
                if (obj != this) {
                    SchemeData schemeData = (SchemeData) obj;
                    if (!AbstractC57752iI.A00(this.A00, schemeData.A00) || !AbstractC57752iI.A00(this.A01, schemeData.A01) || !AbstractC57752iI.A00(this.A02, schemeData.A02) || !Arrays.equals(this.A03, schemeData.A03)) {
                    }
                }
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i = this.A04;
            if (i != 0) {
                return i;
            }
            int iA0F = AbstractC50865Og0.A0F(this.A03, AnonymousClass001.A04(this.A01, (C18N.A06(this.A02) + C18P.A05(this.A00)) * 31));
            this.A04 = iA0F;
            return iA0F;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            UUID uuid = this.A02;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.A00);
            parcel.writeString(this.A01);
            parcel.writeByteArray(this.A03);
        }
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this.A01 = null;
        AbstractC50866Og1.A1B(this, (SchemeData[]) schemeDataArr.clone());
    }

    public DrmInitData A00(String str) {
        if (AbstractC57752iI.A00(this.A01, str)) {
            return this;
        }
        SchemeData[] schemeDataArr = this.A02;
        DrmInitData drmInitData = new DrmInitData();
        drmInitData.A01 = str;
        AbstractC50866Og1.A1B(drmInitData, schemeDataArr);
        return drmInitData;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        UUID uuid = AbstractC51151Ol2.A03;
        UUID uuid2 = ((SchemeData) obj).A02;
        boolean zEquals = uuid.equals(uuid2);
        UUID uuid3 = ((SchemeData) obj2).A02;
        return zEquals ? uuid.equals(uuid3) ? 0 : 1 : uuid2.compareTo(uuid3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                DrmInitData drmInitData = (DrmInitData) obj;
                if (!AbstractC57752iI.A00(this.A01, drmInitData.A01) || !Arrays.equals(this.A02, drmInitData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A03;
        if (i != 0) {
            return i;
        }
        int iA05 = (C18P.A05(this.A01) * 31) + Arrays.hashCode(this.A02);
        this.A03 = iA05;
        return iA05;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeTypedArray(this.A02, 0);
    }

    public DrmInitData(String str, List list) {
        SchemeData[] schemeDataArr = (SchemeData[]) list.toArray(new SchemeData[0]);
        this.A01 = str;
        AbstractC50866Og1.A1B(this, schemeDataArr);
    }
}
