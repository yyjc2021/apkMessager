package p000X;

/* renamed from: X.THq */
/* loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC58469THq {
    public static float A00(UAA uaa, long j) {
        float fA03;
        if (C58567TSv.A01(j) != 4294967296L) {
            throw AnonymousClass001.A0P("Only Sp can convert to Px");
        }
        QYD qyd = QYD.A00;
        if (uaa.ApI() >= 1.03f) {
            U9I u9iA00 = qyd.A00(uaa.ApI());
            fA03 = AbstractC56224RyX.A03(j);
            if (u9iA00 != null) {
                return u9iA00.AIU(fA03);
            }
        } else {
            fA03 = AbstractC56224RyX.A03(j);
        }
        return fA03 * uaa.ApI();
    }

    public static long A01(UAA uaa, float f) {
        U9I u9iA00;
        return AbstractC58470THr.A00((uaa.ApI() < 1.03f || (u9iA00 = QYD.A00.A00(uaa.ApI())) == null) ? f / uaa.ApI() : u9iA00.AIQ(f), 4294967296L);
    }
}
