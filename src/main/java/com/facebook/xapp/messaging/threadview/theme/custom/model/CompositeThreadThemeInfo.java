package com.facebook.xapp.messaging.threadview.theme.custom.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C56742gS;
import p000X.C56762gV;
import p000X.C61592qo;
import p000X.InterfaceC56722gQ;
import p000X.InterfaceC56752gU;

/* loaded from: classes2.dex */
public final class CompositeThreadThemeInfo implements Parcelable, InterfaceC56722gQ {
    public static volatile ThreadThemeInfo A04;
    public static final Parcelable.Creator CREATOR = new C61592qo(94);
    public final ThreadThemeInfo A00;
    public final ImmutableMap A01;
    public final ThreadThemeInfo A02;
    public final Set A03;

    public CompositeThreadThemeInfo(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (ThreadThemeInfo) parcel.readParcelable(classLoaderA0Q);
        }
        this.A02 = parcel.readInt() != 0 ? (ThreadThemeInfo) parcel.readParcelable(classLoaderA0Q) : null;
        HashMap mapA0w = AnonymousClass001.A0w();
        int i = parcel.readInt();
        int iA02 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            mapA0w.put(parcel.readString(), parcel.readParcelable(classLoaderA0Q));
        }
        this.A01 = ImmutableMap.copyOf((Map) mapA0w);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i3 = parcel.readInt();
        while (iA02 < i3) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A03 = Collections.unmodifiableSet(hashSetA0x);
    }

    public ThreadThemeInfo A00() {
        if (this.A03.contains("normalTheme")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    C56762gV c56762gV = InterfaceC56752gU.A00;
                    A04 = C56762gV.A00;
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CompositeThreadThemeInfo) {
                CompositeThreadThemeInfo compositeThreadThemeInfo = (CompositeThreadThemeInfo) obj;
                if (!C24750yX.areEqual(this.A00, compositeThreadThemeInfo.A00) || !C24750yX.areEqual(A00(), compositeThreadThemeInfo.A00()) || !C24750yX.areEqual(this.A01, compositeThreadThemeInfo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(A00(), C2N6.A04(this.A00, 1)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CompositeThreadThemeInfo{darkTheme=");
        sbA0k.append(this.A00);
        sbA0k.append(", normalTheme=");
        sbA0k.append(A00());
        sbA0k.append(", themeVariantMap=");
        sbA0k.append(this.A01);
        return C18O.A0n(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A02, i);
        ImmutableMap immutableMap = this.A01;
        parcel.writeInt(immutableMap.size());
        C4GG it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            parcel.writeString(AnonymousClass001.A0j(entryA13));
            parcel.writeParcelable((Parcelable) entryA13.getValue(), i);
        }
        Set set = this.A03;
        parcel.writeInt(set.size());
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            C18O.A0z(parcel, it2);
        }
    }

    public CompositeThreadThemeInfo(C56742gS c56742gS) {
        this.A00 = c56742gS.A00;
        this.A02 = c56742gS.A01;
        ImmutableMap immutableMap = c56742gS.A02;
        if (immutableMap != null) {
            this.A01 = immutableMap;
            this.A03 = Collections.unmodifiableSet(c56742gS.A03);
        } else {
            C2N6.A07(immutableMap, "themeVariantMap");
            throw C0RU.createAndThrow();
        }
    }
}
