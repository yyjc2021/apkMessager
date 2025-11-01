package com.facebook.messaging.media.download.params;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC209789yZ;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes5.dex */
public final class SaveMultipleMediaParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(88);
    public Integer A00;
    public List A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SaveMultipleMediaParams) {
                SaveMultipleMediaParams saveMultipleMediaParams = (SaveMultipleMediaParams) obj;
                if (!C24750yX.areEqual(this.A01, saveMultipleMediaParams.A01) || this.A00 != saveMultipleMediaParams.A00 || this.A02 != saveMultipleMediaParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A01);
        Integer num = this.A00;
        return AbstractC93734aB.A00((iA06 + C18Q.A03(num, AbstractC209789yZ.A01(num))) * 31, this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        List list = this.A01;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((SaveMediaParams) it.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(AbstractC209789yZ.A01(this.A00));
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
