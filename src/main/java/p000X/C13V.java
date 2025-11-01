package p000X;

import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.13V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C13V {
    public RealtimeSinceBootClock A00;
    public C255211o A01;
    public C255811u A02;
    public C12M A03;
    public C12Z A04;
    public Map A05;

    public static void A00(C13R c13r, C13V c13v) {
        boolean z;
        EnumC262814n enumC262814n = c13r.A04;
        int i = c13r.A01;
        C14F c14f = c13r.A03;
        String strName = enumC262814n.name();
        Integer numValueOf = Integer.valueOf(i);
        Map map = c13v.A05;
        synchronized (map) {
            if (map.get(numValueOf) == c13r) {
                map.remove(numValueOf);
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            int i2 = i;
            boolean z2 = c13r instanceof C259213c;
            if (z2) {
                i2 = ((C259213c) c13r).A00;
            }
            c13v.A01.A0G("timeout", c13r.A05, null, C0C1.A00(C0RG.A01), i, i2, z2 ? ((C259213c) c13r).A01 : 0, c14f.A0a);
        } else {
            C18960nH.A0O("MqttOperationManager", "operation/timeout/duplicate; id=%d, operation=%s, client=%s", numValueOf, strName, c14f);
        }
        c13r.A01();
        boolean zEquals = enumC262814n.equals(EnumC262814n.PINGRESP);
        if (zEquals || enumC262814n.equals(EnumC262814n.PUBACK)) {
            TimeoutException timeoutException = new TimeoutException();
            C14P c14p = zEquals ? C14P.PING : C14P.PUBLISH;
            synchronized (c14f) {
                C14F.A02(c14f, c14p, C14T.A09, timeoutException);
            }
        }
    }

    public C13R A01(C14F c14f, AnonymousClass130 anonymousClass130, EnumC262814n enumC262814n, String str, int i, int i2) {
        C13R c13r;
        final C13R c13r2 = new C13R(c14f, enumC262814n, str, i, SystemClock.elapsedRealtime());
        Map map = this.A05;
        synchronized (map) {
            c13r = (C13R) map.put(Integer.valueOf(c13r2.A01), c13r2);
        }
        if (c13r != null) {
            c13r.A01();
            C18960nH.A0N("MqttOperationManager", "operation/add/duplicate; id=%d, name=%s", Integer.valueOf(c13r.A01), c13r.A04.name());
        }
        c13r2.A02(this.A04.schedule(new Runnable() { // from class: X.13T
            public static final String __redex_internal_original_name = "MqttOperationManager$2";

            @Override // java.lang.Runnable
            public void run() {
                C13V.A00(c13r2, this);
            }
        }, TimeUnit.SECONDS, i2));
        C11M.A01(anonymousClass130);
        C11M.A02(AnonymousClass001.A1T(c13r2.A07));
        c13r2.A07 = anonymousClass130;
        return c13r2;
    }

    public C13R A02(C14F c14f, EnumC262814n enumC262814n, String str, int i, int i2) {
        C13R c13r;
        final C13R c13r2 = new C13R(c14f, enumC262814n, str, i, SystemClock.elapsedRealtime());
        Map map = this.A05;
        synchronized (map) {
            c13r = (C13R) map.put(Integer.valueOf(c13r2.A01), c13r2);
        }
        if (c13r != null) {
            c13r.A01();
            C18960nH.A0N("MqttOperationManager", "operation/add/duplicate; id=%d, name=%s", Integer.valueOf(c13r.A01), c13r.A04.name());
        }
        c13r2.A02(this.A04.schedule(new Runnable() { // from class: X.13S
            public static final String __redex_internal_original_name = "MqttOperationManager$1";

            @Override // java.lang.Runnable
            public void run() {
                C13V.A00(c13r2, this);
            }
        }, TimeUnit.SECONDS, i2));
        return c13r2;
    }
}
