package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* loaded from: classes6.dex */
public final class BT8 extends C0JW {

    /* renamed from: $t */
    public final int f1102$t;
    public final int A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT8(int i) {
        this((BTD) null, (String) null, 0);
        this.f1102$t = i;
        this.f1102$t = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean z;
        switch (this.f1102$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT8)) {
                    return false;
                }
                BT8 bt8 = (BT8) obj;
                return bt8.f1102$t == 0 && C24750yX.areEqual(this.A02, bt8.A02) && this.A00 == bt8.A00 && C24750yX.areEqual(this.A01, bt8.A01);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT8)) {
                    return false;
                }
                BT8 bt82 = (BT8) obj;
                return bt82.f1102$t == 1 && C24750yX.areEqual(this.A01, bt82.A01) && C24750yX.areEqual(this.A02, bt82.A02) && this.A00 == bt82.A00;
            case 2:
                if (obj instanceof BT8) {
                    z = ((BT8) obj).f1102$t == 2;
                }
                return z && this.A00 == ((BT8) obj).A00;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA03;
        int iA00;
        switch (this.f1102$t) {
            case 0:
                iA03 = (AbstractC93734aB.A03(this.A02) + this.A00) * 31;
                iA00 = AnonymousClass001.A00(this.A01);
                break;
            case 1:
                iA03 = ((AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A04(this.A02)) * 31;
                iA00 = this.A00;
                break;
            default:
                return super.hashCode();
        }
        return iA03 + iA00;
    }

    public String toString() {
        StringBuilder sbA0k;
        char c;
        switch (this.f1102$t) {
            case 0:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("{domain: ");
                sbA0k.append(this.A02);
                sbA0k.append(", code: ");
                sbA0k.append(this.A00);
                sbA0k.append(", userInfo: ");
                sbA0k.append(this.A01);
                c = '}';
                break;
            case 1:
            default:
                return super.toString();
            case 2:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("ACDCReason(resultCode=");
                sbA0k.append(this.A00);
                sbA0k.append(", resultMessage=");
                sbA0k.append(this.A02);
                sbA0k.append(", type=");
                sbA0k.append(AbstractC40528JHv.A00((Integer) this.A01));
                c = ')';
                break;
        }
        return AnonymousClass001.A0g(sbA0k, c);
    }

    @NeverInline
    public BT8(Integer num, String str, int i) {
        this.f1102$t = 2;
        C24750yX.A0G(str, 2);
        this.A00 = i;
        this.A02 = str;
        this.A01 = num;
    }

    public BT8(int i, String str, Map map) {
        this.f1102$t = 0;
        this.A02 = str;
        this.A00 = i;
        this.A01 = map;
    }

    public BT8(BTD btd, String str, int i) {
        this.f1102$t = 1;
        this.A01 = btd;
        this.A02 = str;
        this.A00 = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT8() {
        this((BTD) null, (String) null, 0);
        this.f1102$t = 1;
    }
}
