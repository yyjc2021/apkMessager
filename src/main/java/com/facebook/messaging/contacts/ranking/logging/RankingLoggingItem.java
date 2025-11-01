package com.facebook.messaging.contacts.ranking.logging;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C61592qo;
import p000X.C82453s5;

/* loaded from: classes2.dex */
public final class RankingLoggingItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(22);
    public final float A00;
    public final ImmutableList A01;
    public final String A02;
    public final String A03;

    public RankingLoggingItem(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA01 = 0;
        while (iA01 < i) {
            iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
        }
        this.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A03 = C18P.A0j(parcel);
        this.A00 = parcel.readFloat();
    }

    public RankingLoggingItem(ImmutableList immutableList, String str, float f) {
        this.A02 = null;
        this.A01 = immutableList;
        this.A03 = str;
        this.A00 = f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RankingLoggingItem) {
                RankingLoggingItem rankingLoggingItem = (RankingLoggingItem) obj;
                if (!C24750yX.areEqual(this.A02, rankingLoggingItem.A02) || !C24750yX.areEqual(this.A01, rankingLoggingItem.A01) || !C24750yX.areEqual(this.A03, rankingLoggingItem.A03) || this.A00 != rankingLoggingItem.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A03(this.A02))) * 31) + Float.floatToIntBits(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ScoreLoggingItem) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A03);
        parcel.writeFloat(this.A00);
    }

    public RankingLoggingItem(C82453s5 c82453s5) {
        this.A02 = c82453s5.A02;
        ImmutableList immutableList = c82453s5.A01;
        if (immutableList != null) {
            this.A01 = immutableList;
            this.A03 = c82453s5.A03;
            this.A00 = c82453s5.A00;
            return;
        }
        C2N6.A07(immutableList, "rawScoreItems");
        throw C0RU.createAndThrow();
    }
}
