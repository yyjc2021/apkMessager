package com.facebook.xapp.messaging.model.secondarydata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Arrays;
import p000X.C06A;
import p000X.C0RU;
import p000X.C27797D4s;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class ParcelableSecondaryData implements Parcelable {
    public static final ParcelableSecondaryData A01;
    public static final Parcelable.Creator CREATOR;
    public ImmutableMap A00;

    static {
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        ParcelableSecondaryData parcelableSecondaryData = new ParcelableSecondaryData();
        parcelableSecondaryData.A00 = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = parcelableSecondaryData;
        CREATOR = new C36455HTq(48);
    }

    public static int A00(Class cls, String str) {
        if (cls == null) {
            if (str == null) {
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
            }
            return str.hashCode() + 31;
        }
        if (str == null && (str = cls.getCanonicalName()) == null) {
            Preconditions.checkNotNull(str, "Unable to determine name of class. Use a dedicated string-key or make your class a top-level class.");
            throw C0RU.createAndThrow();
        }
        return str.hashCode() + 31;
    }

    public static Parcelable A01(ParcelableSecondaryData parcelableSecondaryData, Class cls, String str) {
        return (Parcelable) parcelableSecondaryData.A00.get(Integer.valueOf(A00(cls, str)));
    }

    public static C27797D4s A02(ParcelableSecondaryData parcelableSecondaryData) {
        ImmutableMap immutableMap = parcelableSecondaryData.A00;
        C27797D4s c27797D4s = new C27797D4s();
        C06A c06a = new C06A(immutableMap.size());
        c27797D4s.A00 = c06a;
        c06a.putAll(immutableMap);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27797D4s;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equal(this.A00, ((ParcelableSecondaryData) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.A00);
    }
}
