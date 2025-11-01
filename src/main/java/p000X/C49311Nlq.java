package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.endtoend.EndToEnd;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Nlq */
/* loaded from: classes9.dex */
public final class C49311Nlq implements OWD {
    public LSt A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;

    public static final void A00(FbUserSession fbUserSession, C49311Nlq c49311Nlq) throws ClassNotFoundException {
        ListenableFuture listenableFutureA08;
        CountDownLatch countDownLatch = new CountDownLatch(2);
        AvatarScubaLoggerParams avatarScubaLoggerParams = ((C42028Ju8) C273418w.A0D(c49311Nlq.A03)).A01;
        String str = avatarScubaLoggerParams.A01;
        String str2 = avatarScubaLoggerParams.A00;
        String str3 = avatarScubaLoggerParams.A03;
        String str4 = avatarScubaLoggerParams.A02;
        String str5 = str;
        if (C24750yX.areEqual(str, XplatRemoteAsset.UNKNOWN)) {
            str5 = str3;
        }
        if (C24750yX.areEqual(str, XplatRemoteAsset.UNKNOWN)) {
            str2 = str4;
        }
        C34074G3k c34074G3k = (C34074G3k) C273418w.A0D(c49311Nlq.A07);
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A05(148119);
        boolean z = C18N.A1X(C1CO.A03(), 72339103374573637L);
        C48019MsC c48019MsC = new C48019MsC(fbUserSession, c49311Nlq, countDownLatch);
        C18O.A1L(str5, 2, str2);
        C95214d3 c95214d3 = (C95214d3) C273418w.A0D(c34074G3k.A01);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A04("mobile_config_param_value", Boolean.valueOf(z));
        graphQlQueryParamSetA0U.A06("referrer_surface", str5);
        graphQlQueryParamSetA0U.A06("referrer_mechanism", str2);
        graphQlQueryParamSetA0U.A05("scale", Double.valueOf(((HTD) C273418w.A0D(c34074G3k.A02)).A02()));
        graphQlQueryParamSetA0U.A04(ECE.A00(519), Boolean.valueOf(JC7.A00(fbUserSession)));
        graphQlQueryParamSetA0U.A04(ECE.A00(520), Boolean.valueOf(C18N.A1V(C1DO.A0A, C1CO.A03(), 72340787001628533L)));
        C84783ws c84783ws = new C84783ws(C45578LgG.class, null, "FbAvatarHomeQuery", null, "fbandroid", null, -1478072624, 0, 1727803414L, 1727803414L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        ECG.A1R(c1f6, 109250890);
        c1f6.build();
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        c84793wtA07.A04 = 0L;
        AbstractC93734aB.A1N(c84793wtA07, 361656628182006L);
        EDM edm = new EDM(c34074G3k, 0);
        C0M4 c0m4 = c34074G3k.A03.A00;
        C1E6.A0E(L9u.A00(new EDM(c34074G3k, 0), c48019MsC, 10), c95214d3.A0B(fbUserSession, c84793wtA07, edm, "avatars_home_data", (Executor) c0m4.get()), (Executor) c0m4.get());
        C273418w.A0C(((C46753MOh) C273418w.A0D(c49311Nlq.A02)).A00).markerPoint(27656200, "editor_config_fetch_started");
        C46887MUt c46887MUt = (C46887MUt) C273418w.A0D(c49311Nlq.A05);
        C49196Nja c49196Nja = new C49196Nja(fbUserSession, c46887MUt, new C48339Mza(fbUserSession, c49311Nlq, countDownLatch));
        Context context = c46887MUt.A00;
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U2.A04("accessibility_enabled", Boolean.valueOf(AbstractC879047q.A00(context)));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C45577LgF.class, null, "FbAvatarEditorQuery", null, "fbandroid", null, -1067318421, 0, 3088721141L, 3088721141L, false, true));
        c84793wtA0F.A04 = 0L;
        c84793wtA0F.A0F(false);
        c46887MUt.A05.add(c49196Nja);
        AnonymousClass001.A09().postDelayed(new RunnableC49996O7q(c49196Nja), 1000L);
        AbstractC93734aB.A1N(c84793wtA0F, 946709759111584L);
        try {
            Class.forName("io.selendroid.client.SelendroidDriver");
        } catch (ClassNotFoundException unused) {
            try {
                Class.forName("io.selendroid.server.UncaughtExceptionHandling");
            } catch (ClassNotFoundException unused2) {
                if (!EndToEnd.isRunningEndToEndTest() && !EndToEnd.A03()) {
                    listenableFutureA08 = C1E6.A08(c1obA0M.A06(c84793wtA0F), AbstractC93754aD.A0z(c46887MUt.A04), TimeUnit.SECONDS, 5L);
                }
            }
        }
        listenableFutureA08 = c1obA0M.A06(c84793wtA0F);
        C24750yX.A0F(listenableFutureA08);
        C273418w.A0J(c46887MUt.A04, c49196Nja, listenableFutureA08);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, C49311Nlq c49311Nlq, CountDownLatch countDownLatch) {
        String str;
        C48392N2j c48392N2jA00;
        int i;
        C48674NGj c48674NGj;
        LSt lSt = c49311Nlq.A00;
        if (lSt.getContext() == null || !lSt.A1V() || countDownLatch.getCount() > 0) {
            return;
        }
        C273418w.A0C(((C46753MOh) C273418w.A0D(c49311Nlq.A02)).A00).markerEnd(27656200, c49311Nlq.A0D ? (short) 2 : (short) 3);
        if (!c49311Nlq.A0D) {
            if (c49311Nlq.A00.getContext() != null) {
                C46752MOg c46752MOg = (C46752MOg) C273418w.A0D(c49311Nlq.A06);
                C47913MqO c47913MqO = new C47913MqO(fbUserSession, c49311Nlq);
                Context context = c46752MOg.A00;
                DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA01 = DialogInterfaceOnClickListenerC48749NQv.A01(c47913MqO, 7);
                DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA012 = DialogInterfaceOnClickListenerC48749NQv.A01(c47913MqO, 8);
                C24750yX.A0G(context, 0);
                JXT jxt = new JXT(new ContextThemeWrapper(context, C01942._name_removed__res_0x7f1f04c5));
                Context context2 = jxt.A0M;
                jxt.A0G = context2.getText(2132022552);
                jxt.A0C = context2.getText(2132022551);
                jxt.A0D = context2.getText(2132023199);
                jxt.A02 = dialogInterfaceOnClickListenerC48749NQvA01;
                jxt.A0F = context2.getText(2132023206);
                jxt.A05 = dialogInterfaceOnClickListenerC48749NQvA012;
                jxt.A0H = false;
                try {
                    AbstractC40404JCv.A00(jxt, 1).show();
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            return;
        }
        String str2 = c49311Nlq.A0B;
        String str3 = str2;
        C24750yX.A0G(str2, 0);
        if (((N2U) C273418w.A0D(c49311Nlq.A01)).A03) {
            str3 = "default";
        }
        switch (str3.hashCode()) {
            case -1307827859:
                if (!str3.equals("editor")) {
                    c48674NGj = (C48674NGj) C273418w.A0D(c49311Nlq.A08);
                    if (!((N2U) C273418w.A0D(c48674NGj.A03)).A03) {
                        C48674NGj.A01(fbUserSession, c48674NGj, false);
                        break;
                    } else {
                        C273418w.A0G(c48674NGj.A06);
                        c48674NGj.A03(null, null);
                        break;
                    }
                } else {
                    ((C48674NGj) C273418w.A0D(c49311Nlq.A08)).A03(c49311Nlq.A0C, c49311Nlq.A0A);
                    break;
                }
            case -1042977307:
                if (str3.equals("home_with_share_options")) {
                    C48674NGj.A01(fbUserSession, (C48674NGj) C273418w.A0D(c49311Nlq.A08), true);
                    break;
                }
                break;
            case 143101994:
                if (str3.equals("profile_upsell_flow")) {
                    C48674NGj.A00((C48674NGj) C273418w.A0D(c49311Nlq.A08)).A02(AbstractC47137Mcx.A00(str2, 3), "profile_upsell_flow", 3, true);
                    break;
                }
                break;
            case 692348581:
                str = "profile_picture_flow";
                if (str3.equals("profile_picture_flow")) {
                    i = 1;
                    c48392N2jA00 = C48674NGj.A00((C48674NGj) C273418w.A0D(c49311Nlq.A08));
                    c48392N2jA00.A02(AbstractC47137Mcx.A00(str2, i), str, 3, false);
                    break;
                }
                c48674NGj = (C48674NGj) C273418w.A0D(c49311Nlq.A08);
                if (!((N2U) C273418w.A0D(c48674NGj.A03)).A03) {
                }
                break;
            case 1058671746:
                str = "share_to_feed";
                if (str3.equals("share_to_feed")) {
                    c48392N2jA00 = C48674NGj.A00((C48674NGj) C273418w.A0D(c49311Nlq.A08));
                    i = 2;
                    c48392N2jA00.A02(AbstractC47137Mcx.A00(str2, i), str, 3, false);
                    break;
                }
                c48674NGj = (C48674NGj) C273418w.A0D(c49311Nlq.A08);
                if (!((N2U) C273418w.A0D(c48674NGj.A03)).A03) {
                }
                break;
        }
        c49311Nlq.A0E = false;
    }

    @Override // p000X.OWD
    public void C08() {
        if (this.A0E) {
            ((C42028Ju8) C273418w.A0D(this.A03)).A0A("avatar_loading_screen", AbstractC76793hO.A00(6));
            C273418w.A0G(((C48160Muu) C273418w.A0D(this.A04)).A01);
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(((C46753MOh) C273418w.A0D(this.A02)).A00);
            C24750yX.A0G(quickPerformanceLoggerA0C, 0);
            quickPerformanceLoggerA0C.markerAnnotate(27656200, "cancel", "back_pressed");
            quickPerformanceLoggerA0C.markerEnd(27656200, (short) 4);
        }
    }

    @Override // p000X.OWD
    public void CJN() {
        C46753MOh c46753MOh = (C46753MOh) C273418w.A0D(this.A02);
        if (C273418w.A0C(c46753MOh.A00).isMarkerOn(27656200)) {
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c46753MOh.A00);
            C24750yX.A0G(quickPerformanceLoggerA0C, 0);
            quickPerformanceLoggerA0C.markerAnnotate(27656200, "cancel", "cancel");
            quickPerformanceLoggerA0C.markerEnd(27656200, (short) 4);
        }
        Set set = ((C46887MUt) C273418w.A0D(this.A05)).A05;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C4AW) it.next()).dispose();
        }
        set.clear();
    }
}
