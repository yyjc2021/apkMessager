package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.55n */
/* loaded from: classes4.dex */
public final class C1080755n {
    public int A00;
    public Context A01;
    public boolean A02;
    public final C0M4 A03;
    public final C0M4 A04 = AbstractC93744aC.A0F();
    public final C0M4 A05 = C271818c.A00(66068);

    public C1080755n() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A03 = new C27801Bb(contextA00, 65622);
        this.A00 = 0;
        this.A02 = false;
    }

    public static ImmutableMap A00(C1080755n c1080755n) {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        if (A01(c1080755n)) {
            C0M4 c0m4 = c1080755n.A04;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
            C28051Cd c28051Cd = C23A.A0R;
            for (C28051Cd c28051Cd2 : fbSharedPreferences.AvC(c28051Cd)) {
                builder.put(c28051Cd2.A02(c28051Cd), Integer.valueOf(((FbSharedPreferences) c0m4.get()).Atr(c28051Cd2, 0)));
            }
        }
        return builder.build();
    }

    public static boolean A01(C1080755n c1080755n) {
        if (!((C2AO) c1080755n.A05.get()).A08()) {
            return false;
        }
        c1080755n.A04.get();
        return true;
    }

    public int A02(FbUserSession fbUserSession) {
        int iIntValue = 0;
        if (!A01(this)) {
            return 0;
        }
        if (this.A02) {
            return this.A00;
        }
        ImmutableMap immutableMapA00 = A00(this);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C4GG it = immutableMapA00.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!((String) entry.getKey()).equals(str)) {
                iIntValue += ((Number) entry.getValue()).intValue();
            }
        }
        return iIntValue;
    }

    public void A03() {
        if (A01(this)) {
            C48c c48cA0V = C18P.A0V(this.A04);
            c48cA0V.Co4(C23A.A0Q);
            c48cA0V.commit();
        }
    }

    public void A04() {
        C0M4 c0m4 = this.A04;
        c0m4.get();
        C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
        c48cEdit.Cph(C23A.A0R);
        c48cEdit.commit();
    }

    public void A05(FbUserSession fbUserSession, String str, int i) {
        if (A01(this)) {
            C0M4 c0m4 = this.A04;
            C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
            C28051Cd c28051Cd = C30721Ph.A02;
            c48cEdit.Ck8(AbstractC1083156q.A00(str, false), i);
            c48cEdit.commit();
            C48c c48cEdit2 = ((FbSharedPreferences) c0m4.get()).edit();
            c48cEdit2.Ck8(C23A.A0Q, A02(fbUserSession));
            c48cEdit2.commit();
            Intent intent = new Intent();
            intent.setAction("com.facebook.orca.ACTION_PAGE_BADGE_UPDATED");
            intent.putExtra("page_id", str);
            ((C49Y) this.A03.get()).Cur(intent);
        }
    }
}
