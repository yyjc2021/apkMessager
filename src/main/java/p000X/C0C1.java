package p000X;

/* renamed from: X.0C1, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0C1 {
    public static Integer A01(int i) {
        if (i == 0) {
            return C0RG.A00;
        }
        if (i == 1) {
            return C0RG.A01;
        }
        if (i == 2) {
            return C0RG.A0C;
        }
        throw AbstractC10760Rg.A03("Unknown QOS level ", i);
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 0;
        }
    }
}
