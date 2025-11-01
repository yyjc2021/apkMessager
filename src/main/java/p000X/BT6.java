package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes6.dex */
public final class BT6 extends C0JW {

    /* renamed from: $t */
    public final int f1101$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT6(int i) {
        this();
        this.f1101$t = i;
    }

    public boolean equals(Object obj) {
        BT6 bt6;
        Object obj2;
        Object obj3;
        switch (this.f1101$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT6)) {
                    return false;
                }
                bt6 = (BT6) obj;
                if (bt6.f1101$t != 0 || !C24750yX.areEqual(this.A01, bt6.A01) || this.A00 != bt6.A00) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = bt6.A02;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT6)) {
                    return false;
                }
                BT6 bt62 = (BT6) obj;
                return bt62.f1101$t == 1 && C24750yX.areEqual(this.A02, bt62.A02) && this.A03 == bt62.A03 && C24750yX.areEqual(this.A01, bt62.A01) && C24750yX.areEqual(this.A00, bt62.A00);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT6)) {
                    return false;
                }
                bt6 = (BT6) obj;
                if (bt6.f1101$t != 2 || !C24750yX.areEqual(this.A01, bt6.A01) || !C24750yX.areEqual(this.A02, bt6.A02)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = bt6.A00;
                break;
            default:
                return super.equals(obj);
        }
        return C24750yX.areEqual(obj2, obj3) && this.A03 == bt6.A03;
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        int iA06;
        Object obj;
        switch (this.f1101$t) {
            case 0:
                iA06 = AnonymousClass002.A03(this.A00, C18N.A06(this.A01));
                obj = this.A02;
                int iHashCode2 = obj == null ? 0 : obj.hashCode();
                iA03 = (iA06 + iHashCode2) * 31;
                iHashCode = AbstractC56782gY.A02(this.A03);
                return iA03 + iHashCode;
            case 1:
                iA03 = AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AnonymousClass001.A00(this.A02) * 31, this.A03));
                iHashCode = this.A00.hashCode();
                return iA03 + iHashCode;
            case 2:
                iA06 = (C18N.A06(this.A01) + AnonymousClass001.A00(this.A02)) * 31;
                obj = this.A00;
                iA03 = (iA06 + iHashCode2) * 31;
                iHashCode = AbstractC56782gY.A02(this.A03);
                return iA03 + iHashCode;
            default:
                return super.hashCode();
        }
    }

    @NeverInline
    public BT6(ThreadKey threadKey, User user, List list, boolean z) {
        this.f1101$t = 2;
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A02 = user;
        this.A00 = list;
        this.A03 = z;
    }

    public BT6(EnumC34121dP enumC34121dP, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, boolean z) {
        this.f1101$t = 0;
        this.A01 = htz;
        this.A00 = enumC34121dP;
        this.A02 = interfaceC44543KyP;
        this.A03 = z;
    }

    public BT6(BTS bts, List list, List list2, boolean z) {
        this.f1101$t = 1;
        this.A02 = bts;
        this.A03 = z;
        this.A01 = list;
        this.A00 = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BT6() {
        this.f1101$t = 1;
        C17700kr c17700kr = C17700kr.A00;
        this((BTS) null, (List) c17700kr, (List) c17700kr, true);
    }
}
