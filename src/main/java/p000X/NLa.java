package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.service.model.SetSettingsParams;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class NLa {
    public int A00;
    public long A01;
    public Context A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public NotificationSetting A09;
    public SetSettingsParams A0A;
    public C47935Mqm A0B;
    public ListenableFuture A0C;
    public ListenableFuture A0D;
    public ScheduledFuture A0E;
    public boolean A0F;
    public boolean A0G;

    public static final void A00(NLa nLa) {
        if (nLa.A0C == null && nLa.A0D == null) {
            FZV fzv = (FZV) C273418w.A0D(nLa.A06);
            FbUserSession fbUserSession = nLa.A03;
            boolean zAc7 = C273418w.A0B(nLa.A05).Ac7(C1DM.A3A, true);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            Boolean boolValueOf = Boolean.valueOf(zAc7);
            C06T c06tA02 = anonymousClass067.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, boolValueOf, "should_include_in_switch_account_badges");
            GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
            C99824lL c99824lLA0C = ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(LhN.class, "PageNotificationSettingsNotificationDotPrefMutation", null, "input", "fbandroid", 684703432, 384, 1376970530L, 1376970530L, false, true));
            fzv.A00.get();
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA0C, 543944369611493L);
            ListenableFuture listenableFutureA04 = c1obA02.A04(c99824lLA0C);
            nLa.A0D = listenableFutureA04;
            C1E6.A0D(LWn.A00(nLa, 8), listenableFutureA04);
        }
    }

    public static final void A01(NLa nLa) {
        ScheduledFuture scheduledFuture = nLa.A0E;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        nLa.A0E = AbstractC93754aD.A0z(nLa.A08).schedule(new O8P(nLa), nLa.A01, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.NLa) */
    public static final synchronized boolean A02(NLa nLa) {
        boolean z;
        synchronized (nLa) {
            ScheduledFuture scheduledFuture = nLa.A0E;
            z = false;
            if (scheduledFuture != null && scheduledFuture.cancel(false) && nLa.A0C == null) {
                if (nLa.A0D == null) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final synchronized void A03() {
        if (this.A0B != null && ((C4BJ) C273418w.A0D(this.A04)).BYw() && this.A0C == null && this.A0D == null) {
            C47935Mqm c47935Mqm = this.A0B;
            C24750yX.A0F(c47935Mqm);
            SetSettingsParams setSettingsParams = new SetSettingsParams();
            setSettingsParams.A01 = c47935Mqm.A01;
            setSettingsParams.A00 = c47935Mqm.A00;
            this.A0A = setSettingsParams;
            this.A0B = null;
            FV5 fv5 = (FV5) C273418w.A0D(this.A07);
            FbUserSession fbUserSession = this.A03;
            SetSettingsParams setSettingsParams2 = this.A0A;
            C24750yX.A0F(setSettingsParams2);
            String strValueOf = String.valueOf(setSettingsParams2.A00.A00());
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            String strA00 = ECE.A00(525);
            C06T c06tA02 = anonymousClass067.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strValueOf, strA00);
            GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "data");
            C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(LhO.class, "PageNotificationSettingsUpdateGlobalMuteMutation", null, null, "fbandroid", 1461986108, 0, 3089721031L, 3089721031L, false, true));
            fv5.A00.get();
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA00, 543944369611493L);
            ListenableFuture listenableFutureA04 = c1obA02.A04(c99824lLA00);
            this.A0C = listenableFutureA04;
            C1E6.A0D(LWn.A00(this, 7), listenableFutureA04);
        }
    }
}
