package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1P0 */
/* loaded from: classes2.dex */
public final class C1P0 extends AbstractC63092tJ {
    public String A00;
    public boolean A01;
    public boolean A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C4A3 A0F;
    public final C49m A0G;
    public final AbstractC63212tX A0H;
    public final List A0I;
    public final Map A0J;
    public final ReentrantLock A0K;
    public final Context A0L;
    public final C273418w A0D = C273518x.A00(67424);
    public final C273418w A0E = C273318u.A00(67523);
    public final C273418w A06 = C273518x.A00(65725);

    public C1P0() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0L = contextA00;
        this.A03 = C27791Ba.A00(contextA00, 131196);
        this.A07 = C273518x.A00(67665);
        this.A0C = C273518x.A00(65750);
        this.A09 = C273518x.A00(67031);
        this.A0B = C273518x.A00(67819);
        this.A04 = C273518x.A00(67767);
        this.A05 = C273518x.A00(67769);
        this.A08 = C273318u.A00(67815);
        this.A0A = C273318u.A00(65964);
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A0J = mapSynchronizedMap;
        this.A0K = new ReentrantLock();
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        C24750yX.A0C(listSynchronizedList);
        this.A0I = listSynchronizedList;
        this.A01 = true;
        this.A00 = "";
        this.A0H = new C62192rp(this, 0);
        this.A0G = new C62462sG(this, 1);
        this.A0F = new C63112tL(this, 0);
    }

    public static final int A00(C1P0 c1p0, String str) {
        Object obj = c1p0.A0J.get(str);
        if (obj == null) {
            obj = 0;
        }
        return ((Number) obj).intValue();
    }

    public static final void A01(FbUserSession fbUserSession, C1P0 c1p0, PRELoggingEvent pRELoggingEvent) {
        if (!c1p0.A0b()) {
            ReentrantLock reentrantLock = c1p0.A0K;
            reentrantLock.lock();
            try {
                if (!c1p0.A0b()) {
                    reentrantLock.lock();
                    c1p0.A0I.add(pRELoggingEvent);
                    return;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        String str = pRELoggingEvent.A01;
        String str2 = pRELoggingEvent.A02;
        Long lValueOf = Long.valueOf(pRELoggingEvent.A00);
        C24750yX.A0G(fbUserSession, 0);
        A02(c1p0, lValueOf, str, str2);
    }

    public static final void A02(C1P0 c1p0, Long l, String str, String str2) {
        StringBuilder sb;
        String strA0Z = (str2 == null || str2.length() == 0) ? str : AbstractC10760Rg.A0Z(str, str2);
        int iA00 = A00(c1p0, strA0Z) + 1;
        if (str2 == null || str2.length() == 0) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append('/');
            sb.append(iA00);
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append('/');
            sb.append(iA00);
            sb.append(str2);
        }
        String string = sb.toString();
        if (iA00 <= 5) {
            if (l == null) {
                c1p0.A0I(string);
            } else {
                c1p0.A0W(string, TimeUnit.MILLISECONDS, l.longValue());
            }
            c1p0.A0J.put(strA0Z, Integer.valueOf(iA00));
        }
    }
}
