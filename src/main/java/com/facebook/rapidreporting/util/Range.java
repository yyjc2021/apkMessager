package com.facebook.rapidreporting.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C44839L7x;
import p000X.C58462jc;
import p000X.ECG;
import p000X.HT4;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Range implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(43);
    public int A00;
    public int A01;
    public String A02;

    public Range(Parcel parcel) {
        this.A02 = parcel.readString();
        this.A01 = parcel.readInt();
        this.A00 = parcel.readInt();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.facebook.rapidreporting.util.Range, java.lang.Object] */
    public static ImmutableList A00(List list) {
        HT4 ht4;
        HT4 ht4A0J;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (?? range : list) {
            if (!(range instanceof Range)) {
                if ((!C58462jc.A07(-222063131, range) || (ht4A0J = C18N.A0J((ht4 = (HT4) range), C58462jc.class, -1298275357, 261754237)) == null) && ((!C58462jc.A07(788587581, range) || (ht4A0J = C18N.A0J((ht4 = (HT4) range), C58462jc.class, -1298275357, 1181457713)) == null) && (!C58462jc.A07(17621068, range) || (ht4A0J = C18N.A0J((ht4 = (HT4) range), C58462jc.class, -1298275357, 822981487)) == null))) {
                    range = 0;
                } else {
                    int iA02 = ECG.A02(ht4);
                    int iA01 = ECG.A01(ht4);
                    String strA0o = ht4A0J.A0o();
                    range = new Range();
                    range.A02 = strA0o;
                    range.A01 = iA02;
                    range.A00 = iA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            arrayListA0t.add(range);
        }
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
