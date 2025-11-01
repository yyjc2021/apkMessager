package p000X;

import android.accounts.Account;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.DeadObjectException;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.meta.common.appcontext.AppContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GSV {
    public static final String[] A03 = {"FACEBOOK_ANDROID_NATIVE_RELEASE", "FACEBOOK_ANDROID_NATIVE_DEBUG"};
    public final C273418w A02 = C273518x.A00(100679);
    public final C273418w A00 = ECF.A0c();
    public final C273418w A01 = C273518x.A00(100669);

    /* JADX WARN: Removed duplicated region for block: B:293:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x041a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Pair A00(FbUserSession fbUserSession, GSV gsv, Integer num, String str, String str2, int i, boolean z, boolean z2) {
        String str3;
        boolean z3;
        String str4;
        String str5;
        boolean z4;
        C56Y c56yA02;
        int length;
        boolean zValueOf;
        PackageInfo packageInfoA01;
        PackageInfo packageInfoA012;
        boolean z5;
        String str6;
        PackageInfo packageInfoA013;
        String str7;
        C24750yX.A0G(fbUserSession, 5);
        if (!z) {
            if (((GAO) C273418w.A0D(gsv.A01)).A00(fbUserSession)) {
                str7 = i == -1 ? "NotEligibleForClientDedupAsAppSelectorValueIsIncorrect" : "NotEligibleForClientDedupAsRoutingEnabledTimeIsNotReached";
            }
            A02(num, str7, str, str2, false);
            return new Pair(false, str7);
        }
        Application applicationA00 = AppContext.A00();
        applicationA00.getPackageName();
        List<String> listA07 = i != 1 ? i != 2 ? C17700kr.A00 : C24750yX.A07("MESSENGER_ANDROID_NATIVE") : AbstractC16250gj.A1H("FACEBOOK_ANDROID_NATIVE_RELEASE", "FACEBOOK_ANDROID_NATIVE_DEBUG");
        String str8 = ((FbUserSessionImpl) fbUserSession).A00;
        Object obj = true;
        String string = "CurrentAppIsNotPriorityAppForClientDedup";
        Pair pair = new Pair(obj, "CurrentAppIsNotPriorityAppForClientDedup");
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (String str9 : listA07) {
            sbA0k.append(AbstractC10760Rg.A0a("App:", str9, ' '));
            boolean z6 = false;
            if ("MESSENGER_ANDROID_NATIVE".equals(str9)) {
                if (ECG.A1a(C1CO.A08(), 36318243456366213L) && z && AbstractC061004r.A0I(str9, A03) && GR2.A03(applicationA00, "MESSENGER_ANDROID_NATIVE")) {
                    if (!C1CO.A0C(36318243456366213L)) {
                        C57H c57h = new C57H();
                        Account[] accountArrA02 = c57h.A02(applicationA00, C56Y.A0A.accountManagerType);
                        ArrayList arrayListA0u = AnonymousClass001.A0u(accountArrA02.length);
                        for (Account account : accountArrA02) {
                            arrayListA0u.add(c57h.A01(account, applicationA00));
                        }
                        Iterator it = arrayListA0u.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            C57E c57e = (C57E) next;
                            if (c57e != null && c57e.A01.A02.equals(str8)) {
                                if (next != null) {
                                }
                            }
                        }
                    } else if ((!ECG.A1a(C1CO.A08(), 36318243456300676L) || A03(applicationA00, str8, "MESSENGER_ANDROID_NATIVE")) && (!C1CO.A0C(36318243456366213L))) {
                        C0M4 c0m4 = gsv.A02.A00;
                        if (((C34198GCb) c0m4.get()).A00() != null) {
                            long jA0A = C18N.A0A(C1DO.A0A, C1CO.A08(), 36599718432740463L);
                            if (jA0A == 0 || !((C34198GCb) c0m4.get()).A01(String.valueOf(jA0A))) {
                                str4 = "MessengerNotSupportingE2EEDedup";
                                return new Pair(obj, str4);
                            }
                        }
                    }
                    return new Pair(z3, str3);
                }
                str3 = "CurrentAppIsPriorityAppForClientDedup";
                A02(num, "CurrentAppIsPriorityAppForClientDedup", str, str2, z);
                z3 = false;
                return new Pair(z3, str3);
            }
            sbA0k.append("NotCurrentApp,");
            if (GR2.A03(applicationA00, str9)) {
                sbA0k.append("Installed,");
                C24750yX.A0G(str9, 0);
                String str10 = str9.equals("FACEBOOK_ANDROID_NATIVE_RELEASE") ? "com.facebook.katana" : str9.equals("FACEBOOK_ANDROID_NATIVE_DEBUG") ? "com.facebook.wakizashi" : null;
                str4 = "PriorityAppHasUnsupportedAppVersionForClientDedup";
                if (ECG.A1a(C1CO.A08(), 36318243456366213L)) {
                    if (z) {
                        if (C18N.A1X(C1CO.A08(), 36318243456628359L)) {
                        }
                        C57H c57h2 = new C57H();
                        c56yA02 = GR2.A02(str9);
                        boolean z7 = false;
                        if (c56yA02 == null) {
                        }
                        C03R c03rA0y = C18O.A0y(zValueOf, length);
                        if (ECG.A1a(C1CO.A08(), 36318243456235139L)) {
                            sbA0k.append(!(C1CO.A0C(36318243456235139L) ^ true) ? "SameUserActive," : "SameUserCheckDisabled,");
                            if (z6) {
                            }
                        }
                    } else {
                        "MESSENGER_ANDROID_NATIVE".equals("MESSENGER_ANDROID_NATIVE");
                        if (str10 != null) {
                            long jA0A2 = C18N.A0A(C1DO.A0A, C1CO.A08(), 36599718432216170L);
                            if (jA0A2 != 0 && (packageInfoA013 = ((AbstractC18840mw) C273418w.A0D(gsv.A00)).A01(str10, 0)) != null && new C51V().compare(packageInfoA013.versionName, String.valueOf(jA0A2)) >= 0) {
                                if (AbstractC061004r.A0I("MESSENGER_ANDROID_NATIVE", A03)) {
                                    long jA0A3 = C18N.A0A(C1DO.A0A, C1CO.A08(), 36599718432281707L);
                                    if (jA0A3 == 0 || !((C34198GCb) C273418w.A0D(gsv.A02)).A01(String.valueOf(jA0A3))) {
                                    }
                                }
                                str5 = "VersionPass,";
                                sbA0k.append(str5);
                                if (C18N.A1X(C1CO.A08(), 36318243456628359L)) {
                                    C31733ErY c31733ErYA01 = GR2.A01(applicationA00, str8, str9, C18N.A1X(C1CO.A08(), 36318243456693896L));
                                    z6 = !c31733ErYA01.A04;
                                    z4 = c31733ErYA01.A05;
                                } else {
                                    z4 = false;
                                }
                                C57H c57h22 = new C57H();
                                c56yA02 = GR2.A02(str9);
                                boolean z72 = false;
                                if (c56yA02 == null) {
                                    zValueOf = false;
                                    length = -1;
                                } else {
                                    Account[] accountArrA022 = c57h22.A02(applicationA00, c56yA02.accountManagerType);
                                    length = accountArrA022.length;
                                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(length);
                                    for (Account account2 : accountArrA022) {
                                        arrayListA0u2.add(c57h22.A01(account2, applicationA00));
                                    }
                                    Iterator it2 = arrayListA0u2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        Object next2 = it2.next();
                                        C57E c57e2 = (C57E) next2;
                                        if (c57e2 != null && c57e2.A01.A02.equals(str8)) {
                                            if (next2 != null) {
                                                z72 = true;
                                            }
                                        }
                                    }
                                    zValueOf = Boolean.valueOf(z72);
                                }
                                C03R c03rA0y2 = C18O.A0y(zValueOf, length);
                                if (!ECG.A1a(C1CO.A08(), 36318243456235139L) || AnonymousClass001.A1U(c03rA0y2.first) || z4) {
                                    sbA0k.append(!(C1CO.A0C(36318243456235139L) ^ true) ? "SameUserActive," : "SameUserCheckDisabled,");
                                    if (z6) {
                                        boolean z8 = A03(applicationA00, str8, str9);
                                        if (!ECG.A1a(C1CO.A08(), 36318243456300676L) || z8) {
                                            sbA0k.append(C1CO.A0C(36318243456300676L) ^ true ? "Pushable," : "PushableCheckDisabled,");
                                            if (!(!C1CO.A0C(36318243456366213L)) || !z || AnonymousClass001.A1U(c03rA0y2.first) || !z8) {
                                                ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318243456366213L);
                                                A02(num, "CurrentAppIsNotPriorityAppForClientDedup", str, str2, z);
                                                if (AbstractC061004r.A0I(str9, A03)) {
                                                    long jA0A4 = C18N.A0A(C1DO.A0A, C1CO.A08(), 36608119388053891L);
                                                    if (str10 == null || (packageInfoA01 = ((AbstractC18840mw) C273418w.A0D(gsv.A00)).A01(str10, 0)) == null || new C51V().compare(packageInfoA01.versionName, String.valueOf(jA0A4)) < 0) {
                                                        z3 = false;
                                                        str3 = "Facebook app version not eligible for notifs dedup, not suppressing";
                                                    } else if (z2 && !GR2.A01(applicationA00, str8, str9, false).A03) {
                                                        z3 = false;
                                                        str3 = "Facebook passed all checks but is not in foreground, not suppressing";
                                                    }
                                                    return new Pair(z3, str3);
                                                }
                                                return new Pair(obj, string);
                                            }
                                            if (AbstractC061004r.A0I("MESSENGER_ANDROID_NATIVE", A03)) {
                                                C0M4 c0m42 = gsv.A02.A00;
                                                if (((C34198GCb) c0m42.get()).A00() != null) {
                                                    long jA0A5 = C18N.A0A(C1DO.A0A, C1CO.A08(), 36599718432740463L);
                                                    if (jA0A5 == 0 || !((C34198GCb) c0m42.get()).A01(String.valueOf(jA0A5))) {
                                                        return new Pair(obj, str4);
                                                    }
                                                }
                                            }
                                            "MESSENGER_ANDROID_NATIVE".equals("MESSENGER_ANDROID_NATIVE");
                                            if (str10 != null) {
                                                long jA0A6 = C18N.A0A(C1DO.A0A, C1CO.A08(), 36599718432806000L);
                                                if (jA0A6 != 0 && (packageInfoA012 = ((AbstractC18840mw) C273418w.A0D(gsv.A00)).A01(str10, 0)) != null && new C51V().compare(packageInfoA012.versionName, String.valueOf(jA0A6)) >= 0) {
                                                }
                                            }
                                            A02(num, "CurrentAppIsNotPriorityAppForClientDedup", str, str2, z);
                                            if (AbstractC061004r.A0I(str9, A03)) {
                                            }
                                            return new Pair(obj, string);
                                        }
                                        sbA0k.append("NotPushable");
                                        z5 = false;
                                        str6 = "PriorityAppNotPushableForClientDedup";
                                    }
                                } else {
                                    sbA0k.append(AbstractC10760Rg.A0i("SameUserNotActive with ", " Accounts", AnonymousClass001.A01(c03rA0y2.second)));
                                    z5 = false;
                                    str6 = "PriorityAppHasDifferentUserLoggedInForClientDedup";
                                }
                                pair = new Pair(z5, str6);
                            }
                        }
                    }
                    sbA0k.append("VersionFail");
                    pair = new Pair(false, "PriorityAppHasUnsupportedAppVersionForClientDedup");
                } else {
                    if (!z) {
                        str5 = "VersionCheckDisabled,";
                        sbA0k.append(str5);
                    }
                    if (C18N.A1X(C1CO.A08(), 36318243456628359L)) {
                    }
                    C57H c57h222 = new C57H();
                    c56yA02 = GR2.A02(str9);
                    boolean z722 = false;
                    if (c56yA02 == null) {
                    }
                    C03R c03rA0y22 = C18O.A0y(zValueOf, length);
                    if (ECG.A1a(C1CO.A08(), 36318243456235139L)) {
                    }
                }
            } else {
                pair = new Pair(false, "PriorityAppNotInstalledForClientDedup");
                sbA0k.append("NotInstalled");
            }
        }
        Object obj2 = pair.second;
        C24750yX.A0B(obj2);
        A02(num, (String) obj2, str, str2, z);
        if (!z) {
            return pair;
        }
        obj = pair.first;
        string = sbA0k.toString();
        return new Pair(obj, string);
    }

    public static final Pair A01(FbUserSession fbUserSession, GSV gsv, Integer num, String str, String str2, int i, boolean z, boolean z2) {
        String str3;
        C24750yX.A0G(fbUserSession, 6);
        if (!z2) {
            if (!z) {
                str3 = "NotEligibleForClientDedup";
            } else if (!((GAO) C273418w.A0D(gsv.A01)).A00(fbUserSession)) {
                str3 = "NotEligibleForClientDedupAsRoutingEnabledTimeIsNotReached";
            } else if (i == -1) {
                str3 = "NotEligibleForClientDedupAsAppSelectorValueIsIncorrect";
            }
            A02(num, str3, str, str2, false);
            return new Pair(false, str3);
        }
        return A00(fbUserSession, gsv, num, str, str2, i, z2, false);
    }

    public static final void A02(Integer num, String str, String str2, String str3, boolean z) {
        String str4;
        C94424bR c94424bR = (C94424bR) AbstractC272018e.A05(82985);
        int iHashCode = str.hashCode();
        String strA00 = AbstractC76793hO.A00(643);
        switch (iHashCode) {
            case -1959382503:
                str4 = "PriorityAppHasUnsupportedAppVersionForClientDedup";
                break;
            case -1921852268:
                str4 = "NotEligibleForClientDedup";
                break;
            case -1078694684:
                str4 = "NotEligibleForClientDedupAsAppSelectorValueIsIncorrect";
                break;
            case -938229330:
                str4 = "PriorityAppNotInstalledForClientDedup";
                break;
            case 22754904:
                str4 = "PriorityAppHasDifferentUserLoggedInForClientDedup";
                break;
            case 614303317:
                str4 = "CurrentAppIsPriorityAppForClientDedup";
                break;
            case 1416565844:
                str4 = "PriorityAppNotPushableForClientDedup";
                break;
            case 1883371110:
                str4 = "CurrentAppIsNotPriorityAppForClientDedup";
                break;
            default:
                return;
        }
        if (str.equals(str4)) {
            if (!z) {
                strA00 = "open_message";
            }
            c94424bR.A02(C5JR.A01(num), strA00, str2, str3, str4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006e A[Catch: DeadObjectException | IllegalArgumentException | SecurityException -> 0x0089, all -> 0x0096, TryCatch #1 {DeadObjectException | IllegalArgumentException | SecurityException -> 0x0089, blocks: (B:65:0x005f, B:67:0x006e, B:69:0x0074, B:71:0x007a, B:73:0x0082), top: B:86:0x005f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x008d A[PHI: r9
      0x008d: PHI (r9v3 android.database.Cursor) = 
      (r9v1 android.database.Cursor)
      (r9v5 android.database.Cursor)
      (r9v5 android.database.Cursor)
      (r9v5 android.database.Cursor)
     binds: [B:77:0x008a, B:66:0x006c, B:68:0x0072, B:70:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(Context context, String str, String str2) {
        Uri uri;
        long j;
        String str3;
        Cursor cursorA01;
        switch (str2.hashCode()) {
            case -1599727917:
                if (str2.equals("MESSENGER_ANDROID_NATIVE")) {
                    uri = AbstractC105644xk.A03;
                    j = 256002347743983L;
                    str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    cursorA01 = null;
                    try {
                        try {
                            cursorA01 = C09J.A01(context.getContentResolver(), uri, AbstractC10760Rg.A0t("UserId = ", str, " AND AppId = ", j), null, null, null, -674763386);
                        } catch (DeadObjectException | IllegalArgumentException | SecurityException e) {
                            C18960nH.A0Q("MessagePushDedupUtil", e, "Error in getting mute status");
                        }
                        if (cursorA01 != null || !cursorA01.moveToFirst() || cursorA01.isAfterLast()) {
                            if (cursorA01 != null) {
                            }
                            return !str3.equals(AbstractC93724aA.A00(801));
                        }
                        int columnIndex = cursorA01.getColumnIndex("MuteStatus");
                        if (columnIndex >= 0) {
                            String string = cursorA01.getString(columnIndex);
                            if (string != null) {
                                str3 = string;
                            }
                        }
                        cursorA01.close();
                        return !str3.equals(AbstractC93724aA.A00(801));
                    } catch (Throwable th) {
                        if (cursorA01 != null) {
                            cursorA01.close();
                        }
                        throw th;
                    }
                }
                str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                return !str3.equals(AbstractC93724aA.A00(801));
            case -888336056:
                if (str2.equals("FACEBOOK_ANDROID_NATIVE_RELEASE")) {
                    uri = AbstractC105644xk.A02;
                    j = 350685531728L;
                    str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    cursorA01 = null;
                    cursorA01 = C09J.A01(context.getContentResolver(), uri, AbstractC10760Rg.A0t("UserId = ", str, " AND AppId = ", j), null, null, null, -674763386);
                    if (cursorA01 != null) {
                        if (cursorA01 != null) {
                        }
                        break;
                    }
                    return !str3.equals(AbstractC93724aA.A00(801));
                }
                str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                return !str3.equals(AbstractC93724aA.A00(801));
            case 270864764:
                if (str2.equals("FBLITE_ANDROID_NATIVE")) {
                    uri = AbstractC105644xk.A00;
                    j = 275254692598279L;
                    str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    cursorA01 = null;
                    cursorA01 = C09J.A01(context.getContentResolver(), uri, AbstractC10760Rg.A0t("UserId = ", str, " AND AppId = ", j), null, null, null, -674763386);
                    if (cursorA01 != null) {
                    }
                    return !str3.equals(AbstractC93724aA.A00(801));
                }
                str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                return !str3.equals(AbstractC93724aA.A00(801));
            case 1823006676:
                if (str2.equals("FACEBOOK_ANDROID_NATIVE_DEBUG")) {
                    uri = AbstractC105644xk.A01;
                    j = 350685531728L;
                    str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    cursorA01 = null;
                    cursorA01 = C09J.A01(context.getContentResolver(), uri, AbstractC10760Rg.A0t("UserId = ", str, " AND AppId = ", j), null, null, null, -674763386);
                    if (cursorA01 != null) {
                    }
                    return !str3.equals(AbstractC93724aA.A00(801));
                }
                str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                return !str3.equals(AbstractC93724aA.A00(801));
            default:
                str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                return !str3.equals(AbstractC93724aA.A00(801));
        }
    }
}
