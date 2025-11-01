package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0FA;
import p000X.C24750yX;
import p000X.C36C;
import p000X.C47P;
import p000X.C51T;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class NicknamesMap implements Parcelable {
    public static final ImmutableMap A02 = RegularImmutableMap.A03;
    public static final Parcelable.Creator CREATOR = new C61592qo(39);
    public ImmutableMap A00;
    public String A01;

    public NicknamesMap(Map map) {
        this.A00 = map != null ? ImmutableMap.copyOf(map) : null;
    }

    public final ImmutableMap A00(C47P c47p) {
        String str;
        C24750yX.A0G(c47p, 0);
        if (this.A00 == null && (str = this.A01) != null) {
            try {
                this.A00 = (ImmutableMap) c47p.A0N(new C36C(), str);
            } catch (IOException unused) {
            }
        }
        ImmutableMap immutableMap = this.A00;
        if (immutableMap != null) {
            return immutableMap;
        }
        ImmutableMap immutableMap2 = A02;
        C24750yX.A0D(immutableMap2);
        return immutableMap2;
    }

    public final String A01() {
        ImmutableMap immutableMap;
        if (this.A01 == null && (immutableMap = this.A00) != null && !immutableMap.isEmpty()) {
            this.A01 = C0FA.A0D(immutableMap).toString();
        }
        return this.A01;
    }

    public final String A02(C47P c47p, String str) {
        String str2;
        C24750yX.A0G(c47p, 1);
        if (this.A00 == null && (str2 = this.A01) != null) {
            try {
                this.A00 = (ImmutableMap) c47p.A0N(new C36C(), str2);
            } catch (IOException unused) {
            }
        }
        ImmutableMap immutableMap = this.A00;
        if (immutableMap == null) {
            return null;
        }
        return (String) immutableMap.get(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NicknamesMap)) {
            return false;
        }
        String str = this.A01;
        return (str != null && str.equals(((NicknamesMap) obj).A01)) || C24750yX.areEqual(this.A00, ((NicknamesMap) obj).A00);
    }

    public int hashCode() {
        String str = this.A01;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ImmutableMap immutableMap = this.A00;
        return iHashCode + (immutableMap != null ? immutableMap.hashCode() : 0);
    }

    public String toString() {
        String strA01 = A01();
        return strA01 == null ? "{}" : strA01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(AnonymousClass001.A1S(this.A01) ? 1 : 0);
        String str = this.A01;
        if (str != null) {
            parcel.writeString(str);
        }
        parcel.writeInt(this.A00 == null ? 0 : 1);
        ImmutableMap immutableMap = this.A00;
        if (immutableMap != null) {
            C51T.A0J(parcel, immutableMap);
        }
    }

    public NicknamesMap() {
    }
}
