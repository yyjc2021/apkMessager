package p000X;

/* loaded from: classes10.dex */
public final class QPv {
    public R7P A00;
    public C53995QlD A01;
    public InterfaceC56033Ruf A02;
    public InterfaceC56020RuQ A03;
    public String A04;
    public boolean A05;

    public static boolean A00(QPv qPv) {
        R7P r7p = qPv.A00;
        return r7p.A06 && r7p.A05 && r7p.A01.isConnected();
    }

    public QYE A01() {
        QYE qyeAe1 = null;
        if (!A00(this)) {
            return null;
        }
        try {
            qyeAe1 = this.A02.Ae1();
            return qyeAe1;
        } catch (C55179Rbs unused) {
            return qyeAe1;
        }
    }

    public void A02(QQJ qqj, C52802Ptd c52802Ptd) {
        if (!A00(this)) {
            QQJ.A02(qqj);
            return;
        }
        try {
            this.A02.BkU(qqj, c52802Ptd);
        } catch (C55179Rbs unused) {
            QQJ.A02(qqj);
        }
    }
}
