package p000X;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.CZq */
/* loaded from: classes6.dex */
public abstract class AbstractC26233CZq {
    public static final C27481Cvq A00(Function1 function1) {
        C27209Cqe c27209Cqe = new C27209Cqe();
        c27209Cqe.A00 = null;
        c27209Cqe.A02 = new LinkedHashMap(C05A.A0E());
        c27209Cqe.A01 = AnonymousClass001.A0v(C17700kr.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c27209Cqe);
        Object obj = c27209Cqe.A00;
        if (obj == null) {
            throw C18N.A0j();
        }
        BTQ btq = new BTQ(obj, AbstractC12100Xa.A0m(c27209Cqe.A01), C05A.A0A(c27209Cqe.A02));
        C27481Cvq c27481Cvq = new C27481Cvq();
        c27481Cvq.A00 = btq;
        c27481Cvq.A01 = new AtomicReference(btq.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27481Cvq;
    }
}
