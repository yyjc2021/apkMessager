package com.facebook.messaging.montage.util.colors;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC22352AkD;
import p000X.C066307b;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes8.dex */
public final class MontageBackgroundColor implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EIV(20);
    public int A00;
    public int[] A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageBackgroundColor) {
                MontageBackgroundColor montageBackgroundColor = (MontageBackgroundColor) obj;
                if (this.A00 == montageBackgroundColor.A00) {
                    int[] iArr = this.A01;
                    int length = iArr.length;
                    int[] iArr2 = montageBackgroundColor.A01;
                    if (length == iArr2.length) {
                        Iterable c066307b = new C066307b(0, length - 1);
                        if (!(c066307b instanceof Collection) || !((Collection) c066307b).isEmpty()) {
                            Iterator it = c066307b.iterator();
                            while (it.hasNext()) {
                                int iA03 = AbstractC22352AkD.A03(it);
                                if (iArr[iA03] != iArr2[iA03]) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(this.A01);
    }

    public String toString() {
        int[] iArr = this.A01;
        int length = iArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = Integer.toHexString(iArr[i]);
        }
        String string = Arrays.toString(strArr);
        C24750yX.A0C(string);
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        int[] iArr = this.A01;
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(iArr);
        parcel.writeInt(this.A00);
    }
}
