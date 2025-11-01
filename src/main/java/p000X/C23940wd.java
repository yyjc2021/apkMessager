package p000X;

import android.content.Context;
import android.content.IntentFilter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.0wd */
/* loaded from: classes.dex */
public class C23940wd {
    public static C23940wd A08;
    public static final C09b A09 = new C09b();
    public static final C070309c A0A = new C070309c();
    public C070809h A00;
    public C25070zm A01;
    public C12280Xy A02;
    public Map A03;
    public C070909i A04;
    public final List A05;
    public final Set A06;
    public final Map A07;

    public synchronized C070909i A05() {
        C070909i c070909i;
        c070909i = this.A04;
        if (c070909i == null) {
            C070809h c070809h = this.A00;
            if (c070809h == null) {
                c070809h = new C070809h(A0A, A09);
                this.A00 = c070809h;
            }
            c070909i = new C070909i(c070809h, null, this.A05, this.A06);
            this.A04 = c070909i;
        }
        return c070909i;
    }

    public synchronized C25070zm A06() {
        C25070zm c25070zm;
        c25070zm = this.A01;
        if (c25070zm == null) {
            c25070zm = new C25070zm(A07(), null, this.A05, this.A06);
            this.A01 = c25070zm;
        }
        return c25070zm;
    }

    public synchronized C12280Xy A07() {
        C12280Xy c12280Xy;
        c12280Xy = this.A02;
        if (c12280Xy == null) {
            C070309c c070309c = A0A;
            C09b c09b = A09;
            C061504w c061504wA00 = AbstractC061404v.A00();
            c12280Xy = new C12280Xy(c070309c, c09b);
            c12280Xy.A00 = c061504wA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c12280Xy;
        }
        return c12280Xy;
    }

    public synchronized C10350Pg A08(C061504w c061504w) {
        Map map;
        map = this.A03;
        if (!map.containsKey(c061504w)) {
            map.put(c061504w, new C10350Pg(A0A, A09, c061504w, "TrustedAppIntentScope", false));
        }
        return (C10350Pg) map.get(c061504w);
    }

    public static synchronized C23940wd A03() {
        C23940wd c23940wd;
        try {
            c23940wd = A08;
            if (c23940wd == null) {
                c23940wd = new C23940wd();
                A08 = c23940wd;
            }
        } finally {
        }
        return c23940wd;
    }

    public static void A04(Context context, C0L5 c0l5) {
        Iterator it = c0l5.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                return;
            }
            IntentFilter intentFilter = (IntentFilter) it.next();
            Integer numA05 = c0l5.A05();
            if (numA05 == C0RG.A00) {
                context.registerReceiver(c0l5, intentFilter);
            } else {
                C0EK.A00(c0l5, context, intentFilter, numA05 == C0RG.A01);
            }
        }
    }

    public C23940wd() {
        synchronized (C070409d.class) {
            if (C070409d.A00 == null) {
                C070409d.A00 = new C070509e();
            }
        }
        Set set = AbstractC070609f.A00;
        C24750yX.A0C(set);
        this.A06 = set;
        synchronized (C070409d.class) {
            if (C070409d.A00 == null) {
                C070409d.A00 = new C070509e();
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC070709g.A00);
        C24750yX.A0C(listUnmodifiableList);
        this.A05 = listUnmodifiableList;
        this.A00 = null;
        this.A02 = null;
        this.A04 = null;
        this.A01 = null;
        this.A03 = AnonymousClass001.A0w();
        this.A07 = AnonymousClass001.A0w();
    }
}
