package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes11.dex */
public final class SHZ extends C0JW {

    /* renamed from: $t */
    public final int f3321$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SHZ(int i) {
        this(null, 2);
        this.f3321$t = i;
        this.f3321$t = 2;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f3321$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof SHZ)) {
            return false;
        }
        SHZ shz = (SHZ) obj;
        return shz.f3321$t == i && C24750yX.areEqual(this.A00, shz.A00);
    }

    public int hashCode() {
        Object obj;
        switch (this.f3321$t) {
            case 0:
            case 1:
                obj = this.A00;
                break;
            case 2:
                obj = this.A00;
                if (obj == null) {
                    return 0;
                }
                break;
            default:
                return super.hashCode();
        }
        return obj.hashCode();
    }

    public SHZ(ImmutableList immutableList, int i) {
        EnumC37081iu enumC37081iu;
        this.f3321$t = i;
        switch (i) {
            case 0:
                C24750yX.A0G(immutableList, 1);
                this.A00 = immutableList;
                enumC37081iu = EnumC37081iu.A04;
                break;
            case 1:
                C24750yX.A0G(immutableList, 1);
            default:
                this.A00 = immutableList;
                enumC37081iu = EnumC37081iu.A05;
                break;
        }
        this.A01 = enumC37081iu;
    }
}
