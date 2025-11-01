package com.facebook.xapp.messaging.threadview.theme.custom.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C186168pY;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;

/* loaded from: classes5.dex */
public final class ThreadThemePayloadMap implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(35);
    public final ImmutableMap A00;

    public ThreadThemePayloadMap(Parcel parcel) {
        ImmutableMap immutableMapCopyOf;
        ClassLoader classLoader = getClass().getClassLoader();
        if (parcel.readInt() == 0) {
            immutableMapCopyOf = null;
        } else {
            HashMap mapA0w = AnonymousClass001.A0w();
            int i = parcel.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                mapA0w.put(parcel.readString(), parcel.readParcelable(classLoader));
            }
            immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
        }
        this.A00 = immutableMapCopyOf;
    }

    public ThreadThemePayloadMap(ImmutableMap immutableMap) {
        this.A00 = immutableMap;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ThreadThemePayloadMap) && C24750yX.areEqual(this.A00, ((ThreadThemePayloadMap) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadThemePayloadMap{map=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableMap immutableMap = this.A00;
        if (immutableMap == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(immutableMap.size());
        C4GG it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            parcel.writeString(AnonymousClass001.A0j(entryA13));
            parcel.writeParcelable((Parcelable) entryA13.getValue(), i);
        }
    }
}
