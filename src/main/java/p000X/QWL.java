package p000X;

import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QWL {
    public Map A00;
    public static final QSt A02 = QSt.A00();
    public static final QSt A03 = QSt.A00();
    public static final QSt A01 = QSt.A00();

    public QWL(QMV qmv) {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A00 = mapA0w;
        mapA0w.putAll(qmv.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
