package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.base.MoreObjects;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* renamed from: X.2jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58432jZ {
    public final InterstitialTrigger A00;
    public final String A01;
    public final Throwable A02;
    public final Map A03;
    public final SortedSet A04;
    public volatile boolean A05;

    public C58432jZ(InterstitialTrigger interstitialTrigger, String str) {
        C24750yX.A0G(interstitialTrigger, 1);
        this.A00 = interstitialTrigger;
        this.A01 = str;
        this.A03 = new HashMap();
        this.A04 = new TreeSet();
        this.A02 = new Throwable(AbstractC10760Rg.A0Z("Added Reason: ", str));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2jZ) */
    public static final synchronized void A00(C58432jZ c58432jZ, String str) {
        synchronized (c58432jZ) {
            C119355jx c119355jx = (C119355jx) c58432jZ.A03.remove(str);
            if (c119355jx != null) {
                c58432jZ.A04.remove(c119355jx);
            }
        }
    }

    public final synchronized void A01(C119105jB c119105jB, int i) {
        String str = c119105jB.A02;
        Map map = this.A03;
        if (((C119355jx) map.get(str)) != null) {
            A02(c119105jB, i);
        } else {
            C119355jx c119355jx = new C119355jx(c119105jB, i);
            map.put(str, c119355jx);
            this.A04.add(c119355jx);
        }
    }

    public final synchronized void A02(C119105jB c119105jB, int i) {
        String str = c119105jB.A02;
        Map map = this.A03;
        C119355jx c119355jx = (C119355jx) map.get(str);
        if (c119355jx != null && c119355jx.A00 != i) {
            SortedSet sortedSet = this.A04;
            sortedSet.remove(c119355jx);
            C119355jx c119355jx2 = new C119355jx(c119105jB, i);
            map.put(str, c119355jx2);
            sortedSet.add(c119355jx2);
        }
    }

    public synchronized String toString() {
        MoreObjects.ToStringHelper stringHelper;
        stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("KnowinglyFullyRestored", this.A05);
        stringHelper.add("Trigger", this.A00);
        stringHelper.add("RankedInterstitials", this.A04);
        return C24750yX.A03(stringHelper);
    }
}
