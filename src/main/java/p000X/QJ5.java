package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: classes10.dex */
public final class QJ5 {
    public int A00;
    public QSX A01;
    public final List A02 = AnonymousClass001.A0t();

    public QJ5(PfR pfR, C54044Qmv c54044Qmv, QSX qsx) {
        List<C53906QiN> listA14 = AbstractC50863Ofy.A14(pfR, c54044Qmv.A00);
        if (listA14 != null) {
            for (C53906QiN c53906QiN : listA14) {
                if (c53906QiN.A01.A06()) {
                    this.A02.add(c53906QiN.A00);
                }
            }
        }
        C0VB.A02(this.A02, new RX9((Function2) C55371Rgk.A00, 8));
        this.A01 = qsx;
    }
}
