package p000X;

/* renamed from: X.OxY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51679OxY extends R5S implements L6K {
    public int A00;
    public C8F9 A01;

    public static boolean A08(AbstractC51679OxY abstractC51679OxY) {
        QYE qyeA0B = abstractC51679OxY.A0B();
        return qyeA0B != null && AbstractC50864Ofz.A1a(QYE.A0k, qyeA0B);
    }

    public QYE A0B() {
        InterfaceC56033Ruf interfaceC56033Ruf = ((C51678OxX) this).A0i;
        if (interfaceC56033Ruf == null || !interfaceC56033Ruf.isConnected()) {
            return null;
        }
        try {
            return interfaceC56033Ruf.Ae1();
        } catch (C55179Rbs unused) {
            return null;
        }
    }
}
