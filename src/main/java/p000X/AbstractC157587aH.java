package p000X;

/* renamed from: X.7aH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157587aH {
    public static final C139376fn A00(Object obj) {
        if (obj instanceof R49) {
            return ((R49) obj).A05;
        }
        if (obj instanceof C51122OkS) {
            return ((C51122OkS) obj).A03;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C7YP A01(AbstractC54000QlN abstractC54000QlN, int i) {
        Integer num;
        int i2 = 0;
        if (abstractC54000QlN == null) {
            num = C0RG.A00;
        } else {
            C53607QRo c53607QRoA04 = abstractC54000QlN.A04();
            int i3 = (int) ((c53607QRoA04 == null ? 0L : c53607QRoA04.A02 + c53607QRoA04.A01) + ((long) (((abstractC54000QlN.A03.A05 / 8.0d) * i) / 1000.0d)));
            if (i3 != 0) {
                if (!(abstractC54000QlN instanceof PM7) || (i2 = (int) ((PM7) abstractC54000QlN).A02) >= i3) {
                    return new C7YP(C0RG.A0C, i3);
                }
                num = C0RG.A01;
            }
        }
        return new C7YP(num, i2);
    }
}
