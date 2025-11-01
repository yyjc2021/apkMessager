package p000X;

import android.content.Context;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QSi {
    public static RBS A00(Context context) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Q8V q8v = QYP.A08;
        C54553RAo c54553RAo = new C54553RAo(context, AbstractC53315QBw.A00, false);
        C24750yX.A0G(q8v, 0);
        mapA0w.put(q8v, c54553RAo);
        Q8V q8v2 = QYP.A0A;
        RBB rbb = new RBB(context, new QXN(null, null, null, false), false);
        C24750yX.A0G(q8v2, 0);
        mapA0w.put(q8v2, rbb);
        QYP qyp = new QYP(mapA0w);
        RBS rbs = new RBS();
        rbs.A00 = qyp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rbs;
    }

    public static RBS A01(Context context, QXN qxn, InterfaceC55917RsL interfaceC55917RsL) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Q8V q8v = QYP.A07;
        Integer num = qxn.A06;
        C24750yX.A0G(q8v, 0);
        mapA0w.put(q8v, num);
        Q8V q8v2 = QYP.A08;
        C54553RAo c54553RAo = new C54553RAo(context, AbstractC53315QBw.A00, false);
        C24750yX.A0G(q8v2, 0);
        mapA0w.put(q8v2, c54553RAo);
        Q8V q8v3 = QYP.A0F;
        C24750yX.A0G(q8v3, 0);
        mapA0w.put(q8v3, false);
        Q8V q8v4 = QYP.A0D;
        Boolean bool = qxn.A04;
        C24750yX.A0G(q8v4, 0);
        mapA0w.put(q8v4, bool);
        Q8V q8v5 = QYP.A0C;
        Boolean bool2 = qxn.A03;
        C24750yX.A0G(q8v5, 0);
        mapA0w.put(q8v5, bool2);
        Q8V q8v6 = QYP.A0A;
        C24750yX.A0G(q8v6, 0);
        mapA0w.put(q8v6, interfaceC55917RsL);
        Q8V q8v7 = QYP.A06;
        Integer num2 = qxn.A05;
        C24750yX.A0G(q8v7, 0);
        mapA0w.put(q8v7, num2);
        Q8V q8v8 = QYP.A09;
        C24750yX.A0G(q8v8, 0);
        mapA0w.put(q8v8, null);
        Q8V q8v9 = QYP.A02;
        C24750yX.A0G(q8v9, 0);
        mapA0w.put(q8v9, null);
        Q8V q8v10 = QYP.A03;
        C24750yX.A0G(q8v10, 0);
        mapA0w.put(q8v10, false);
        QYP qyp = new QYP(mapA0w);
        RBS rbs = new RBS();
        rbs.A00 = qyp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rbs;
    }
}
