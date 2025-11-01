package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.Calendar;

/* renamed from: X.5qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C122795qG implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;

    @NeverInline
    public C122795qG(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            throw C18P.A0c(str);
        }
        C271918d c271918d = new C271918d(100186);
        C122605ps c122605ps = (C122605ps) AbstractC272018e.A05(100177);
        FbUserSession fbUserSession = this.A01;
        if (!C24750yX.areEqual(String.valueOf(Calendar.getInstance().get(6)), ((FbSharedPreferences) c122605ps.A00.A00.get()).BGH(C28061Ce.A01.A03(AbstractC28041Cc.A0A.A06("has_nux_query_run"), ((FbUserSessionImpl) fbUserSession).A02)))) {
            G1M g1m = (G1M) c271918d.get();
            C1E6.A0E(new H8K(5, fbUserSession, g1m, new C33964Fyx(this)), AbstractC93744aC.A0T(fbUserSession, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C153987Hl.class, null, "MessengerNidoNux", null, "fbandroid", null, -1672025020, 0, 1532357479L, 1532357479L, false, true))), g1m.A01);
        }
    }
}
