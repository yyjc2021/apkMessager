package com.facebook.fbservice.results;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC18370m8;
import p000X.AbstractC29301Ir;
import p000X.C0RU;
import p000X.C51T;
import p000X.C61592qo;
import p000X.C62682sc;
import p000X.EnumC37111iy;
import p000X.InterfaceC18010lT;

/* loaded from: classes2.dex */
public final class DataFetchDisposition implements Parcelable {
    public static final DataFetchDisposition A09;
    public static final DataFetchDisposition A0A;
    public static final DataFetchDisposition A0B;
    public static final DataFetchDisposition A0C;
    public static final DataFetchDisposition A0D;
    public static final DataFetchDisposition A0E;
    public static final DataFetchDisposition A0F;
    public static final DataFetchDisposition A0G;
    public static final DataFetchDisposition A0H;
    public static final DataFetchDisposition A0I = new DataFetchDisposition();
    public static final Parcelable.Creator CREATOR;
    public final int A00;
    public final TriState A01;
    public final TriState A02;
    public final TriState A03;
    public final TriState A04;
    public final TriState A05;
    public final TriState A06;
    public final EnumC37111iy A07;
    public final boolean A08;

    static {
        TriState triState = TriState.UNSET;
        EnumC37111iy enumC37111iy = EnumC37111iy.SERVER;
        TriState triState2 = TriState.YES;
        TriState triState3 = TriState.NO;
        A0H = new DataFetchDisposition(triState, triState2, triState, triState3, triState, triState3, enumC37111iy, 2);
        EnumC37111iy enumC37111iy2 = EnumC37111iy.IN_MEMORY_CACHE;
        A0D = new DataFetchDisposition(triState, triState3, triState, triState3, triState, triState3, enumC37111iy2, 0);
        A0C = new DataFetchDisposition(triState, triState3, triState, triState2, triState, triState3, enumC37111iy2, 0);
        EnumC37111iy enumC37111iy3 = EnumC37111iy.LOCAL_DISK_CACHE;
        A0F = new DataFetchDisposition(triState, triState3, triState, triState3, triState, triState3, enumC37111iy3, 1);
        A0G = new DataFetchDisposition(triState, triState3, triState2, triState3, triState, triState3, enumC37111iy3, 1);
        A0E = new DataFetchDisposition(triState, triState3, triState, triState2, triState, triState3, enumC37111iy3, 1);
        EnumC37111iy enumC37111iy4 = EnumC37111iy.LOCAL_UNSPECIFIED_CACHE;
        A0B = new DataFetchDisposition(triState, triState3, triState, triState3, triState, triState3, enumC37111iy4, 1);
        new DataFetchDisposition(triState, triState3, triState, triState2, triState, triState3, enumC37111iy4, 1);
        A09 = new DataFetchDisposition(triState2, triState3, triState, triState2, triState, triState3, enumC37111iy4, 1);
        A0A = new DataFetchDisposition(triState, triState3, triState2, triState, triState, triState3, enumC37111iy4, 1);
        new DataFetchDisposition(triState, triState2, triState, triState3, triState, triState3, EnumC37111iy.SMS, 1);
        CREATOR = new C61592qo(8);
    }

    public DataFetchDisposition(Parcel parcel) {
        this.A08 = C51T.A0L(parcel);
        this.A07 = (EnumC37111iy) parcel.readSerializable();
        this.A02 = (TriState) parcel.readSerializable();
        this.A04 = (TriState) parcel.readSerializable();
        this.A03 = (TriState) parcel.readSerializable();
        this.A01 = (TriState) parcel.readSerializable();
        this.A05 = (TriState) parcel.readSerializable();
        this.A06 = (TriState) parcel.readSerializable();
        this.A00 = parcel.readInt();
    }

    public DataFetchDisposition(TriState triState, TriState triState2, TriState triState3, TriState triState4, TriState triState5, TriState triState6, EnumC37111iy enumC37111iy, int i) {
        this.A08 = true;
        if (enumC37111iy != null) {
            this.A07 = enumC37111iy;
            if (triState2 != null) {
                this.A02 = triState2;
                if (triState4 != null) {
                    this.A04 = triState4;
                    if (triState3 != null) {
                        this.A03 = triState3;
                        if (triState != null) {
                            this.A01 = triState;
                            if (triState5 != null) {
                                this.A05 = triState5;
                                if (triState6 != null) {
                                    this.A06 = triState6;
                                    this.A00 = i;
                                    return;
                                }
                                Preconditions.checkNotNull(triState6);
                            } else {
                                Preconditions.checkNotNull(triState5);
                            }
                        } else {
                            Preconditions.checkNotNull(triState);
                        }
                    } else {
                        Preconditions.checkNotNull(triState3);
                    }
                } else {
                    Preconditions.checkNotNull(triState4);
                }
            } else {
                Preconditions.checkNotNull(triState2);
            }
        } else {
            Preconditions.checkNotNull(enumC37111iy);
        }
        throw C0RU.createAndThrow();
    }

    public static DataFetchDisposition A00(List list) {
        if (!list.isEmpty()) {
            if (list.size() == 1) {
                return (DataFetchDisposition) list.get(0);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (it.next() != A0I) {
                    EnumC37111iy enumC37111iy = EnumC37111iy.COMPOSED;
                    TriState triStateA00 = AbstractC18370m8.A00(AbstractC18370m8.A00, TriState.NO, AbstractC29301Ir.A04(new C62682sc(2), list));
                    List listA04 = AbstractC29301Ir.A04(new C62682sc(3), list);
                    InterfaceC18010lT interfaceC18010lT = AbstractC18370m8.A01;
                    TriState triState = TriState.YES;
                    TriState triStateA002 = AbstractC18370m8.A00(interfaceC18010lT, triState, listA04);
                    TriState triStateA003 = AbstractC18370m8.A00(interfaceC18010lT, triState, AbstractC29301Ir.A04(new C62682sc(4), list));
                    TriState triStateA004 = AbstractC18370m8.A00(interfaceC18010lT, triState, AbstractC29301Ir.A04(new C62682sc(5), list));
                    TriState triStateA005 = AbstractC18370m8.A00(interfaceC18010lT, triState, AbstractC29301Ir.A04(new C62682sc(6), list));
                    TriState triStateA006 = AbstractC18370m8.A00(interfaceC18010lT, triState, AbstractC29301Ir.A04(new C62682sc(7), list));
                    int i = ((DataFetchDisposition) list.get(0)).A00;
                    for (int i2 = 1; i2 < list.size(); i2++) {
                        int i3 = ((DataFetchDisposition) list.get(i2)).A00;
                        if (i < i3) {
                            i = i3;
                        }
                    }
                    return new DataFetchDisposition(triStateA004, triStateA00, triStateA003, triStateA002, triStateA005, triStateA006, enumC37111iy, i);
                }
            }
        }
        return A0I;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("dataSource", this.A07);
        stringHelper.add("fromAuthoritativeData", this.A02);
        stringHelper.add("isStaleData", this.A04);
        stringHelper.add("isIncompleteData", this.A03);
        stringHelper.add("fellbackToCachedDataAfterFailedToHitServer", this.A01);
        stringHelper.add("needsInitialFetch", this.A05);
        stringHelper.add("wasFetchSynchronous", this.A06);
        stringHelper.add("performanceCategory", this.A00);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeSerializable(this.A07);
        parcel.writeSerializable(this.A02);
        parcel.writeSerializable(this.A04);
        parcel.writeSerializable(this.A03);
        parcel.writeSerializable(this.A01);
        parcel.writeSerializable(this.A05);
        parcel.writeSerializable(this.A06);
        parcel.writeInt(this.A00);
    }

    public DataFetchDisposition() {
        this.A08 = false;
        this.A07 = null;
        TriState triState = TriState.UNSET;
        this.A02 = triState;
        this.A04 = triState;
        this.A03 = triState;
        this.A01 = triState;
        this.A05 = triState;
        this.A06 = triState;
        this.A00 = -1;
    }
}
