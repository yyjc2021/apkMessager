package p000X;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1pU */
/* loaded from: classes2.dex */
public final class C40341pU {
    public Map A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08 = C273318u.A00(65552);
    public final AtomicLong A09;
    public final AtomicReference A0A;
    public final Context A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final Map A0F;

    public C40341pU() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A02 = C273318u.A01(contextA00, 67037);
        this.A0C = C273518x.A00(68123);
        this.A07 = C273518x.A00(68117);
        this.A05 = C273518x.A00(68772);
        this.A0D = C273518x.A00(65663);
        this.A04 = C273518x.A00(81983);
        this.A06 = C273518x.A00(68773);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0B = contextA002;
        this.A0E = C27791Ba.A00(contextA002, 131210);
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A0F = mapSynchronizedMap;
        this.A0A = new AtomicReference(null);
        this.A09 = new AtomicLong(0L);
        this.A03 = C273518x.A00(131160);
    }

    private final int A00(NotificationChannel notificationChannel) {
        StatusBarNotification[] activeNotifications = A03(this).getActiveNotifications();
        int i = 0;
        if (activeNotifications != null) {
            C09U c09u = new C09U(activeNotifications);
            while (c09u.hasNext()) {
                if (C24750yX.areEqual(notificationChannel.getId(), ((StatusBarNotification) c09u.next()).getNotification().getChannelId())) {
                    i++;
                }
            }
        }
        return i;
    }

    public static final NotificationChannel A01(FbUserSession fbUserSession, C40341pU c40341pU, String str) {
        C24750yX.A0G(fbUserSession, 0);
        c40341pU.A05.A00.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313815343898455L)) {
            return c40341pU.A02(fbUserSession, str);
        }
        Map map = c40341pU.A0F;
        String str2 = (String) map.get(str);
        if (str2 != null) {
            NotificationChannel notificationChannel = A03(c40341pU).getNotificationChannel(str2);
            if (notificationChannel != null) {
                return notificationChannel;
            }
            map.remove(str);
        }
        NotificationChannel notificationChannelA02 = c40341pU.A02(fbUserSession, str);
        if (notificationChannelA02 != null) {
            map.put(str, notificationChannelA02.getId());
        }
        return notificationChannelA02;
    }

    private final NotificationChannel A02(FbUserSession fbUserSession, String str) {
        for (NotificationChannel notificationChannel : A0I(fbUserSession)) {
            String strA01 = C3lY.A01(notificationChannel.getId());
            if (strA01 != null && strA01.equals(str)) {
                return notificationChannel;
            }
        }
        return null;
    }

    @NeverInline
    public static final NotificationManager A03(C40341pU c40341pU) {
        return (NotificationManager) c40341pU.A0E.A00.get();
    }

    public static final C78753lI A04(C40341pU c40341pU) {
        return (C78753lI) c40341pU.A0C.A00.get();
    }

    public static final FbSharedPreferences A05(C40341pU c40341pU) {
        return (FbSharedPreferences) c40341pU.A0D.A00.get();
    }

    public static Long A06(C40341pU c40341pU) {
        return Long.valueOf(A05(c40341pU).Atr(C1DM.A33, 0));
    }

    public static Long A07(C40341pU c40341pU) {
        c40341pU.A06.A00.get();
        return Long.valueOf(A05(c40341pU).Atr(C1DM.A32, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A08(NotificationChannel notificationChannel, FbUserSession fbUserSession, C40341pU c40341pU, String str) throws JSONException, NumberFormatException {
        c40341pU.A0B(C18N.A0s(notificationChannel), str);
        if (A04(c40341pU).A04(notificationChannel.getId()) != null) {
            String group = notificationChannel.getGroup();
            C24750yX.A0C(group);
            if (c40341pU.A0G(group) == null) {
                A0A(fbUserSession, c40341pU);
            }
        }
        NotificationChannel notificationChannelA0C = c40341pU.A0C(notificationChannel, fbUserSession);
        C273418w.A0G(c40341pU.A06);
        C114735aR.A01(fbUserSession, "channel_forced_recreated", C18N.A0s(notificationChannel));
        return C18N.A0s(notificationChannelA0C);
    }

    private final void A09() {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312256272470728L)) {
            Integer num = C0RG.A00;
            AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C61712r0(this, null, 4), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x00cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x036b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0A(FbUserSession fbUserSession, C40341pU c40341pU) throws JSONException, NumberFormatException {
        C4GG c4ggA0e;
        Iterator it;
        String strA01;
        NotificationChannel notificationChannelA0E;
        NotificationChannel notificationChannelA01;
        NotificationChannel notificationChannelA012;
        NotificationChannel notificationChannelA013;
        NotificationChannel notificationChannelA014;
        NotificationChannel notificationChannelA04;
        NotificationChannel notificationChannelA015;
        Map mapA12;
        Object[] objArr;
        String str;
        A04(c40341pU).A06();
        C0M4 c0m4 = c40341pU.A05.A00;
        c0m4.get();
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36313815343963992L)) {
            Map map = c40341pU.A00;
            if (map == null) {
                String strA0v = !((C40351pV) C273418w.A0D(c40341pU.A07)).A03() ? null : C18N.A0v(C1CO.A08(), 36873702985695411L);
                map = null;
                if (strA0v != null) {
                    try {
                        JSONObject jSONObjectA18 = C18N.A18(strA0v);
                        Iterator<String> itKeys = jSONObjectA18.keys();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        while (itKeys.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(itKeys);
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            Object obj = jSONObjectA18.get(strA0h);
                            C24750yX.A0K(obj, "null cannot be cast to non-null type org.json.JSONObject");
                            JSONObject jSONObject = (JSONObject) obj;
                            Iterator<String> itKeys2 = jSONObject.keys();
                            while (itKeys2.hasNext()) {
                                try {
                                    String strA0h2 = AnonymousClass001.A0h(itKeys2);
                                    C24750yX.A0F(strA0h2);
                                    int i = Integer.parseInt(strA0h2);
                                    Object obj2 = jSONObject.get(strA0h2);
                                    C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
                                    mapA0w2.put(Integer.valueOf(i), (String) obj2);
                                } catch (NumberFormatException e) {
                                    AbstractC19000nL.A03("MessengerNotificationChannelHelper", "Failed to parse key as integer in channel map config: %s", e, strA0v);
                                }
                            }
                            mapA0w.put(strA0h, mapA0w2);
                        }
                        map = mapA0w;
                    } catch (JSONException e2) {
                        e = e2;
                        objArr = new Object[]{strA0v};
                        str = "Failed to pase the JSON object for %s";
                        C18960nH.A0K("MessengerNotificationChannelHelper", str, e, objArr);
                        c40341pU.A00 = map;
                        if (!((C40351pV) C273418w.A0D(c40341pU.A07)).A03()) {
                        }
                        if (map == null) {
                            C18960nH.A0E("MessengerNotificationChannelManager", "Error when fetching or parsing channels config from sitevar");
                            C273418w.A0G(c40341pU.A06);
                            C114735aR.A00(null, fbUserSession, null, null, null, "channel_sitevar_error", null);
                        }
                        c4ggA0e = C18N.A0e((ImmutableCollection) A04(c40341pU).A03.values());
                        while (c4ggA0e.hasNext()) {
                        }
                        it = A04(c40341pU).A04.entrySet().iterator();
                        while (it.hasNext()) {
                        }
                        while (r7.hasNext()) {
                        }
                        C18N.A1I(A05(c40341pU).edit(), C1DM.A3h, true);
                        c40341pU.A09();
                    } catch (Exception e3) {
                        e = e3;
                        objArr = new Object[]{strA0v};
                        str = "Failed to pase the the raw data for %s";
                        C18960nH.A0K("MessengerNotificationChannelHelper", str, e, objArr);
                        c40341pU.A00 = map;
                        if (!((C40351pV) C273418w.A0D(c40341pU.A07)).A03()) {
                        }
                        if (map == null) {
                        }
                        c4ggA0e = C18N.A0e((ImmutableCollection) A04(c40341pU).A03.values());
                        while (c4ggA0e.hasNext()) {
                        }
                        it = A04(c40341pU).A04.entrySet().iterator();
                        while (it.hasNext()) {
                        }
                        while (r7.hasNext()) {
                        }
                        C18N.A1I(A05(c40341pU).edit(), C1DM.A3h, true);
                        c40341pU.A09();
                    }
                }
                c40341pU.A00 = map;
            }
            String str2 = !((C40351pV) C273418w.A0D(c40341pU.A07)).A03() ? null : "config=baseline&map=baseline";
            if (map == null || str2 == null || !map.containsKey(str2) || (mapA12 = C18N.A12(str2, map)) == null) {
                C18960nH.A0E("MessengerNotificationChannelManager", "Error when fetching or parsing channels config from sitevar");
                C273418w.A0G(c40341pU.A06);
                C114735aR.A00(null, fbUserSession, null, null, null, "channel_sitevar_error", null);
            } else {
                C78753lI c78753lIA04 = A04(c40341pU);
                ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(mapA12);
                C24750yX.A0G(immutableMapCopyOf, 0);
                c78753lIA04.A02 = ImmutableMap.copyOf((Map) immutableMapCopyOf);
            }
        }
        c4ggA0e = C18N.A0e((ImmutableCollection) A04(c40341pU).A03.values());
        while (c4ggA0e.hasNext()) {
            NotificationChannelGroup notificationChannelGroup = (NotificationChannelGroup) c4ggA0e.next();
            String id = notificationChannelGroup.getId();
            C24750yX.A0C(id);
            if (c40341pU.A0G(id) == null) {
                A03(c40341pU).createNotificationChannelGroup(notificationChannelGroup);
            }
        }
        it = A04(c40341pU).A04.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            String strA0j = AnonymousClass001.A0j(entryA13);
            NotificationChannel notificationChannel = (NotificationChannel) entryA13.getValue();
            C24750yX.A0F(strA0j);
            C24750yX.A0G(strA0j, 1);
            if (A01(fbUserSession, c40341pU, strA0j) != null) {
                NotificationChannel notificationChannelA0E2 = c40341pU.A0E(strA0j);
                NotificationChannel notificationChannelA042 = A04(c40341pU).A04(strA0j);
                if (notificationChannelA0E2 != null && notificationChannelA042 != null && !C24750yX.areEqual(notificationChannelA0E2.getName(), notificationChannelA042.getName())) {
                    notificationChannelA0E2.setName(notificationChannelA042.getName());
                    A03(c40341pU).createNotificationChannel(notificationChannelA0E2);
                    c40341pU.A0A.set(null);
                    c40341pU.A09.set(0L);
                }
                String group = notificationChannel.getGroup();
                if (!C18N.A1X(C1CO.A09(c0m4), 36313815344750426L) && (notificationChannelA04 = A04(c40341pU).A04(strA0j)) != null && (notificationChannelA015 = A01(fbUserSession, c40341pU, strA0j)) != null && (notificationChannelA015.getGroup() == null || group == null || !C24750yX.areEqual(notificationChannelA015.getGroup(), group))) {
                    C3E4.A00(notificationChannelA04, notificationChannelA015);
                    notificationChannelA04.setGroup(group);
                    C114735aR.A00(notificationChannelA04, fbUserSession, A07(c40341pU), A06(c40341pU), null, "channel_debug", AbstractC10760Rg.A0x("Updating group from: ", notificationChannelA015.getGroup(), " to: ", group));
                    A08(notificationChannelA04, fbUserSession, c40341pU, "Updating channel group during initialization");
                }
                if (!C18N.A1X(C1CO.A09(c0m4), 36313815344684889L) && (notificationChannelA013 = A01(fbUserSession, c40341pU, C18N.A0s(notificationChannel))) != null && (notificationChannelA014 = A01(fbUserSession, c40341pU, C18N.A0s(notificationChannel))) != null && notificationChannelA014.getImportance() != 0) {
                    Uri sound = notificationChannelA013.getSound();
                    if (notificationChannel.getSound() != null && sound != null && AbstractC78843lT.A00(c40341pU.A01, sound) == null) {
                        C24750yX.A0C(notificationChannel.getId());
                        Uri uriA02 = ((C78773lK) C273418w.A0D(c40341pU.A04)).A02();
                        AudioAttributes audioAttributes = notificationChannel.getAudioAttributes();
                        C3E4.A00(notificationChannel, notificationChannelA013);
                        notificationChannel.setSound(uriA02, audioAttributes);
                        Long lA07 = A07(c40341pU);
                        Long lA06 = A06(c40341pU);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Updating sound from: ");
                        sbA0k.append(sound);
                        sbA0k.append(" to: ");
                        sbA0k.append(uriA02);
                        C114735aR.A00(notificationChannel, fbUserSession, lA07, lA06, null, "channel_debug", AnonymousClass001.A0e(", existing invalid: true", sbA0k));
                        A08(notificationChannel, fbUserSession, c40341pU, "Updating channel sound during initialization");
                    }
                }
                if (C18N.A1X(C1CO.A08(), 36312256270766789L) && (notificationChannelA01 = A01(fbUserSession, c40341pU, C18N.A0s(notificationChannel))) != null && (notificationChannelA012 = A01(fbUserSession, c40341pU, C18N.A0s(notificationChannel))) != null && notificationChannelA012.getImportance() != 0 && c40341pU.A00(notificationChannelA01) == 0) {
                    long[] vibrationPattern = notificationChannelA01.getVibrationPattern();
                    long[] vibrationPattern2 = notificationChannel.getVibrationPattern();
                    if (notificationChannel.shouldVibrate() && !Arrays.equals(vibrationPattern, vibrationPattern2)) {
                        notificationChannelA01.getName();
                        C24750yX.A0C(Arrays.toString(vibrationPattern));
                        C24750yX.A0C(Arrays.toString(vibrationPattern2));
                        C3E4.A00(notificationChannel, notificationChannelA01);
                        notificationChannel.enableVibration(true);
                        notificationChannel.setVibrationPattern(vibrationPattern2);
                        A08(notificationChannel, fbUserSession, c40341pU, "Updating channel vibration during initialization");
                    }
                }
                if ("messenger_orca_750_voip".equals(notificationChannel.getId()) && !A05(c40341pU).Ac7(C1DM.A3h, false) && (notificationChannelA0E = c40341pU.A0E(C18N.A0s(notificationChannel))) != null && notificationChannelA0E.getImportance() == 2) {
                    C3E4.A00(notificationChannel, notificationChannelA0E);
                    notificationChannel.setImportance(3);
                    A08(notificationChannel, fbUserSession, c40341pU, "Updating channel importance during initialization");
                }
            } else {
                C24750yX.A0F(notificationChannel);
                c40341pU.A0C(notificationChannel, fbUserSession);
            }
        }
        for (NotificationChannel notificationChannel2 : c40341pU.A0I(fbUserSession)) {
            if (!C24750yX.areEqual(notificationChannel2.getId(), "miscellaneous") && (strA01 = C3lY.A01(notificationChannel2.getId())) != null) {
                if (!strA01.equals(AbstractC165597oP.A00(563))) {
                    boolean z = strA01.equals(AbstractC165597oP.A00(669));
                    if (!C18N.A1X(C1CO.A08(), 36318849045969550L) || !z) {
                        if (!A04(c40341pU).A04.containsKey(strA01) && (Build.VERSION.SDK_INT < 30 || !AbstractC114725aQ.A00(notificationChannel2, A04(c40341pU)))) {
                            c40341pU.A0B(strA01, "Deleting stale channels");
                        }
                    }
                }
            }
        }
        C18N.A1I(A05(c40341pU).edit(), C1DM.A3h, true);
        c40341pU.A09();
    }

    private final void A0B(String str, String str2) {
        NotificationChannel notificationChannelA0E = A0E(str);
        if (notificationChannelA0E == null || C24750yX.areEqual(notificationChannelA0E.getId(), "miscellaneous")) {
            return;
        }
        if (AbstractC18130li.A08(str, "messenger_orca_", 0, false) < 0) {
            ImmutableSet<String> immutableSet = C78753lI.A0E;
            if ((immutableSet instanceof Collection) && immutableSet.isEmpty()) {
                return;
            }
            for (String str3 : immutableSet) {
                C24750yX.A0F(str3);
                if (AbstractC18130li.A08(str, str3, 0, false) >= 0) {
                }
            }
            return;
        }
        A0K(notificationChannelA0E, str2);
    }

    public NotificationChannel A0C(NotificationChannel notificationChannel, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, notificationChannel);
        if (A01(fbUserSession, this, C18N.A0s(notificationChannel)) != null) {
            NotificationChannel notificationChannelA0E = A0E(C18N.A0s(notificationChannel));
            return notificationChannelA0E == null ? notificationChannel : notificationChannelA0E;
        }
        StringBuilder sbA0n = AnonymousClass001.A0n(C3lY.A01(notificationChannel.getId()));
        sbA0n.append('@');
        NotificationChannel notificationChannel2 = new NotificationChannel(AnonymousClass001.A0b(AbstractC066106z.A00(), sbA0n), notificationChannel.getName(), notificationChannel.getImportance());
        String group = notificationChannel.getGroup();
        if (group != null && group.length() != 0) {
            notificationChannel2.setGroup(notificationChannel.getGroup());
        }
        notificationChannel2.setLightColor(notificationChannel.getLightColor());
        notificationChannel2.enableLights(notificationChannel.shouldShowLights());
        notificationChannel2.setVibrationPattern(notificationChannel.getVibrationPattern());
        notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
        notificationChannel2.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannel2.setShowBadge(notificationChannel.canShowBadge());
        A0J(notificationChannel2, fbUserSession);
        return notificationChannel2;
    }

    public NotificationChannel A0D(String str) throws JSONException, NumberFormatException {
        NotificationChannel notificationChannelA0E = A0E(str);
        if (notificationChannelA0E != null) {
            return notificationChannelA0E;
        }
        FbUserSession fbUserSessionA00 = C1BN.A00();
        C273418w.A0G(this.A06);
        C114735aR.A01(fbUserSessionA00, "channel_missing", str);
        C18960nH.A0O("MessengerNotificationChannelManager", "Channel %s was missing, will reinitialize channels", str);
        A0A(fbUserSessionA00, this);
        NotificationChannel notificationChannelA04 = A04(this).A04(str);
        if (notificationChannelA04 != null) {
            return A0C(notificationChannelA04, fbUserSessionA00);
        }
        C18960nH.A0P("MessengerNotificationChannelManager", "Unable to fetch active channel from channel models for channelId %s, will return default channel", str);
        NotificationChannel notificationChannel = A03(this).getNotificationChannel("miscellaneous");
        if (notificationChannel == null) {
            C18960nH.A0F("MessengerNotificationChannelManager", "Default Notification Channel was null, returning null channel");
        }
        return notificationChannel;
    }

    public NotificationChannel A0E(String str) {
        C24750yX.A0G(str, 0);
        FbUserSession fbUserSession = C19p.A07;
        return A01(C1BN.A06((InterfaceC90234Iy) this.A08.A00.get()), this, str);
    }

    public NotificationChannel A0F(String str, String str2) {
        C24750yX.A0I(str, str2);
        try {
            return A03(this).getNotificationChannel(str, str2);
        } catch (NullPointerException e) {
            C18960nH.A0H("MessengerNotificationChannelManager", "Unexpected NullPointerException from NotificationManager.getNotificationChannel(String, String)", e);
            return null;
        }
    }

    public NotificationChannelGroup A0G(String str) {
        if (str != null) {
            try {
                for (NotificationChannelGroup notificationChannelGroup : A03(this).getNotificationChannelGroups()) {
                    if (C24750yX.areEqual(notificationChannelGroup.getId(), str)) {
                        return notificationChannelGroup;
                    }
                }
            } catch (RuntimeException e) {
                C18960nH.A0H("MessengerNotificationChannelManager", "Unable to get notification channel group", e);
                return null;
            }
        }
        return null;
    }

    public String A0H() {
        NotificationChannel notificationChannelA0E;
        C78753lI c78753lIA04 = A04(this);
        ImmutableSet immutableSet = C78753lI.A0E;
        NotificationChannel notificationChannelA00 = AbstractC78763lJ.A00((NotificationChannel) c78753lIA04.A04.get("messenger_orca_750_voip"));
        if (notificationChannelA00 == null || (notificationChannelA0E = A0E(C18N.A0s(notificationChannelA00))) == null) {
            return null;
        }
        return notificationChannelA0E.getId();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List A0I(FbUserSession fbUserSession) {
        List list;
        C24750yX.A0G(fbUserSession, 0);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312256272470728L);
        if (zAc4) {
            list = (List) this.A0A.get();
            long jNow = ((InterfaceC17960lN) this.A03.A00.get()).now();
            long j = this.A09.get();
            if (list != null) {
                long j2 = jNow - j;
                if (j2 >= 3600000) {
                    try {
                        List<NotificationChannel> notificationChannels = A03(this).getNotificationChannels();
                        if (notificationChannels == null) {
                            C24750yX.A08();
                            throw C0RU.createAndThrow();
                        }
                        this.A0A.set(notificationChannels);
                        this.A09.set(((InterfaceC17960lN) this.A03.A00.get()).now());
                        return notificationChannels;
                    } catch (Exception e) {
                        C18960nH.A0H("MessengerNotificationChannelManager", "Unexpected NullPointerException from NotificationManager.getNotificationChannels()", e);
                        if (!zAc4) {
                            return C17700kr.A00;
                        }
                        list = (List) this.A0A.get();
                        if (list == null) {
                            list = C17700kr.A00;
                        }
                    }
                } else if (j2 > 1800000) {
                    A09();
                }
            }
        }
        return list;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0094: INVOKE 
      (r7 I:android.app.NotificationChannel)
      (r8 I:com.facebook.auth.usersession.FbUserSession)
      (r9 I:java.lang.Long)
      (r10 I:java.lang.Long)
      (r11 I:java.lang.Long)
      (r12 I:java.lang.String)
      (r13 I:java.lang.String)
     STATIC call: X.5aR.A00(android.app.NotificationChannel, com.facebook.auth.usersession.FbUserSession, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String):void A[MD:(android.app.NotificationChannel, com.facebook.auth.usersession.FbUserSession, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String):void (m)], block:B:63:0x006f */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00c3: INVOKE 
      (r7 I:android.app.NotificationChannel)
      (r8 I:com.facebook.auth.usersession.FbUserSession)
      (r9 I:java.lang.Long)
      (r10 I:java.lang.Long)
      (r11 I:java.lang.Long)
      (r12 I:java.lang.String)
      (r13 I:java.lang.String)
     STATIC call: X.5aR.A00(android.app.NotificationChannel, com.facebook.auth.usersession.FbUserSession, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String):void A[MD:(android.app.NotificationChannel, com.facebook.auth.usersession.FbUserSession, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String):void (m)], block:B:71:0x00b2 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0094: INVOKE 
      (r7v1 ?? I:android.app.NotificationChannel)
      (r8 I:com.facebook.auth.usersession.FbUserSession)
      (r9 I:java.lang.Long)
      (r10 I:java.lang.Long)
      (r11 I:java.lang.Long)
      (r12 I:java.lang.String)
      (r13 I:java.lang.String)
     STATIC call: X.5aR.A00(android.app.NotificationChannel, com.facebook.auth.usersession.FbUserSession, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String):void A[MD:(android.app.NotificationChannel, com.facebook.auth.usersession.FbUserSession, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String):void (m)], block:B:63:0x006f */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00c3: INVOKE 
      (r7v0 ?? I:android.app.NotificationChannel)
      (r8 I:com.facebook.auth.usersession.FbUserSession)
      (r9 I:java.lang.Long)
      (r10 I:java.lang.Long)
      (r11 I:java.lang.Long)
      (r12 I:java.lang.String)
      (r13 I:java.lang.String)
     STATIC call: X.5aR.A00(android.app.NotificationChannel, com.facebook.auth.usersession.FbUserSession, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String):void A[MD:(android.app.NotificationChannel, com.facebook.auth.usersession.FbUserSession, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String):void (m)], block:B:71:0x00b2 */
    public void A0J(NotificationChannel notificationChannel, FbUserSession fbUserSession) {
        NotificationChannel notificationChannelA00;
        FbUserSession fbUserSessionA00;
        NotificationChannel notificationChannelA002;
        FbUserSession fbUserSessionA002;
        int iAtr;
        try {
            A03(this).createNotificationChannel(notificationChannel);
            notificationChannel.getId();
            this.A0A.set(null);
            this.A09.set(0L);
            C273418w.A0G(this.A06);
            synchronized (this) {
                try {
                    FbSharedPreferences fbSharedPreferencesA05 = A05(this);
                    C28051Cd c28051Cd = C1DM.A32;
                    iAtr = fbSharedPreferencesA05.Atr(c28051Cd, 0) + 1;
                    C48c c48cEdit = A05(this).edit();
                    c48cEdit.Ck8(c28051Cd, iAtr);
                    c48cEdit.commit();
                } catch (Throwable th) {
                    throw th;
                }
            }
            C114735aR.A00(notificationChannel, fbUserSession, C18N.A0l(iAtr), A06(this), null, "channel_created", null);
            synchronized (this) {
                try {
                    FbSharedPreferences fbSharedPreferencesA052 = A05(this);
                    C28051Cd c28051Cd2 = C1DM.A36;
                    if (fbSharedPreferencesA052.Ac7(c28051Cd2, false)) {
                        C18N.A1I(A05(this).edit(), c28051Cd2, false);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalArgumentException e) {
            C18960nH.A0K("MessengerNotificationChannelManager", "Unable to create channel %s", e, notificationChannel);
            Long lA07 = A07(this);
            Long lA06 = A06(this);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(e.getMessage());
            C114735aR.A00(notificationChannelA002, fbUserSessionA002, lA07, lA06, null, "channel_creation_failed", AnonymousClass001.A0Z(notificationChannel, " when creating ", sbA0k));
        } catch (IllegalStateException e2) {
            synchronized (this) {
                FbSharedPreferences fbSharedPreferencesA053 = A05(this);
                C28051Cd c28051Cd3 = C1DM.A36;
                if (!fbSharedPreferencesA053.Ac7(c28051Cd3, false)) {
                    C18N.A1I(A05(this).edit(), c28051Cd3, true);
                }
                C18960nH.A0H("MessengerNotificationChannelManager", "Unable to create channel", e2);
                C114735aR.A00(notificationChannelA00, fbUserSessionA00, A07(this), A06(this), null, "channel_limit_reached", null);
            }
        }
    }

    public void A0K(NotificationChannel notificationChannel, String str) {
        int iAtr;
        int iA00 = A00(notificationChannel);
        A03(this).deleteNotificationChannel(notificationChannel.getId());
        notificationChannel.getId();
        this.A0A.set(null);
        this.A09.set(0L);
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C273418w.A0G(this.A06);
        Long lA0l = C18N.A0l(A05(this).Atr(C1DM.A32, 0));
        synchronized (this) {
            FbSharedPreferences fbSharedPreferencesA05 = A05(this);
            C28051Cd c28051Cd = C1DM.A33;
            iAtr = fbSharedPreferencesA05.Atr(c28051Cd, 0) + 1;
            C48c c48cEdit = A05(this).edit();
            c48cEdit.Ck8(c28051Cd, iAtr);
            c48cEdit.commit();
        }
        C114735aR.A00(notificationChannel, fbUserSessionA03, lA0l, C18N.A0l(iAtr), C18N.A0l(iA00), "channel_deleted", str);
    }
}
