package com.facebook.zero.easydogfooding.notification;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.common.appcontext.AppContext;
import p000X.AbstractC272018e;
import p000X.AbstractC33495FqY;
import p000X.AbstractC59312mB;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C06T;
import p000X.C07950Cz;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C187128rE;
import p000X.C1C7;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C28991He;
import p000X.C2mC;
import p000X.C31606EpV;
import p000X.C35694Gys;
import p000X.C36881iW;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.EGA;
import p000X.FGQ;
import p000X.GBK;

/* loaded from: classes7.dex */
public final class ZeroEasyDogfoodNotificationActionReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        String str;
        int iA01 = C0DX.A01(-300568538);
        boolean zA0Q = C24750yX.A0Q(0, context, intent);
        if (!C07950Cz.A03().A04(context, intent, this) || intent.getAction() == null) {
            i = -765817605;
        } else {
            String action = intent.getAction();
            if (action == null) {
                action = "notif";
            }
            FGQ fgqA00 = AbstractC33495FqY.A00((C36881iW) AbstractC272018e.A05(65997), action);
            fgqA00.BiQ("notif_action_click");
            String action2 = intent.getAction();
            Integer num = null;
            if (action2 != null) {
                try {
                    if (action2.equals("OFF")) {
                        num = C0RG.A00;
                    } else if (action2.equals("ZERO_BALANCE")) {
                        num = C0RG.A01;
                    } else {
                        if (!action2.equals("PAID_BALANCE")) {
                            throw AnonymousClass001.A0L(action2);
                        }
                        num = C0RG.A0C;
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            if (num != null) {
                fgqA00.BiQ("switch_simulation_mode_start");
                AbstractC59312mB.A04.A00(num);
                fgqA00.BiQ("switch_simulation_mode_end");
                C35694Gys.A05.A01(fgqA00, Boolean.valueOf(((FbUserSessionImpl) fbUserSessionA08).A04), null, null);
                fgqA00.ARE(null);
            } else {
                String action3 = intent.getAction();
                C2mC c2mC = AbstractC59312mB.A04;
                if (C24750yX.areEqual(action3, "turn_off_auto_config")) {
                    fgqA00.BiQ("turn_off_auto_config");
                    c2mC.A01(false);
                    C35694Gys.A05.A01(fgqA00, Boolean.valueOf(((FbUserSessionImpl) fbUserSessionA08).A04), Boolean.valueOf(zA0Q), null);
                    GBK gbk = (GBK) C1C7.A02(null, fbUserSessionA08, 100710);
                    C187128rE c187128rE = new C187128rE(48, fgqA00, fbUserSessionA08);
                    fgqA00.BiQ("delete_config_start");
                    FbUserSession fbUserSession = gbk.A01;
                    if (((FbUserSessionImpl) fbUserSession).A04) {
                        str = "is_logged_out";
                    } else {
                        synchronized (gbk) {
                            if (gbk.A07) {
                                fgqA00.BiQ("already_running");
                                fgqA00.BiQ("delete_config_fail");
                                c187128rE.invoke(false);
                            } else {
                                gbk.A07 = zA0Q;
                                String strA0q = AbstractC93754aD.A0q(C273418w.A0B(gbk.A03), (C28051Cd) C28991He.A14.getValue());
                                if (strA0q.equals("") || strA0q.equals("-1")) {
                                    gbk.A07 = false;
                                    str = "dogfood_id_not_exist";
                                } else {
                                    C06T c06tA02 = GraphQlCallInput.A02.A02();
                                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strA0q, "mc_mobile_zero_dogfooding_account_id");
                                    GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "data");
                                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31606EpV.class, "ZeroEasyDogfoodingDelete", null, "data", "fbandroid", 1239566854, 128, 652389956L, 652389956L, false, zA0Q));
                                    c2mC.A00(C0RG.A0C);
                                    C1E6.A0E(new EGA(31, fgqA00, gbk, c187128rE), AbstractC93744aC.A0T(fbUserSession, c99824lLA02), AbstractC93734aB.A1F(16414));
                                }
                            }
                        }
                        i = -887511545;
                    }
                    fgqA00.BiQ(str);
                    fgqA00.BiQ("delete_config_fail");
                    c187128rE.invoke(false);
                    i = -887511545;
                } else if (C24750yX.areEqual(intent.getAction(), "turn_on_auto_config")) {
                    fgqA00.BiQ("turn_on_auto_config");
                    c2mC.A01(zA0Q);
                    C35694Gys.A05.A01(fgqA00, Boolean.valueOf(((FbUserSessionImpl) fbUserSessionA08).A04), null, null);
                    ((GBK) C1C7.A02(null, fbUserSessionA08, 100710)).A01(fgqA00);
                } else {
                    C35694Gys.A01 = false;
                    ((NotificationManager) AppContext.A01().getSystemService(NotificationManager.class)).cancel(1909066919);
                    fgqA00.ARE("hide_notif");
                    i = -147974105;
                }
            }
            i = 2112950771;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
