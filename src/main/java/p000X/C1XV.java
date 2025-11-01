package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.common.appcontext.AppContext;
import java.util.Calendar;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1XV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1XV implements C4GV {
    public final /* synthetic */ C1XT A00;

    public C1XV(C1XT c1xt) {
        this.A00 = c1xt;
    }

    @Override // p000X.C4GV
    public void AG6(long j) {
        if (j < Calendar.getInstance().getTimeInMillis()) {
            if (TimeUnit.MILLISECONDS.toDays(Calendar.getInstance().getTimeInMillis() - j) > C18N.A0A(C1DO.A07, C1CO.A0A(this.A00.A04), 36599890230645923L) * 7) {
                C18O.A0M().A0B(AppContext.A01(), C18Q.A07("fb-messenger-secure://periodic_deprecation_hard_block").addFlags(268435456));
            }
        }
    }

    @Override // p000X.C4GV
    public void AHn(int i, int i2, String str, int i3, String str2) {
        C1XT c1xt = this.A00;
        FbUserSession fbUserSession = c1xt.A04;
        C24750yX.A0G(fbUserSession, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153641998091250L) || C30341Nf.A0C(fbUserSession)) {
            return;
        }
        C1XT.A01(c1xt);
    }

    @Override // p000X.C4GV
    public void AHo(int i, int i2, int i3) {
    }

    @Override // p000X.C4GV
    public void AOB() {
        final Runnable runnable = new Runnable() { // from class: X.3Wn
            public static final String __redex_internal_original_name = "SecureMessageOverWAMailboxImpl$4$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C1XT c1xt = this.A00.A00;
                C18N.A0V(c1xt.A08).markerEnd(98778146, (short) 2);
                c1xt.A0E.A00();
            }
        };
        final Runnable runnable2 = new Runnable() { // from class: X.3Wo
            public static final String __redex_internal_original_name = "SecureMessageOverWAMailboxImpl$4$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C18N.A0V(this.A00.A00.A08).markerEnd(98778146, (short) 4);
            }
        };
        C1XT c1xt = this.A00;
        FbUserSession fbUserSession = c1xt.A04;
        C24750yX.A0G(fbUserSession, 0);
        if (!C18N.A1V(C1DO.A07, C1CO.A03(), 72341869333782350L)) {
            runnable.run();
            return;
        }
        FbInjector.A00();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        String familyDeviceID = c1xt.A0H.getAuthData().getFamilyDeviceID();
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        if (familyDeviceID == null) {
            familyDeviceID = "";
        }
        graphQlQueryParamSet.A06("fb_device_id", familyDeviceID);
        graphQlQueryParamSet.A06("app_id", "256002347743983");
        final SettableFuture settableFutureA06 = c1obA02.A06(C18O.A0F(graphQlQueryParamSet, new C84783ws(C32A.class, null, "ShouldRemoteLogoutByRemovalReason", null, "fbandroid", null, 1107753465, 0, 2904459529L, 2904459529L, false, true)));
        settableFutureA06.addListener(new Runnable() { // from class: X.3ZD
            public static final String __redex_internal_original_name = "SecureMessageOverWAMailboxImpl$4$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                TreeJNI treeJNIA0L;
                ListenableFuture listenableFuture = settableFutureA06;
                Runnable runnable3 = runnable;
                Runnable runnable4 = runnable2;
                try {
                    HT4 ht4 = (HT4) ((AbstractC1519679d) listenableFuture.get()).A03;
                    if (ht4 != null && (treeJNIA0L = ht4.A0L(-771931614, AnonymousClass329.class, 1774224463)) != null && treeJNIA0L.hasFieldValue(-90325610)) {
                        if (!treeJNIA0L.getBooleanValue(-90325610)) {
                            runnable4.run();
                            return;
                        }
                    }
                } catch (InterruptedException | ExecutionException e) {
                    C18960nH.A0H("SecureMessageOverWAMailboxImpl", "Failed to fetch shouldRemoteLogoutByRemovalReason", e);
                }
                runnable3.run();
            }
        }, (Executor) C271918d.A00(16420).get());
    }

    @Override // p000X.C4GV
    public void AOg(String str, String str2, int i, int i2, int i3, int i4, int i5) {
        ((ZeroBalancePingController) ((C56362fT) this.A00.A09.get()).A01.get()).A07("chatd_disconnect");
    }

    @Override // p000X.C4GV
    public void Bhw() {
        C18O.A0M().A0B(AppContext.A01(), C18Q.A07("fb-messenger-secure://periodic_deprecation_hard_block").addFlags(268435456));
    }
}
