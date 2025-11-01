package com.facebook.messaging.powerups.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.EnumC113145Sj;

/* loaded from: classes4.dex */
public final class MessagePowerup implements Parcelable {
    public static volatile EnumC113145Sj A02;
    public static final Parcelable.Creator CREATOR = new C186178pZ(58);
    public final EnumC113145Sj A00;
    public final Set A01;

    public MessagePowerup(EnumC113145Sj enumC113145Sj, Set set) {
        this.A00 = enumC113145Sj;
        this.A01 = Collections.unmodifiableSet(set);
    }

    public MessagePowerup(Parcel parcel) {
        getClass().getClassLoader();
        this.A00 = parcel.readInt() == 0 ? null : EnumC113145Sj.values()[parcel.readInt()];
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        int iA02 = 0;
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A01 = Collections.unmodifiableSet(hashSetA0x);
    }

    public EnumC113145Sj A00() {
        if (this.A01.contains("type")) {
            return this.A00;
        }
        if (A02 == null) {
            synchronized (this) {
                if (A02 == null) {
                    A02 = EnumC113145Sj.A0I;
                }
            }
        }
        return A02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MessagePowerup) && A00() == ((MessagePowerup) obj).A00());
    }

    public int hashCode() {
        EnumC113145Sj enumC113145SjA00 = A00();
        return (enumC113145SjA00 == null ? -1 : enumC113145SjA00.ordinal()) + 31;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iOrdinal;
        EnumC113145Sj enumC113145Sj = this.A00;
        if (enumC113145Sj == null) {
            iOrdinal = 0;
        } else {
            parcel.writeInt(1);
            iOrdinal = enumC113145Sj.ordinal();
        }
        parcel.writeInt(iOrdinal);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A01);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
