package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class S1V extends C0JW implements U9T {

    /* renamed from: $t */
    public final int f3308$t;
    public final Object A00;
    public final Object A01;

    public S1V(List list) {
        this.f3308$t = 0;
        this.A00 = list;
        this.A01 = EnumC37081iu.A02;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof S1V) && ((S1V) obj).f3308$t == i;
    }

    @Override // p000X.U9T
    public List AiS() {
        return (List) this.A00;
    }

    @Override // p000X.U9T
    public EnumC37081iu Awe() {
        return (EnumC37081iu) this.A01;
    }

    public boolean equals(Object obj) {
        if (this.f3308$t == 0) {
            if (this != obj) {
                return A00(0, obj) && C24750yX.areEqual(this.A00, ((S1V) obj).A00);
            }
            return true;
        }
        if (this == obj) {
            return true;
        }
        if (!A00(1, obj)) {
            return false;
        }
        S1V s1v = (S1V) obj;
        return C24750yX.areEqual(this.A00, s1v.A00) && this.A01 == s1v.A01;
    }

    public int hashCode() {
        int i = this.f3308$t;
        Object obj = this.A00;
        if (i == 0) {
            return obj.hashCode();
        }
        return C18N.A07(this.A01, C18N.A06(obj));
    }

    public S1V(EnumC37081iu enumC37081iu, List list) {
        this.f3308$t = 1;
        this.A00 = list;
        this.A01 = enumC37081iu;
    }
}
