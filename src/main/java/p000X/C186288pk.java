package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.8pk */
/* loaded from: classes5.dex */
public final class C186288pk extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f408$t;
    public final Object A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186288pk(int i) {
        this(C17700kr.A00, 4);
        this.f408$t = i;
        this.f408$t = 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x004d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f408$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (obj instanceof C186288pk) {
                    return false;
                }
                C186288pk c186288pk = (C186288pk) obj;
                return c186288pk.f408$t == i && C24750yX.areEqual(this.A00, c186288pk.A00);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (obj instanceof C186288pk) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (obj instanceof C186288pk) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (obj instanceof C186288pk) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                if (obj instanceof C186288pk) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                if (obj instanceof C186288pk) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i2 = 6;
                if (obj instanceof C186288pk) {
                    return false;
                }
                C186288pk c186288pk2 = (C186288pk) obj;
                return c186288pk2.f408$t == i2 && this.A00 == c186288pk2.A00;
            case 7:
                if (this == obj) {
                    return true;
                }
                i2 = 7;
                if (obj instanceof C186288pk) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f408$t) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
                return this.A00.hashCode();
            case 6:
                return (-689996062) + ((Number) this.A00).intValue();
            default:
                return super.hashCode();
        }
    }

    public C186288pk(EnumC188648up enumC188648up) {
        this.f408$t = 7;
        this.A00 = enumC188648up;
    }

    @NeverInline
    public C186288pk(List list, int i) {
        this.f408$t = i;
        this.A00 = list;
        if (i == 0 && list.isEmpty()) {
            throw AbstractC93744aC.A0V();
        }
    }

    @NeverInline
    public C186288pk(CharSequence charSequence, int i) {
        this.f408$t = i;
        C24750yX.A0G(charSequence, 1);
        this.A00 = charSequence;
    }

    @NeverInline
    public C186288pk(Integer num) {
        this.f408$t = 6;
        C24750yX.A0G(num, 1);
        this.A00 = num;
    }

    @NeverInline
    public C186288pk(C142646ln c142646ln) {
        this.f408$t = 3;
        this.A00 = c142646ln;
    }
}
