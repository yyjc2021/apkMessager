package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class MontageBucketInfo implements Parcelable {
    public static volatile ImmutableList A06;
    public static final Parcelable.Creator CREATOR = new C4M6(11);
    public final int A00;
    public final long A01;
    public final ImmutableList A02;
    public final ImmutableList A03;
    public final Set A04;
    public final boolean A05;

    public MontageBucketInfo(Parcel parcel) {
        ImmutableList immutableListCopyOf;
        ClassLoader classLoader = getClass().getClassLoader();
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayListA0u.add(parcel.readParcelable(classLoader));
        }
        this.A02 = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A05 = parcel.readInt() == 1;
        this.A01 = parcel.readLong();
        this.A00 = parcel.readInt();
        if (parcel.readInt() == 0) {
            immutableListCopyOf = null;
        } else {
            int i3 = parcel.readInt();
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayListA0u2.add(parcel.readParcelable(classLoader));
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u2);
        }
        this.A03 = immutableListCopyOf;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i5 = parcel.readInt();
        for (int i6 = 0; i6 < i5; i6++) {
            hashSetA0x.add(parcel.readString());
        }
        this.A04 = Collections.unmodifiableSet(hashSetA0x);
    }

    public MontageBucketInfo(ImmutableList immutableList, ImmutableList immutableList2, Set set, int i, long j, boolean z) {
        this.A02 = immutableList;
        this.A05 = z;
        this.A01 = j;
        this.A00 = i;
        this.A03 = immutableList2;
        this.A04 = Collections.unmodifiableSet(set);
    }

    public ImmutableList A00() {
        if (this.A04.contains("seenByUserList")) {
            return this.A03;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0C(immutableListM410of);
                    A06 = immutableListM410of;
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageBucketInfo) {
                MontageBucketInfo montageBucketInfo = (MontageBucketInfo) obj;
                if (!C24750yX.areEqual(this.A02, montageBucketInfo.A02) || this.A05 != montageBucketInfo.A05 || this.A01 != montageBucketInfo.A01 || this.A00 != montageBucketInfo.A00 || !C24750yX.areEqual(A00(), montageBucketInfo.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), (C2N6.A01(C2N6.A02(C2N6.A04(this.A02, 1), this.A05), this.A01) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A02;
        parcel.writeInt(immutableList.size());
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((MontageCard) it.next(), i);
        }
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A00);
        ImmutableList immutableList2 = this.A03;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(immutableList2.size());
            C4GG it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                parcel.writeParcelable((MontageUser) it2.next(), i);
            }
        }
        Set set = this.A04;
        parcel.writeInt(set.size());
        Iterator it3 = set.iterator();
        while (it3.hasNext()) {
            parcel.writeString(AnonymousClass001.A0h(it3));
        }
    }
}
