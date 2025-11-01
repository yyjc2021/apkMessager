package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.messaging.analytics.navigation.NavigationLogs;
import com.facebook.messaging.neue.nux.NeueNuxActivity;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NfI implements OT6 {
    public final /* synthetic */ NeueNuxActivity A00;

    public NfI(NeueNuxActivity neueNuxActivity) {
        this.A00 = neueNuxActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01b4  */
    @Override // p000X.OT6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C5p(Intent intent, NavigableFragment navigableFragment) throws C0FX, NumberFormatException {
        Intent intentA0C;
        NeueNuxActivity neueNuxActivity = this.A00;
        boolean z = NeueNuxActivity.A0H;
        if (!AnonymousClass001.A1W("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE", intent)) {
            neueNuxActivity.startActivity(intent);
            return;
        }
        Bundle extras = intent.getExtras();
        Preconditions.checkNotNull(extras);
        NavigationLogs navigationLogs = (NavigationLogs) extras.getParcelable("navigation_logs");
        ImmutableMap.Builder builderA0O = C18O.A0O();
        if (navigationLogs != null) {
            builderA0O.putAll(navigationLogs.A00);
        }
        String string = Integer.toString(10);
        NavigationLogs navigationLogsA0J = AbstractC44813L6s.A0J(builderA0O, string, "finished_nux_version");
        N3U n3u = neueNuxActivity.A07;
        FbUserSession fbUserSession = neueNuxActivity.A01;
        Preconditions.checkNotNull(fbUserSession);
        n3u.A01(fbUserSession, navigationLogsA0J);
        C48c c48cA0V = C18P.A0V(neueNuxActivity.A05);
        c48cA0V.Ck8(C1DM.A7S, 10);
        c48cA0V.CkB(C1DM.A2w, C18P.A0D(neueNuxActivity.A04));
        AbstractC22354AkF.A1X(c48cA0V, C1DM.A7R, true);
        NMC nmc = neueNuxActivity.A09;
        Preconditions.checkNotNull(neueNuxActivity.A01);
        nmc.A04.flowEndSuccess(nmc.A00);
        nmc.A00 = 0L;
        N3U n3u2 = neueNuxActivity.A07;
        Preconditions.checkNotNull(neueNuxActivity.A01);
        N3U.A00(n3u2, "messenger_nux_complete", ImmutableMap.m424of((Object) "finished_nux_version", (Object) string));
        String str = neueNuxActivity.A0A.A0A;
        if ("full_nux_flow".equals(str) || "ndx_flow".equals(str) || "ndx_flow_internal".equals(str) || "partial_account_flow".equals(str) || "sessionless_flow".equals(str)) {
            C48103Mtk c48103Mtk = (C48103Mtk) AbstractC272018e.A05(132383);
            FbUserSession fbUserSession2 = neueNuxActivity.A01;
            Preconditions.checkNotNull(fbUserSession2);
            C24750yX.A0G(fbUserSession2, 1);
            long jA00 = C273418w.A00(c48103Mtk.A00);
            C0M4 c0m4 = c48103Mtk.A02.A01;
            if (jA00 - C18N.A0Q(c0m4).AxM(AbstractC47628MlX.A02, 0L) <= 604800000) {
                String strBGI = C18N.A0Q(c0m4).BGI(AbstractC47628MlX.A03, null);
                String strBGI2 = C18N.A0Q(c0m4).BGI(AbstractC47628MlX.A00, null);
                boolean z2 = true;
                if (!AbstractC29281Ij.A0D(strBGI, strBGI2)) {
                    String strBGI3 = C18N.A0Q(c0m4).BGI(AbstractC47628MlX.A01, null);
                    String strBGI4 = C18N.A0Q(c0m4).BGI(AbstractC47628MlX.A04, null);
                    String strBGI5 = C18N.A0Q(c0m4).BGI(AbstractC47628MlX.A06, null);
                    C2N6.A07(strBGI, "linkType");
                    C2N6.A07(strBGI2, "linkHash");
                    N2N n2n = new N2N(strBGI2, strBGI3, strBGI, strBGI4, strBGI5);
                    if ("m_me".equals(n2n.A02)) {
                        String str2 = n2n.A01;
                        if ("v".equalsIgnoreCase(str2) || "vid".equalsIgnoreCase(str2)) {
                            String str3 = n2n.A00;
                            C24750yX.A0C(str3);
                            intentA0C = AbstractC93734aB.A0C();
                            Uri.Builder builder = new Uri.Builder();
                            builder.scheme("https").authority("m.me");
                            if (!AbstractC29281Ij.A0A(str2)) {
                                builder.appendPath(str2);
                            }
                            builder.appendPath(str3);
                            Uri uriBuild = builder.build();
                            uriBuild.toString();
                            intentA0C.setData(uriBuild);
                        } else {
                            intentA0C = null;
                            z2 = false;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C18N.A0Q(c0m4).AFq(new SingletonImmutableSet(AbstractC47628MlX.A08));
                        if (intentA0C != null) {
                            if (z2) {
                                intentA0C.putExtra("extra_is_from_pre_login", true);
                                ListenableFuture listenableFutureA00 = ((EN6) AbstractC272018e.A07(neueNuxActivity, 98368)).A00(neueNuxActivity, intentA0C, fbUserSession2, c48103Mtk.A03.A01);
                                if (listenableFutureA00 != null) {
                                    C273418w.A0J(c48103Mtk.A01, new O4Y(6), listenableFutureA00);
                                }
                            } else {
                                AbstractC10200Or.A09(neueNuxActivity, intentA0C);
                            }
                        }
                    }
                }
            }
        }
        neueNuxActivity.finish();
        NeueNuxActivity.A0H = false;
    }
}
