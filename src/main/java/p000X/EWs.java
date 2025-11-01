package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class EWs extends L7A {
    public FbUserSession A00;

    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj) {
        String stringExtra;
        FbUserSession fbUserSession;
        Integer num;
        C3JE c3je = (C3JE) obj;
        C1GO c1go = (C1GO) C272118f.A01(65725);
        G6E g6e = (G6E) AbstractC272018e.A05(100735);
        if (intent == null || (stringExtra = intent.getStringExtra(C18M.A00(1129))) == null) {
            return;
        }
        if (c1go.A0I()) {
            fbUserSession = this.A00;
            num = C0RG.A00;
        } else {
            if (c1go.A0J()) {
                AbstractC272018e.A05(98563);
                C1BN.A0A();
                if (!C18N.A1X(C1CO.A08(), 36313772394618460L)) {
                    fbUserSession = this.A00;
                    if (((C33644Ft8) C1C7.A04(fbUserSession, 100742)).A00) {
                        num = C0RG.A0C;
                    }
                }
                C24750yX.A0G(context, 0);
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
                C24K c24k = (C24K) C272118f.A01(65681);
                C24750yX.A0G(fbUserSessionA08, 0);
                Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.chatheads.ACTION_CLOSE_CHAT_HEADS_FOR_BLOCKING");
                intentA08.putExtra("com.facebook.orca.chatheads.EXTRA_BLOCKING_URL", stringExtra);
                intentA08.putExtra("com.facebook.orca.chatheads.EXTRA_BLOCKING_IN_FOREGROUND", true);
                C24K.A00(intentA08, c24k);
                AbstractC33090Fjm.A00(context, stringExtra);
                return;
            }
            fbUserSession = this.A00;
            num = C0RG.A01;
        }
        c3je.A00(false, num);
        g6e.A00(fbUserSession, stringExtra);
    }
}
