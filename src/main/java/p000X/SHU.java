package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class SHU extends C0JW {

    /* renamed from: $t */
    public final int f3320$t;
    public final int A00;
    public final Object A01;

    public SHU(List list, int i) {
        this.f3320$t = i;
        C24750yX.A0G(list, 1);
        this.A01 = list;
        this.A00 = list.size();
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f3320$t != 0) {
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
        if (!(obj instanceof SHU)) {
            return false;
        }
        SHU shu = (SHU) obj;
        return shu.f3320$t == i && C24750yX.areEqual(this.A01, shu.A01);
    }

    public int hashCode() {
        return this.A01.hashCode();
    }
}
