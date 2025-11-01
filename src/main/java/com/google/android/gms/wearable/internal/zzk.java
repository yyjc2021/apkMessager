package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(81);
    public byte A00;
    public byte A01;
    public String A02;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                zzk zzkVar = (zzk) obj;
                if (this.A00 != zzkVar.A00 || this.A01 != zzkVar.A01 || !this.A02.equals(zzkVar.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = ((this.A00 + 31) * 31) + this.A01;
        return (i * 31) + this.A02.hashCode();
    }

    public final String toString() {
        byte b = this.A00;
        byte b2 = this.A01;
        String str = this.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AmsEntityUpdateParcelable{, mEntityId=");
        sbA0k.append((int) b);
        sbA0k.append(", mAttributeId=");
        sbA0k.append((int) b2);
        sbA0k.append(", mValue='");
        sbA0k.append(str);
        return AnonymousClass001.A0e("'}", sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        byte b = this.A00;
        parcel.writeInt(262146);
        parcel.writeInt(b);
        byte b2 = this.A01;
        parcel.writeInt(262147);
        parcel.writeInt(b2);
        AbstractC48712Cu.A0A(parcel, this.A02, 4);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
