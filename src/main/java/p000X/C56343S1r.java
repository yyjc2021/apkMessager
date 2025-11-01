package p000X;

import android.os.Build;
import android.view.ViewGroup;
import com.facebook.orca.R;
import java.lang.ref.Reference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.S1r, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56343S1r {
    public static AbstractC59561TsQ A02 = new S8x();
    public static ThreadLocal A04 = new ThreadLocal();
    public static ArrayList A03 = AnonymousClass001.A0t();
    public C06A A01 = new C06A(0);
    public C06A A00 = new C06A(0);

    public static C06A A00() {
        C06A c06a;
        ThreadLocal threadLocal = A04;
        Reference reference = (Reference) threadLocal.get();
        if (reference != null && (c06a = (C06A) reference.get()) != null) {
            return c06a;
        }
        C06A c06a2 = new C06A(0);
        threadLocal.set(AbstractC93734aB.A1C(c06a2));
        return c06a2;
    }

    public static S8v A01(ViewGroup viewGroup, AbstractC59561TsQ abstractC59561TsQ) {
        ArrayList arrayList = A03;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!abstractC59561TsQ.A0j()) {
            throw AnonymousClass001.A0L("The Transition must support seeking.");
        }
        arrayList.add(viewGroup);
        AbstractC59561TsQ abstractC59561TsQClone = abstractC59561TsQ.clone();
        C56460S8l c56460S8l = new C56460S8l();
        c56460S8l.A0o(abstractC59561TsQClone);
        A05(viewGroup, c56460S8l);
        viewGroup.setTag(R.id._name_removed__res_0x7f0b1782, null);
        A04(viewGroup, c56460S8l);
        viewGroup.invalidate();
        return c56460S8l.A0B();
    }

    public static void A02(ViewGroup viewGroup) {
        A03.remove(viewGroup);
        AbstractCollection abstractCollection = (AbstractCollection) A00().get(viewGroup);
        if (abstractCollection == null || abstractCollection.isEmpty()) {
            return;
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(abstractCollection);
        int size = arrayListA0v.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((AbstractC59561TsQ) arrayListA0v.get(size)).A0W(viewGroup);
            }
        }
    }

    public static void A03(ViewGroup viewGroup, AbstractC59561TsQ abstractC59561TsQ) {
        ArrayList arrayList = A03;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (abstractC59561TsQ == null) {
            abstractC59561TsQ = A02;
        }
        AbstractC59561TsQ abstractC59561TsQClone = abstractC59561TsQ.clone();
        A05(viewGroup, abstractC59561TsQClone);
        viewGroup.setTag(R.id._name_removed__res_0x7f0b1782, null);
        A04(viewGroup, abstractC59561TsQClone);
    }

    public static void A04(ViewGroup viewGroup, AbstractC59561TsQ abstractC59561TsQ) {
        TY3 ty3 = new TY3();
        ty3.A01 = abstractC59561TsQ;
        ty3.A00 = viewGroup;
        viewGroup.addOnAttachStateChangeListener(ty3);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(ty3);
    }

    public static void A05(ViewGroup viewGroup, AbstractC59561TsQ abstractC59561TsQ) {
        AbstractCollection abstractCollection = (AbstractCollection) A00().get(viewGroup);
        if (abstractCollection != null && abstractCollection.size() > 0) {
            Iterator it = abstractCollection.iterator();
            while (it.hasNext()) {
                ((AbstractC59561TsQ) it.next()).A0T(viewGroup);
            }
        }
        abstractC59561TsQ.A0Z(viewGroup, true);
        C8KO c8ko = (C8KO) viewGroup.getTag(R.id._name_removed__res_0x7f0b1782);
        if (c8ko != null) {
            c8ko.A03.getTag(R.id._name_removed__res_0x7f0b1782);
        }
    }

    public void A06(C8KO c8ko, C8KO c8ko2, AbstractC59561TsQ abstractC59561TsQ) {
        C06A c06a = this.A00;
        C0SJ c06a2 = (C0SJ) c06a.get(c8ko2);
        if (c06a2 == null) {
            c06a2 = new C06A(0);
            c06a.put(c8ko2, c06a2);
        }
        c06a2.put(c8ko, abstractC59561TsQ);
    }
}
