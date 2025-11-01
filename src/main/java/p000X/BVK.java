package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BVK extends C0JW implements E6U {

    /* renamed from: $t */
    public final int f1122$t;
    public final Object A00;
    public final Object A01;

    public BVK(List list) {
        this.f1122$t = 0;
        this.A00 = list;
        this.A01 = EnumC37081iu.A02;
    }

    public boolean equals(Object obj) {
        if (this.f1122$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BVK)) {
                return false;
            }
            BVK bvk = (BVK) obj;
            return bvk.f1122$t == 1 && C24750yX.areEqual(this.A00, bvk.A00) && this.A01 == bvk.A01;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BVK)) {
            return false;
        }
        BVK bvk2 = (BVK) obj;
        return bvk2.f1122$t == 0 && C24750yX.areEqual(this.A00, bvk2.A00);
    }

    public int hashCode() {
        int i = this.f1122$t;
        Object obj = this.A00;
        if (i != 0) {
            return C18N.A07(this.A01, C18N.A06(obj));
        }
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public BVK(EnumC37081iu enumC37081iu, List list) {
        this.f1122$t = 1;
        this.A00 = list;
        this.A01 = enumC37081iu;
    }
}
