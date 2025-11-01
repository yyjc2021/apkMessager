package com.facebook.xapp.messaging.capability.vector;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.BitSet;
import p000X.AnonymousClass001;
import p000X.C1DG;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class Capabilities implements Parcelable {
    public final BitSet A00;
    public static final C1DG A01 = new C1DG();
    public static final Parcelable.Creator CREATOR = new C61592qo(82);
    public static final Capabilities A02 = new Capabilities(new BitSet());

    public Capabilities(BitSet bitSet) {
        this.A00 = bitSet;
    }

    public final boolean A00(int i) {
        return i == -1 || this.A00.get(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Capabilities)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((Capabilities) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Capabilities(");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = 0;
        C24750yX.A0G(parcel, 0);
        BitSet bitSet = this.A00;
        byte[] bArr = new byte[(bitSet.length() + 7) / 8];
        while (true) {
            int iNextSetBit = bitSet.nextSetBit(i2);
            if (iNextSetBit < 0) {
                parcel.writeByteArray(bArr);
                return;
            } else {
                int i3 = iNextSetBit / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (iNextSetBit % 8)));
                i2 = iNextSetBit + 1;
            }
        }
    }
}
