package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.FfY */
/* loaded from: classes7.dex */
public final class C32940FfY {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public final void A00(Uri uri, FbUserSession fbUserSession) throws NumberFormatException {
        C10E c10eA0F;
        ListenableFuture listenableFutureA0E;
        if (C24750yX.A03(uri).length() != 0) {
            if (!AbstractC17990lQ.A00(uri)) {
                ECH.A0K(this.A02).A0M(this.A00, uri, fbUserSession, "MessengerMsysQuickPromotionActionHandler.handleAction");
                return;
            }
            HQV hqv = (HQV) C273418w.A0D(this.A06);
            Context context = this.A00;
            Intent intentAu1 = hqv.Au1(context, uri.toString());
            if (intentAu1 == null) {
                intentAu1 = AbstractC93734aB.A0D(uri);
                intentAu1.addFlags(268435456);
            }
            if (!(context instanceof Activity)) {
                intentAu1.addFlags(268435456);
            }
            try {
                Uri data = intentAu1.getData();
                if (!AbstractC17990lQ.A00(uri) || (!(data == null || AbstractC17990lQ.A00(data)) || intentAu1.getBooleanExtra("force_external_browser", false))) {
                    c10eA0F = C53A.A01(uri) ? (C0FN) ((C06I) C273418w.A0D(this.A04)).A03.get() : (C10E) ((C06I) C273418w.A0D(this.A04)).A01.get();
                    C24750yX.A0F(c10eA0F);
                } else {
                    if (AnonymousClass001.A1Q(uri, "fb-service")) {
                        ECI.A0c(this.A04).A0E(context, intentAu1);
                        return;
                    }
                    if (AbstractC17990lQ.A03(uri)) {
                        c10eA0F = AbstractC93754aD.A0c(this.A04).A0F("MESSENGER_VIDEO_CALL");
                    } else {
                        if (!AbstractC17990lQ.A04(uri)) {
                            if (AnonymousClass001.A1Q(uri, "fb") && ((C02P) C273418w.A0D(this.A03)) == C02P.A0Q) {
                                C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
                                Context context2 = this.A00;
                                C24750yX.A0G(context2, 1);
                                listenableFutureA0E = C2AA.A01(new H7B(0, context2, uri, fbUserSession, c45611zVA0f), c45611zVA0f.A0D(context2, fbUserSession));
                            } else {
                                listenableFutureA0E = AbstractC76803hP.A0E(false);
                            }
                            C1E6.A0E(ED8.A00(this, intentAu1, 54), listenableFutureA0E, ECH.A18(this.A01));
                            return;
                        }
                        c10eA0F = AbstractC93754aD.A0c(this.A04).A0F("MESSENGER_MEETUP_REQUEST");
                    }
                }
                c10eA0F.A0B(context, intentAu1);
            } catch (Exception e) {
                AbstractC93754aD.A1H((C0NX) C273418w.A0D(this.A05), "msys_quick_promotion_action_handler_exception", e, 817898008);
            }
        }
    }
}
