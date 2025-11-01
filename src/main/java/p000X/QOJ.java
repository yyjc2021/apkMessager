package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class QOJ {
    public LifecycleEventObserver A00;
    public AbstractC872343z A01;
    public AbstractC52837PuG A02;
    public ViewPager2 A03;
    public long A04 = -1;
    public final /* synthetic */ C51327Oqf A05;

    public QOJ(C51327Oqf c51327Oqf) {
        this.A05 = c51327Oqf;
    }

    public void A00(boolean z) {
        Fragment fragment;
        C51327Oqf c51327Oqf = this.A05;
        C0X0 c0x0 = c51327Oqf.A07;
        if (c0x0.A1S() || this.A03.A08.A02 != 0) {
            return;
        }
        AnonymousClass033 anonymousClass033 = c51327Oqf.A04;
        if (anonymousClass033.A01() != 0) {
            c51327Oqf.getItemCount();
            int i = this.A03.A00;
            if (i < c51327Oqf.getItemCount()) {
                long j = i;
                if ((j != this.A04 || z) && (fragment = (Fragment) anonymousClass033.A06(j)) != null && fragment.isAdded()) {
                    this.A04 = j;
                    C0A7 c0a7 = new C0A7(c0x0);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Fragment fragment2 = null;
                    for (int i2 = 0; i2 < anonymousClass033.A01(); i2++) {
                        long jA03 = anonymousClass033.A03(i2);
                        Fragment fragment3 = (Fragment) anonymousClass033.A05(i2);
                        if (fragment3.isAdded()) {
                            if (jA03 != this.A04) {
                                c0a7.A0Q(fragment3, Lifecycle.State.STARTED);
                                QVf qVf = c51327Oqf.A00;
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                Iterator it = qVf.A00.iterator();
                                if (it.hasNext()) {
                                    it.next();
                                    throw AnonymousClass001.A0R("onFragmentMaxLifecyclePreUpdated");
                                }
                                arrayListA0t.add(arrayListA0t2);
                            } else {
                                fragment2 = fragment3;
                            }
                            fragment3.setMenuVisibility(AnonymousClass001.A1O((jA03 > this.A04 ? 1 : (jA03 == this.A04 ? 0 : -1))));
                        }
                    }
                    if (fragment2 != null) {
                        c0a7.A0Q(fragment2, Lifecycle.State.RESUMED);
                        QVf qVf2 = c51327Oqf.A00;
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        Iterator it2 = qVf2.A00.iterator();
                        if (it2.hasNext()) {
                            it2.next();
                            throw AnonymousClass001.A0R("onFragmentMaxLifecyclePreUpdated");
                        }
                        arrayListA0t.add(arrayListA0t3);
                    }
                    if (c0a7.A0C.isEmpty()) {
                        return;
                    }
                    c0a7.A08();
                    Collections.reverse(arrayListA0t);
                    Iterator it3 = arrayListA0t.iterator();
                    while (it3.hasNext()) {
                        QVf.A00((List) it3.next());
                    }
                }
            }
        }
    }
}
