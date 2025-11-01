package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.activitycleaner.ActivityStackManager;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.oxygen.preloads.integration.install.fb4a.silverstone.SilverstoneInstallActivity;
import com.facebook.proxygen.TraceFieldType;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.NOn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48735NOn {
    public static final C48735NOn A00 = new C48735NOn();

    public static final Intent A00(String str, String str2, String str3, String str4, String str5) {
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = uriA04.buildUpon();
        String queryParameter = uriA04.getQueryParameter("referrer");
        if (queryParameter == null || queryParameter.length() == 0) {
            builderBuildUpon.appendQueryParameter("referrer", AbstractC10760Rg.A13("utm_source=", str2, "&utm_campaign=", str3, "&utm_medium=", str4));
        }
        String queryParameter2 = uriA04.getQueryParameter("xmt");
        if (queryParameter2 == null || queryParameter2.length() == 0) {
            builderBuildUpon.appendQueryParameter("xmt", null);
        }
        Uri uriBuild = builderBuildUpon.build();
        if (uriBuild != null) {
            return AbstractC93734aB.A0C().setData(uriBuild).setFlags(268435456).setPackage(str5);
        }
        return null;
    }

    public static final Integer A01(Integer num) {
        int i;
        if (num != null) {
            for (Integer num2 : C0RG.A00(4)) {
                switch (num2.intValue()) {
                    case 1:
                        i = 1;
                        break;
                    case 2:
                        i = 2;
                        break;
                    case 3:
                        i = 3;
                        break;
                    default:
                        i = 0;
                        break;
                }
                if (i == num.intValue()) {
                    return num2;
                }
            }
        }
        return C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021 A[PHI: r1
      0x0021: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v30 java.lang.String) binds: [B:3:0x0017, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(Context context, MI8 mi8, Integer num, String str, String str2, String str3, String str4, int i) throws PackageManager.NameNotFoundException {
        boolean zA03;
        String str5;
        Integer numA0e;
        boolean zBooleanValue;
        PackageInfo packageInfo;
        List<String> pathSegments;
        PackageManager packageManager = context.getPackageManager();
        C24750yX.A0C(packageManager);
        String strA00 = AnonymousClass000.A00(19);
        String str6 = strA00;
        if (!C0Nt.A05(packageManager, strA00, true)) {
            strA00 = "com.facebook.stella";
            zA03 = C0Nt.A05(packageManager, "com.facebook.stella", true) ? C0Nt.A03(context, strA00, i) : false;
        }
        C56332fO c56332fOA01 = C56332fO.A01((InterfaceC12540aG) C272118f.A01(16518));
        if (C0JZ.A00(c56332fOA01)) {
            c56332fOA01.A0C(TraceFieldType.AdhocEventName, "msgr_deeplink_click");
            c56332fOA01.A0A("is_meta_ai_app_installed", Boolean.valueOf(zA03));
            c56332fOA01.A08(mi8.interactionSource, "interaction_source");
            c56332fOA01.A08(mi8.surface, "surface");
            c56332fOA01.Beo();
        }
        Boolean boolValueOf = Boolean.valueOf(zA03);
        C271818c c271818cA00 = C271818c.A00(16518);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (C24750yX.areEqual(str2, "post_reshare_fb_story") && C24750yX.areEqual(str3, "tooltip")) {
            String str7 = null;
            try {
                Uri uriA04 = C0C4.A04(str4);
                if (uriA04 != null && (pathSegments = uriA04.getPathSegments()) != null && pathSegments.size() >= 3 && C24750yX.areEqual(pathSegments.get(1), "post")) {
                    str7 = (String) AbstractC12100Xa.A0a(pathSegments, 2);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            try {
                C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) c271818cA00.get(), "concord_fb_user_click_event");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "meta_ai_story_tooltip_click");
                    c62112rgA0A.A7f("event_type", "story");
                    c62112rgA0A.A7f(AbstractC50862Ofx.A00(15), "fb_story_reshare");
                    c62112rgA0A.A7f("crosspost_source", "C50");
                    c62112rgA0A.A0E("is_c50_available");
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    } else {
                        PackageManager packageManager2 = context.getPackageManager();
                        String str8 = null;
                        if (packageManager2 != null) {
                            try {
                                packageInfo = packageManager2.getPackageInfo("com.facebook.stella", 0);
                            } catch (PackageManager.NameNotFoundException unused2) {
                            }
                            if (packageInfo != null) {
                                str8 = packageInfo.versionName;
                                if (str8 != null && (str5 = (String) AbstractC12100Xa.A0a(AbstractC18130li.A0N(str8, new String[]{"."}, 0), 0)) != null && (numA0e = AbstractC18180ln.A0e(str5)) != null) {
                                    int iIntValue = numA0e.intValue();
                                    zBooleanValue = true;
                                    if (iIntValue < 223) {
                                    }
                                }
                            }
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = false;
                        }
                    }
                    c62112rgA0A.A5N("is_c50_installed", Boolean.valueOf(zBooleanValue));
                    if (str7 != null) {
                        c62112rgA0A.A7f("source_post_id", str7);
                    }
                    c62112rgA0A.Beo();
                }
            } catch (Exception unused3) {
            }
        }
        PackageManager packageManager3 = context.getPackageManager();
        C24750yX.A0C(packageManager3);
        if (!C0Nt.A05(packageManager3, str6, true)) {
            str6 = "com.facebook.stella";
            if (!C0Nt.A05(packageManager3, "com.facebook.stella", true)) {
                str6 = null;
            }
        }
        Intent intentA00 = null;
        if (str6 != null) {
            try {
                intentA00 = A00(str4, str, str2, str3, str6);
            } catch (Exception unused4) {
            }
        }
        if (zA03 && intentA00 != null) {
            ((C10E) AbstractC22359AkK.A0q().A04.get()).A0B(context, intentA00);
            return;
        }
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (num == null) {
            num = A01(Integer.valueOf(C18N.A08(C1CO.A03(), 72624967807928044L)));
        }
        int iIntValue2 = num.intValue();
        if (iIntValue2 == 3) {
            C25799CDl c25799CDl = new C25799CDl(8);
            EAN ean = C28564Dcs.A0A;
            C24750yX.A0G(ean, 2);
            if (new C28564Dcs(context, c25799CDl, new C28303DTx(), ean).A02 == C0RG.A01 && C18N.A1X(C1CO.A03(), 2378186502044657646L)) {
                if (C18N.A1X(C1CO.A03(), 72343492831160303L)) {
                    Activity activityA00 = ((ActivityStackManager) C272118f.A01(16698)).A00();
                    if (activityA00 != null && (activityA00 instanceof FragmentActivity)) {
                        C24750yX.A0G(fbUserSessionA02, 0);
                        C25799CDl c25799CDl2 = new C25799CDl(8);
                        J92 j92 = new J92();
                        j92.A00 = c25799CDl2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C49959O5w c49959O5w = new C49959O5w(mi8);
                        C39665Ist c39665Ist = new C39665Ist(fbUserSessionA02, C0RG.A00, 16);
                        c39665Ist.A00 = fbUserSessionA02;
                        c39665Ist.A01 = j92;
                        c39665Ist.A02 = c49959O5w;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC41147Jcw.A01(activityA00, (FragmentActivity) activityA00, null, new C49958O5v(activityA00, mi8, str4, str, str2, str3), c39665Ist, AbstractC36434HSp.A00(76), true);
                        return;
                    }
                } else {
                    C34415GQg c34415GQg = new C34415GQg(str, str3, str2, null, null, null, null, null);
                    Intent intentA0E = C18N.A0E(context, SilverstoneInstallActivity.class);
                    intentA0E.addFlags(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
                    intentA0E.addFlags(65536);
                    intentA0E.putExtra("utm", c34415GQg.A02());
                    if (AbstractC10200Or.A08(context, intentA0E)) {
                        return;
                    }
                }
            }
        } else if (iIntValue2 != 2) {
            if (iIntValue2 != 1 && iIntValue2 != 0) {
                throw C18N.A16();
            }
            A03(mi8, str, str2, str3, true);
            return;
        }
        A03(mi8, str, str2, str3, false);
    }

    public static final void A03(MI8 mi8, String str, String str2, String str3, boolean z) {
        C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
        Activity activityA00 = ((ActivityStackManager) C272118f.A01(16698)).A00();
        if (activityA00 != null) {
            AbstractC47380MhB.A00(mi8);
            if (z) {
                c111455Kn.A07(activityA00, "com.facebook.stella", str, str2, str3);
            } else {
                C111455Kn.A03(activityA00, c111455Kn, "com.facebook.stella", str, str2, str3, 1231245);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r3 r4 r5 r6
      0x0032: PHI (r3v4 java.lang.Integer) = (r3v0 java.lang.Integer), (r3v5 java.lang.Integer) binds: [B:44:0x00ae, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:44:0x00ae, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r5v5 java.lang.String) = (r5v1 java.lang.String), (r5v6 java.lang.String) binds: [B:44:0x00ae, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r6v5 java.lang.String) = (r6v1 java.lang.String), (r6v6 java.lang.String) binds: [B:44:0x00ae, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036 A[PHI: r3 r4 r5 r6 r7
      0x0036: PHI (r3v1 java.lang.Integer) = (r3v4 java.lang.Integer), (r3v5 java.lang.Integer) binds: [B:12:0x0034, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r4v2 java.lang.String) = (r4v5 java.lang.String), (r4v6 java.lang.String) binds: [B:12:0x0034, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r5v2 java.lang.String) = (r5v5 java.lang.String), (r5v6 java.lang.String) binds: [B:12:0x0034, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r6v2 java.lang.String) = (r6v5 java.lang.String), (r6v6 java.lang.String) binds: [B:12:0x0034, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r7v0 java.lang.String) = (r7v3 java.lang.String), (r7v4 java.lang.String) binds: [B:12:0x0034, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a A[PHI: r3 r4 r5 r6 r7
      0x009a: PHI (r3v3 java.lang.Integer) = (r3v1 java.lang.Integer), (r3v1 java.lang.Integer), (r3v4 java.lang.Integer) binds: [B:14:0x003c, B:16:0x0042, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r4v4 java.lang.String) = (r4v2 java.lang.String), (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:14:0x003c, B:16:0x0042, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v2 java.lang.String), (r5v5 java.lang.String) binds: [B:14:0x003c, B:16:0x0042, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r6v4 java.lang.String) = (r6v2 java.lang.String), (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:14:0x003c, B:16:0x0042, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:14:0x003c, B:16:0x0042, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(Context context, Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        Integer numA0e;
        int iIntValue;
        MI8 mi8;
        Integer numA0e2;
        Integer numA01 = null;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("utm_source");
            queryParameter2 = uri.getQueryParameter("utm_campaign");
            queryParameter3 = uri.getQueryParameter("utm_medium");
            String queryParameter5 = uri.getQueryParameter("override_post_tap_variant");
            if (queryParameter5 != null && (numA0e2 = AbstractC18180ln.A0e(queryParameter5)) != null) {
                numA01 = A01(numA0e2);
            }
            queryParameter4 = uri.getQueryParameter("link_to_open");
            if (queryParameter4 != null) {
                queryParameter4 = "";
                if (uri != null) {
                    String queryParameter6 = uri.getQueryParameter("min_major_app_version");
                    if (queryParameter6 == null || (numA0e = AbstractC18180ln.A0e(queryParameter6)) == null) {
                        C1BN.A0A();
                        iIntValue = C18N.A08(C1CO.A03(), 72624967807993581L);
                    } else {
                        iIntValue = numA0e.intValue();
                    }
                }
            }
            if (queryParameter2 == null) {
                switch (queryParameter2.hashCode()) {
                    case -1903118928:
                        if (!queryParameter2.equals("fb_bookmark_richtile")) {
                            mi8 = MI8.A0H;
                            break;
                        } else {
                            mi8 = MI8.A02;
                            break;
                        }
                    case -1812187905:
                        if (queryParameter2.equals("fb_x_c50_connection_joined")) {
                            mi8 = MI8.A04;
                            break;
                        }
                        break;
                    case -106468667:
                        if (queryParameter2.equals("fb_bookmark_qp")) {
                            mi8 = MI8.A03;
                            break;
                        }
                        break;
                    case 97729916:
                        if (queryParameter2.equals("fb_msgr_message")) {
                            mi8 = MI8.A08;
                            break;
                        }
                        break;
                    case 139628792:
                        if (queryParameter2.equals("concord_rifu_qp_retention")) {
                            mi8 = MI8.A06;
                            break;
                        }
                        break;
                    case 1001677465:
                        if (queryParameter2.equals("concord_rifu_qp")) {
                            mi8 = MI8.A05;
                            break;
                        }
                        break;
                }
            }
            A02(context, mi8, numA01, queryParameter, queryParameter2, queryParameter3, queryParameter4, iIntValue);
        }
        queryParameter = null;
        queryParameter2 = null;
        queryParameter3 = null;
        if (uri != null) {
            queryParameter4 = uri.getQueryParameter("link_to_open");
            if (queryParameter4 != null) {
            }
        }
        if (queryParameter2 == null) {
        }
        A02(context, mi8, numA01, queryParameter, queryParameter2, queryParameter3, queryParameter4, iIntValue);
    }
}
