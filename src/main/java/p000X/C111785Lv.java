package p000X;

import android.content.Context;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Map;

/* renamed from: X.5Lv */
/* loaded from: classes4.dex */
public final class C111785Lv implements InterfaceC163347kJ, InterfaceC76083eT {
    public String A00;
    public final LruCache A02 = new LruCache(10);
    public final LruCache A01 = new LruCache(128);

    public final void A00(long j, String str, int i) {
        LruCache lruCache = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(j);
        sbA0k.append(':');
        lruCache.put(AnonymousClass001.A0e(str, sbA0k), Integer.valueOf(i));
    }

    @Override // p000X.InterfaceC76083eT
    public void A8g(C5M5 c5m5, Map map) {
        Object obj;
        Object obj2 = map.get("att_pk");
        Number number = obj2 instanceof Long ? (Number) obj2 : null;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432366851263L) || number == null || (obj = this.A02.get(number)) == null) {
            return;
        }
        c5m5.A03("product_extras", AbstractC12100Xa.A0b(", ", "", "", C03S.A01(new C03R("session_id", obj)).entrySet(), C174058At.A00, -1));
        String str = (String) map.get("att_local_id");
        if (str != null) {
            LruCache lruCache = this.A01;
            long jLongValue = number.longValue();
            StringBuilder sb = new StringBuilder();
            sb.append(jLongValue);
            sb.append(':');
            sb.append(str);
            Number number2 = (Number) lruCache.get(sb.toString());
            if (number2 != null) {
                c5m5.A00("resolution_code", number2.intValue());
            }
        }
        Object obj3 = map.get("msys_thread_pk");
        if (!(obj3 instanceof String) || obj3 == null) {
            return;
        }
        c5m5.A04("render_on_foreground", obj3.equals(this.A00));
    }

    @Override // p000X.InterfaceC163347kJ
    public void C90(C111815Ly c111815Ly, Integer num) {
        Map map;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432366851263L) && num == C0RG.A01) {
            C111725Lp c111725Lp = c111815Ly.A07;
            Object obj = null;
            if (c111725Lp != null && (map = c111725Lp.A0G) != null) {
                obj = map.get("att_pk");
            }
            if (!(obj instanceof Long) || obj == null) {
                return;
            }
            LruCache lruCache = this.A02;
            Number number = (Number) lruCache.get(obj);
            if (number == null || System.currentTimeMillis() - number.longValue() > 3000) {
                lruCache.put(obj, Long.valueOf(System.currentTimeMillis()));
            }
        }
    }
}
