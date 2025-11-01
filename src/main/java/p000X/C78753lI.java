package p000X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import java.util.AbstractCollection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.3lI */
/* loaded from: classes3.dex */
public final class C78753lI {
    public static final ImmutableSet A0E;
    public static final ImmutableSet A0F;
    public static final Map A0G;
    public C78863lX A00;
    public C78863lX A01;
    public ImmutableMap A02;
    public ImmutableMap A03;
    public ImmutableMap A04;
    public final Context A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C78773lK A0C;
    public final C273418w A0D;

    static {
        ImmutableSet immutableSetA05 = ImmutableSet.A05("050_default", "750_high", "800_medium", "900_low");
        C24750yX.A0C(immutableSetA05);
        A0E = immutableSetA05;
        ImmutableSet immutableSetA07 = ImmutableSet.A07("messenger_orca_050_messaging", "messenger_orca_400_stories", "messenger_orca_450_memories", "messenger_orca_430_quicksnaps", "messenger_orca_500_reminders", "messenger_orca_700_other", new String[0]);
        C24750yX.A0C(immutableSetA07);
        A0F = immutableSetA07;
        A0G = new HashMap();
        AbstractC78763lJ.A02("messenger_orca_050_messaging", HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, 10151, 10051, 10085, 10106, 10107, 26357, 10145, 10146, 10147, 10148, 10149, 10150, 10153, 10227, 10136, 36875, 38703, 10226, 10235, 10234);
        AbstractC78763lJ.A02("messenger_orca_250_calls", 10010, 10069, 10064, 10041, 10088);
        AbstractC78763lJ.A02("messenger_orca_270_admin", 10032, 10034, 10003, 10015, 10001, 10031, 10035, 10092, 10099, 10102, 10135, 10189, 10094, 10221, 10233);
        AbstractC78763lJ.A02("messenger_orca_700_other", 10004, 10152, 30948, 10011, 10014, 10081, 10016, 10017, 10018, 10019, 10026, 10045, 10048, 10093, 50001, 10055, 10056, 10086, 10090, 26376, 26780, 26670, 27085, 29852, 29850, 29851, 29853, 30512, 30947);
        AbstractC78763lJ.A02("messenger_orca_400_stories", 10037, 10038, 10039, 10040, 10049, 10053, 10059);
        AbstractC78763lJ.A02("messenger_orca_450_memories", 10153);
        AbstractC78763lJ.A02("messenger_orca_430_quicksnaps", 13235, 13236);
        AbstractC78763lJ.A02("messenger_orca_550_friend_requests", 10227);
        AbstractC78763lJ.A02("messenger_orca_551_friend_requests_silent", 10228);
        AbstractC78763lJ.A02("messenger_orca_552_friend_requests_muted", 10229);
        AbstractC78763lJ.A02("messenger_orca_500_reminders", 10066, 10074, 10084, 10089);
        AbstractC78763lJ.A02("messenger_orca_900_chathead_active", 20001);
        AbstractC78763lJ.A02("messenger_orca_910_overlay_active", 20024);
        AbstractC78763lJ.A02("messenger_orca_749_voip_incoming", 10075, 20023, 20037, 10240);
        AbstractC78763lJ.A02("messenger_orca_750_voip", 10054, 20002);
        AbstractC78763lJ.A02("messenger_orca_800_live_location", 20009, 20022, 20030, 20040, 20043);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C78753lI() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = contextA00;
        this.A0A = C273518x.A00(68117);
        this.A09 = C273518x.A00(68772);
        this.A0D = C273518x.A00(131142);
        this.A08 = C273318u.A00(67996);
        this.A0B = C273518x.A00(68148);
        this.A07 = C273518x.A00(66942);
        this.A06 = C273518x.A00(68618);
        this.A0C = (C78773lK) C272118f.A01(81983);
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        this.A04 = immutableMap;
        this.A03 = immutableMap;
        this.A02 = immutableMap;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        HashMap map = new HashMap();
        Context context = this.A05;
        String string = context.getString(2132027428);
        C24750yX.A0C(string);
        C78783lL c78783lL = new C78783lL();
        c78783lL.f336id = "messenger_orca_10_group_notifications";
        c78783lL.name = string;
        map.put("messenger_orca_10_group_notifications", c78783lL);
        String string2 = context.getString(2132027425);
        C24750yX.A0C(string2);
        C78783lL c78783lL2 = new C78783lL();
        c78783lL2.f336id = "messenger_orca_50_group_activity_indicators";
        c78783lL2.name = string2;
        map.put("messenger_orca_50_group_activity_indicators", c78783lL2);
        HashMap map2 = new HashMap();
        map2.put("messenger_orca_050_messaging", A00());
        String string3 = context.getString(2132027420);
        C24750yX.A0C(string3);
        EnumC78793lM enumC78793lM = EnumC78793lM.A02;
        EnumC78803lN enumC78803lN = EnumC78803lN.A06;
        C78773lK c78773lK = this.A0C;
        Uri uriA02 = c78773lK.A02();
        AudioAttributes audioAttributes = Notification.AUDIO_ATTRIBUTES_DEFAULT;
        if (audioAttributes == null) {
            throw AnonymousClass001.A0O();
        }
        C3lU c3lU = new C3lU(audioAttributes, uriA02, enumC78793lM, enumC78803lN, "messenger_orca_250_calls", string3, "messenger_orca_10_group_notifications", 4, true);
        c3lU.showBadge = true;
        map2.put("messenger_orca_250_calls", c3lU);
        String string4 = context.getString(2132027419);
        C24750yX.A0C(string4);
        map2.put("messenger_orca_270_admin", new C3lU(audioAttributes, c78773lK.A02(), enumC78793lM, enumC78803lN, "messenger_orca_270_admin", string4, "messenger_orca_10_group_notifications", 4, true));
        if (!A01()) {
            String string5 = context.getString(2132027435);
            C24750yX.A0C(string5);
            map2.put("messenger_orca_400_stories", new C3lU(audioAttributes, c78773lK.A02(), enumC78793lM, enumC78803lN, "messenger_orca_400_stories", string5, "messenger_orca_10_group_notifications", 4, true));
        }
        if (!A01()) {
            this.A0B.A00.get();
            C24750yX.A0G(fbUserSessionA06, 0);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342990320051594L)) {
                map2.put("messenger_orca_430_quicksnaps", new C3lU(audioAttributes, c78773lK.A02(), enumC78793lM, enumC78803lN, "messenger_orca_430_quicksnaps", C18N.A0t(context, 2132027433), "messenger_orca_10_group_notifications", 3, true));
            }
        }
        if (!A01()) {
            this.A08.A00.get();
            C24750yX.A0G(fbUserSessionA06, 0);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525541190711L)) {
                String string6 = context.getString(2132027429);
                C24750yX.A0C(string6);
                map2.put("messenger_orca_450_memories", new C3lU(audioAttributes, c78773lK.A02(), enumC78793lM, enumC78803lN, "messenger_orca_450_memories", string6, "messenger_orca_10_group_notifications", 3, true));
            }
        }
        if (!A01()) {
            String string7 = context.getString(2132027434);
            C24750yX.A0C(string7);
            map2.put("messenger_orca_500_reminders", new C3lU(audioAttributes, c78773lK.A02(), enumC78793lM, enumC78803lN, "messenger_orca_500_reminders", string7, "messenger_orca_10_group_notifications", 4, true));
        }
        if (!A01()) {
            C0M4 c0m4 = this.A07.A00;
            c0m4.get();
            C24750yX.A0G(fbUserSessionA06, 0);
            if (((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622523971404872L)) != 1) {
                c0m4.get();
                if (C18N.A08(C1CO.A03(), 72622523971404872L) == 4) {
                    String string8 = context.getString(2132027424);
                    C24750yX.A0C(string8);
                    Uri uriA022 = c78773lK.A02();
                    if (audioAttributes == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    map2.put("messenger_orca_550_friend_requests", new C3lU(audioAttributes, uriA022, enumC78793lM, enumC78803lN, "messenger_orca_550_friend_requests", string8, "messenger_orca_10_group_notifications", 4, true));
                }
            }
        }
        if (!A01()) {
            this.A07.A00.get();
            if (C37501jc.A01(fbUserSessionA06)) {
                String strA0t = C18N.A0t(context, 2132027424);
                Uri uriA023 = c78773lK.A02();
                if (audioAttributes == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                map2.put("messenger_orca_551_friend_requests_silent", new C3lU(audioAttributes, uriA023, enumC78793lM, enumC78803lN, "messenger_orca_551_friend_requests_silent", strA0t, "messenger_orca_10_group_notifications", 1, true));
            }
        }
        if (!A01()) {
            this.A07.A00.get();
            if (C37501jc.A00(fbUserSessionA06)) {
                String strA0t2 = C18N.A0t(context, 2132027424);
                Uri uriA024 = c78773lK.A02();
                if (audioAttributes == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                map2.put("messenger_orca_552_friend_requests_muted", new C3lU(audioAttributes, uriA024, enumC78793lM, enumC78803lN, "messenger_orca_552_friend_requests_muted", strA0t2, "messenger_orca_10_group_notifications", 2, true));
            }
        }
        String string9 = context.getString(2132027431);
        C24750yX.A0C(string9);
        Uri uriA025 = c78773lK.A02();
        if (audioAttributes == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        map2.put("messenger_orca_700_other", new C3lU(audioAttributes, uriA025, enumC78793lM, enumC78803lN, "messenger_orca_700_other", string9, "messenger_orca_10_group_notifications", 3, true));
        C0M4 c0m42 = this.A09.A00;
        c0m42.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        int[] iArr = {10042};
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313815344815963L)) {
            AbstractC78763lJ.A02("messenger_orca_050_messaging", iArr);
        } else {
            AbstractC78763lJ.A02("messenger_orca_700_other", iArr);
        }
        c0m42.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313815344881500L)) {
            AbstractC78763lJ.A02("messenger_orca_270_admin", 10134);
        }
        if (A02()) {
            String string10 = context.getString(2132027437);
            C24750yX.A0C(string10);
            map2.put("messenger_orca_749_voip_incoming", new C3lU(audioAttributes, null, EnumC78793lM.A03, null, "messenger_orca_749_voip_incoming", string10, "messenger_orca_50_group_activity_indicators", 4, false));
        }
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318849045969550L)) {
            String string11 = context.getString(2132027436);
            C24750yX.A0C(string11);
            map2.put("messenger_orca_750_voip", new C3lU(audioAttributes, null, EnumC78793lM.A03, null, "messenger_orca_750_voip", string11, "messenger_orca_50_group_activity_indicators", 3, false));
        }
        String string12 = context.getString(2132027430);
        C24750yX.A0C(string12);
        EnumC78793lM enumC78793lM2 = EnumC78793lM.A03;
        map2.put("messenger_orca_800_live_location", new C3lU(audioAttributes, null, enumC78793lM2, null, "messenger_orca_800_live_location", string12, "messenger_orca_50_group_activity_indicators", 2, false));
        String string13 = context.getString(2132027421);
        C24750yX.A0C(string13);
        map2.put("messenger_orca_900_chathead_active", new C3lU(audioAttributes, null, enumC78793lM2, null, "messenger_orca_900_chathead_active", string13, "messenger_orca_50_group_activity_indicators", 2, false));
        AbstractC78763lJ.A02("messenger_orca_050_messaging", 10080, 10096, 10111, 10104, 10095);
        c0m42.get();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        boolean zAcD = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36323058114252621L);
        if (zAcD) {
            String string14 = context.getString(2132027426);
            C24750yX.A0C(string14);
            C78783lL c78783lL3 = new C78783lL();
            c78783lL3.f336id = "messenger_orca_60_group_communities";
            c78783lL3.name = string14;
            map.put("messenger_orca_60_group_communities", c78783lL3);
            String string15 = context.getString(2132027423);
            C24750yX.A0C(string15);
            C3lU c3lU2 = new C3lU(audioAttributes, c78773lK.A02(), enumC78793lM, enumC78803lN, "messenger_orca_610_communities_mentions_and_replies", string15, "messenger_orca_60_group_communities", 4, true);
            c3lU2.showBadge = true;
            map2.put("messenger_orca_610_communities_mentions_and_replies", c3lU2);
        }
        AbstractC78763lJ.A02("messenger_orca_700_other", 10078);
        AbstractC78763lJ.A02("messenger_orca_050_messaging", 900010078);
        AbstractC78763lJ.A02(zAcD ? "messenger_orca_610_communities_mentions_and_replies" : "messenger_orca_700_other", 10079);
        C0M4 c0m43 = this.A06.A00;
        AbstractC78763lJ.A02(((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) c0m43.get())).AcD(c1do, 36318990786575175L) ? "messenger_orca_700_other" : "messenger_orca_050_messaging", 10108);
        AbstractC78763lJ.A02(((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) c0m43.get())).AcD(c1do, 36318990786640712L) ? "messenger_orca_700_other" : "messenger_orca_050_messaging", 10110);
        Map map3 = A0G;
        HashMap map4 = new HashMap(map3);
        C78863lX c78863lX = new C78863lX();
        c78863lX.A00 = map;
        c78863lX.A01 = map2;
        c78863lX.A02 = map4;
        this.A00 = c78863lX;
        HashMap map5 = new HashMap();
        Context context2 = this.A05;
        String string16 = context2.getString(2132027428);
        C24750yX.A0C(string16);
        C78783lL c78783lL4 = new C78783lL();
        c78783lL4.f336id = "messenger_orca_10_group_notifications";
        c78783lL4.name = string16;
        map5.put("messenger_orca_10_group_notifications", c78783lL4);
        String string17 = context2.getString(2132027425);
        C24750yX.A0C(string17);
        C78783lL c78783lL5 = new C78783lL();
        c78783lL5.f336id = "messenger_orca_50_group_activity_indicators";
        c78783lL5.name = string17;
        map5.put("messenger_orca_50_group_activity_indicators", c78783lL5);
        HashMap map6 = new HashMap();
        map6.put("messenger_orca_050_messaging", A00());
        String string18 = context2.getString(2132027431);
        C24750yX.A0C(string18);
        map6.put("messenger_orca_700_other", new C3lU(audioAttributes, this.A0C.A02(), enumC78793lM, enumC78803lN, "messenger_orca_700_other", string18, "messenger_orca_10_group_notifications", 3, true));
        this.A09.A00.get();
        int[] iArr2 = {10042};
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313815344815963L)) {
            AbstractC78763lJ.A02("messenger_orca_050_messaging", iArr2);
        } else {
            AbstractC78763lJ.A02("messenger_orca_700_other", iArr2);
        }
        if (A02()) {
            String string19 = context2.getString(2132027437);
            C24750yX.A0C(string19);
            map6.put("messenger_orca_749_voip_incoming", new C3lU(audioAttributes, null, enumC78793lM2, null, "messenger_orca_749_voip_incoming", string19, "messenger_orca_50_group_activity_indicators", 4, false));
        }
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318849045969550L)) {
            String string20 = context2.getString(2132027436);
            C24750yX.A0C(string20);
            map6.put("messenger_orca_750_voip", new C3lU(audioAttributes, null, enumC78793lM2, null, "messenger_orca_750_voip", string20, "messenger_orca_50_group_activity_indicators", 3, false));
        }
        String string21 = context2.getString(2132027432);
        C24750yX.A0C(string21);
        map6.put("messenger_orca_910_overlay_active", new C3lU(audioAttributes, null, enumC78793lM2, null, "messenger_orca_910_overlay_active", string21, "messenger_orca_50_group_activity_indicators", 1, false));
        HashMap map7 = new HashMap(map3);
        C78863lX c78863lX2 = new C78863lX();
        c78863lX2.A00 = map5;
        c78863lX2.A01 = map6;
        c78863lX2.A02 = map7;
        this.A01 = c78863lX2;
        A06();
    }

    private final C3lU A00() {
        String string = this.A05.getString(2132027422);
        C24750yX.A0C(string);
        EnumC78793lM enumC78793lM = EnumC78793lM.A02;
        EnumC78803lN enumC78803lN = EnumC78803lN.A06;
        Uri uriA02 = this.A0C.A02();
        AudioAttributes audioAttributes = Notification.AUDIO_ATTRIBUTES_DEFAULT;
        if (audioAttributes == null) {
            throw AnonymousClass001.A0O();
        }
        C3lU c3lU = new C3lU(audioAttributes, uriA02, enumC78793lM, enumC78803lN, "messenger_orca_050_messaging", string, "messenger_orca_10_group_notifications", 4, true);
        c3lU.showBadge = true;
        return c3lU;
    }

    private final boolean A01() {
        return ((Boolean) this.A0D.A00.get()).booleanValue();
    }

    private final boolean A02() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!AbstractC78853lW.A00()) {
            C1DO c1do = C1DO.A0A;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (!mobileConfigUnsafeContext.AcD(c1do, 36312247680701122L) && !mobileConfigUnsafeContext.AcD(c1do, 36313570530762079L)) {
                return false;
            }
        }
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318849045969550L) ^ true;
    }

    public final NotificationChannel A03(CharSequence charSequence, String str) {
        C18P.A1I(str, charSequence);
        C78863lX c78863lX = this.A00;
        C24750yX.A0F(c78863lX);
        C3lU c3lU = (C3lU) c78863lX.A01.get("messenger_orca_050_messaging");
        if (c3lU == null) {
            C18960nH.A0G("MessagesNotificationChannelModels", "default channel setting was null");
            return null;
        }
        long[] jArrA02 = C3lY.A02(c3lU.notifyVibrate);
        EnumC78793lM enumC78793lM = c3lU.light;
        Integer num = null;
        if (enumC78793lM != null && enumC78793lM.ordinal() == 0) {
            num = -16711936;
        }
        int i = c3lU.importance;
        boolean zA1S = AnonymousClass001.A1S(num);
        boolean z = c3lU._shouldVibrate;
        String str2 = c3lU._soundUri;
        Uri uriA04 = null;
        if (str2 != null) {
            try {
                uriA04 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return AbstractC78763lJ.A01(c3lU.audioAttributes, uriA04, charSequence, num, str, Build.VERSION.SDK_INT >= 30 ? "messenger_orca_10_group_notifications" : C18M.A00(1736), jArrA02, i, zA1S, z, c3lU.showBadge);
    }

    public final NotificationChannel A04(String str) {
        return AbstractC78763lJ.A00((NotificationChannel) this.A04.get(str));
    }

    public final String A05(int i) {
        ImmutableMap immutableMap = this.A02;
        Integer numValueOf = Integer.valueOf(i);
        String str = (String) immutableMap.get(numValueOf);
        if (str != null) {
            return str;
        }
        C18960nH.A0N("MessagesNotificationChannelModels", "Notification id: %s has not been associated with a notification channel", numValueOf);
        ((AbstractCollection) this.A02.keySet()).isEmpty();
        return "messenger_orca_700_other";
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003e A[LOOP:0: B:44:0x0038->B:46:0x003e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06() {
        C78863lX c78863lX;
        if (((C40351pV) this.A0A.A00.get()).A01.A00.get() != C02P.A0j) {
            c78863lX = this.A00;
            if (c78863lX == null) {
            }
            C24750yX.A0G(c78863lX, 0);
            this.A02 = ImmutableMap.copyOf(c78863lX.A02);
            HashMap map = new HashMap();
            for (C78783lL c78783lL : c78863lX.A00.values()) {
                String str = c78783lL.f336id;
                map.put(str, new NotificationChannelGroup(str, c78783lL.name));
            }
            this.A03 = ImmutableMap.copyOf((Map) map);
            HashMap map2 = new HashMap();
            for (C3lU c3lU : c78863lX.A01.values()) {
                String str2 = c3lU.channelId;
                EnumC78793lM enumC78793lM = c3lU.light;
                Integer num = null;
                if (enumC78793lM != null && enumC78793lM.ordinal() == 0) {
                    num = -16711936;
                }
                long[] jArrA02 = C3lY.A02(c3lU.notifyVibrate);
                String str3 = c3lU.name;
                int i = c3lU.importance;
                boolean z = num != null;
                boolean z2 = c3lU._shouldVibrate;
                String str4 = c3lU._soundUri;
                Uri uriA04 = null;
                if (str4 != null) {
                    try {
                        uriA04 = C0C4.A04(str4);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                map2.put(str2, AbstractC78763lJ.A01(c3lU.audioAttributes, uriA04, str3, num, str2, c3lU.groupId, jArrA02, i, z, z2, c3lU.showBadge));
            }
            this.A04 = ImmutableMap.copyOf((Map) map2);
        }
        c78863lX = this.A01;
        C24750yX.A0F(c78863lX);
        C24750yX.A0G(c78863lX, 0);
        this.A02 = ImmutableMap.copyOf(c78863lX.A02);
        HashMap map3 = new HashMap();
        while (r5.hasNext()) {
        }
        this.A03 = ImmutableMap.copyOf((Map) map3);
        HashMap map22 = new HashMap();
        while (r5.hasNext()) {
        }
        this.A04 = ImmutableMap.copyOf((Map) map22);
    }
}
