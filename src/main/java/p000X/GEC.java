package p000X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.SimpleMessageNotification;

/* loaded from: classes7.dex */
public final class GEC {
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C1ZI A0E;
    public final C273418w A07 = AbstractC93734aB.A0d();
    public final C02P A0D = (C02P) AbstractC93734aB.A11();
    public final C273418w A06 = AbstractC93734aB.A0Y();
    public final C273418w A0B = C273518x.A00(131194);
    public final C273418w A09 = ECF.A0b();
    public final C273418w A0A = C273518x.A00(100514);
    public final C273418w A08 = AbstractC165607oQ.A0O();
    public final C273418w A0C = C273518x.A00(100190);

    public GEC() {
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        this.A00 = c18u;
        Context context = FbInjector.A02;
        C24750yX.A0F(context);
        this.A02 = C273318u.A01(context, 67056);
        this.A04 = C273318u.A01(context, 67054);
        this.A03 = C273318u.A01(context, 100516);
        this.A01 = C27791Ba.A00(context, 131201);
        this.A05 = C27791Ba.A00(context, 131204);
        this.A0E = ((C1ZH) C272118f.A01(16645)).A00("notification_instance");
    }

    public final Activity A00() {
        Activity activityA0D = ((C1GO) C273418w.A0D(this.A06)).A0D();
        while (activityA0D != null && activityA0D.isChild()) {
            activityA0D = activityA0D.getParent();
        }
        return activityA0D;
    }

    public final Integer A01(Intent intent, ENQ enq, FbUserSession fbUserSession, SimpleMessageNotification simpleMessageNotification, int i) {
        boolean zA0V = C24750yX.A0V(fbUserSession, simpleMessageNotification);
        C0M4 c0m4 = this.A00;
        C24750yX.A0C(ECK.A0C(c0m4).getString(2132018603));
        String str = simpleMessageNotification.A00;
        if (str == null) {
            str = "";
        }
        long jA00 = C273418w.A00(this.A07);
        C5V0 c5v0A02 = ((C100474md) this.A02.get()).A02((Context) ECG.A0s(c0m4), fbUserSession, simpleMessageNotification, i);
        c5v0A02.A0L(str);
        c5v0A02.A09(jA00);
        c5v0A02.A0g = zA0V;
        if (intent != null) {
            C0M4 c0m42 = this.A03;
            PendingIntent pendingIntentA05 = ((C126775xz) c0m42.get()).A05(intent, simpleMessageNotification, i);
            C24750yX.A0F(pendingIntentA05);
            c5v0A02.A0A(pendingIntentA05);
            PendingIntent pendingIntentA0D = ((C126775xz) c0m42.get()).A0D(simpleMessageNotification, null, i);
            C24750yX.A0F(pendingIntentA0D);
            c5v0A02.A0B(pendingIntentA0D);
        }
        if (enq != null) {
            c5v0A02.A0I(enq);
        }
        c5v0A02.A0K(((Context) c0m4.get()).getString(2132018603));
        c5v0A02.A0M(zA0V);
        c5v0A02.A0J(str);
        ((AnonymousClass531) this.A04.get()).A07(ECG.A04(c5v0A02), simpleMessageNotification, i);
        C5JQ.A00(fbUserSession, this.A0A, simpleMessageNotification);
        return C0RG.A01;
    }

    public final void A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (((C1GO) C273418w.A0D(this.A06)).A0J()) {
            return;
        }
        C273418w.A0G(this.A0C);
        if (C82163ra.A00(fbUserSession)) {
            ((C1OF) C273418w.A0D(this.A09)).A0N(false);
        }
    }

    public final boolean A03() {
        C4CF c4cf;
        ComponentCallbacks2 componentCallbacks2A00 = A00();
        if (!(componentCallbacks2A00 instanceof C4CF) || (c4cf = (C4CF) componentCallbacks2A00) == null) {
            return false;
        }
        try {
            return c4cf.ADe();
        } catch (NullPointerException e) {
            C273418w.A06(this.A08).softReport(AbstractC93724aA.A00(791), e);
            return true;
        }
    }

    public final boolean A04(FbUserSession fbUserSession, ThreadKey threadKey) {
        C4CF c4cf;
        ThreadKey threadKeyAi0;
        C24750yX.A0G(fbUserSession, 0);
        ComponentCallbacks2 componentCallbacks2A00 = A00();
        if (!(componentCallbacks2A00 instanceof C4CF) || (c4cf = (C4CF) componentCallbacks2A00) == null || (threadKeyAi0 = c4cf.Ai0()) == null) {
            return false;
        }
        if (!threadKeyAi0.A15() || !C18N.A1X(C1CO.A08(), 2342163262713380995L)) {
            return threadKeyAi0.equals(threadKey);
        }
        C2M9 c2m9 = threadKeyAi0.A06;
        if (threadKey != null) {
            return c2m9 == threadKey.A06 && threadKeyAi0.A01 == threadKey.A01;
        }
        throw AnonymousClass001.A0O();
    }

    public final boolean A05(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        return this.A0D == C02P.A0D || !(A00() == null || A04(fbUserSession, threadKey) || A03());
    }
}
