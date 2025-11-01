package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qjp */
/* loaded from: classes10.dex */
public abstract class AbstractC53956Qjp {
    public static RZH A00(Function1 function1, InterfaceC56215RyJ interfaceC56215RyJ) {
        InterfaceC56215RyJ interfaceC56215RyJAKE = interfaceC56215RyJ.AKE();
        function1.invoke(interfaceC56215RyJAKE);
        List list = interfaceC56215RyJAKE.AXb().A00;
        C24750yX.A0G(list, 1);
        RZH rzh = new RZH();
        rzh.A00 = list;
        return rzh;
    }

    public static final void A01(String str, Function1 function1, Rl3 rl3) {
        if (!(rl3 instanceof InterfaceC56215RyJ)) {
            throw AnonymousClass001.A0P("impossible");
        }
        InterfaceC56215RyJ interfaceC56215RyJ = (InterfaceC56215RyJ) rl3;
        C07260Aa.A04(function1, 1);
        QMo qMoAXb = interfaceC56215RyJ.AXb();
        RZH rzhA00 = A00(function1, interfaceC56215RyJ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        RZK rzk = new RZK();
        rzk.A00 = str;
        rzk.A02 = rzhA00;
        C09H c09hA1O = AbstractC16950jO.A1O();
        AbstractC53296QAx.A00(c09hA1O, rzhA00);
        C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
        ArrayList arrayListA1S = AnonymousClass177.A1S(c09hA1P);
        Iterator<E> it = c09hA1P.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(((InterfaceC55896Rrx) it.next()).Aoh());
        }
        List<AbstractC52806Pti> listA0i = AbstractC12100Xa.A0i(arrayListA1S);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0i);
        for (AbstractC52806Pti abstractC52806Pti : listA0i) {
            C24750yX.A0G(abstractC52806Pti, 0);
            boolean z = abstractC52806Pti instanceof C55393Rh9;
            Object obj = z ? ((C55393Rh9) abstractC52806Pti).A02 : ((C55392Rh8) abstractC52806Pti).A00;
            if (obj == null) {
                throw C18O.A0S("The field '", z ? ((C55393Rh9) abstractC52806Pti).A03 : ((C55392Rh8) abstractC52806Pti).A01, "' does not define a default value");
            }
            RZZ rzzA00 = abstractC52806Pti.A00();
            C52508Poa c52508Poa = new C52508Poa();
            c52508Poa.A01 = rzzA00;
            c52508Poa.A00 = obj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1S2.add(c52508Poa);
        }
        rzk.A01 = arrayListA1S2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qMoAXb.A00(rzk);
    }

    public static final void A02(Function1 function1, Rl3 rl3, Function1[] function1Arr) {
        if (!(rl3 instanceof InterfaceC56215RyJ)) {
            throw AnonymousClass001.A0P("impossible");
        }
        InterfaceC56215RyJ interfaceC56215RyJ = (InterfaceC56215RyJ) rl3;
        Function1[] function1Arr2 = (Function1[]) Arrays.copyOf(function1Arr, function1Arr.length);
        C07260Aa.A04(function1, 1);
        C24750yX.A0G(function1Arr2, 1);
        int length = function1Arr2.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (int iA09 = 0; iA09 < length; iA09 = ECK.A09(A00(function1Arr2[iA09], interfaceC56215RyJ), arrayListA0u, iA09)) {
        }
        RZH rzhA00 = A00(function1, interfaceC56215RyJ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QMo qMoAXb = interfaceC56215RyJ.AXb();
        RZJ rzj = new RZJ();
        rzj.A01 = rzhA00;
        rzj.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qMoAXb.A00(rzj);
    }

    public static final void A03(Rl3 rl3, char c) {
        AbstractC53291QAs.A00(String.valueOf(c), (InterfaceC56215RyJ) rl3);
    }
}
