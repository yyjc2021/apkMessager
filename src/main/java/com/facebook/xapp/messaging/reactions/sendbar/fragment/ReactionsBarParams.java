package com.facebook.xapp.messaging.reactions.sendbar.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.reactions.sendbar.colorstrategy.ReactionsBarColorStrategyParams;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class ReactionsBarParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(58);
    public final int A00;
    public final int A01;
    public final ReactionsBarColorStrategyParams A02;
    public final Integer A03;
    public final String A04;
    public final EnumMap A05;
    public final List A06;
    public final Set A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public ReactionsBarParams(ReactionsBarColorStrategyParams reactionsBarColorStrategyParams, Integer num, String str, EnumMap enumMap, List list, Set set, int i, int i2, boolean z, boolean z2, boolean z3) {
        C18O.A1M(list, 2, str);
        C18O.A1Q(reactionsBarColorStrategyParams, 7, enumMap);
        this.A07 = set;
        this.A06 = list;
        this.A01 = i;
        this.A04 = str;
        this.A03 = num;
        this.A09 = z;
        this.A02 = reactionsBarColorStrategyParams;
        this.A0A = z2;
        this.A05 = enumMap;
        this.A00 = i2;
        this.A08 = z3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        C24750yX.A0G(parcel, 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A06);
        while (itA12.hasNext()) {
            AbstractC22356AkH.A14(parcel, itA12, i);
        }
        parcel.writeInt(this.A01);
        parcel.writeString(this.A04);
        switch (this.A03.intValue()) {
            case 1:
                str = "ACTION_DRAWER_ONLY";
                break;
            case 2:
                str = "REACTIONS_ONLY";
                break;
            case 3:
                str = "REACTIONS_AND_ACTION_BAR";
                break;
            default:
                str = "NONE";
                break;
        }
        parcel.writeString(str);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeSerializable(this.A05);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A08 ? 1 : 0);
    }
}
