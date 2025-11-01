package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.2qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61652qu extends C0JW {

    /* renamed from: $t */
    public final int f96$t = 0;
    public final Object A00;
    public final String A01;

    public C61652qu(ImmutableList immutableList, String str) {
        C24750yX.A0G(immutableList, 2);
        this.A01 = str;
        this.A00 = immutableList;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f96$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C61652qu)) {
            return false;
        }
        C61652qu c61652qu = (C61652qu) obj;
        return c61652qu.f96$t == i && C24750yX.areEqual(this.A01, c61652qu.A01) && C24750yX.areEqual(this.A00, c61652qu.A00);
    }

    public int hashCode() {
        int iHashCode;
        Object obj;
        int iHashCode2;
        int i = this.f96$t;
        String str = this.A01;
        if (i != 0) {
            iHashCode = str.hashCode() * 31;
            obj = this.A00;
            if (obj == null) {
                iHashCode2 = 0;
            }
            return iHashCode + iHashCode2;
        }
        iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        obj = this.A00;
        iHashCode2 = obj.hashCode();
        return iHashCode + iHashCode2;
    }

    public C61652qu(String str, Long l) {
        this.A01 = str;
        this.A00 = l;
    }
}
