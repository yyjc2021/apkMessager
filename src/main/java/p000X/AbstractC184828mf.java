package p000X;

import com.facebook.p104rp.platform.callutil.WaitForCallConditionKt$waitForCallCondition$3;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8mf */
/* loaded from: classes5.dex */
public abstract class AbstractC184828mf {
    public static final Object A00(String str, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, Function1 function12, long j) {
        String str2 = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        A02(str, function1, function12, new C29976E3r(c42811uK, 44), j);
        return c42811uK.A0F();
    }

    public static final void A01(AbstractC1927697e abstractC1927697e, AtomicReference atomicReference, Function1 function1, C03G c03g, C03G c03g2) {
        if (!C1GT.A00(atomicReference, null, abstractC1927697e)) {
            C78333kU c78333kU = C78333kU.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Already completed with result: ");
            sbA0k.append(atomicReference.get());
            c78333kU.A04("WaitForCallCondition", AnonymousClass001.A0Z(abstractC1927697e, ". Ignoring later value: ", sbA0k), null);
            return;
        }
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c03g.element;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        Function0 function0 = (Function0) c03g2.element;
        if (function0 != null) {
            function0.invoke();
        }
        function1.invoke(abstractC1927697e);
    }

    public static final void A02(String str, Function1 function1, Function1 function12, Function1 function13, long j) {
        AbstractC1927697e c184838mg;
        C24750yX.A0G(str, 0);
        if (j != Long.MIN_VALUE && j <= 0) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("timeout must be a positive value or NEVER_TIME_OUT: ", j));
        }
        AtomicReference atomicReference = new AtomicReference(null);
        C03G c03g = new C03G();
        C03G c03g2 = new C03G();
        C80113nm c80113nmA01 = AbstractC79973nY.A01(null, str, false);
        if (C24750yX.areEqual(c80113nmA01, AbstractC79973nY.A02)) {
            c184838mg = new AbstractC1927697e() { // from class: X.9Tr
            };
        } else {
            if (!((Boolean) function12.invoke(c80113nmA01.AqB().invoke())).booleanValue()) {
                c03g.element = c80113nmA01.A01(new C186798qd(0, c03g2, function1, atomicReference, c80113nmA01, function13, c03g, function12), true);
                if (j != Long.MIN_VALUE) {
                    c03g2.element = AbstractC42681u7.A02(null, null, new WaitForCallConditionKt$waitForCallCondition$3(c80113nmA01, str, atomicReference, null, function12, function13, c03g2, c03g, j), AbstractC42831uN.A02(new C42451tj(null)), 3);
                    return;
                }
                return;
            }
            c184838mg = new C184838mg(c80113nmA01);
        }
        A01(c184838mg, atomicReference, function13, c03g2, c03g);
    }
}
