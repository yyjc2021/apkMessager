package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: X.PuG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52837PuG {
    public void A00(int i) {
        if (this instanceof C51562OvU) {
            C51562OvU c51562OvU = (C51562OvU) this;
            if (c51562OvU.f3102$t == 0) {
                ((QOJ) c51562OvU.A00).A00(false);
                return;
            } else {
                if (i == 0) {
                    ((ViewPager2) c51562OvU.A00).A03();
                    return;
                }
                return;
            }
        }
        if (this instanceof C51561OvT) {
            try {
                Iterator it = ((C51561OvT) this).A00.iterator();
                while (it.hasNext()) {
                    ((AbstractC52837PuG) it.next()).A00(i);
                }
            } catch (ConcurrentModificationException e) {
                throw AbstractC50863Ofy.A0h("Adding and removing callbacks during dispatch to callbacks is not supported", e);
            }
        }
    }

    public void A01(int i) {
        if (this instanceof C51561OvT) {
            try {
                Iterator it = ((C51561OvT) this).A00.iterator();
                while (it.hasNext()) {
                    ((AbstractC52837PuG) it.next()).A01(i);
                }
                return;
            } catch (ConcurrentModificationException e) {
                throw AbstractC50863Ofy.A0h("Adding and removing callbacks during dispatch to callbacks is not supported", e);
            }
        }
        if (this instanceof C51562OvU) {
            C51562OvU c51562OvU = (C51562OvU) this;
            int i2 = c51562OvU.f3102$t;
            Object obj = c51562OvU.A00;
            if (i2 == 0) {
                ((QOJ) obj).A00(false);
                return;
            }
            ViewPager2 viewPager2 = (ViewPager2) obj;
            if (viewPager2.A00 != i) {
                viewPager2.A00 = i;
                viewPager2.A09.A00();
            }
        }
    }

    public void A02(int i, float f, int i2) {
        if (this instanceof C51561OvT) {
            try {
                Iterator it = ((C51561OvT) this).A00.iterator();
                while (it.hasNext()) {
                    ((AbstractC52837PuG) it.next()).A02(i, f, i2);
                }
                return;
            } catch (ConcurrentModificationException e) {
                throw AbstractC50863Ofy.A0h("Adding and removing callbacks during dispatch to callbacks is not supported", e);
            }
        }
        if (!(this instanceof C51560OvS)) {
            return;
        }
        C51560OvS c51560OvS = (C51560OvS) this;
        if (c51560OvS.A01 == null) {
            return;
        }
        float f2 = -f;
        int i3 = 0;
        while (true) {
            LinearLayoutManager linearLayoutManager = c51560OvS.A00;
            if (i3 >= linearLayoutManager.A0V()) {
                return;
            }
            View viewA0g = linearLayoutManager.A0g(i3);
            if (viewA0g == null) {
                throw AnonymousClass001.A0P(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", AnonymousClass001.A1a(Integer.valueOf(i3), linearLayoutManager.A0V())));
            }
            c51560OvS.A01.DFm(viewA0g, (AbstractC882949k.A04(viewA0g) - i) + f2);
            i3++;
        }
    }
}
