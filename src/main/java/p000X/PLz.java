package p000X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class PLz extends RDS {
    public int A00;
    public String A01;

    @Override // p000X.InterfaceC55746Rnq
    public QOF ATx(QOF qof) {
        if (qof != null) {
            String str = this.A01;
            if (!TextUtils.isEmpty(str)) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = qof.A03.iterator();
                while (it.hasNext()) {
                    QXX qxxA0Z = AbstractC50863Ofy.A0Z(it);
                    if (qxxA0Z == null || qxxA0Z.A05 != 2) {
                        arrayListA0t.add(qxxA0Z);
                    } else {
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it2 = qxxA0Z.A0D.iterator();
                        while (it2.hasNext()) {
                            AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it2);
                            C132756Mc c132756Mc = abstractC54000QlNA0b.A03;
                            if (c132756Mc.A0b.contains(str)) {
                                int i = c132756Mc.A0Q;
                                if (i < 0 || i > this.A00) {
                                    int i2 = c132756Mc.A0D;
                                    if (i2 < 0 || i2 > this.A00) {
                                    }
                                }
                            }
                            arrayListA0t2.add(abstractC54000QlNA0b);
                        }
                        RDS.A02(qxxA0Z, arrayListA0t, arrayListA0t2);
                    }
                }
                return RDS.A00(qof, arrayListA0t);
            }
        }
        return qof;
    }
}
