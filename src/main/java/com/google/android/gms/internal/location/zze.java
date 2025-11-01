package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC44813L6s;
import p000X.AbstractC48712Cu;
import p000X.C24750yX;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(24);
    public int A00;
    public zze A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;

    static {
        Process.myUid();
        Process.myPid();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zze)) {
            return false;
        }
        zze zzeVar = (zze) obj;
        return this.A00 == zzeVar.A00 && C24750yX.areEqual(this.A02, zzeVar.A02) && C24750yX.areEqual(this.A03, zzeVar.A03) && C24750yX.areEqual(this.A04, zzeVar.A04) && C24750yX.areEqual(this.A01, zzeVar.A01) && C24750yX.areEqual(this.A05, zzeVar.A05);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), this.A02, this.A03, this.A04, this.A01});
    }

    public final String toString() {
        String str = this.A02;
        int length = str.length();
        String str2 = this.A03;
        StringBuilder sbA0k = AbstractC44813L6s.A0k(length + 18, AbstractC22358AkJ.A06(str2));
        sbA0k.append(this.A00);
        sbA0k.append("/");
        sbA0k.append(str);
        if (str2 != null) {
            sbA0k.append("[");
            if (C24750yX.A0W(str, 1, str2)) {
                sbA0k.append((CharSequence) str2, length, str2.length());
            } else {
                sbA0k.append(str2);
            }
            sbA0k.append("]");
        }
        String str3 = this.A04;
        if (str3 != null) {
            sbA0k.append("/");
            sbA0k.append(Integer.toHexString(str3.hashCode()));
        }
        return C24750yX.A03(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        int iA02 = AbstractC44813L6s.A02(parcel, this.A00);
        AbstractC48712Cu.A0A(parcel, this.A02, 3);
        AbstractC48712Cu.A0A(parcel, this.A03, 4);
        AbstractC48712Cu.A0A(parcel, this.A04, 6);
        AbstractC48712Cu.A09(parcel, this.A01, 7, i);
        AbstractC48712Cu.A0C(parcel, this.A05, 8);
        AbstractC48712Cu.A05(parcel, iA02);
    }
}
