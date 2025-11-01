package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.3ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC80033ne {
    public static final InterfaceC44594KzE A00(Object obj, Function1 function1, Function2 function2) {
        if (function1 != null) {
            return (InterfaceC44594KzE) ((Function3) function1.invoke(C91214Nq.A00)).invoke(function2, obj, null);
        }
        final C03G c03g = new C03G();
        c03g.element = function2;
        final C03G c03g2 = new C03G();
        c03g2.element = obj;
        final C03G c03g3 = new C03G();
        ArrayList arrayList = new ArrayList();
        c03g3.element = arrayList;
        final C03G c03g4 = new C03G();
        c03g4.element = arrayList;
        final C0BN c0bn = new C0BN();
        A01(C80043nf.A00, c0bn, c03g2, c03g, c03g4, c03g3);
        return new InterfaceC44594KzE(c0bn, c03g2, c03g, c03g4, c03g3) { // from class: X.3ng
            public Function1 A00;
            public final C0K0 A01;
            public final C0K0 A02;
            public final C0K0 A03;

            {
                this.A01 = new C80063nh(c0bn, c03g2);
                this.A00 = new C80073ni(c0bn, c03g2, c03g, c03g4, c03g3);
                this.A03 = new C80083nj(c0bn, c03g4, c03g3);
                this.A02 = new C80093nk(c0bn, c03g, c03g2, c03g4, c03g3);
            }

            @Override // p000X.InterfaceC44594KzE
            public Function1 AkA() {
                return this.A00;
            }

            @Override // p000X.InterfaceC44594KzE
            public /* bridge */ /* synthetic */ Function0 AqB() {
                return (Function0) this.A01;
            }

            @Override // p000X.InterfaceC44594KzE
            public /* bridge */ /* synthetic */ Function1 B9u() {
                return (Function1) this.A02;
            }

            @Override // p000X.InterfaceC44594KzE
            public /* bridge */ /* synthetic */ Function1 BGd() {
                return (Function1) this.A03;
            }

            @Override // p000X.InterfaceC44594KzE
            public void CyV(Function1 function12) {
                C24750yX.A0G(function12, 0);
                this.A00 = function12;
            }

            @Override // p000X.InterfaceC44594KzE
            public Object getState() {
                return ((Function0) this.A01).invoke();
            }
        };
    }

    public static final void A01(Object obj, C0BN c0bn, C03G c03g, C03G c03g2, C03G c03g3, C03G c03g4) {
        if (!(!(obj instanceof C0RO))) {
            throw AnonymousClass001.A0L("Actions must be plain objects. Use custom middleware for async \nactions.");
        }
        try {
            c0bn.element = true;
            c03g.element = ((Function2) c03g2.element).invoke(c03g.element, obj);
            c0bn.element = false;
            Object obj2 = c03g3.element;
            c03g4.element = obj2;
            Iterator it = ((List) obj2).iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        } catch (Throwable th) {
            c0bn.element = false;
            throw th;
        }
    }
}
