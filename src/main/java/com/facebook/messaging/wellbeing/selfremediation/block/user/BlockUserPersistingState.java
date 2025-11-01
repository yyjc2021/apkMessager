package com.facebook.messaging.wellbeing.selfremediation.block.user;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECK;
import p000X.EnumC32502FMu;
import p000X.EnumC32520FNw;
import p000X.FNA;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BlockUserPersistingState implements Parcelable {
    public static volatile FNA A0C;
    public static volatile EnumC32502FMu A0D;
    public static final Parcelable.Creator CREATOR = GUZ.A01(98);
    public EnumC32520FNw A00;
    public ThreadSummary A01;
    public FNA A02;
    public EnumC32502FMu A03;
    public UserKey A04;
    public ImmutableList A05;
    public String A06;
    public String A07;
    public Set A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public BlockUserPersistingState(EnumC32520FNw enumC32520FNw, ThreadSummary threadSummary, FNA fna, EnumC32502FMu enumC32502FMu, UserKey userKey, ImmutableList immutableList, String str, String str2, Set set, boolean z, boolean z2, boolean z3) {
        this.A02 = fna;
        this.A05 = immutableList;
        this.A09 = z;
        this.A0A = z2;
        this.A0B = z3;
        this.A03 = enumC32502FMu;
        this.A00 = enumC32520FNw;
        this.A01 = threadSummary;
        C2N6.A07(str, "userDisplayOrFullName");
        this.A06 = str;
        C2N6.A07(userKey, "userKey");
        this.A04 = userKey;
        C2N6.A07(str2, "userName");
        this.A07 = str2;
        this.A08 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public FNA A00() {
        if (this.A08.contains("entryPoint")) {
            return this.A02;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = FNA.A0h;
                }
            }
        }
        return A0C;
    }

    public EnumC32502FMu A01() {
        if (this.A08.contains(Property.SYMBOL_Z_ORDER_SOURCE)) {
            return this.A03;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = EnumC32502FMu.A0I;
                }
            }
        }
        return A0D;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BlockUserPersistingState) {
                BlockUserPersistingState blockUserPersistingState = (BlockUserPersistingState) obj;
                if (A00() != blockUserPersistingState.A00() || !C24750yX.areEqual(this.A05, blockUserPersistingState.A05) || this.A09 != blockUserPersistingState.A09 || this.A0A != blockUserPersistingState.A0A || this.A0B != blockUserPersistingState.A0B || A01() != blockUserPersistingState.A01() || this.A00 != blockUserPersistingState.A00 || !C24750yX.areEqual(this.A01, blockUserPersistingState.A01) || !C24750yX.areEqual(this.A06, blockUserPersistingState.A06) || !C24750yX.areEqual(this.A04, blockUserPersistingState.A04) || !C24750yX.areEqual(this.A07, blockUserPersistingState.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A04, C2N6.A04(this.A06, C2N6.A04(this.A01, (((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, AbstractC165647oU.A08(A00()) + 31), this.A09), this.A0A), this.A0B) * 31) + AbstractC165647oU.A08(A01())) * 31) + ECJ.A01(this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A02);
        ImmutableList immutableList = this.A05;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18N.A0M(c4ggA16).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        C18P.A0x(parcel, this.A03);
        C18P.A0x(parcel, this.A00);
        ThreadSummary threadSummary = this.A01;
        if (threadSummary == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadSummary.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A04, i);
        parcel.writeString(this.A07);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
