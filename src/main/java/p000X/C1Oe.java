package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Oe, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Oe implements InterfaceC875945w {
    public final C4EK A00;
    public final InterfaceC30531Og[] A01;
    public final C30521Of A02;
    public final InterfaceC90464Kc[] A03;

    public C1Oe(C4F9 c4f9) {
        C4EK c4ek;
        C24750yX.A0G(c4f9, 1);
        if (!(c4f9 instanceof C4EK) || (c4ek = (C4EK) c4f9) == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("ControllerConfigProvider (");
            sbA0k.append(c4f9);
            throw AnonymousClass001.A0Q(") does not implement ControllerMappings! Code generation must have been skipped for this configuration provider.", sbA0k);
        }
        this.A00 = c4ek;
        this.A02 = new C30521Of(c4ek);
        this.A03 = new InterfaceC90464Kc[c4ek.B8P()];
        this.A01 = new InterfaceC30531Og[c4ek.Aqw()];
    }

    private final InterfaceC90464Kc A00(int i) {
        InterfaceC90464Kc[] interfaceC90464KcArr = this.A03;
        InterfaceC90464Kc interfaceC90464KcAnF = interfaceC90464KcArr[i];
        if (interfaceC90464KcAnF == null) {
            synchronized (interfaceC90464KcArr) {
                interfaceC90464KcAnF = interfaceC90464KcArr[i];
                if (interfaceC90464KcAnF == null) {
                    interfaceC90464KcAnF = this.A00.AnF(i);
                    interfaceC90464KcArr[i] = interfaceC90464KcAnF;
                }
            }
            if (interfaceC90464KcAnF == null) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("The executor provided for queueId=", " was null", i));
            }
        }
        return interfaceC90464KcAnF;
    }

    @Override // p000X.InterfaceC875945w
    public void Cjl(final InterfaceC872644c interfaceC872644c) {
        C24750yX.A0G(interfaceC872644c, 0);
        final String strA3X = interfaceC872644c.A3X();
        List listB4S = interfaceC872644c.B4S();
        if (listB4S == null) {
            C1OU c1ouAxs = this.A00.Axs(strA3X);
            if (c1ouAxs != null) {
                for (final C1OT c1ot : c1ouAxs.A00) {
                    A00(c1ot.A00).execute(new Runnable(this) { // from class: X.1oo
                        public static final String __redex_internal_original_name = "EventsController$dispatchSimpleEvent$1$1";
                        public final /* synthetic */ C1Oe A00;

                        {
                            this.A00 = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            List list = c1ot.A01;
                            C1Oe c1Oe = this.A00;
                            InterfaceC872644c interfaceC872644c2 = interfaceC872644c;
                            String str = strA3X;
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                int i = ((C1OS) it.next()).A00;
                                InterfaceC30531Og[] interfaceC30531OgArr = c1Oe.A01;
                                InterfaceC30531Og interfaceC30531OgBlK = interfaceC30531OgArr[i];
                                if (interfaceC30531OgBlK == null) {
                                    interfaceC30531OgBlK = c1Oe.A00.BlK(i);
                                    interfaceC30531OgArr[i] = interfaceC30531OgBlK;
                                }
                                interfaceC30531OgBlK.BUn(interfaceC872644c2, str);
                            }
                        }
                    });
                }
                return;
            }
            return;
        }
        C30521Of c30521Of = this.A02;
        C24750yX.A0G(strA3X, 0);
        ConcurrentHashMap concurrentHashMap = c30521Of.A00;
        Object objPutIfAbsent = concurrentHashMap.get(strA3X);
        if (objPutIfAbsent == null) {
            ArrayList arrayList = new ArrayList();
            C30521Of.A00(c30521Of, strA3X, arrayList);
            Iterator it = listB4S.iterator();
            while (it.hasNext()) {
                C30521Of.A00(c30521Of, (String) it.next(), arrayList);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List list = ((C30541Oi) it2.next()).A01;
                if (list.size() > 1) {
                    C0VB.A02(list, new C62702se(9));
                }
            }
            C1Ol c1Ol = new C1Ol(arrayList);
            objPutIfAbsent = concurrentHashMap.putIfAbsent(strA3X, c1Ol);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = c1Ol;
            }
        }
        List<C30541Oi> list2 = ((C1Ol) objPutIfAbsent).A00;
        if (list2.isEmpty()) {
            return;
        }
        for (final C30541Oi c30541Oi : list2) {
            A00(c30541Oi.A00).execute(new Runnable(this) { // from class: X.1Om
                public static final String __redex_internal_original_name = "EventsController$dispatchEventWithParents$1$1";
                public final /* synthetic */ C1Oe A00;

                {
                    this.A00 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    List<C30551Oj> list3 = c30541Oi.A01;
                    C1Oe c1Oe = this.A00;
                    InterfaceC872644c interfaceC872644c2 = interfaceC872644c;
                    for (C30551Oj c30551Oj : list3) {
                        int i = c30551Oj.A00;
                        InterfaceC30531Og[] interfaceC30531OgArr = c1Oe.A01;
                        InterfaceC30531Og interfaceC30531OgBlK = interfaceC30531OgArr[i];
                        if (interfaceC30531OgBlK == null) {
                            interfaceC30531OgBlK = c1Oe.A00.BlK(i);
                            interfaceC30531OgArr[i] = interfaceC30531OgBlK;
                        }
                        interfaceC30531OgBlK.BUn(interfaceC872644c2, c30551Oj.A01);
                    }
                }
            });
        }
    }
}
