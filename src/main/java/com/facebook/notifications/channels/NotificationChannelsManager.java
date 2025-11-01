package com.facebook.notifications.channels;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18280lx;
import p000X.AbstractC272018e;
import p000X.AbstractC83223tV;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C05A;
import p000X.C0C4;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C3lQ;
import p000X.C48c;
import p000X.C4MQ;
import p000X.C62112rg;
import p000X.C7TN;
import p000X.C7YL;
import p000X.MDq;
import p000X.OG9;
import p000X.TB8;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class NotificationChannelsManager {
    public static final long[] A06 = {0, 100};
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public NotificationChannelsManager() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A02 = C273518x.A00(65663);
        this.A05 = C273518x.A00(131090);
        this.A01 = C273318u.A00(98458);
        this.A04 = C273518x.A00(131141);
        this.A03 = C273518x.A00(98820);
    }

    public static final ArrayList A00(String str) {
        String str2;
        String str3;
        C7TN c7tn;
        String id;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            Object systemService = FbInjector.A00().getSystemService("notification");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            for (NotificationChannel notificationChannel : ((NotificationManager) systemService).getNotificationChannels()) {
                try {
                    AbstractC93754aD.A1J(notificationChannel);
                    c7tn = new C7TN();
                    id = notificationChannel.getId();
                } catch (IllegalArgumentException e) {
                    C18960nH.A0H("NotificationChannelsManager", "System Channel returned null channel id", e);
                }
                if (id == null) {
                    throw AnonymousClass001.A0L("Channel id of systemChannel is null");
                }
                StringTokenizer stringTokenizer = new StringTokenizer(id, "%#$");
                try {
                    stringTokenizer.nextToken();
                    id = stringTokenizer.nextToken();
                } catch (NoSuchElementException unused) {
                }
                c7tn.A01 = id;
                c7tn.A00 = notificationChannel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (C24750yX.areEqual(str, notificationChannel.getGroup())) {
                    arrayListA0t.add(c7tn);
                }
            }
        } catch (Exception e2) {
            e = e2;
            str2 = "NotificationChannelsManager";
            str3 = "Failed to fetch categories from system.";
            C18960nH.A0H(str2, str3, e);
            return arrayListA0t;
        } catch (NoSuchMethodError e3) {
            e = e3;
            str2 = "NotificationChannelsManager";
            str3 = "Failed to fetch categories from system due to NoSuchMethodError.";
            C18960nH.A0H(str2, str3, e);
            return arrayListA0t;
        }
        return arrayListA0t;
    }

    public static final ArrayList A01(String str, String str2) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            Iterator<String> itKeys = jSONObjectA18.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                Object objOpt = jSONObjectA18.opt(strA0h);
                JSONObject jSONObject = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("n");
                    String strOptString2 = jSONObject.optString("i");
                    String strOptString3 = jSONObject.optString("d");
                    int iOptInt = jSONObject.optInt(MDq.__redex_internal_original_name);
                    C24750yX.A0F(strA0h);
                    C24750yX.A0G(strA0h, 1);
                    C24750yX.A0F(strOptString2);
                    C24750yX.A0G(strOptString2, 0);
                    C7TN c7tn = new C7TN();
                    c7tn.A01 = strA0h;
                    String strA12 = AbstractC10760Rg.A12(StringFormatUtil.formatStrLocaleSafe("%02d", Integer.valueOf(iOptInt)), "%#$", strA0h, "%#$", str2);
                    C24750yX.A0C(strA12);
                    boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(((TB8) C272118f.A01(164003)).A00), 36311680765791845L);
                    Number numberA0m = C18N.A0m(strOptString2, C05A.A0D(C18N.A17("u", Integer.valueOf(zA1X ? 5 : 4)), C18N.A17("urgent", Integer.valueOf(zA1X ? 5 : 4)), C18N.A17("h", 3), C18N.A17("high", 3), C18N.A17("m", 2), C18N.A17(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, 2), C18N.A17(OG9.__redex_internal_original_name, 1), C18N.A17("low", 1), C18N.A17("n", 0), C18N.A17("none", 0), C18N.A17("unspecified", -1000)));
                    NotificationChannel notificationChannel = new NotificationChannel(strA12, strOptString, numberA0m != null ? numberA0m.intValue() : 3);
                    c7tn.A00 = notificationChannel;
                    if (!"no_group".equals(str2)) {
                        notificationChannel.setGroup(str2);
                    }
                    if (strOptString3 != null && strOptString3.length() != 0) {
                        notificationChannel.setDescription(strOptString3);
                    }
                    C18P.A0v();
                    if (C18N.A1X(C1CO.A03(), 72343716169263267L) || C18N.A1X(C1CO.A08(), 36322486882749340L)) {
                        notificationChannel.setShowBadge(false);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c7tn);
                }
            }
            return arrayListA0t;
        } catch (JSONException e) {
            C18960nH.A0H("NotificationChannelsManager", "Failed to parse mobile config value for categories.", e);
            return arrayListA0t;
        }
    }

    public final void A02() {
        if (this.A04.A00.get() == C02P.A0D) {
            Context context = this.A00;
            if (context.getApplicationInfo().targetSdkVersion >= 26) {
                FbUserSession fbUserSessionA0K = C18P.A0K();
                C24750yX.A0G(fbUserSessionA0K, 0);
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (notificationManager == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA0k = C18O.A0k(C1CO.A08(), 36873453877395512L);
                User user = (User) AbstractC272018e.A05(66265);
                if (strA0k.length() != 0 && user != null) {
                    String str = user.A17;
                    notificationManager.createNotificationChannelGroup(new NotificationChannelGroup(str, user.A0a.A00()));
                    C24750yX.A0C(str);
                    ArrayList arrayListA01 = A01(strA0k, str);
                    Iterator it = arrayListA01.iterator();
                    while (it.hasNext()) {
                        C7TN c7tn = (C7TN) it.next();
                        C0M4 c0m4 = this.A02.A00;
                        boolean zAc7 = C18N.A0R(c0m4).Ac7(AbstractC83223tV.A0s, true);
                        boolean zAc72 = C18N.A0R(c0m4).Ac7(AbstractC83223tV.A0c, true);
                        boolean zAc73 = C18N.A0R(c0m4).Ac7(AbstractC83223tV.A15, true);
                        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                        C28051Cd c28051Cd = AbstractC83223tV.A13;
                        String strBGH = fbSharedPreferencesA0R.BGH(c28051Cd);
                        if (strBGH == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("android.resource://");
                            sbA0k.append(context.getResources().getResourcePackageName(R.raw.new_facebook_ringtone_7));
                            sbA0k.append('/');
                            sbA0k.append(context.getResources().getResourceTypeName(R.raw.new_facebook_ringtone_7));
                            sbA0k.append('/');
                            strBGH = AbstractC18280lx.A0n(AnonymousClass001.A0e(context.getResources().getResourceEntryName(R.raw.new_facebook_ringtone_7), sbA0k));
                            C48c c48cA0U = C18P.A0U(c0m4);
                            c48cA0U.CkF(c28051Cd, strBGH);
                            c48cA0U.commit();
                        }
                        String str2 = c7tn.A01;
                        if (C24750yX.areEqual(str2, "messaging_sound") || C24750yX.areEqual(str2, "messaging_sound_vibration")) {
                            strBGH = C3lQ.A00(context, R.raw.new_message).toString();
                        }
                        if (C24750yX.areEqual(str2, "comments") && C18N.A1X(C1CO.A08(), 36310503924040066L)) {
                            strBGH = C3lQ.A00(context, R.raw.new_message).toString();
                        }
                        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setContentType(4).setUsage(6).build();
                        if (C24750yX.areEqual(str2, "messaging_vibration") || C24750yX.areEqual(str2, "messaging_sound_vibration")) {
                            c7tn.A00.setVibrationPattern(A06);
                            audioAttributesBuild = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
                        }
                        NotificationChannel notificationChannel = c7tn.A00;
                        notificationChannel.enableLights(zAc72);
                        notificationChannel.enableVibration(zAc7);
                        notificationChannel.setSound(C0C4.A04(strBGH), audioAttributesBuild);
                        if (!zAc73) {
                            notificationChannel.setImportance(2);
                        }
                        notificationManager.createNotificationChannel(c7tn.A00);
                    }
                    Iterator it2 = A00(str).iterator();
                    while (it2.hasNext()) {
                        C7TN c7tn2 = (C7TN) it2.next();
                        if (!arrayListA01.contains(c7tn2)) {
                            String id = c7tn2.A00.getId();
                            if (id == null) {
                                throw AnonymousClass001.A0P("We assigned this, it should not be null");
                            }
                            notificationManager.deleteNotificationChannel(id);
                        }
                    }
                }
                User user2 = (User) AbstractC272018e.A05(66265);
                if (user2 != null) {
                    C28051Cd c28051Cd2 = AbstractC83223tV.A15;
                    String str3 = user2.A17;
                    C24750yX.A0C(str3);
                    C28051Cd c28051CdA0K = C18O.A0K(AbstractC83223tV.A0X, str3);
                    C0M4 c0m42 = this.A02.A00;
                    String strBGH2 = C18N.A0R(c0m42).BGH(c28051CdA0K);
                    ArrayList arrayListA00 = A00(str3);
                    C48c c48cA0U2 = C18P.A0U(c0m42);
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    Iterator it3 = arrayListA00.iterator();
                    while (it3.hasNext()) {
                        C7TN c7tn3 = (C7TN) it3.next();
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        try {
                            jSONObjectA152.put("i", c7tn3.A00());
                            jSONObjectA15.put(c7tn3.A01, jSONObjectA152);
                        } catch (JSONException e) {
                            C18960nH.A0H("NotificationChannelsManager", "Failed to serialize categories.", e);
                        }
                    }
                    c48cA0U2.CkF(c28051CdA0K, C24750yX.A03(jSONObjectA15));
                    c48cA0U2.commit();
                    if (strBGH2 == null || strBGH2.length() == 0) {
                        return;
                    }
                    Iterator it4 = A01(strBGH2, str3).iterator();
                    while (it4.hasNext()) {
                        C7TN c7tn4 = (C7TN) it4.next();
                        String str4 = c7tn4.A01;
                        Object obj = null;
                        if (str4 != null && !str3.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                            C7YL c7yl = (C7YL) C273418w.A0D(this.A03);
                            if (!((C4MQ) C273418w.A0D(c7yl.A01)).Ac4(18298046742271182L) || !AbstractC93754aD.A1X(c7yl.A00)) {
                                String str5 = ((FbUserSessionImpl) fbUserSessionA0K).A00;
                                Iterator it5 = ((!((C4MQ) C273418w.A0D(this.A05)).AcD(C1DO.A0A, 18298046742009036L) || C24750yX.areEqual(str5, ConstantsKt.CAMERA_ID_FRONT) || str3.equals(str5)) ? A00(str3) : A00(str5)).iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    Object next = it5.next();
                                    if (str4.equals(((C7TN) next).A01)) {
                                        obj = next;
                                        break;
                                    }
                                }
                                C7TN c7tn5 = (C7TN) obj;
                                if (c7tn5 != null && c7tn5.A00.getImportance() != c7tn4.A00.getImportance()) {
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "android_notification_channel_user_action");
                                    if (c62112rgA0A.isSampled()) {
                                        c62112rgA0A.A7f("channel_id", c7tn5.A01);
                                        c62112rgA0A.A7f("new_importance", c7tn5.A00());
                                        c62112rgA0A.A7f("old_importance", c7tn4.A00());
                                        c62112rgA0A.Beo();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
