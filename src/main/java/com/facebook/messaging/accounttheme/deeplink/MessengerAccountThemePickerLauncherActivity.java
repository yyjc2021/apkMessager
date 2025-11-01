package com.facebook.messaging.accounttheme.deeplink;

import android.R;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.B3V;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C150636zf;
import p000X.C18O;
import p000X.C22450Alq;
import p000X.C22549AnT;
import p000X.C25696C4t;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28534DcO;
import p000X.C2AA;
import p000X.C2AC;
import p000X.C31351Sk;
import p000X.CaC;
import p000X.D4h;
import p000X.EL1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MessengerAccountThemePickerLauncherActivity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0C();
    public final C273418w A01 = C273518x.A00(68201);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.D4h] */
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C25696C4t d4h;
        super.A31(bundle);
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra("extra_entry_point");
        B3V b3v = new B3V();
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0O(b3v, R.id.content);
        c0a7A0F.A06();
        FbUserSession fbUserSessionA0J = AbstractC22360AkL.A0J(this, this.A00);
        boolean zA09 = ((C31351Sk) C273418w.A0D(this.A01)).A09(fbUserSessionA0J);
        C0X0 c0x0BH4 = BH4();
        if (zA09) {
            d4h = new D4h(this, b3v, c0x0BH4, fbUserSessionA0J, stringExtra, new C22450Alq(b3v, 28));
        } else {
            C22450Alq c22450Alq = new C22450Alq(b3v, 29);
            C18O.A1N(c0x0BH4, 3, fbUserSessionA0J);
            C25696C4t c25696C4t = new C25696C4t(this, b3v, c0x0BH4, fbUserSessionA0J, stringExtra, c22450Alq);
            c25696C4t.A00 = this;
            c25696C4t.A01 = fbUserSessionA0J;
            c25696C4t.A02 = AbstractC165607oQ.A0J();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            d4h = c25696C4t;
        }
        if (!(d4h instanceof C25696C4t)) {
            SettableFuture settableFutureA00 = CaC.A00(((D4h) d4h).A00, d4h.A03);
            C273418w.A0J(d4h.A06, C28534DcO.A00(d4h, 54), settableFutureA00);
            return;
        }
        C25696C4t c25696C4t2 = d4h;
        Context context = c25696C4t2.A00;
        FbUserSession fbUserSession = c25696C4t2.A01;
        C150636zf c150636zf = new C150636zf(context, fbUserSession, false);
        C2AC c2acA00 = C2AA.A00(new EL1(new C22549AnT(41, c150636zf, (Object) null, c25696C4t2), 8), CaC.A00(context, fbUserSession), C273418w.A0E(c25696C4t2.A02));
        C273418w.A0J(c25696C4t2.A02, C28534DcO.A00(c25696C4t2, 55), c2acA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        overridePendingTransition(0, 0);
    }
}
