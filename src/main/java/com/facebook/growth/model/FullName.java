package com.facebook.growth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44814L6t;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class FullName implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(0);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof FullName)) {
                FullName fullName = (FullName) obj;
                if (!Objects.equal(this.A01, fullName.A01) || !Objects.equal(this.A03, fullName.A03) || !Objects.equal(this.A02, fullName.A02) || !Objects.equal(this.A00, fullName.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A01, this.A03, this.A02, this.A00);
    }

    public String toString() {
        String str = this.A00;
        if (AbstractC29281Ij.A09(str)) {
            String strA0k = this.A01;
            if (AbstractC29281Ij.A09(strA0k)) {
                strA0k = "";
            }
            String str2 = this.A03;
            if (!AbstractC29281Ij.A09(str2)) {
                strA0k = AbstractC29281Ij.A0A(strA0k) ? str2 : AbstractC10760Rg.A0k(strA0k, " ", str2);
            }
            str = this.A02;
            if (AbstractC29281Ij.A09(str)) {
                return strA0k;
            }
            if (!AbstractC29281Ij.A0A(strA0k)) {
                return AbstractC10760Rg.A0k(strA0k, " ", str);
            }
        }
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
    }
}
