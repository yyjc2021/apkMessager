package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.8pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186398pv extends C0JW {

    /* renamed from: $t */
    public final int f419$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186398pv(int i) {
        this((List) null, 3);
        this.f419$t = i;
        if (i != 0) {
        } else {
            this.f419$t = 0;
            this((String) null, (byte[]) null);
        }
    }

    public boolean equals(Object obj) {
        switch (this.f419$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                    return false;
                }
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.pushlite.common.NotifContent");
                C186398pv c186398pv = (C186398pv) obj;
                if (!C24750yX.areEqual(this.A01, c186398pv.A01)) {
                    return false;
                }
                byte[] bArr = (byte[]) this.A00;
                Object obj2 = c186398pv.A00;
                if (bArr == null) {
                    return obj2 == null;
                }
                byte[] bArr2 = (byte[]) obj2;
                if (bArr2 != null) {
                    return Arrays.equals(bArr, bArr2);
                }
                return false;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C186398pv) {
                    C186398pv c186398pv2 = (C186398pv) obj;
                    if (c186398pv2.f419$t == 1 && C24750yX.areEqual(this.A00, c186398pv2.A00) && C24750yX.areEqual(this.A01, c186398pv2.A01)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iHashCode;
        int iA06;
        switch (this.f419$t) {
            case 0:
                iHashCode = 0;
                iA06 = C18P.A06(this.A01) * 31;
                byte[] bArr = (byte[]) this.A00;
                if (bArr != null) {
                    iHashCode = Arrays.hashCode(bArr);
                    break;
                }
                break;
            case 1:
                iHashCode = C18N.A06(this.A00);
                iA06 = C18P.A05(this.A01);
                break;
            default:
                return super.hashCode();
        }
        return iA06 + iHashCode;
    }

    public C186398pv(String str, byte[] bArr) {
        this.f419$t = 0;
        this.A01 = str;
        this.A00 = bArr;
    }

    public C186398pv(String str, List list) {
        this.f419$t = 1;
        C24750yX.A0G(list, 1);
        this.A00 = list;
        this.A01 = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186398pv(List list, int i) {
        this((String) null, (i & 1) != 0 ? C17700kr.A00 : list);
        this.f419$t = 1;
    }
}
