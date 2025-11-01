package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.KWq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43068KWq implements Runnable {
    public static final String __redex_internal_original_name = "NTAsyncActionController$4";
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ List A02;

    public RunnableC43068KWq(C118825ig c118825ig, List list, List list2) {
        this.A01 = list;
        this.A00 = c118825ig;
        this.A02 = list2;
    }

    @Override // java.lang.Runnable
    public void run() {
        L02 l02A15;
        for (Object obj : this.A01) {
            C118825ig c118825igA00 = AbstractC40439JEi.A00(this.A00, "asyncControllerSuccess");
            C41623Jke c41623Jke = new C41623Jke();
            c41623Jke.A03 = AbstractC93744aC.A0s(obj);
            HashMap mapA0w = AnonymousClass001.A0w();
            C36599HaA c36599HaAA04 = AbstractC42032JuC.A04(c118825igA00);
            Map map = c36599HaAA04.A01;
            Iterator itA0v = C18O.A0v(map);
            while (itA0v.hasNext()) {
                Object next = itA0v.next();
                String strA0c = AnonymousClass001.A0c(next, map);
                if (strA0c == null) {
                    C38916IcM c38916IcMA00 = AbstractC42032JuC.A00(c118825igA00, "NTState");
                    if (c38916IcMA00 != null) {
                        Iterator it = c38916IcMA00.A0A().iterator();
                        while (it.hasNext()) {
                            C118825ig c118825ig = (C118825ig) AbstractC36438HSt.A0t(it);
                            if (c118825ig == null || AbstractC42032JuC.A04(c118825ig) == c36599HaAA04 || (strA0c = AnonymousClass001.A0c(next, AbstractC42032JuC.A04(c118825ig).A01)) == null) {
                            }
                        }
                        AbstractC41934Js0.A02(c118825igA00, StringFormatUtil.formatStrLocaleSafe("Cannot find state given the Client Defined State name %s.", next));
                    }
                }
                InterfaceC44590KzA interfaceC44590KzAA01 = c36599HaAA04.A01(c118825igA00, strA0c);
                if (interfaceC44590KzAA01 instanceof C42618KEn) {
                    mapA0w.put(next, interfaceC44590KzAA01);
                }
            }
            if (!mapA0w.isEmpty()) {
                c41623Jke.A04 = mapA0w;
            }
            AbstractC42003Jtb.A05(AbstractC41104JcD.A01(c41623Jke, AbstractC42032JuC.A03(c118825igA00).A01, ImmutableList.m411of(obj), c118825igA00), c118825igA00);
            List listA00 = C40992JaM.A00(c118825igA00);
            if (!listA00.isEmpty() && (l02A15 = AbstractC36435HSq.A15(listA00, 0)) != null) {
                this.A02.add(l02A15);
                C36597Ha8.A0A(l02A15, c118825igA00);
            }
        }
    }
}
