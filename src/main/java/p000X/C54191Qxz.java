package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.Qxz */
/* loaded from: classes10.dex */
public final class C54191Qxz implements LifecycleEventObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f3149$t;
    public final Object A00;

    public C54191Qxz(Object obj, int i) {
        this.f3149$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Object obj;
        AbstractC53762QaX abstractC53762QaX;
        int iNextIndex;
        switch (this.f3149$t) {
            case 0:
                AbstractC56363S3h abstractC56363S3h = (AbstractC56363S3h) this.A00;
                if (event == Lifecycle.Event.ON_DESTROY) {
                    abstractC56363S3h.A02();
                    return;
                }
                return;
            case 1:
                C18O.A1K(lifecycleOwner, 0, event);
                int iOrdinal = event.ordinal();
                if (iOrdinal == 0) {
                    C09Z c09z = (C09Z) lifecycleOwner;
                    Iterable iterable = (Iterable) ((AbstractC53762QaX) this.A00).A04().A05.getValue();
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            if (C24750yX.areEqual(AbstractC50863Ofy.A0S(it).A07, c09z.mTag)) {
                                return;
                            }
                        }
                    }
                    c09z.A0z();
                    return;
                }
                obj = null;
                if (iOrdinal != 2) {
                    if (iOrdinal != 4) {
                        if (iOrdinal == 5) {
                            Fragment fragment = (Fragment) lifecycleOwner;
                            AbstractC53762QaX abstractC53762QaX2 = (AbstractC53762QaX) this.A00;
                            for (Object obj2 : AbstractC53762QaX.A02(abstractC53762QaX2)) {
                                if (C24750yX.areEqual(((C54193Qy1) obj2).A07, fragment.mTag)) {
                                    obj = obj2;
                                }
                            }
                            C54193Qy1 c54193Qy1 = (C54193Qy1) obj;
                            if (c54193Qy1 != null) {
                                abstractC53762QaX2.A04().A02(c54193Qy1);
                            }
                            fragment.getLifecycle().removeObserver(this);
                            return;
                        }
                        return;
                    }
                    C09Z c09z2 = (C09Z) lifecycleOwner;
                    if (c09z2.A0o().isShowing()) {
                        return;
                    }
                    C51528Oun c51528Oun = (C51528Oun) this.A00;
                    List listA03 = AbstractC53762QaX.A03(c51528Oun);
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA03);
                    while (true) {
                        if (!listIteratorA0z.hasPrevious()) {
                            iNextIndex = -1;
                        } else if (C24750yX.areEqual(((C54193Qy1) listIteratorA0z.previous()).A07, c09z2.mTag)) {
                            iNextIndex = listIteratorA0z.nextIndex();
                        }
                    }
                    C54193Qy1 c54193Qy12 = (C54193Qy1) AbstractC12100Xa.A0a(listA03, iNextIndex);
                    C24750yX.areEqual(AbstractC12100Xa.A0X(listA03), c54193Qy12);
                    if (c54193Qy12 != null) {
                        C51528Oun.A01(c54193Qy12, c51528Oun, iNextIndex, false);
                        return;
                    }
                    return;
                }
                Fragment fragment2 = (Fragment) lifecycleOwner;
                abstractC53762QaX = (AbstractC53762QaX) this.A00;
                for (Object obj3 : AbstractC53762QaX.A02(abstractC53762QaX)) {
                    if (C24750yX.areEqual(((C54193Qy1) obj3).A07, fragment2.mTag)) {
                        obj = obj3;
                    }
                }
                break;
                break;
            case 2:
                abstractC53762QaX = (AbstractC53762QaX) this.A00;
                C18P.A1I(lifecycleOwner, event);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    Fragment fragment3 = (Fragment) lifecycleOwner;
                    obj = null;
                    for (Object obj4 : AbstractC53762QaX.A02(abstractC53762QaX)) {
                        if (C24750yX.areEqual(((C54193Qy1) obj4).A07, fragment3.mTag)) {
                            obj = obj4;
                        }
                    }
                    break;
                } else {
                    return;
                }
            case 3:
                C54076Qnv c54076Qnv = (C54076Qnv) this.A00;
                C24750yX.A0G(event, 2);
                c54076Qnv.A01 = event.getTargetState();
                if (c54076Qnv.A06 != null) {
                    Iterator it2 = AbstractC12100Xa.A0g(c54076Qnv.A0G).iterator();
                    while (it2.hasNext()) {
                        C52877Pux c52877Pux = AbstractC50863Ofy.A0S(it2).A05;
                        C54193Qy1 c54193Qy13 = c52877Pux.A06;
                        Lifecycle.State targetState = event.getTargetState();
                        C24750yX.A0G(targetState, 0);
                        c54193Qy13.A00 = targetState;
                        c52877Pux.A02 = event.getTargetState();
                        c52877Pux.A01();
                    }
                    return;
                }
                return;
            default:
                ((QOJ) this.A00).A00(false);
                return;
        }
        C54193Qy1 c54193Qy14 = (C54193Qy1) obj;
        if (c54193Qy14 != null) {
            abstractC53762QaX.A04().A02(c54193Qy14);
        }
    }
}
