package com.facebook.messaging.montage.model.montagereactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Arrays;
import p000X.AbstractC18100lc;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C4G6;
import p000X.C51T;

/* loaded from: classes4.dex */
public final class MontageReactions implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(49);
    public final ImmutableMultimap A00;

    public MontageReactions(Parcel parcel) {
        HashMultimap hashMultimap = new HashMultimap();
        C51T.A0C(parcel, hashMultimap);
        this.A00 = ImmutableListMultimap.A02(hashMultimap);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MontageReactions) {
            return AbstractC18100lc.A00(((MontageReactions) obj).A00, this.A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C51T.A0E(parcel, this.A00);
    }

    public MontageReactions(C4G6 c4g6) {
        this.A00 = ImmutableListMultimap.A02(c4g6);
    }
}
