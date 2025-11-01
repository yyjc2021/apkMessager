package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8po */
/* loaded from: classes5.dex */
public final class C186328po extends C0JW {

    /* renamed from: $t */
    public final int f412$t;
    public Object A00;
    public Object A01;
    public Object A02;

    @NeverInline
    public C186328po(ImmutableList immutableList, Integer num, Integer num2) {
        this.f412$t = 0;
        C24750yX.A0G(immutableList, 1);
        this.A01 = immutableList;
        this.A00 = num;
        this.A02 = num2;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C186328po) && ((C186328po) obj).f412$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        C186328po c186328po;
        Object obj4;
        Object obj5;
        switch (this.f412$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                C186328po c186328po2 = (C186328po) obj;
                if (!C24750yX.areEqual(this.A01, c186328po2.A01) || !C24750yX.areEqual(this.A00, c186328po2.A00)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = c186328po2.A02;
                return C24750yX.areEqual(obj2, obj3);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A00(1, obj)) {
                    return false;
                }
                c186328po = (C186328po) obj;
                if (!C24750yX.areEqual(this.A01, c186328po.A01)) {
                    return false;
                }
                obj4 = this.A02;
                obj5 = c186328po.A02;
                if (C24750yX.areEqual(obj4, obj5)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = c186328po.A00;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                c186328po = (C186328po) obj;
                if (!C24750yX.areEqual(this.A02, c186328po.A02)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = c186328po.A01;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!A00(3, obj)) {
                    return false;
                }
                C186328po c186328po3 = (C186328po) obj;
                if (!C24750yX.areEqual(this.A00, c186328po3.A00) || !C24750yX.areEqual(this.A02, c186328po3.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c186328po3.A01;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                if (!A00(4, obj)) {
                    return false;
                }
                C186328po c186328po4 = (C186328po) obj;
                return C24750yX.areEqual(this.A01, c186328po4.A01) && C24750yX.areEqual(this.A02, c186328po4.A02) && this.A00 == c186328po4.A00;
        }
    }

    public int hashCode() {
        int iA07;
        int iA06;
        int iA02;
        switch (this.f412$t) {
            case 0:
                iA06 = (C18N.A06(this.A01) + AnonymousClass001.A00(this.A00)) * 31;
                iA02 = AbstractC93734aB.A02(this.A02);
                return iA06 + iA02;
            case 1:
                iA07 = C18N.A07(this.A02, C18N.A06(this.A01));
                break;
            case 2:
                iA07 = C18N.A07(this.A01, AnonymousClass001.A00(this.A02) * 31);
                break;
            case 3:
                iA06 = (C18N.A06(this.A00) + AnonymousClass001.A00(this.A02)) * 31;
                iA02 = AbstractC93734aB.A02(this.A01);
                return iA06 + iA02;
            default:
                int iHashCode = this.A01.hashCode() * 31;
                Object obj = this.A02;
                iA02 = 0;
                iA06 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
                Integer num = (Integer) this.A00;
                if (num != null) {
                    iA02 = AbstractC44872L9l.A00(num);
                }
                return iA06 + iA02;
        }
        return C18N.A07(this.A00, iA07 * 31);
    }

    public String toString() {
        if (this.f412$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FriendRequestsResult(friendRequests=");
        sbA0k.append(this.A01);
        sbA0k.append(AnonymousClass000.A00(157));
        sbA0k.append(this.A00);
        sbA0k.append(", unseenCount=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    @NeverInline
    public C186328po(InterfaceC161547hI interfaceC161547hI, C5O9 c5o9, C112255Nq c112255Nq) {
        this.f412$t = 3;
        this.A00 = c112255Nq;
        this.A02 = c5o9;
        this.A01 = interfaceC161547hI;
    }

    @NeverInline
    public C186328po(CharSequence charSequence, Integer num) {
        this.f412$t = 4;
        this.A01 = charSequence;
        this.A02 = null;
        this.A00 = num;
    }

    @NeverInline
    public C186328po(int i, Object obj, Object obj2, Object obj3) {
        this.f412$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186328po(CharSequence charSequence, Integer num, int i) {
        this(charSequence, (i & 4) != 0 ? null : num);
        this.f412$t = 4;
    }
}
