package com.facebook.messaging.msys.thread.reactions.reactors.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C51T;
import p000X.EIV;

/* loaded from: classes8.dex */
public final class MessageReactorsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EIV(27);
    public final int A00;
    public final ThreadKey A01;
    public final Capabilities A02;
    public final HeterogeneousMap A03;
    public final ImmutableMultimap A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final boolean A09;

    public MessageReactorsParams(ThreadKey threadKey, Capabilities capabilities, HeterogeneousMap heterogeneousMap, ImmutableMultimap immutableMultimap, Long l, String str, String str2, List list, int i, boolean z) {
        C18Q.A0W(immutableMultimap, threadKey, str);
        AbstractC22360AkL.A1Q(str2, capabilities);
        C24750yX.A0G(heterogeneousMap, 10);
        this.A04 = immutableMultimap;
        this.A01 = threadKey;
        this.A06 = str;
        this.A09 = z;
        this.A00 = i;
        this.A08 = list;
        this.A07 = str2;
        this.A02 = capabilities;
        this.A05 = l;
        this.A03 = heterogeneousMap;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C51T.A0D(parcel, this.A04);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A00);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A08);
        while (itA12.hasNext()) {
            AbstractC22356AkH.A14(parcel, itA12, i);
        }
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A02, i);
        Long l = this.A05;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        parcel.writeParcelable(this.A03, i);
    }
}
