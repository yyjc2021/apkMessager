package p000X;

import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QMV {
    public Map A00;

    public QMV(String str) {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A00 = mapA0w;
        mapA0w.put(QWL.A02, str);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(QSt qSt, Object obj) {
        this.A00.put(qSt, obj);
    }
}
