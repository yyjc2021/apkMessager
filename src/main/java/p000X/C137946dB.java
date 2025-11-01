package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.6dB */
/* loaded from: classes4.dex */
public final class C137946dB {
    public final Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final FbUserSession A07;

    public C137946dB(FbUserSession fbUserSession) {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = new C271818c(131160);
        this.A03 = new C271818c(65663);
        this.A05 = new C271918d(65780);
        this.A06 = new C271818c(16674);
        this.A02 = new C271818c(98397);
        this.A07 = fbUserSession;
        Integer num = C1C7.A00;
        this.A04 = new C29931Lm(fbUserSession, 148525);
    }

    public static String A00(String str) {
        return "download_mms_interstitial".equals(str) ? C18M.A00(177) : C18M.A00(53).equals(str) ? "play_video_interstitial" : C18M.A00(35).equals(str) ? "upload_video_interstitial" : str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(L0J l0j, C137946dB c137946dB, String str) {
        int i;
        String strA00;
        String strA002;
        boolean zEquals;
        C79Y c79y;
        int i2;
        String string;
        String string2;
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -2097258991:
                if (str.equals(C18M.A00(177))) {
                    i = 2132035688;
                    String strA003 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U() || !str.equals("location_interstitial")) {
                        zEquals = str.equals(C18M.A00(98));
                        if (zEquals && !str.equals("upload_audio_interstitial") && !str.equals(C18M.A00(23))) {
                            ((C79Y) c137946dB.A05.get()).A06(l0j, strA003, c137946dB.A00.getString(i));
                            return;
                        }
                        c79y = (C79Y) c137946dB.A05.get();
                        Context context = c137946dB.A00;
                        switch (iHashCode) {
                            case -1397928435:
                                if (zEquals) {
                                    i2 = 2132026143;
                                    string = context.getString(i2);
                                    string2 = context.getString(i);
                                    break;
                                }
                                throw AbstractC10760Rg.A04("Unsupported custom title: ", str);
                            case -976687117:
                                if (str.equals("upload_audio_interstitial")) {
                                    i2 = 2132026134;
                                    string = context.getString(i2);
                                    string2 = context.getString(i);
                                    break;
                                }
                                throw AbstractC10760Rg.A04("Unsupported custom title: ", str);
                            case -869603553:
                                if (str.equals(C18M.A00(23))) {
                                    i2 = 2132032807;
                                    string = context.getString(i2);
                                    string2 = context.getString(i);
                                    break;
                                }
                                throw AbstractC10760Rg.A04("Unsupported custom title: ", str);
                            default:
                                throw AbstractC10760Rg.A04("Unsupported custom title: ", str);
                        }
                    }
                    c79y = (C79Y) c137946dB.A05.get();
                    Context context2 = c137946dB.A00;
                    string = context2.getString(2132026139);
                    string2 = context2.getString(2132026138);
                    c79y.A07(l0j, strA003, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -2002253379:
                strA00 = C18M.A00(35);
                if (str.equals(strA00)) {
                    i = 2132035710;
                    String strA0032 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                        zEquals = str.equals(C18M.A00(98));
                        if (zEquals) {
                            break;
                        }
                        c79y = (C79Y) c137946dB.A05.get();
                        Context context3 = c137946dB.A00;
                        switch (iHashCode) {
                            case -1397928435:
                                break;
                            case -976687117:
                                break;
                            case -869603553:
                                break;
                        }
                    }
                    c79y.A07(l0j, strA0032, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -1870854006:
                if (str.equals("upload_attachment_interstitial")) {
                    i = 2132035708;
                    String strA00322 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA00322, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -1592360101:
                strA002 = "play_video_interstitial";
                if (str.equals(strA002)) {
                    i = 2132035699;
                    String strA003222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA003222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -1479299470:
                strA002 = C18M.A00(53);
                if (str.equals(strA002)) {
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -1397928435:
                if (str.equals(C18M.A00(98))) {
                    i = 2132026142;
                    String strA0032222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA0032222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -1333590048:
                if (str.equals(C18M.A00(535))) {
                    i = 2132035697;
                    String strA00322222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA00322222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -1235457170:
                strA00 = "upload_video_interstitial";
                if (str.equals(strA00)) {
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -1044730262:
                if (str.equals(C18M.A00(37))) {
                    i = 2132035711;
                    String strA003222222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA003222222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -976687117:
                if (str.equals("upload_audio_interstitial")) {
                    i = 2132035709;
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0R()) {
                        i = 2132026133;
                    }
                    String strA0032222222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA0032222222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -880617601:
                if (str.equals(C18M.A00(94))) {
                    i = 2132035694;
                    String strA00322222222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA00322222222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case -869603553:
                if (str.equals(C18M.A00(23))) {
                    i = 2132032806;
                    String strA003222222222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA003222222222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case 36426735:
                if (str.equals("download_mms_interstitial")) {
                    i = 2132035689;
                    String strA0032222222222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA0032222222222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case 194746364:
                if (str.equals("url_interstitial")) {
                    i = 2132035691;
                    String strA00322222222222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA00322222222222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case 1326271240:
                if (str.equals(C18M.A00(1421))) {
                    i = 2132026135;
                    String strA003222222222222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA003222222222222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            case 2143625078:
                if (str.equals("location_interstitial")) {
                    i = 2132035695;
                    String strA0032222222222222 = A00(str);
                    if (AbstractC93734aB.A0S(c137946dB.A02).A0U()) {
                    }
                    c79y.A07(l0j, strA0032222222222222, string, string2);
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
            default:
                throw AbstractC10760Rg.A04("Unsupported zero feature: ", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C0X0 c0x0, L0J l0j, ThreadKey threadKey, Object obj, String str) {
        Integer num;
        if (!ThreadKey.A0u(threadKey)) {
            num = (C18M.A00(573).equals(str) || "send_sticker_interstitial".equals(str)) ? C0RG.A00 : C0RG.A01;
        } else if (!C18M.A00(177).equals(str) && !"download_mms_interstitial".equals(str) && !"upload_attachment_interstitial".equals(str) && !C18M.A00(94).equals(str) && !C18M.A00(37).equals(str) && !"url_interstitial".equals(str)) {
            if (C18P.A1Q(16675) && AbstractC93734aB.A0t(this.A06).A06("sms_thread_interstitial")) {
                AbstractC272018e.A05(164300);
                C28051Cd c28051CdA0S = C18N.A0S(((C28991He) AbstractC272018e.A05(69206)).A00().A06("messenger/upsell/"), "impressions");
                C0M4 c0m4 = this.A03;
                int iAtr = C18N.A0Q(c0m4).Atr(c28051CdA0S, 0);
                if (iAtr <= 10) {
                    C28051Cd c28051CdA0S2 = C18N.A0S(((C28991He) AbstractC272018e.A05(69206)).A00().A06("messenger/upsell/").A06("ratelimit/"), Uri.encode(threadKey.toString()));
                    long jAxM = C18N.A0Q(c0m4).AxM(c28051CdA0S2, -1L);
                    long jA0D = C18P.A0D(this.A01);
                    if (Math.abs(jA0D - jAxM) > 86400000) {
                        C48c c48cA0V = C18P.A0V(c0m4);
                        c48cA0V.Ck8(c28051CdA0S, iAtr + 1);
                        c48cA0V.CkB(c28051CdA0S2, jA0D);
                        c48cA0V.commit();
                        if (!"play_video_interstitial".equals(str) && !C18M.A00(53).equals(str) && !C18M.A00(535).equals(str)) {
                            num = C0RG.A0C;
                        }
                    }
                }
            }
        }
        if (num == C0RG.A00) {
            if (l0j != null) {
                l0j.BxF(obj);
            }
        } else if (num == C0RG.A01) {
            A01(l0j, this, str);
            ((C79Y) this.A05.get()).A0A(c0x0, obj, A00(str));
        } else {
            C0M4 c0m42 = this.A04;
            ((C79Y) c0m42.get()).A06(l0j, "sms_thread_interstitial", this.A00.getString(2132035706));
            ((C79Y) c0m42.get()).A0A(c0x0, obj, "sms_thread_interstitial");
        }
    }

    public void A03(L0J l0j, String str) {
        if ("".equals(str)) {
            C79Y c79y = (C79Y) this.A05.get();
            if (l0j != null) {
                Iterator itA12 = AnonymousClass001.A12(c79y.A00);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (entryA13.getValue() != null && ((C5UP) entryA13.getValue()).A01 == l0j) {
                        itA12.remove();
                    }
                }
            }
        } else {
            String strA00 = A00(str);
            C79Y c79y2 = (C79Y) this.A05.get();
            if (l0j != null) {
                Map map = c79y2.A00;
                C5UP c5up = (C5UP) map.get(strA00);
                if (c5up != null && c5up.A01 == l0j) {
                    map.remove(strA00);
                }
            }
        }
        C79Y c79y3 = (C79Y) this.A04.get();
        if (l0j != null) {
            Map map2 = c79y3.A00;
            C5UP c5up2 = (C5UP) map2.get("sms_thread_interstitial");
            if (c5up2 == null || c5up2.A01 != l0j) {
                return;
            }
            map2.remove("sms_thread_interstitial");
        }
    }
}
