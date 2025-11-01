package com.facebook.xapp.messaging.reactions.multi.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C186168pY;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.InterfaceC118405he;

/* loaded from: classes4.dex */
public final class MessageReactionsCount implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C186168pY(20);
    public final long A00;
    public final ImmutableList A01;
    public final boolean A02;

    public MessageReactionsCount(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        int iA01 = 0;
        this.A02 = AbstractC93754aD.A1R(parcel.readInt());
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        while (iA01 < i) {
            iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
        }
        this.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A00 = parcel.readLong();
    }

    public MessageReactionsCount(ImmutableList immutableList, long j, boolean z) {
        this.A02 = z;
        this.A01 = immutableList;
        this.A00 = j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageReactionsCount) {
                MessageReactionsCount messageReactionsCount = (MessageReactionsCount) obj;
                if (this.A02 != messageReactionsCount.A02 || !C24750yX.areEqual(this.A01, messageReactionsCount.A01) || this.A00 != messageReactionsCount.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A01, (this.A02 ? 1231 : 1237) + 31), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((MessageReactionCount) c4ggA0a.next(), i);
        }
        parcel.writeLong(this.A00);
    }
}
