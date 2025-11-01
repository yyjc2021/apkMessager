package p000X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* renamed from: X.QjS */
/* loaded from: classes10.dex */
public final class C53942QjS {
    public boolean A00;
    public final AbstractC53762QaX A01;
    public final C52909PvX A02;
    public final C0WC A03;
    public final C0WC A04;
    public final C0WF A05;
    public final C0WF A06;
    public final /* synthetic */ AbstractC52687Prf A07;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C53942QjS(AbstractC52687Prf abstractC52687Prf, AbstractC53762QaX abstractC53762QaX) {
        this();
        this.A07 = abstractC52687Prf;
        this.A01 = abstractC53762QaX;
    }

    public static void A00(Object obj, C0WC c0wc) {
        c0wc.D60(AbstractC061104s.A01(obj, (Set) c0wc.getValue()));
    }

    public C54193Qy1 A01(Bundle bundle, AbstractC53780Qb1 abstractC53780Qb1) {
        C54076Qnv c54076Qnv = this.A07.A04;
        C52360Ply c52360Ply = c54076Qnv.A04.A03;
        Lifecycle.State state = c54076Qnv.A03 == null ? Lifecycle.State.CREATED : c54076Qnv.A01;
        C51414Osq c51414Osq = c54076Qnv.A05;
        String strA03 = C24750yX.A03(UUID.randomUUID());
        C18P.A1J(abstractC53780Qb1, state);
        return new C54193Qy1(bundle, null, state, abstractC53780Qb1, c51414Osq, c52360Ply, strA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C54193Qy1 c54193Qy1) {
        C51414Osq c51414Osq;
        ViewModelStore viewModelStore;
        C24750yX.A0G(c54193Qy1, 0);
        C54076Qnv c54076Qnv = this.A07.A04;
        Map map = c54076Qnv.A0D;
        boolean zA1Y = C18O.A1Y(map.get(c54193Qy1), true);
        C0WC c0wc = this.A04;
        c0wc.D60(AbstractC061104s.A03(c54193Qy1, (Set) c0wc.getValue()));
        map.remove(c54193Qy1);
        C06E c06e = c54076Qnv.A0G;
        if (!c06e.contains(c54193Qy1)) {
            C54076Qnv.A05(c54193Qy1, c54076Qnv);
            if (c54193Qy1.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                c54193Qy1.A00(Lifecycle.State.DESTROYED);
            }
            if ((c06e instanceof Collection) && c06e.isEmpty()) {
                if (!zA1Y) {
                    String str = c54193Qy1.A07;
                    C24750yX.A0G(str, 0);
                    viewModelStore = (ViewModelStore) c51414Osq.A00.remove(str);
                    if (viewModelStore != null) {
                    }
                }
                C54076Qnv.A08(c54076Qnv);
            } else {
                Iterator<E> it = c06e.iterator();
                while (it.hasNext()) {
                    if (C24750yX.areEqual(AbstractC50863Ofy.A0S(it).A07, c54193Qy1.A07)) {
                        break;
                    }
                }
                if (!zA1Y && (c51414Osq = c54076Qnv.A05) != null) {
                    String str2 = c54193Qy1.A07;
                    C24750yX.A0G(str2, 0);
                    viewModelStore = (ViewModelStore) c51414Osq.A00.remove(str2);
                    if (viewModelStore != null) {
                        viewModelStore.clear();
                    }
                }
                C54076Qnv.A08(c54076Qnv);
            }
        } else {
            if (this.A00) {
                return;
            }
            C54076Qnv.A08(c54076Qnv);
            c54076Qnv.A0L.DG3(AnonymousClass001.A0v(c06e));
        }
        c54076Qnv.A0M.DG3(C54076Qnv.A02(c54076Qnv));
    }

    public void A03(C54193Qy1 c54193Qy1) {
        C24750yX.A0G(c54193Qy1, 0);
        C54076Qnv c54076Qnv = this.A07.A04;
        AbstractC53762QaX abstractC53762QaXA00 = c54076Qnv.A07.A00(c54193Qy1.A01.A04);
        if (!C24750yX.areEqual(abstractC53762QaXA00, this.A01)) {
            Object obj = c54076Qnv.A0E.get(abstractC53762QaXA00);
            if (obj == null) {
                throw C18O.A0X("NavigatorBackStack for ", c54193Qy1.A01.A04, " should already be created");
            }
            ((C53942QjS) obj).A03(c54193Qy1);
            return;
        }
        Function1 function1 = c54076Qnv.A0I;
        if (function1 != null) {
            function1.invoke(c54193Qy1);
            A05(c54193Qy1);
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Ignoring add of destination ");
            sbA0k.append(c54193Qy1.A01);
            C24750yX.A0G(AnonymousClass001.A0e(" outside of the call to navigate(). ", sbA0k), 1);
        }
    }

    public void A04(C54193Qy1 c54193Qy1) {
        C24750yX.A0G(c54193Qy1, 0);
        C0WC c0wc = this.A04;
        Iterable iterable = (Iterable) c0wc.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next() == c54193Qy1) {
                    Iterable iterable2 = (Iterable) this.A05.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (it2.next() == c54193Qy1) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        Object objA0X = AbstractC12100Xa.A0X((List) this.A05.getValue());
        if (objA0X != null) {
            A00(objA0X, c0wc);
        }
        A00(c54193Qy1, c0wc);
        A03(c54193Qy1);
    }

    public final void A05(C54193Qy1 c54193Qy1) {
        synchronized (this.A02) {
            C0WC c0wc = this.A03;
            c0wc.D60(AbstractC12100Xa.A0f(c54193Qy1, (Collection) c0wc.getValue()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A06(C54193Qy1 c54193Qy1, boolean z) {
        C54076Qnv c54076Qnv = this.A07.A04;
        C51175Ola c51175Ola = new C51175Ola(c54193Qy1, this, 0);
        AbstractC53762QaX abstractC53762QaXA00 = c54076Qnv.A07.A00(c54193Qy1.A01.A04);
        c54076Qnv.A0D.put(c54193Qy1, Boolean.valueOf(z));
        if (!C24750yX.areEqual(abstractC53762QaXA00, this.A01)) {
            Object obj = c54076Qnv.A0E.get(abstractC53762QaXA00);
            C24750yX.A0F(obj);
            ((C53942QjS) obj).A06(c54193Qy1, z);
            return;
        }
        Function1 function1 = c54076Qnv.A0J;
        if (function1 != null) {
            function1.invoke(c54193Qy1);
            c51175Ola.invoke();
            return;
        }
        C06E c06e = c54076Qnv.A0G;
        int iIndexOf = c06e.indexOf(c54193Qy1);
        if (iIndexOf < 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Ignoring pop of ");
            sbA0k.append(c54193Qy1);
            C24750yX.A0G(AnonymousClass001.A0e(" as it was not found on the current back stack", sbA0k), 1);
            return;
        }
        int i = iIndexOf + 1;
        if (i != c06e.size()) {
            c54076Qnv.A0E(((C54193Qy1) c06e.get(i)).A01.A03.A00, true, false);
        }
        C54076Qnv.A06(c54193Qy1, c54076Qnv, new C06E(), false);
        c51175Ola.invoke();
        c54076Qnv.A0H.invoke();
        C54076Qnv.A07(c54076Qnv);
    }

    public void A07(C54193Qy1 c54193Qy1, boolean z) {
        C0WC c0wc = this.A04;
        Iterable iterable = (Iterable) c0wc.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next() == c54193Qy1) {
                    Iterable iterable2 = (Iterable) this.A05.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (it2.next() == c54193Qy1) {
                        }
                    }
                    return;
                }
            }
        }
        A00(c54193Qy1, c0wc);
        C0WF c0wf = this.A05;
        ListIterator listIteratorA0z = AbstractC93744aC.A0z((List) c0wf.getValue());
        while (true) {
            if (!listIteratorA0z.hasPrevious()) {
                break;
            }
            Object objPrevious = listIteratorA0z.previous();
            if (!C24750yX.areEqual(objPrevious, c54193Qy1) && ((List) c0wf.getValue()).lastIndexOf(objPrevious) < ((List) c0wf.getValue()).lastIndexOf(c54193Qy1)) {
                if (objPrevious != null) {
                    A00(objPrevious, c0wc);
                }
            }
        }
        A06(c54193Qy1, z);
    }

    public C53942QjS() {
        this.A02 = new C52909PvX();
        C0VW c0vwA00 = AbstractC07270Ab.A00(C17700kr.A00);
        this.A03 = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(C18170lm.A00);
        this.A04 = c0vwA002;
        this.A05 = new C07290Ad(null, c0vwA00);
        this.A06 = new C07290Ad(null, c0vwA002);
    }
}
