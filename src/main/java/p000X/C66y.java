package p000X;

/* renamed from: X.66y, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C66y {
    public static final boolean A00(Integer num) {
        int iA00 = C66z.A00(C0RG.A0j);
        if (num != null && iA00 == num.intValue()) {
            return true;
        }
        int iA002 = C66z.A00(C0RG.A0Y);
        if (num != null && iA002 == num.intValue()) {
            return true;
        }
        int iA003 = C66z.A00(C0RG.A0N);
        if (num == null || iA003 != num.intValue()) {
            return num != null && C66z.A00(C0RG.A0u) == num.intValue();
        }
        return true;
    }
}
