package p000X;

/* renamed from: X.09c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C070309c {
    public static final Integer A01 = C0RG.A0C;
    public Integer A00 = A01;

    public static C070309c A00(long j) {
        Integer num;
        int i = (int) j;
        try {
            if (i == 0) {
                num = C0RG.A00;
            } else if (i == 1) {
                num = C0RG.A01;
            } else if (i == 2) {
                num = C0RG.A0C;
            } else {
                if (i != 3) {
                    throw AbstractC10760Rg.A03("Unknown value ", i);
                }
                num = C0RG.A0N;
            }
            C070309c c070309c = new C070309c();
            c070309c.A00 = num;
            return c070309c;
        } catch (IllegalArgumentException unused) {
            Integer num2 = A01;
            C070309c c070309c2 = new C070309c();
            c070309c2.A00 = num2;
            return c070309c2;
        }
    }
}
