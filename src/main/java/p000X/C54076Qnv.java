package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import com.facebook.common.dextricks.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qnv */
/* loaded from: classes10.dex */
public final class C54076Qnv {
    public Bundle A00;
    public Lifecycle.State A01;
    public LifecycleObserver A02;
    public LifecycleOwner A03;
    public AbstractC52687Prf A04;
    public C51414Osq A05;
    public C51513OuY A06;
    public QZP A07;
    public List A08;
    public List A09;
    public Map A0A;
    public Map A0B;
    public Map A0C;
    public Map A0D;
    public Map A0E;
    public Map A0F;
    public C06E A0G;
    public Function0 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public InterfaceC12030Wt A0K;
    public C0WC A0L;
    public C0WC A0M;
    public C0WF A0N;
    public C0WF A0O;
    public Bundle[] A0P;
    public int A0Q;

    private final C54193Qy1 A00(int i) {
        Object objPrevious;
        ListIterator listIteratorA0z = AbstractC93744aC.A0z(this.A0G);
        while (true) {
            if (!listIteratorA0z.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIteratorA0z.previous();
            if (((C54193Qy1) objPrevious).A01.A03.A00 == i) {
                break;
            }
        }
        C54193Qy1 c54193Qy1 = (C54193Qy1) objPrevious;
        if (c54193Qy1 != null) {
            return c54193Qy1;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("No destination with ID ");
        sbA0k.append(i);
        sbA0k.append(" is on the NavController's back stack. The current destination is ");
        sbA0k.append(A0A());
        throw C18O.A0R(sbA0k);
    }

    public static Object A01(C54193Qy1 c54193Qy1, C54076Qnv c54076Qnv) {
        return c54076Qnv.A0E.get(c54076Qnv.A07.A00(c54193Qy1.A01.A04));
    }

    public static final List A02(C54076Qnv c54076Qnv) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA0u = C18O.A0u(c54076Qnv.A0E);
        while (itA0u.hasNext()) {
            Iterable iterable = (Iterable) ((C53942QjS) itA0u.next()).A06.getValue();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : iterable) {
                C54193Qy1 c54193Qy1 = (C54193Qy1) obj;
                if (!arrayListA0t.contains(c54193Qy1) && !c54193Qy1.A05.A03.isAtLeast(Lifecycle.State.STARTED)) {
                    arrayListA0t2.add(obj);
                }
            }
            AbstractC11850Vz.A05(arrayListA0t2, arrayListA0t);
        }
        C06E c06e = c54076Qnv.A0G;
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj2 : c06e) {
            C54193Qy1 c54193Qy12 = (C54193Qy1) obj2;
            if (!arrayListA0t.contains(c54193Qy12) && c54193Qy12.A05.A03.isAtLeast(Lifecycle.State.STARTED)) {
                arrayListA0t3.add(obj2);
            }
        }
        AbstractC11850Vz.A05(arrayListA0t3, arrayListA0t);
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!(((C54193Qy1) next).A01 instanceof C51513OuY)) {
                arrayListA0t4.add(next);
            }
        }
        return arrayListA0t4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x00d0, code lost:
    
        r7 = r19.A04.A03;
        r12 = r15.A00(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x00da, code lost:
    
        if (r19.A03 != null) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x00dc, code lost:
    
        r14 = androidx.lifecycle.Lifecycle.State.CREATED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x00de, code lost:
    
        r6 = r19.A05;
        r18 = p000X.C24750yX.A03(java.util.UUID.randomUUID());
        p000X.C24750yX.A0G(r14, 3);
        r11 = new p000X.C54193Qy1(r12, null, r14, r15, r6, r7, r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x00fa, code lost:
    
        r14 = r19.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x01ae, code lost:
    
        r15 = r19.A04.A03;
        r13 = r19.A06;
        p000X.C24750yX.A0F(r13);
        r4 = r19.A06;
        p000X.C24750yX.A0F(r4);
        r10 = r4.A00(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x01c2, code lost:
    
        if (r19.A03 != null) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01c4, code lost:
    
        r12 = androidx.lifecycle.Lifecycle.State.CREATED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x01c6, code lost:
    
        r14 = r19.A05;
        r16 = p000X.C24750yX.A03(java.util.UUID.randomUUID());
        p000X.C18P.A1J(r13, r12);
        r9 = new p000X.C54193Qy1(r10, null, r12, r13, r14, r15, r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x01f6, code lost:
    
        r12 = r19.A01;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(Bundle bundle, C54193Qy1 c54193Qy1, AbstractC53780Qb1 abstractC53780Qb1, C54076Qnv c54076Qnv, List list) {
        AbstractC53780Qb1 abstractC53780Qb12;
        C06E c06e;
        Object c54193Qy12;
        Object c54193Qy13;
        Object c54193Qy14;
        C06E c06e2;
        AbstractC53780Qb1 abstractC53780Qb13 = c54193Qy1.A01;
        if (!(abstractC53780Qb13 instanceof InterfaceC55522Rjn)) {
            do {
                c06e2 = c54076Qnv.A0G;
                if (c06e2.isEmpty() || !(((C54193Qy1) c06e2.A0R()).A01 instanceof InterfaceC55522Rjn)) {
                    break;
                }
            } while (c54076Qnv.A0E(((C54193Qy1) c06e2.A0R()).A01.A03.A00, true, false));
        }
        C06E c06e3 = new C06E();
        if (abstractC53780Qb1 instanceof C51513OuY) {
            AbstractC53780Qb1 abstractC53780Qb14 = abstractC53780Qb13;
            while (true) {
                C24750yX.A0F(abstractC53780Qb14);
                abstractC53780Qb14 = abstractC53780Qb14.A00;
                if (abstractC53780Qb14 == null) {
                    abstractC53780Qb12 = abstractC53780Qb13;
                    break;
                }
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(list);
                while (true) {
                    if (!listIteratorA0z.hasPrevious()) {
                        break;
                    }
                    c54193Qy14 = listIteratorA0z.previous();
                    if (C24750yX.areEqual(((C54193Qy1) c54193Qy14).A01, abstractC53780Qb14)) {
                        if (c54193Qy14 != null) {
                            abstractC53780Qb12 = abstractC53780Qb13;
                        }
                    }
                }
                C52360Ply c52360Ply = c54076Qnv.A04.A03;
                Lifecycle.State state = c54076Qnv.A03 == null ? Lifecycle.State.CREATED : c54076Qnv.A01;
                C51414Osq c51414Osq = c54076Qnv.A05;
                abstractC53780Qb12 = abstractC53780Qb13;
                String strA03 = C24750yX.A03(UUID.randomUUID());
                C18P.A1J(abstractC53780Qb14, state);
                c54193Qy14 = new C54193Qy1(bundle, null, state, abstractC53780Qb14, c51414Osq, c52360Ply, strA03);
                c06e3.addFirst(c54193Qy14);
                C06E c06e4 = c54076Qnv.A0G;
                if (!c06e4.isEmpty() && ((C54193Qy1) c06e4.A0R()).A01 == abstractC53780Qb14) {
                    A06((C54193Qy1) c06e4.A0R(), c54076Qnv, new C06E(), false);
                }
                if (abstractC53780Qb14 == null || abstractC53780Qb14 == abstractC53780Qb1) {
                    break;
                }
            }
        } else {
            abstractC53780Qb12 = abstractC53780Qb13;
        }
        if (!c06e3.isEmpty()) {
            abstractC53780Qb13 = ((C54193Qy1) c06e3.A0P()).A01;
        }
        if (abstractC53780Qb13 != null) {
            while (c54076Qnv.A0B(abstractC53780Qb13, abstractC53780Qb13.A03.A00) != abstractC53780Qb13 && (abstractC53780Qb13 = abstractC53780Qb13.A00) != null) {
                if (bundle != null) {
                    Bundle bundle2 = null;
                    if (!bundle.isEmpty()) {
                        bundle2 = bundle;
                    }
                }
                ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(list);
                while (true) {
                    if (!listIteratorA0z2.hasPrevious()) {
                        break;
                    }
                    c54193Qy13 = listIteratorA0z2.previous();
                    if (C24750yX.areEqual(((C54193Qy1) c54193Qy13).A01, abstractC53780Qb13)) {
                        if (c54193Qy13 == null) {
                            break;
                        }
                    }
                }
                c06e3.addFirst(c54193Qy13);
            }
        }
        if (!c06e3.isEmpty()) {
            abstractC53780Qb12 = ((C54193Qy1) c06e3.A0P()).A01;
        }
        while (true) {
            c06e = c54076Qnv.A0G;
            if (!c06e.isEmpty() && (((C54193Qy1) c06e.A0R()).A01 instanceof C51513OuY)) {
                AbstractC53780Qb1 abstractC53780Qb15 = ((C54193Qy1) c06e.A0R()).A01;
                C24750yX.A0K(abstractC53780Qb15, "null cannot be cast to non-null type androidx.navigation.NavGraph");
                if (AbstractC07690Bw.A00(((C51513OuY) abstractC53780Qb15).A00.A01, abstractC53780Qb12.A03.A00) != null) {
                    break;
                } else {
                    A06((C54193Qy1) c06e.A0R(), c54076Qnv, new C06E(), false);
                }
            } else {
                break;
            }
        }
        C54193Qy1 c54193Qy15 = (C54193Qy1) c06e.A0Q();
        if (!C24750yX.areEqual((c54193Qy15 == null && (c54193Qy15 = (C54193Qy1) c06e3.A0Q()) == null) ? null : c54193Qy15.A01, c54076Qnv.A06)) {
            ListIterator listIteratorA0z3 = AbstractC93744aC.A0z(list);
            while (true) {
                if (!listIteratorA0z3.hasPrevious()) {
                    break;
                }
                c54193Qy12 = listIteratorA0z3.previous();
                AbstractC53780Qb1 abstractC53780Qb16 = ((C54193Qy1) c54193Qy12).A01;
                C51513OuY c51513OuY = c54076Qnv.A06;
                C24750yX.A0F(c51513OuY);
                if (C24750yX.areEqual(abstractC53780Qb16, c51513OuY)) {
                    if (c54193Qy12 == null) {
                        break;
                    }
                }
            }
            c06e3.addFirst(c54193Qy12);
        }
        Iterator<E> it = c06e3.iterator();
        while (it.hasNext()) {
            C54193Qy1 c54193Qy1A0S = AbstractC50863Ofy.A0S(it);
            Object objA01 = A01(c54193Qy1A0S, c54076Qnv);
            if (objA01 == null) {
                throw C18O.A0X("NavigatorBackStack for ", abstractC53780Qb1.A04, " should already be created");
            }
            ((C53942QjS) objA01).A05(c54193Qy1A0S);
        }
        c06e.addAll(c06e3);
        c06e.add(c54193Qy1);
        Iterator it2 = AbstractC12100Xa.A0f(c54193Qy1, c06e3).iterator();
        while (it2.hasNext()) {
            C54193Qy1 c54193Qy1A0S2 = AbstractC50863Ofy.A0S(it2);
            C51513OuY c51513OuY2 = c54193Qy1A0S2.A01.A00;
            if (c51513OuY2 != null) {
                c54076Qnv.A04(c54193Qy1A0S2, c54076Qnv.A00(c51513OuY2.A03.A00));
            }
        }
    }

    private final void A04(C54193Qy1 c54193Qy1, C54193Qy1 c54193Qy12) {
        this.A0C.put(c54193Qy1, c54193Qy12);
        Map map = this.A0F;
        if (map.get(c54193Qy12) == null) {
            C52359Plx c52359Plx = new C52359Plx();
            c52359Plx.A00 = AbstractC50863Ofy.A18(0);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(c54193Qy12, c52359Plx);
        }
        Object obj = map.get(c54193Qy12);
        C24750yX.A0F(obj);
        ((C52359Plx) obj).A00.incrementAndGet();
    }

    public static final void A05(C54193Qy1 c54193Qy1, C54076Qnv c54076Qnv) {
        C24750yX.A0G(c54193Qy1, 0);
        C54193Qy1 c54193Qy12 = (C54193Qy1) c54076Qnv.A0C.remove(c54193Qy1);
        if (c54193Qy12 != null) {
            Map map = c54076Qnv.A0F;
            C52359Plx c52359Plx = (C52359Plx) map.get(c54193Qy12);
            if (c52359Plx != null) {
                int iDecrementAndGet = c52359Plx.A00.decrementAndGet();
                if (Integer.valueOf(iDecrementAndGet) == null || iDecrementAndGet != 0) {
                    return;
                }
                C53942QjS c53942QjS = (C53942QjS) A01(c54193Qy12, c54076Qnv);
                if (c53942QjS != null) {
                    c53942QjS.A02(c54193Qy12);
                }
                map.remove(c54193Qy12);
            }
        }
    }

    public static final void A06(C54193Qy1 c54193Qy1, C54076Qnv c54076Qnv, C06E c06e, boolean z) {
        C51414Osq c51414Osq;
        Set set;
        AbstractC93754aD.A1K(c54193Qy1, c06e);
        C06E c06e2 = c54076Qnv.A0G;
        C54193Qy1 c54193Qy12 = (C54193Qy1) c06e2.A0R();
        if (!C24750yX.areEqual(c54193Qy12, c54193Qy1)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Attempted to pop ");
            sbA0k.append(c54193Qy1.A01);
            sbA0k.append(", which is not the top of the back stack (");
            throw AnonymousClass001.A0P(AnonymousClass001.A0a(c54193Qy12.A01, sbA0k));
        }
        AbstractC11850Vz.A03(c06e2);
        C53942QjS c53942QjS = (C53942QjS) A01(c54193Qy12, c54076Qnv);
        boolean z2 = true;
        if ((c53942QjS == null || (set = (Set) c53942QjS.A06.getValue()) == null || !set.contains(c54193Qy12)) && !c54076Qnv.A0F.containsKey(c54193Qy12)) {
            z2 = false;
        }
        Lifecycle.State currentState = c54193Qy12.getLifecycle().getCurrentState();
        Lifecycle.State state = Lifecycle.State.CREATED;
        if (currentState.isAtLeast(state)) {
            if (z) {
                c54193Qy12.A00(state);
                c06e.addFirst(new QZL(c54193Qy12));
            }
            if (z2) {
                c54193Qy12.A00(state);
            } else {
                c54193Qy12.A00(Lifecycle.State.DESTROYED);
                A05(c54193Qy12, c54076Qnv);
            }
        }
        if (z || z2 || (c51414Osq = c54076Qnv.A05) == null) {
            return;
        }
        String str = c54193Qy12.A07;
        C24750yX.A0G(str, 0);
        ViewModelStore viewModelStore = (ViewModelStore) c51414Osq.A00.remove(str);
        if (viewModelStore != null) {
            viewModelStore.clear();
        }
    }

    public static final void A07(C54076Qnv c54076Qnv) {
        C06E c06e;
        while (true) {
            c06e = c54076Qnv.A0G;
            if (c06e.isEmpty() || !(((C54193Qy1) c06e.A0R()).A01 instanceof C51513OuY)) {
                break;
            } else {
                A06((C54193Qy1) c06e.A0R(), c54076Qnv, new C06E(), false);
            }
        }
        Object objA0S = c06e.A0S();
        if (objA0S != null) {
            c54076Qnv.A08.add(objA0S);
        }
        c54076Qnv.A0Q++;
        A08(c54076Qnv);
        int i = c54076Qnv.A0Q - 1;
        c54076Qnv.A0Q = i;
        if (i == 0) {
            List list = c54076Qnv.A08;
            ArrayList arrayListA0g = AbstractC12100Xa.A0g(list);
            list.clear();
            Iterator it = arrayListA0g.iterator();
            while (it.hasNext()) {
                C54193Qy1 c54193Qy1A0S = AbstractC50863Ofy.A0S(it);
                Iterator it2 = c54076Qnv.A09.iterator();
                if (it2.hasNext()) {
                    it2.next();
                    c54193Qy1A0S.A05.A00();
                    throw AnonymousClass001.A0R("onDestinationChanged");
                }
                c54076Qnv.A0K.DG3(c54193Qy1A0S);
            }
            c54076Qnv.A0L.DG3(AnonymousClass001.A0v(c06e));
            c54076Qnv.A0M.DG3(A02(c54076Qnv));
        }
    }

    public static final void A08(C54076Qnv c54076Qnv) {
        C52359Plx c52359Plx;
        Set set;
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(c54076Qnv.A0G);
        if (arrayListA0g.isEmpty()) {
            return;
        }
        ArrayList arrayListA1E = AbstractC16250gj.A1E(((C54193Qy1) AbstractC12100Xa.A0W(arrayListA0g)).A01);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (AbstractC12100Xa.A0W(arrayListA1E) instanceof InterfaceC55522Rjn) {
            Iterator it = AbstractC12100Xa.A0k(arrayListA0g).iterator();
            while (it.hasNext()) {
                AbstractC53780Qb1 abstractC53780Qb1 = AbstractC50863Ofy.A0S(it).A01;
                arrayListA0t.add(abstractC53780Qb1);
                if (!(abstractC53780Qb1 instanceof InterfaceC55522Rjn) && !(abstractC53780Qb1 instanceof C51513OuY)) {
                    break;
                }
            }
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it2 = AbstractC12100Xa.A0k(arrayListA0g).iterator();
        while (it2.hasNext()) {
            C54193Qy1 c54193Qy1A0S = AbstractC50863Ofy.A0S(it2);
            Lifecycle.State state = c54193Qy1A0S.A05.A03;
            AbstractC53780Qb1 abstractC53780Qb12 = c54193Qy1A0S.A01;
            AbstractC53780Qb1 abstractC53780Qb13 = (AbstractC53780Qb1) AbstractC12100Xa.A0V(arrayListA1E);
            if (abstractC53780Qb13 != null && abstractC53780Qb13.A03.A00 == abstractC53780Qb12.A03.A00) {
                if (state != Lifecycle.State.RESUMED) {
                    C53942QjS c53942QjS = (C53942QjS) A01(c54193Qy1A0S, c54076Qnv);
                    mapA0w.put(c54193Qy1A0S, (C18O.A1Y((c53942QjS == null || (set = (Set) c53942QjS.A06.getValue()) == null) ? null : Boolean.valueOf(set.contains(c54193Qy1A0S)), true) || ((c52359Plx = (C52359Plx) c54076Qnv.A0F.get(c54193Qy1A0S)) != null && c52359Plx.A00.get() == 0)) ? Lifecycle.State.STARTED : Lifecycle.State.RESUMED);
                }
                AbstractC53780Qb1 abstractC53780Qb14 = (AbstractC53780Qb1) AbstractC12100Xa.A0V(arrayListA0t);
                if (abstractC53780Qb14 != null && abstractC53780Qb14.A03.A00 == abstractC53780Qb12.A03.A00) {
                    if (arrayListA0t.isEmpty()) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    arrayListA0t.remove(0);
                }
                if (arrayListA1E.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                arrayListA1E.remove(0);
                C51513OuY c51513OuY = abstractC53780Qb12.A00;
                if (c51513OuY != null) {
                    arrayListA1E.add(c51513OuY);
                }
            } else if (arrayListA0t.isEmpty() || abstractC53780Qb12.A03.A00 != ((AbstractC53780Qb1) AbstractC12100Xa.A0U(arrayListA0t)).A03.A00) {
                c54193Qy1A0S.A00(Lifecycle.State.CREATED);
            } else {
                if (arrayListA0t.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                AbstractC53780Qb1 abstractC53780Qb15 = (AbstractC53780Qb1) arrayListA0t.remove(0);
                if (state == Lifecycle.State.RESUMED) {
                    c54193Qy1A0S.A00(Lifecycle.State.STARTED);
                } else {
                    Lifecycle.State state2 = Lifecycle.State.STARTED;
                    if (state != state2) {
                        mapA0w.put(c54193Qy1A0S, state2);
                    }
                }
                C51513OuY c51513OuY2 = abstractC53780Qb15.A00;
                if (c51513OuY2 != null) {
                    AbstractC22359AkK.A1T(c51513OuY2, arrayListA0t);
                }
            }
        }
        Iterator it3 = arrayListA0g.iterator();
        while (it3.hasNext()) {
            C54193Qy1 c54193Qy1A0S2 = AbstractC50863Ofy.A0S(it3);
            Lifecycle.State state3 = (Lifecycle.State) mapA0w.get(c54193Qy1A0S2);
            if (state3 != null) {
                c54193Qy1A0S2.A00(state3);
            } else {
                c54193Qy1A0S2.A05.A01();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.Qy1] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    private final boolean A09(Bundle bundle, C52875Puv c52875Puv, int i) {
        AbstractC53780Qb1 abstractC53780Qb1;
        C54193Qy1 c54193Qy1;
        AbstractC53780Qb1 abstractC53780Qb12;
        C51513OuY c51513OuY;
        AbstractC53780Qb1 abstractC53780Qb1A01;
        Map map = this.A0A;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            return false;
        }
        String strA0c = AnonymousClass001.A0c(numValueOf, map);
        Collection collectionValues = map.values();
        C44820L7b c44820L7b = new C44820L7b(strA0c, 2);
        C24750yX.A0G(collectionValues, 0);
        AbstractC11850Vz.A07(collectionValues, c44820L7b, true);
        C0NM<QZL> c0nm = (C0NM) C07260Aa.A02(this.A0B).remove(strA0c);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C54193Qy1 c54193Qy12 = (C54193Qy1) this.A0G.A0S();
        if ((c54193Qy12 == null || (abstractC53780Qb1 = c54193Qy12.A01) == null) && (abstractC53780Qb1 = this.A06) == null) {
            throw AnonymousClass001.A0P("You must call setGraph() before calling getGraph()");
        }
        if (c0nm != null) {
            for (QZL qzl : c0nm) {
                int i2 = qzl.A00.A00;
                C24750yX.A0G(abstractC53780Qb1, 0);
                if (abstractC53780Qb1.A03.A00 == i2) {
                    abstractC53780Qb1A01 = abstractC53780Qb1;
                } else {
                    if (!(abstractC53780Qb1 instanceof C51513OuY) || (c51513OuY = (C51513OuY) abstractC53780Qb1) == null) {
                        c51513OuY = abstractC53780Qb1.A00;
                        C24750yX.A0F(c51513OuY);
                    }
                    abstractC53780Qb1A01 = c51513OuY.A00.A01(c51513OuY, null, i2, true);
                }
                AbstractC52687Prf abstractC52687Prf = this.A04;
                if (abstractC53780Qb1A01 == null) {
                    String strA00 = AbstractC52907PvV.A00(abstractC52687Prf.A03, i2);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Restore State failed: destination ");
                    sbA0k.append(strA00);
                    throw C18P.A0d(abstractC53780Qb1, " cannot be found from the current destination ", sbA0k);
                }
                arrayListA0t.add(qzl.A01(this.A03 == null ? Lifecycle.State.CREATED : this.A01, this.A05, abstractC53780Qb1A01, abstractC52687Prf.A03));
                abstractC53780Qb1 = abstractC53780Qb1A01;
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!(((C54193Qy1) next).A01 instanceof C51513OuY)) {
                arrayListA0t3.add(next);
            }
        }
        Iterator it2 = arrayListA0t3.iterator();
        while (it2.hasNext()) {
            ?? A0S = AbstractC50863Ofy.A0S(it2);
            List list = (List) AbstractC12100Xa.A0X(arrayListA0t2);
            if (!C24750yX.areEqual((list == null || (c54193Qy1 = (C54193Qy1) AbstractC12100Xa.A0W(list)) == null || (abstractC53780Qb12 = c54193Qy1.A01) == null) ? null : abstractC53780Qb12.A04, A0S.A01.A04)) {
                list = arrayListA0t2;
                A0S = AbstractC16250gj.A1E(A0S);
            }
            list.add(A0S);
        }
        C0BN c0bn = new C0BN();
        Iterator it3 = arrayListA0t2.iterator();
        while (it3.hasNext()) {
            List list2 = (List) it3.next();
            AbstractC53762QaX abstractC53762QaXA00 = this.A07.A00(((C54193Qy1) AbstractC12100Xa.A0U(list2)).A01.A04);
            C59829TyL c59829TyL = new C59829TyL(1, bundle, this, arrayListA0t, c0bn, new C0CN());
            C24750yX.A0G(list2, 1);
            this.A0I = c59829TyL;
            abstractC53762QaXA00.A07(c52875Puv, list2);
            this.A0I = null;
        }
        return c0bn.element;
    }

    public final AbstractC53780Qb1 A0A() {
        C54193Qy1 c54193Qy1 = (C54193Qy1) this.A0G.A0S();
        if (c54193Qy1 != null) {
            return c54193Qy1.A01;
        }
        return null;
    }

    public final AbstractC53780Qb1 A0B(AbstractC53780Qb1 abstractC53780Qb1, int i) {
        AbstractC53780Qb1 abstractC53780Qb12;
        C51513OuY c51513OuY;
        C51513OuY c51513OuY2 = this.A06;
        if (c51513OuY2 == null) {
            return null;
        }
        if (c51513OuY2.A03.A00 == i && (abstractC53780Qb1 == null || (c51513OuY2.equals(abstractC53780Qb1) && abstractC53780Qb1.A00 == null))) {
            return this.A06;
        }
        C54193Qy1 c54193Qy1 = (C54193Qy1) this.A0G.A0S();
        if (c54193Qy1 == null || (abstractC53780Qb12 = c54193Qy1.A01) == null) {
            abstractC53780Qb12 = this.A06;
            C24750yX.A0F(abstractC53780Qb12);
        }
        C24750yX.A0G(abstractC53780Qb12, 0);
        if (abstractC53780Qb12.A03.A00 == i && (abstractC53780Qb1 == null || (abstractC53780Qb12.equals(abstractC53780Qb1) && C24750yX.areEqual(abstractC53780Qb12.A00, abstractC53780Qb1.A00)))) {
            return abstractC53780Qb12;
        }
        if (!(abstractC53780Qb12 instanceof C51513OuY) || (c51513OuY = (C51513OuY) abstractC53780Qb12) == null) {
            c51513OuY = abstractC53780Qb12.A00;
            C24750yX.A0F(c51513OuY);
        }
        return c51513OuY.A00.A01(c51513OuY, abstractC53780Qb1, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00e3 A[EDGE_INSN: B:283:0x00e3->B:196:0x00e3 BREAK  A[LOOP:2: B:180:0x007f->B:285:?]] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x027d A[PHI: r2
      0x027d: PHI (r2v6 X.09Z) = (r2v5 X.09Z), (r2v10 X.09Z) binds: [B:249:0x026f, B:253:0x027b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0C(Bundle bundle, AbstractC53780Qb1 abstractC53780Qb1, C52875Puv c52875Puv) {
        AbstractC53780Qb1 abstractC53780Qb12;
        C53942QjS c53942QjSA04;
        int iNextIndex;
        AbstractC53762QaX abstractC53762QaX;
        int i;
        C24750yX.A0G(abstractC53780Qb1, 0);
        Map map = this.A0E;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            ((C53942QjS) itA0u.next()).A00 = true;
        }
        C0BN c0bn = new C0BN();
        boolean z = false;
        boolean zA0E = (c52875Puv == null || (i = c52875Puv.A04) == -1) ? false : A0E(i, c52875Puv.A05, c52875Puv.A06);
        Bundle bundleA00 = abstractC53780Qb1.A00(bundle);
        if (c52875Puv == null) {
            C52360Ply c52360Ply = this.A04.A03;
            Lifecycle.State state = this.A03 != null ? Lifecycle.State.CREATED : this.A01;
            C51414Osq c51414Osq = this.A05;
            String strA03 = C24750yX.A03(UUID.randomUUID());
            C24750yX.A0G(state, 3);
            C54193Qy1 c54193Qy1 = new C54193Qy1(bundleA00, null, state, abstractC53780Qb1, c51414Osq, c52360Ply, strA03);
            AbstractC53762QaX abstractC53762QaXA00 = this.A07.A00(abstractC53780Qb1.A04);
            List listA07 = C24750yX.A07(c54193Qy1);
            this.A0I = new C59828TyK(6, bundleA00, abstractC53780Qb1, this, c0bn);
            abstractC53762QaXA00.A07(c52875Puv, listA07);
            this.A0I = null;
        } else if (c52875Puv.A07) {
            Map map2 = this.A0A;
            C52677PrV c52677PrV = abstractC53780Qb1.A03;
            if (AbstractC50863Ofy.A1U(map2, c52677PrV.A00)) {
                c0bn.element = A09(bundleA00, c52875Puv, c52677PrV.A00);
            } else if (c52875Puv.A08) {
                C54193Qy1 c54193Qy12 = (C54193Qy1) this.A0G.A0S();
                C06E c06e = this.A0G;
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(c06e);
                while (true) {
                    if (!listIteratorA0z.hasPrevious()) {
                        break;
                    }
                    if (((C54193Qy1) listIteratorA0z.previous()).A01 == abstractC53780Qb1) {
                        int iNextIndex2 = listIteratorA0z.nextIndex();
                        if (iNextIndex2 == -1) {
                            break;
                        }
                        if (abstractC53780Qb1 instanceof C51513OuY) {
                            List listA03 = C09O.A03(C09O.A0A(new C51134Oki(15), C51134Oki.A00(abstractC53780Qb1, 6)));
                            if (c06e.size() - iNextIndex2 == listA03.size()) {
                                List<E> listSubList = c06e.subList(iNextIndex2, c06e.size());
                                ArrayList arrayListA1R = AnonymousClass177.A1R(listSubList);
                                Iterator it = listSubList.iterator();
                                while (it.hasNext()) {
                                    AnonymousClass001.A1J(arrayListA1R, AbstractC50863Ofy.A0S(it).A01.A03.A00);
                                }
                                if (!arrayListA1R.equals(listA03)) {
                                    break;
                                }
                                C06E c06e2 = new C06E();
                                while (AnonymousClass001.A05(c06e) >= iNextIndex2) {
                                    C54193Qy1 c54193Qy13 = (C54193Qy1) AbstractC11850Vz.A03(c06e);
                                    A05(c54193Qy13, this);
                                    C54193Qy1 c54193Qy14 = new C54193Qy1(c54193Qy13.A01.A00(bundle), c54193Qy13.A03, c54193Qy13.A00, c54193Qy13.A01, c54193Qy13.A04, c54193Qy13.A06, c54193Qy13.A07);
                                    C52877Pux c52877Pux = c54193Qy14.A05;
                                    Lifecycle.State state2 = c54193Qy13.A00;
                                    C24750yX.A0G(state2, 0);
                                    c52877Pux.A02 = state2;
                                    Lifecycle.State state3 = c54193Qy13.A05.A03;
                                    C24750yX.A0G(state3, 0);
                                    c52877Pux.A03 = state3;
                                    c52877Pux.A01();
                                    c06e2.addFirst(c54193Qy14);
                                }
                                Iterator it2 = c06e2.iterator();
                                while (it2.hasNext()) {
                                    C54193Qy1 c54193Qy1A0S = AbstractC50863Ofy.A0S(it2);
                                    C51513OuY c51513OuY = c54193Qy1A0S.A01.A00;
                                    if (c51513OuY != null) {
                                        A04(c54193Qy1A0S, A00(c51513OuY.A03.A00));
                                    }
                                    c06e.add(c54193Qy1A0S);
                                }
                                Iterator it3 = c06e2.iterator();
                                while (it3.hasNext()) {
                                    C54193Qy1 c54193Qy1A0S2 = AbstractC50863Ofy.A0S(it3);
                                    AbstractC53762QaX abstractC53762QaXA002 = this.A07.A00(c54193Qy1A0S2.A01.A04);
                                    if (abstractC53762QaXA002 instanceof C51529Ouo) {
                                        C51529Ouo c51529Ouo = (C51529Ouo) abstractC53762QaXA002;
                                        C0X0 c0x0 = c51529Ouo.A02;
                                        if (c0x0.A1S()) {
                                            continue;
                                        } else {
                                            C0A7 c0a7A00 = C51529Ouo.A00(c54193Qy1A0S2, null, c51529Ouo);
                                            List listA032 = AbstractC53762QaX.A03(c51529Ouo);
                                            if (listA032.size() > 1) {
                                                C54193Qy1 c54193Qy15 = (C54193Qy1) AbstractC12100Xa.A0a(listA032, AnonymousClass001.A05(listA032) - 1);
                                                if (c54193Qy15 != null) {
                                                    C51529Ouo.A01(c51529Ouo, c54193Qy15.A07, false, true);
                                                }
                                                String str = c54193Qy1A0S2.A07;
                                                C51529Ouo.A01(c51529Ouo, str, true, true);
                                                c0x0.A1O(str, 1);
                                                C51529Ouo.A01(c51529Ouo, str, false, false);
                                                c0a7A00.A0X(str);
                                            }
                                            c0a7A00.A06();
                                            abstractC53762QaX = c51529Ouo;
                                            c53942QjSA04 = abstractC53762QaX.A04();
                                        }
                                    } else if (abstractC53762QaXA002 instanceof C51528Oun) {
                                        C51528Oun c51528Oun = (C51528Oun) abstractC53762QaXA002;
                                        C0X0 c0x02 = c51528Oun.A01;
                                        if (c0x02.A1S()) {
                                            continue;
                                        } else {
                                            Map map3 = c51528Oun.A03;
                                            String str2 = c54193Qy1A0S2.A07;
                                            C09Z c09z = (C09Z) map3.get(str2);
                                            if (c09z == null) {
                                                Fragment fragmentA0a = c0x02.A0a(str2);
                                                if ((fragmentA0a instanceof C09Z) && (c09z = (C09Z) fragmentA0a) != null) {
                                                    c09z.getLifecycle().removeObserver(c51528Oun.A02);
                                                    c09z.A0z();
                                                }
                                                C51528Oun.A00(c54193Qy1A0S2, c51528Oun).A0x(c0x02, str2);
                                                c53942QjSA04 = c51528Oun.A04();
                                                ListIterator listIteratorA0z2 = AbstractC93744aC.A0z((List) c53942QjSA04.A05.getValue());
                                                while (listIteratorA0z2.hasPrevious()) {
                                                    C54193Qy1 c54193Qy16 = (C54193Qy1) listIteratorA0z2.previous();
                                                    if (C24750yX.areEqual(c54193Qy16.A07, str2)) {
                                                        C0WC c0wc = c53942QjSA04.A04;
                                                        c0wc.D60(AbstractC061104s.A01(c54193Qy1A0S2, AbstractC061104s.A01(c54193Qy16, (Set) c0wc.getValue())));
                                                    }
                                                }
                                                throw new NoSuchElementException("List contains no element matching the predicate.");
                                            }
                                        }
                                    } else {
                                        AbstractC53780Qb1 abstractC53780Qb13 = c54193Qy1A0S2.A01;
                                        if (abstractC53780Qb13 != null) {
                                            abstractC53762QaXA002.A05(null, abstractC53780Qb13, AbstractC52908PvW.A00(new C51134Oki(9)));
                                            abstractC53762QaX = abstractC53762QaXA002;
                                            c53942QjSA04 = abstractC53762QaX.A04();
                                        } else {
                                            continue;
                                        }
                                    }
                                    synchronized (c53942QjSA04.A02) {
                                        ArrayList arrayListA0g = AbstractC12100Xa.A0g((Collection) c53942QjSA04.A05.getValue());
                                        ListIterator listIterator = arrayListA0g.listIterator(arrayListA0g.size());
                                        while (true) {
                                            if (!listIterator.hasPrevious()) {
                                                iNextIndex = -1;
                                                break;
                                            } else if (C24750yX.areEqual(((C54193Qy1) listIterator.previous()).A07, c54193Qy1A0S2.A07)) {
                                                iNextIndex = listIterator.nextIndex();
                                                break;
                                            }
                                        }
                                        arrayListA0g.set(iNextIndex, c54193Qy1A0S2);
                                        c53942QjSA04.A03.D60(arrayListA0g);
                                    }
                                }
                                z = true;
                            }
                        } else if (c54193Qy12 == null || (abstractC53780Qb12 = c54193Qy12.A01) == null || abstractC53780Qb1.A03.A00 != abstractC53780Qb12.A03.A00) {
                            break;
                        }
                    }
                }
                C52360Ply c52360Ply2 = this.A04.A03;
                if (this.A03 != null) {
                }
                C51414Osq c51414Osq2 = this.A05;
                String strA032 = C24750yX.A03(UUID.randomUUID());
                C24750yX.A0G(state, 3);
                C54193Qy1 c54193Qy17 = new C54193Qy1(bundleA00, null, state, abstractC53780Qb1, c51414Osq2, c52360Ply2, strA032);
                AbstractC53762QaX abstractC53762QaXA003 = this.A07.A00(abstractC53780Qb1.A04);
                List listA072 = C24750yX.A07(c54193Qy17);
                this.A0I = new C59828TyK(6, bundleA00, abstractC53780Qb1, this, c0bn);
                abstractC53762QaXA003.A07(c52875Puv, listA072);
                this.A0I = null;
            }
        }
        this.A0H.invoke();
        Iterator itA0u2 = C18O.A0u(map);
        while (itA0u2.hasNext()) {
            ((C53942QjS) itA0u2.next()).A00 = false;
        }
        if (zA0E || c0bn.element || z) {
            A07(this);
        } else {
            A08(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:435:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x04bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(Bundle bundle, C51513OuY c51513OuY) {
        Activity activity;
        int[] intArray;
        ArrayList parcelableArrayList;
        Bundle bundleA00;
        C54076Qnv c54076Qnv;
        C54193Qy1 c54193Qy1;
        AbstractC53780Qb1 abstractC53780Qb1;
        C51513OuY c51513OuY2;
        int length;
        AbstractC53780Qb1 abstractC53780Qb1A05;
        String strA00;
        Bundle[] bundleArr;
        int i;
        Bundle bundleA0O;
        int flags;
        AbstractC53780Qb1 abstractC53780Qb1A052;
        C51513OuY c51513OuY3;
        Bundle bundle2;
        C51513OuY c51513OuY4;
        Bundle bundle3;
        C06E c06e = this.A0G;
        if (!c06e.isEmpty()) {
            if ((this.A03 == null ? Lifecycle.State.CREATED : this.A01) == Lifecycle.State.DESTROYED) {
                throw AnonymousClass001.A0P("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
            }
        }
        if (C24750yX.areEqual(this.A06, c51513OuY)) {
            C0AF c0af = c51513OuY.A00.A01;
            int iA00 = c0af.A00();
            for (int i2 = 0; i2 < iA00; i2++) {
                Object objA05 = c0af.A05(i2);
                C51513OuY c51513OuY5 = this.A06;
                C24750yX.A0F(c51513OuY5);
                int iA02 = c51513OuY5.A00.A01.A02(i2);
                C51513OuY c51513OuY6 = this.A06;
                C24750yX.A0F(c51513OuY6);
                C0AF c0af2 = c51513OuY6.A00.A01;
                int iA01 = c0af2.A01(iA02);
                if (iA01 >= 0) {
                    c0af2.A03[iA01] = objA05;
                }
            }
            Iterator<E> it = c06e.iterator();
            while (it.hasNext()) {
                C54193Qy1 c54193Qy1A0S = AbstractC50863Ofy.A0S(it);
                AbstractC53780Qb1 abstractC53780Qb12 = c54193Qy1A0S.A01;
                C24750yX.A0G(abstractC53780Qb12, 0);
                C22190sv c22190svA0B = C0X7.A0B(C09O.A03(C51134Oki.A00(abstractC53780Qb12, 5)));
                AbstractC53780Qb1 abstractC53780Qb1A053 = this.A06;
                C24750yX.A0F(abstractC53780Qb1A053);
                Iterator it2 = c22190svA0B.iterator();
                while (it2.hasNext()) {
                    AbstractC53780Qb1 abstractC53780Qb13 = (AbstractC53780Qb1) it2.next();
                    if (!C24750yX.areEqual(abstractC53780Qb13, this.A06) || !C24750yX.areEqual(abstractC53780Qb1A053, c51513OuY)) {
                        if (abstractC53780Qb1A053 instanceof C51513OuY) {
                            abstractC53780Qb1A053 = ((C51513OuY) abstractC53780Qb1A053).A05(abstractC53780Qb13.A03.A00);
                            C24750yX.A0F(abstractC53780Qb1A053);
                        }
                    }
                }
                C24750yX.A0G(abstractC53780Qb1A053, 0);
                c54193Qy1A0S.A01 = abstractC53780Qb1A053;
            }
            return;
        }
        C51513OuY c51513OuY7 = this.A06;
        if (c51513OuY7 != null) {
            Iterator itA1E = AbstractC50864Ofz.A1E(this.A0A.keySet());
            while (itA1E.hasNext()) {
                int iA0D = AbstractC50863Ofy.A0D((Number) itA1E.next());
                Map map = this.A0E;
                Iterator itA0u = C18O.A0u(map);
                while (itA0u.hasNext()) {
                    ((C53942QjS) itA0u.next()).A00 = true;
                }
                boolean zA09 = A09(null, AbstractC52908PvW.A00(new C51134Oki(16)), iA0D);
                Iterator itA0u2 = C18O.A0u(map);
                while (itA0u2.hasNext()) {
                    ((C53942QjS) itA0u2.next()).A00 = false;
                }
                if (zA09) {
                    A0E(iA0D, true, false);
                }
            }
            A0E(c51513OuY7.A03.A00, true, false);
        }
        this.A06 = c51513OuY;
        Bundle bundle4 = this.A00;
        if (bundle4 != null && bundle4.containsKey("android-support-nav:controller:navigatorState:names")) {
            ArrayList<String> stringArrayList = bundle4.getStringArrayList("android-support-nav:controller:navigatorState:names");
            if (stringArrayList != null) {
                Iterator<String> it3 = stringArrayList.iterator();
                while (it3.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it3);
                    AbstractC53762QaX abstractC53762QaXA00 = this.A07.A00(strA0h);
                    C24750yX.A0G(strA0h, 1);
                    if (bundle4.containsKey(strA0h)) {
                        Bundle bundle5 = bundle4.getBundle(strA0h);
                        if (bundle5 == null) {
                            AbstractC52910PvY.A00(strA0h);
                        } else if (abstractC53762QaXA00 instanceof C51529Ouo) {
                            C51529Ouo c51529Ouo = (C51529Ouo) abstractC53762QaXA00;
                            ArrayList<String> stringArrayList2 = bundle5.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
                            if (stringArrayList2 != null) {
                                Set set = c51529Ouo.A05;
                                set.clear();
                                AbstractC11850Vz.A05(stringArrayList2, set);
                            }
                        }
                    }
                }
            } else {
                AbstractC52910PvY.A00("android-support-nav:controller:navigatorState:names");
            }
            throw C0RU.createAndThrow();
        }
        Bundle[] bundleArr2 = this.A0P;
        if (bundleArr2 != null) {
            for (Bundle bundle6 : bundleArr2) {
                QZL qzl = new QZL(bundle6);
                int i3 = qzl.A00.A00;
                AbstractC53780Qb1 abstractC53780Qb1A0B = A0B(null, i3);
                AbstractC52687Prf abstractC52687Prf = this.A04;
                if (abstractC53780Qb1A0B == null) {
                    String strA002 = AbstractC52907PvV.A00(abstractC52687Prf.A03, i3);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Restoring the Navigation back stack failed: destination ");
                    sbA0k.append(strA002);
                    sbA0k.append(" cannot be found from the current destination ");
                    sbA0k.append(A0A());
                    throw AbstractC50864Ofz.A0q(sbA0k);
                }
                C54193Qy1 c54193Qy1A01 = qzl.A01(this.A03 == null ? Lifecycle.State.CREATED : this.A01, this.A05, abstractC53780Qb1A0B, abstractC52687Prf.A03);
                AbstractC53762QaX abstractC53762QaXA002 = this.A07.A00(abstractC53780Qb1A0B.A04);
                Map map2 = this.A0E;
                Object c53942QjS = map2.get(abstractC53762QaXA002);
                if (c53942QjS == null) {
                    c53942QjS = new C53942QjS(this.A04, abstractC53762QaXA002);
                    map2.put(abstractC53762QaXA002, c53942QjS);
                }
                this.A0G.add(c54193Qy1A01);
                ((C53942QjS) c53942QjS).A05(c54193Qy1A01);
                C51513OuY c51513OuY8 = c54193Qy1A01.A01.A00;
                if (c51513OuY8 != null) {
                    A04(c54193Qy1A01, A00(c51513OuY8.A03.A00));
                }
            }
            this.A0H.invoke();
            this.A0P = null;
        }
        Collection collectionValues = C05A.A0A(this.A07.A00).values();
        ArrayList<AbstractC53762QaX> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : collectionValues) {
            if (!((AbstractC53762QaX) obj).A00) {
                arrayListA0t.add(obj);
            }
        }
        for (AbstractC53762QaX abstractC53762QaX : arrayListA0t) {
            Map map3 = this.A0E;
            Object c53942QjS2 = map3.get(abstractC53762QaX);
            if (c53942QjS2 == null) {
                AbstractC52687Prf abstractC52687Prf2 = this.A04;
                C24750yX.A0G(abstractC53762QaX, 0);
                c53942QjS2 = new C53942QjS(abstractC52687Prf2, abstractC53762QaX);
                map3.put(abstractC53762QaX, c53942QjS2);
            }
            abstractC53762QaX.A06((C53942QjS) c53942QjS2);
        }
        if (this.A06 == null || !this.A0G.isEmpty()) {
            A07(this);
            return;
        }
        AbstractC52687Prf abstractC52687Prf3 = this.A04;
        if (!abstractC52687Prf3.A06 && (activity = abstractC52687Prf3.A00) != null) {
            Intent intent = activity.getIntent();
            boolean z = false;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                ArrayList arrayList = null;
                if (extras != null) {
                    try {
                        intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                    } catch (Exception e) {
                        Log.e("NavController", AnonymousClass001.A0Z(intent, "handleDeepLink() could not extract deepLink from ", AnonymousClass001.A0k()), e);
                    }
                    bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
                    C24750yX.A0G(bundleA00, 0);
                    if (extras != null && (bundle3 = extras.getBundle("android-support-nav:controller:deepLinkExtras")) != null) {
                        bundleA00.putAll(bundle3);
                    }
                    if (intArray != null || intArray.length == 0) {
                        c54076Qnv = abstractC52687Prf3.A04;
                        c54193Qy1 = (C54193Qy1) c54076Qnv.A0G.A0S();
                        if (c54193Qy1 != null || (abstractC53780Qb1 = c54193Qy1.A01) == null) {
                            abstractC53780Qb1 = c54076Qnv.A06;
                            C24750yX.A0F(abstractC53780Qb1);
                        }
                        if (!(abstractC53780Qb1 instanceof C51513OuY)) {
                            C51513OuY c51513OuY9 = (C51513OuY) abstractC53780Qb1;
                            C51513OuY c51513OuY10 = c51513OuY9;
                            if (c51513OuY9 == null) {
                                C51513OuY c51513OuY11 = abstractC53780Qb1.A00;
                                C24750yX.A0F(c51513OuY11);
                                c51513OuY10 = c51513OuY11;
                            }
                            Uri data = intent.getData();
                            String action = intent.getAction();
                            String type = intent.getType();
                            C52763Psy c52763Psy = new C52763Psy();
                            c52763Psy.A00 = data;
                            c52763Psy.A01 = action;
                            c52763Psy.A02 = type;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            RKD rkdA04 = c51513OuY10.A04(c52763Psy, c51513OuY10);
                            if (rkdA04 != null) {
                                AbstractC53780Qb1 abstractC53780Qb14 = rkdA04.A03;
                                C06E c06e2 = new C06E();
                                AbstractC53780Qb1 abstractC53780Qb15 = abstractC53780Qb14;
                                do {
                                    c51513OuY2 = abstractC53780Qb15.A00;
                                    if (c51513OuY2 == null || c51513OuY2.A00.A00 != abstractC53780Qb15.A03.A00) {
                                        c06e2.addFirst(abstractC53780Qb15);
                                    }
                                    if (C24750yX.areEqual(c51513OuY2, null)) {
                                        break;
                                    } else {
                                        abstractC53780Qb15 = c51513OuY2;
                                    }
                                } while (c51513OuY2 != null);
                                List listA0m = AbstractC12100Xa.A0m(c06e2);
                                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0m);
                                Iterator it4 = listA0m.iterator();
                                while (it4.hasNext()) {
                                    AnonymousClass001.A1J(arrayListA1R, ((AbstractC53780Qb1) it4.next()).A03.A00);
                                }
                                intArray = AbstractC12100Xa.A18(arrayListA1R);
                                Bundle bundleA002 = abstractC53780Qb14.A00(rkdA04.A02);
                                if (bundleA002 != null) {
                                    bundleA00.putAll(bundleA002);
                                }
                            } else {
                                arrayList = parcelableArrayList;
                            }
                            if (intArray != null && (length = intArray.length) != 0) {
                                C54076Qnv c54076Qnv2 = abstractC52687Prf3.A04;
                                C51513OuY c51513OuY12 = c54076Qnv2.A06;
                                int i4 = 0;
                                do {
                                    int i5 = intArray[i4];
                                    if (i4 == 0) {
                                        C51513OuY c51513OuY13 = c54076Qnv2.A06;
                                        C24750yX.A0F(c51513OuY13);
                                        if (c51513OuY13.A03.A00 != i5) {
                                            strA00 = AbstractC52907PvV.A00(c54076Qnv2.A04.A03, i5);
                                            if (strA00 != null) {
                                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                                sbA0k2.append("Could not find destination ");
                                                sbA0k2.append(strA00);
                                                C24750yX.A0G(AnonymousClass001.A0Z(intent, " in the navigation graph, ignoring the deep link from ", sbA0k2), 1);
                                            }
                                            bundleA00.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                            bundleArr = new Bundle[length];
                                            i = 0;
                                            do {
                                                bundleA0O = AbstractC50865Og0.A0O(0);
                                                bundleA0O.putAll(bundleA00);
                                                if (arrayList != null && (bundle2 = (Bundle) arrayList.get(i)) != null) {
                                                    bundleA0O.putAll(bundle2);
                                                }
                                                bundleArr[i] = bundleA0O;
                                                i++;
                                            } while (i < length);
                                            flags = intent.getFlags();
                                            if ((268435456 & flags) != 0) {
                                                if ((flags & Constants.LOAD_RESULT_PGO) == 0) {
                                                    intent.addFlags(Constants.LOAD_RESULT_PGO);
                                                    Context context = abstractC52687Prf3.A01;
                                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                    ComponentName component = intent.getComponent();
                                                    if (component != null || (component = intent.resolveActivity(context.getPackageManager())) != null) {
                                                        int size = arrayListA0t2.size();
                                                        try {
                                                            for (Intent intentA01 = AbstractC41925Jrq.A01(component, context); intentA01 != null; intentA01 = AbstractC41925Jrq.A01(intentA01.getComponent(), context)) {
                                                                arrayListA0t2.add(size, intentA01);
                                                            }
                                                        } catch (PackageManager.NameNotFoundException e2) {
                                                            Log.e(AbstractC36434HSp.A00(249), AbstractC36434HSp.A00(181));
                                                            throw new IllegalArgumentException(e2);
                                                        }
                                                    }
                                                    arrayListA0t2.add(intent);
                                                    KQF.A00(context, arrayListA0t2);
                                                    Activity activity2 = abstractC52687Prf3.A00;
                                                    if (activity2 != null) {
                                                        activity2.finish();
                                                        activity2.overridePendingTransition(0, 0);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                z = true;
                                            }
                                            int i6 = 0;
                                            C54076Qnv c54076Qnv3 = abstractC52687Prf3.A04;
                                            if (z) {
                                                if (!c54076Qnv3.A0G.isEmpty()) {
                                                    C51513OuY c51513OuY14 = c54076Qnv3.A06;
                                                    C24750yX.A0F(c51513OuY14);
                                                    abstractC52687Prf3.A04.A0E(c51513OuY14.A03.A00, true, false);
                                                }
                                                while (i6 < length) {
                                                    int i7 = intArray[i6];
                                                    int i8 = i6 + 1;
                                                    Bundle bundle7 = bundleArr[i6];
                                                    AbstractC53780Qb1 abstractC53780Qb1A0B2 = abstractC52687Prf3.A04.A0B(null, i7);
                                                    if (abstractC53780Qb1A0B2 == null) {
                                                        String strA003 = AbstractC52907PvV.A00(abstractC52687Prf3.A03, i7);
                                                        StringBuilder sbA0n = AnonymousClass001.A0n("Deep Linking failed: destination ");
                                                        sbA0n.append(strA003);
                                                        sbA0n.append(" cannot be found from the current destination ");
                                                        sbA0n.append(abstractC52687Prf3.A04.A0A());
                                                        throw AbstractC50864Ofz.A0q(sbA0n);
                                                    }
                                                    abstractC52687Prf3.A04.A0C(bundle7, abstractC53780Qb1A0B2, AbstractC52908PvW.A00(new C55044RYh(abstractC52687Prf3, abstractC53780Qb1A0B2, 0)));
                                                    i6 = i8;
                                                }
                                            } else {
                                                C51513OuY c51513OuY15 = c54076Qnv3.A06;
                                                while (i6 < length) {
                                                    int i9 = intArray[i6];
                                                    Bundle bundle8 = bundleArr[i6];
                                                    if (i6 == 0) {
                                                        abstractC53780Qb1A052 = c54076Qnv3.A06;
                                                    } else {
                                                        C24750yX.A0F(c51513OuY15);
                                                        abstractC53780Qb1A052 = c51513OuY15.A05(i9);
                                                    }
                                                    if (abstractC53780Qb1A052 == null) {
                                                        String strA004 = AbstractC52907PvV.A00(abstractC52687Prf3.A03, i9);
                                                        StringBuilder sbA0n2 = AnonymousClass001.A0n("Deep Linking failed: destination ");
                                                        sbA0n2.append(strA004);
                                                        throw C18P.A0d(c51513OuY15, " cannot be found in graph ", sbA0n2);
                                                    }
                                                    if (i6 == length - 1) {
                                                        C51513OuY c51513OuY16 = c54076Qnv3.A06;
                                                        C24750yX.A0F(c51513OuY16);
                                                        int i10 = c51513OuY16.A03.A00;
                                                        C52875Puv c52875Puv = new C52875Puv();
                                                        c52875Puv.A08 = false;
                                                        c52875Puv.A07 = false;
                                                        c52875Puv.A04 = i10;
                                                        c52875Puv.A05 = true;
                                                        c52875Puv.A06 = false;
                                                        c52875Puv.A00 = 0;
                                                        c52875Puv.A01 = 0;
                                                        c52875Puv.A02 = -1;
                                                        c52875Puv.A03 = -1;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        abstractC52687Prf3.A04.A0C(bundle8, abstractC53780Qb1A052, c52875Puv);
                                                    } else if (abstractC53780Qb1A052 instanceof C51513OuY) {
                                                        while (true) {
                                                            c51513OuY3 = (C51513OuY) abstractC53780Qb1A052;
                                                            C24750yX.A0F(c51513OuY3);
                                                            if (!(c51513OuY3.A05(c51513OuY3.A00.A00) instanceof C51513OuY)) {
                                                                break;
                                                            } else {
                                                                abstractC53780Qb1A052 = c51513OuY3.A05(c51513OuY3.A00.A00);
                                                            }
                                                        }
                                                        c51513OuY15 = c51513OuY3;
                                                    }
                                                    i6++;
                                                }
                                            }
                                            abstractC52687Prf3.A06 = true;
                                            return;
                                        }
                                        abstractC53780Qb1A05 = c54076Qnv2.A06;
                                    } else {
                                        C24750yX.A0F(c51513OuY12);
                                        abstractC53780Qb1A05 = c51513OuY12.A05(i5);
                                    }
                                    if (abstractC53780Qb1A05 == null) {
                                        strA00 = AbstractC52907PvV.A00(c54076Qnv2.A04.A03, i5);
                                        if (strA00 != null) {
                                        }
                                        bundleA00.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                        bundleArr = new Bundle[length];
                                        i = 0;
                                        do {
                                            bundleA0O = AbstractC50865Og0.A0O(0);
                                            bundleA0O.putAll(bundleA00);
                                            if (arrayList != null) {
                                                bundleA0O.putAll(bundle2);
                                            }
                                            bundleArr[i] = bundleA0O;
                                            i++;
                                        } while (i < length);
                                        flags = intent.getFlags();
                                        if ((268435456 & flags) != 0) {
                                        }
                                        int i62 = 0;
                                        C54076Qnv c54076Qnv32 = abstractC52687Prf3.A04;
                                        if (z) {
                                        }
                                        abstractC52687Prf3.A06 = true;
                                        return;
                                    }
                                    if (i4 != length - 1 && (abstractC53780Qb1A05 instanceof C51513OuY)) {
                                        while (true) {
                                            c51513OuY4 = (C51513OuY) abstractC53780Qb1A05;
                                            C24750yX.A0F(c51513OuY4);
                                            if (!(c51513OuY4.A05(c51513OuY4.A00.A00) instanceof C51513OuY)) {
                                                break;
                                            } else {
                                                abstractC53780Qb1A05 = c51513OuY4.A05(c51513OuY4.A00.A00);
                                            }
                                        }
                                        c51513OuY12 = c51513OuY4;
                                    }
                                    i4++;
                                } while (i4 < length);
                                bundleA00.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                bundleArr = new Bundle[length];
                                i = 0;
                                do {
                                    bundleA0O = AbstractC50865Og0.A0O(0);
                                    bundleA0O.putAll(bundleA00);
                                    if (arrayList != null) {
                                    }
                                    bundleArr[i] = bundleA0O;
                                    i++;
                                } while (i < length);
                                flags = intent.getFlags();
                                if ((268435456 & flags) != 0) {
                                }
                                int i622 = 0;
                                C54076Qnv c54076Qnv322 = abstractC52687Prf3.A04;
                                if (z) {
                                }
                                abstractC52687Prf3.A06 = true;
                                return;
                            }
                        }
                    }
                } else {
                    intArray = null;
                    parcelableArrayList = extras == null ? null : extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
                    bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
                    C24750yX.A0G(bundleA00, 0);
                    if (extras != null) {
                        bundleA00.putAll(bundle3);
                    }
                    if (intArray != null) {
                        c54076Qnv = abstractC52687Prf3.A04;
                        c54193Qy1 = (C54193Qy1) c54076Qnv.A0G.A0S();
                        if (c54193Qy1 != null) {
                            abstractC53780Qb1 = c54076Qnv.A06;
                            C24750yX.A0F(abstractC53780Qb1);
                            if (!(abstractC53780Qb1 instanceof C51513OuY)) {
                            }
                        }
                    }
                }
            }
        }
        C51513OuY c51513OuY17 = this.A06;
        C24750yX.A0F(c51513OuY17);
        A0C(bundle, c51513OuY17, null);
    }

    public final boolean A0E(int i, boolean z, final boolean z2) {
        C06E c06e = this.A0G;
        if (!c06e.isEmpty()) {
            ArrayList<AbstractC53762QaX> arrayListA0t = AnonymousClass001.A0t();
            Iterator it = AbstractC12100Xa.A0k(c06e).iterator();
            while (it.hasNext()) {
                AbstractC53780Qb1 abstractC53780Qb1 = AbstractC50863Ofy.A0S(it).A01;
                AbstractC53762QaX abstractC53762QaXA00 = this.A07.A00(abstractC53780Qb1.A04);
                if (z || abstractC53780Qb1.A03.A00 != i) {
                    arrayListA0t.add(abstractC53762QaXA00);
                }
                if (abstractC53780Qb1.A03.A00 == i) {
                    final C0BN c0bn = new C0BN();
                    final C06E c06e2 = new C06E();
                    for (AbstractC53762QaX abstractC53762QaX : arrayListA0t) {
                        final C0BN c0bn2 = new C0BN();
                        C54193Qy1 c54193Qy1 = (C54193Qy1) this.A0G.A0R();
                        Function1 function1 = new Function1(this) { // from class: X.RYr
                            public final /* synthetic */ C54076Qnv A00;

                            {
                                this.A00 = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                C0BN c0bn3 = c0bn2;
                                C0BN c0bn4 = c0bn;
                                C54076Qnv c54076Qnv = this.A00;
                                boolean z3 = z2;
                                C06E c06e3 = c06e2;
                                C54193Qy1 c54193Qy12 = (C54193Qy1) obj;
                                C24750yX.A0G(c54193Qy12, 5);
                                c0bn3.element = true;
                                c0bn4.element = true;
                                C54076Qnv.A06(c54193Qy12, c54076Qnv, c06e3, z3);
                                return C0Es.A00;
                            }
                        };
                        C18O.A1K(abstractC53762QaX, 0, c54193Qy1);
                        this.A0J = function1;
                        if (abstractC53762QaX instanceof C51529Ouo) {
                            C51529Ouo c51529Ouo = (C51529Ouo) abstractC53762QaX;
                            final C0X0 c0x0 = c51529Ouo.A02;
                            if (!c0x0.A1S()) {
                                List listA03 = AbstractC53762QaX.A03(c51529Ouo);
                                int iIndexOf = listA03.indexOf(c54193Qy1);
                                List listSubList = listA03.subList(iIndexOf, listA03.size());
                                C54193Qy1 c54193Qy12 = (C54193Qy1) AbstractC12100Xa.A0U(listA03);
                                C54193Qy1 c54193Qy13 = (C54193Qy1) AbstractC12100Xa.A0a(listA03, iIndexOf - 1);
                                if (c54193Qy13 != null) {
                                    C51529Ouo.A01(c51529Ouo, c54193Qy13.A07, false, true);
                                }
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                for (Object obj : listSubList) {
                                    C09P c09pA0A = C09O.A0A(new C51134Oki(10), AbstractC12100Xa.A0H(c51529Ouo.A04));
                                    String str = ((C54193Qy1) obj).A07;
                                    Iterator it2 = c09pA0A.iterator();
                                    int i2 = 0;
                                    while (true) {
                                        if (it2.hasNext()) {
                                            Object next = it2.next();
                                            if (i2 < 0) {
                                                AbstractC16250gj.A1L();
                                                throw C0RU.createAndThrow();
                                            }
                                            if (C24750yX.areEqual(str, next)) {
                                                break;
                                            }
                                            i2++;
                                        } else if (!C24750yX.areEqual(str, c54193Qy12.A07)) {
                                        }
                                    }
                                    arrayListA0t2.add(obj);
                                }
                                Iterator it3 = arrayListA0t2.iterator();
                                while (it3.hasNext()) {
                                    C51529Ouo.A01(c51529Ouo, AbstractC50863Ofy.A0S(it3).A07, true, true);
                                }
                                if (z2) {
                                    Iterator it4 = AbstractC12100Xa.A0k(listSubList).iterator();
                                    while (it4.hasNext()) {
                                        C54193Qy1 c54193Qy1A0S = AbstractC50863Ofy.A0S(it4);
                                        if (!C24750yX.areEqual(c54193Qy1A0S, c54193Qy12)) {
                                            final String str2 = c54193Qy1A0S.A07;
                                            c0x0.A1K(new C0M8(str2) { // from class: X.0Wy
                                                public final String A00;

                                                {
                                                    this.A00 = str2;
                                                }

                                                @Override // p000X.C0M8
                                                public boolean AVj(ArrayList arrayList, ArrayList arrayList2) {
                                                    return this.A01.A1a(this.A00, arrayList, arrayList2);
                                                }
                                            }, false);
                                            c51529Ouo.A05.add(str2);
                                        }
                                    }
                                } else {
                                    c0x0.A1O(c54193Qy1.A07, 1);
                                }
                                c51529Ouo.A04().A07(c54193Qy1, z2);
                            }
                        } else if (abstractC53762QaX instanceof C51528Oun) {
                            C51528Oun c51528Oun = (C51528Oun) abstractC53762QaX;
                            C0X0 c0x02 = c51528Oun.A01;
                            if (!c0x02.A1S()) {
                                List listA032 = AbstractC53762QaX.A03(c51528Oun);
                                int iIndexOf2 = listA032.indexOf(c54193Qy1);
                                Iterator it5 = AbstractC12100Xa.A0k(listA032.subList(iIndexOf2, listA032.size())).iterator();
                                while (it5.hasNext()) {
                                    Fragment fragmentA0a = c0x02.A0a(AbstractC50863Ofy.A0S(it5).A07);
                                    if (fragmentA0a != null) {
                                        ((C09Z) fragmentA0a).A0z();
                                    }
                                }
                                C51528Oun.A01(c54193Qy1, c51528Oun, iIndexOf2, z2);
                            }
                        } else {
                            List listA033 = AbstractC53762QaX.A03(abstractC53762QaX);
                            if (!listA033.contains(c54193Qy1)) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("popBackStack was called with ");
                                sbA0k.append(c54193Qy1);
                                throw C18P.A0d(listA033, " which does not exist in back stack ", sbA0k);
                            }
                            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA033);
                            C54193Qy1 c54193Qy14 = null;
                            do {
                                if (abstractC53762QaX instanceof C51527Oum) {
                                    Activity activity = ((C51527Oum) abstractC53762QaX).A00;
                                    if (activity == null) {
                                        break;
                                    }
                                    activity.finish();
                                    c54193Qy14 = (C54193Qy1) listIteratorA0z.previous();
                                } else {
                                    c54193Qy14 = (C54193Qy1) listIteratorA0z.previous();
                                }
                            } while (!C24750yX.areEqual(c54193Qy14, c54193Qy1));
                            if (c54193Qy14 != null) {
                                abstractC53762QaX.A04().A06(c54193Qy14, z2);
                            }
                        }
                        this.A0J = null;
                        if (!c0bn2.element) {
                            break;
                        }
                    }
                    if (z2) {
                        if (!z) {
                            C0MR c0mrA00 = C51134Oki.A00(abstractC53780Qb1, 13);
                            C55046RYj c55046RYj = new C55046RYj(this, 2);
                            C24750yX.A0G(c0mrA00, 0);
                            C19290np c19290np = new C19290np();
                            c19290np.A01 = c0mrA00;
                            c19290np.A00 = c55046RYj;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C24220xP c24220xP = new C24220xP(c19290np);
                            while (c24220xP.hasNext()) {
                                AbstractC53780Qb1 abstractC53780Qb12 = (AbstractC53780Qb1) c24220xP.next();
                                Map map = this.A0A;
                                Integer numValueOf = Integer.valueOf(abstractC53780Qb12.A03.A00);
                                QZL qzl = (QZL) c06e2.A0Q();
                                map.put(numValueOf, qzl != null ? qzl.A00.A03 : null);
                            }
                        }
                        if (!c06e2.isEmpty()) {
                            C52581Ppo c52581Ppo = ((QZL) c06e2.A0P()).A00;
                            C0MR c0mrA002 = C51134Oki.A00(A0B(null, c52581Ppo.A00), 14);
                            C55046RYj c55046RYj2 = new C55046RYj(this, 3);
                            C24750yX.A0G(c0mrA002, 0);
                            C19290np c19290np2 = new C19290np();
                            c19290np2.A01 = c0mrA002;
                            c19290np2.A00 = c55046RYj2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C24220xP c24220xP2 = new C24220xP(c19290np2);
                            while (c24220xP2.hasNext()) {
                                this.A0A.put(Integer.valueOf(((AbstractC53780Qb1) c24220xP2.next()).A03.A00), c52581Ppo.A03);
                            }
                            Collection collectionValues = this.A0A.values();
                            String str3 = c52581Ppo.A03;
                            if (collectionValues.contains(str3)) {
                                this.A0B.put(str3, c06e2);
                            }
                        }
                    }
                    this.A0H.invoke();
                    return c0bn.element;
                }
            }
            C24750yX.A0G(AbstractC10760Rg.A0k("Ignoring popBackStack to destination ", AbstractC52907PvV.A00(this.A04.A03, i), " as it was not found on the current back stack"), 1);
        }
        return false;
    }
}
