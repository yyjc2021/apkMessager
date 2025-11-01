package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QYJ {
    public QRP A00;

    public static QYJ A00(int length) {
        QRP qrpA00 = QRP.A00(NBE.A00(length));
        QYJ qyj = new QYJ();
        qyj.A00 = qrpA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qyj;
    }

    public static QYJ A01(byte[] bArr) {
        QRP qrpA00 = QRP.A00(bArr);
        QYJ qyj = new QYJ();
        qyj.A00 = qrpA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qyj;
    }

    public byte[] A02() {
        return this.A00.A01();
    }
}
