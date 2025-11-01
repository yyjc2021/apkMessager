package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Arrays;
import p000X.AbstractC18100lc;
import p000X.C186178pZ;
import p000X.C4G6;
import p000X.C4GG;
import p000X.C51T;

/* loaded from: classes4.dex */
public final class MessageReactions implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(27);
    public final ImmutableMultimap A00;
    public final ImmutableMultimap A01;

    public MessageReactions(Parcel parcel) {
        HashMultimap hashMultimap = new HashMultimap();
        C51T.A0B(parcel, hashMultimap);
        this.A00 = ImmutableListMultimap.A02(hashMultimap);
        this.A01 = A00();
    }

    private ImmutableListMultimap A00() {
        HashMultimap hashMultimap = new HashMultimap();
        ImmutableMultimap immutableMultimap = this.A00;
        C4GG it = immutableMultimap.A0J().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C4GG it2 = immutableMultimap.AWR(next).iterator();
            while (it2.hasNext()) {
                hashMultimap.Cjv(next, ((ReactionMetaData) it2.next()).A00);
            }
        }
        return ImmutableListMultimap.A02(hashMultimap);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MessageReactions) {
            return AbstractC18100lc.A00(((MessageReactions) obj).A00, this.A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0D(parcel, this.A00);
    }

    public MessageReactions(C4G6 c4g6) {
        this.A00 = ImmutableListMultimap.A02(c4g6);
        this.A01 = A00();
    }
}
