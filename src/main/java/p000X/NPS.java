package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Charsets;
import com.google.common.p123io.Files;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NPS {
    public final C0M4 A02 = AbstractC44811L6q.A0E();
    public final C0M4 A01 = C271818c.A00(67319);
    public final C0M4 A00 = AbstractC93744aC.A0G();

    public static Intent A00(Context context, Uri uri) {
        Uri uriA00 = C7b6.A00(uri.getQueryParameter("target_url"));
        AbstractC44812L6r.A1F(context);
        Intent intentA03 = null;
        if (uriA00 != null && !C18N.A1X(C1CO.A08(), 36325776828095230L) && C18N.A1X(C1CO.A03(), 72342389024367340L) && AbstractC156067Ts.A00(uriA00)) {
            intentA03 = ((HQV) C272118f.A01(101306)).Au1(context, uriA00.toString());
        }
        if (intentA03 == null) {
            NativeThirdPartyUriHelper$FbrpcIntent nativeThirdPartyUriHelper$FbrpcIntentA03 = A03(context, uriA00, uri);
            if (nativeThirdPartyUriHelper$FbrpcIntentA03 != null) {
                return nativeThirdPartyUriHelper$FbrpcIntentA03;
            }
            int i = 0;
            do {
                Uri uriA002 = C7b6.A00(uri.getQueryParameter(AbstractC10760Rg.A0V("fallback_url", i)));
                i++;
                if (uriA002 == null) {
                    return null;
                }
                intentA03 = A03(context, uriA002, uri);
            } while (intentA03 == null);
        }
        return intentA03;
    }

    public static Intent A01(Context context, Uri uri) {
        Intent intentA00;
        if (A06(uri) && (intentA00 = A00(context, uri)) != null) {
            return intentA00;
        }
        Intent intentA0C = AbstractC93734aB.A0C();
        intentA0C.setData(uri);
        return intentA0C;
    }

    public static Uri A02(Uri uri) {
        String queryParameter;
        if (!A06(uri) || (queryParameter = uri.getQueryParameter("target_url")) == null) {
            return null;
        }
        return AbstractC93734aB.A0H(queryParameter);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static NativeThirdPartyUriHelper$FbrpcIntent A03(Context context, Uri uri, Uri uri2) {
        PackageManager packageManager;
        NativeThirdPartyUriHelper$FbrpcIntent nativeThirdPartyUriHelper$FbrpcIntentA00;
        if (uri != null && (packageManager = context.getPackageManager()) != null) {
            if (C18N.A1X(C1CO.A08(), 36325776828095230L) && AbstractC156067Ts.A00(uri)) {
                Intent intentAu1 = ((HQV) C272118f.A01(101306)).Au1(context, uri.toString());
                if (intentAu1 != null) {
                    nativeThirdPartyUriHelper$FbrpcIntentA00 = new NativeThirdPartyUriHelper$FbrpcIntent(intentAu1);
                }
                nativeThirdPartyUriHelper$FbrpcIntentA00.A00 = uri2;
                if (packageManager.resolveActivity(nativeThirdPartyUriHelper$FbrpcIntentA00, 65536) != null) {
                }
            } else {
                nativeThirdPartyUriHelper$FbrpcIntentA00 = NativeThirdPartyUriHelper$FbrpcIntent.A00(uri, "android.intent.action.VIEW");
                nativeThirdPartyUriHelper$FbrpcIntentA00.A00 = uri2;
                if (packageManager.resolveActivity(nativeThirdPartyUriHelper$FbrpcIntentA00, 65536) != null) {
                    nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra(AbstractC76793hO.A00(22), "web");
                    nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("ref", uri2.getQueryParameter("ref"));
                    String queryParameter = uri2.getQueryParameter("app_id");
                    if (queryParameter != null) {
                        try {
                            nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("app_id", Long.parseLong(queryParameter));
                            return nativeThirdPartyUriHelper$FbrpcIntentA00;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return nativeThirdPartyUriHelper$FbrpcIntentA00;
                }
            }
        }
        return null;
    }

    public static Integer A04(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            for (Integer num : C0RG.A00(4)) {
                switch (num.intValue()) {
                    case 1:
                        str2 = "web_always";
                        break;
                    case 2:
                        str2 = "app_fallback_web";
                        break;
                    case 3:
                        str2 = "app_fallback_install";
                        break;
                    default:
                        str2 = "";
                        break;
                }
                if (str2.equals(str)) {
                    return num;
                }
            }
        }
        return C0RG.A00;
    }

    public static boolean A05(Uri uri) {
        if (!uri.isHierarchical()) {
            return false;
        }
        Integer numA04 = A04(uri.getQueryParameter("tap_behavior"));
        return numA04.equals(C0RG.A01) || numA04.equals(C0RG.A0C);
    }

    public static boolean A06(Uri uri) {
        String string;
        return (uri == null || (string = uri.toString()) == null || !string.startsWith(ECE.A00(516))) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06d4 A[PHI: r23
      0x06d4: PHI (r23v1 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent) = 
      (r23v0 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
      (r23v2 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
      (r23v3 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
      (r23v0 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
      (r23v0 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
      (r23v0 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
      (r23v0 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
      (r23v0 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
     binds: [B:217:0x04a4, B:308:0x06c2, B:310:0x06c8, B:313:0x06d2, B:319:0x06dd, B:321:0x06e5, B:300:0x06ab, B:390:0x06d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06db A[PHI: r4 r8
      0x06db: PHI (r4v27 android.content.pm.ResolveInfo) = (r4v26 android.content.pm.ResolveInfo), (r4v25 android.content.pm.ResolveInfo) binds: [B:313:0x06d2, B:299:0x06a9] A[DONT_GENERATE, DONT_INLINE]
      0x06db: PHI (r8v9 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent) = 
      (r8v8 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
      (r8v7 com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent)
     binds: [B:313:0x06d2, B:299:0x06a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x07a2 A[EXC_TOP_SPLITTER, PHI: r2
      0x07a2: PHI (r2v10 java.lang.String) = (r2v9 java.lang.String), (r2v11 java.lang.String) binds: [B:359:0x078c, B:364:0x079a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x080a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x07f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0306 A[EDGE_INSN: B:463:0x0306->B:142:0x0306 BREAK  A[LOOP:4: B:140:0x02fa->B:150:0x0321], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r6v11, types: [android.content.Intent, com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent] */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.content.Intent, com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent] */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18, types: [android.content.Intent, com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent] */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.content.Intent] */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent A07(Context context, Uri uri) {
        boolean z;
        boolean z2;
        boolean z3;
        ?? A00;
        boolean z4;
        Uri uriA00;
        String queryParameter;
        String str;
        NativeThirdPartyUriHelper$FbrpcIntent nativeThirdPartyUriHelper$FbrpcIntentA00;
        String scheme;
        Intent intentAu1;
        boolean z5;
        String queryParameter2;
        ArrayList arrayListA0t;
        int i;
        String queryParameter3;
        PackageInfo packageInfo;
        Class<C48450N5p> cls;
        StringBuilder sbA0k;
        String str2;
        String string;
        Intent launchIntentForPackage;
        AbstractC38141kx abstractC38141kx;
        PackageManager packageManager;
        Uri uriA002;
        StringBuilder sbA0k2;
        String schemeSpecificPart;
        ArrayList arrayListA0u = null;
        String string2 = uri.toString();
        AbstractC93744aC.A17(context);
        Uri uriA02 = C0C4.A02(new C83953vD(C18N.A0I(this.A00), "SecureUriParser"), string2);
        NativeThirdPartyUriHelper$FbrpcIntent nativeThirdPartyUriHelper$FbrpcIntent = null;
        if (uriA02 == null || !A06(uriA02)) {
            return null;
        }
        AbstractC44810L6p.A1K(AbstractC93764aE.A0K(), 36314597028012615L);
        boolean zA02 = C7b6.A02(uriA02, "direct_deeplink");
        boolean zA022 = C7b6.A02(uriA02, "direct_install");
        Integer numA04 = A04(uriA02.getQueryParameter("tap_behavior"));
        C35291fi c35291fiA09 = AbstractC44810L6p.A09(this.A02);
        String queryParameter4 = uriA02.getQueryParameter("appsite_data");
        if (TextUtils.isEmpty(queryParameter4)) {
            z = false;
        } else {
            try {
                JSONArray jSONArray = C18N.A18(queryParameter4).getJSONArray("android");
                arrayListA0u = AnonymousClass001.A0u(jSONArray.length());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayListA0u.add(NLU.A00(jSONArray.getJSONObject(i2)));
                }
                z = true;
            } catch (Exception e) {
                C18960nH.A05(AbstractC48449N5o.class, AbstractC93724aA.A00(658), e);
            }
        }
        if (z) {
            Iterator it = arrayListA0u.iterator();
            while (it.hasNext()) {
                NLU nlu = (NLU) it.next();
                boolean zA00 = AbstractC14510di.A00(AbstractC48449N5o.A00(nlu.A02));
                boolean zA002 = AbstractC14510di.A00(AbstractC48449N5o.A00(nlu.A05));
                boolean zA003 = AbstractC14510di.A00(AbstractC48449N5o.A00(nlu.A03));
                boolean zA023 = AbstractC17990lQ.A02(C7b6.A00(nlu.A02));
                boolean zA024 = AbstractC17990lQ.A02(C7b6.A00(nlu.A05));
                boolean zA025 = AbstractC17990lQ.A02(C7b6.A00(nlu.A03));
                if (zA00 || zA002 || zA003) {
                    if (!zA023 && !zA025 && !zA024) {
                        AbstractC48449N5o.A01(c35291fiA09, nlu);
                    }
                    if (zA00 && !zA023) {
                        nlu.A02 = null;
                    }
                    if (zA002 && !zA024) {
                        nlu.A05 = null;
                    }
                    if (zA003 && !zA025) {
                        nlu.A03 = null;
                    }
                }
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (zA02) {
            z3 = true;
        } else {
            z3 = false;
            if (1 - numA04.intValue() != 0) {
            }
        }
        C48630NDe c48630NDeA00 = C48630NDe.A00(uriA02);
        String queryParameter5 = uriA02.getQueryParameter("extra_applink_key");
        if (queryParameter5 == null) {
            queryParameter5 = "applink_data";
        }
        String str3 = c48630NDeA00.A02;
        String str4 = str3;
        String str5 = c48630NDeA00.A05;
        ?? packageManager2 = context.getPackageManager();
        if (packageManager2 == 0) {
            A00 = 0;
        } else if (!z2 || arrayListA0u == null || arrayListA0u.isEmpty()) {
            queryParameter2 = uriA02.getQueryParameter("package_name");
            String queryParameter6 = uriA02.getQueryParameter(AbstractC93724aA.A00(32));
            arrayListA0t = AnonymousClass001.A0t();
            i = 0;
            while (true) {
                queryParameter3 = uriA02.getQueryParameter(AbstractC10760Rg.A0V("key_hash", i));
                if (queryParameter3 != null) {
                    break;
                }
                int iIndexOf = queryParameter3.indexOf(61);
                if (iIndexOf >= 0) {
                    queryParameter3 = queryParameter3.substring(0, iIndexOf);
                }
                arrayListA0t.add(queryParameter3);
                i++;
            }
            if (TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter6)) {
                try {
                    launchIntentForPackage = packageManager2.getLaunchIntentForPackage(queryParameter2);
                } catch (Exception unused) {
                }
                if (launchIntentForPackage != null) {
                    A00 = new NativeThirdPartyUriHelper$FbrpcIntent(launchIntentForPackage);
                    A00.A00 = uriA02;
                    if (context.getApplicationInfo().targetSdkVersion < 30 && !arrayListA0t.isEmpty()) {
                        if (C48450N5p.A00(packageManager2.getPackageInfo(queryParameter2, 64), arrayListA0t)) {
                        }
                    }
                    A00.putExtra("access_token", c48630NDeA00.A01);
                    A00.putExtra("expires_in", c48630NDeA00.A03);
                    A00.putExtra(AbstractC76793hO.A00(22), "native");
                    A00.putExtra("unit_type", "app_launch");
                    A00.putExtra("ref", c48630NDeA00.A04);
                    abstractC38141kx = c48630NDeA00.A00;
                    if (abstractC38141kx != null) {
                    }
                    if (str3 != null) {
                    }
                }
            } else {
                if (arrayListA0t.size() != 0) {
                    cls = C48450N5p.class;
                    string = "Native application url did not specify Android key hash.";
                } else if (TextUtils.isEmpty(queryParameter2) != TextUtils.isEmpty(queryParameter6)) {
                    cls = C48450N5p.class;
                    string = "Native application url specified a class_name, but no package_name. Neither or bothmust be specified in the legacy case.";
                } else {
                    if (str3 == null) {
                        str4 = "";
                    }
                    A00 = NativeThirdPartyUriHelper$FbrpcIntent.A00(C7b6.A00(str5), AbstractC10760Rg.A0Z("com.facebook.application.", str4));
                    A00.A00 = uriA02;
                    A00.addFlags(268435456);
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        AbstractC44811L6q.A0u(A00, queryParameter2, queryParameter6);
                    }
                    String queryParameter7 = uriA02.getQueryParameter("app_name");
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        A00.putExtra("extra_app_name", queryParameter7);
                    }
                    ResolveInfo resolveInfoResolveActivity = packageManager2.resolveActivity(A00, 65536);
                    if (resolveInfoResolveActivity != null) {
                        if (TextUtils.isEmpty(queryParameter2)) {
                            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                            if (activityInfo == null) {
                                cls = C48450N5p.class;
                                string = "Native application url referenced ResolveInfo that has null activityInfo.";
                            } else {
                                queryParameter2 = ((PackageItemInfo) activityInfo).packageName;
                                if (queryParameter2 == null) {
                                    cls = C48450N5p.class;
                                    string = "Native application url referenced ActivityInfo that has null packageName.";
                                }
                            }
                        } else {
                            try {
                                packageInfo = packageManager2.getPackageInfo(queryParameter2, 64);
                            } catch (PackageManager.NameNotFoundException unused2) {
                                packageInfo = null;
                            }
                            if (packageInfo == null) {
                                cls = C48450N5p.class;
                                sbA0k = AnonymousClass001.A0k();
                                str2 = "Could not getPackageInfo for package: '";
                            } else {
                                if (!C48450N5p.A00(packageInfo, arrayListA0t)) {
                                    cls = C48450N5p.class;
                                    sbA0k = AnonymousClass001.A0k();
                                    str2 = "Could not verify signature for package: '";
                                }
                                A00.putExtra("access_token", c48630NDeA00.A01);
                                A00.putExtra("expires_in", c48630NDeA00.A03);
                                A00.putExtra(AbstractC76793hO.A00(22), "native");
                                A00.putExtra("unit_type", "app_launch");
                                A00.putExtra("ref", c48630NDeA00.A04);
                                abstractC38141kx = c48630NDeA00.A00;
                                if (abstractC38141kx != null) {
                                    try {
                                        A00.putExtra(queryParameter5, C7b6.A01(abstractC38141kx));
                                    } catch (Exception e2) {
                                        C18960nH.A05(C48450N5p.class, "Error writing applink data as json", e2);
                                    }
                                }
                                if (str3 != null) {
                                    try {
                                        A00.putExtra("app_id", Long.parseLong(str3));
                                    } catch (NumberFormatException unused3) {
                                        A00 = 0;
                                    }
                                }
                            }
                            AnonymousClass001.A1F(str2, queryParameter2, "'.", sbA0k);
                            string = sbA0k.toString();
                        }
                    }
                    A00 = 0;
                }
                C18960nH.A02(cls, string);
                A00 = 0;
            }
        } else {
            Iterator it2 = arrayListA0u.iterator();
            while (it2.hasNext()) {
                NLU nlu2 = (NLU) it2.next();
                if (!TextUtils.isEmpty(nlu2.A06)) {
                    String str6 = str3;
                    if (TextUtils.isEmpty(nlu2.A01)) {
                        String str7 = "android.intent.action.VIEW";
                        if (TextUtils.isEmpty(nlu2.A02)) {
                            uriA002 = C7b6.A00(str5);
                        } else {
                            uriA002 = C7b6.A00(nlu2.A02);
                            if (uriA002 != null) {
                                boolean zA1Q = AnonymousClass001.A1Q(uriA002, "telprompt");
                                String strA00 = ECE.A00(4);
                                if (zA1Q || AnonymousClass001.A1Q(uriA002, "tel")) {
                                    if (uriA002.getHost() != null) {
                                        sbA0k2 = AnonymousClass001.A0n("tel:");
                                        schemeSpecificPart = uriA002.getHost();
                                    } else if (uriA002.getSchemeSpecificPart() != null) {
                                        boolean zMatches = uriA002.getSchemeSpecificPart().matches("^(\\*|\\#)([0-9](\\*|\\#)?)*[0-9](\\#)$");
                                        sbA0k2 = AnonymousClass001.A0k();
                                        if (zMatches) {
                                            sbA0k2.append("tel:");
                                            schemeSpecificPart = uriA002.getEncodedSchemeSpecificPart();
                                        } else {
                                            sbA0k2.append("tel:");
                                            schemeSpecificPart = uriA002.getSchemeSpecificPart();
                                        }
                                    } else {
                                        uriA002 = null;
                                        str7 = strA00;
                                    }
                                    uriA002 = C7b6.A00(AnonymousClass001.A0e(schemeSpecificPart, sbA0k2));
                                    str7 = strA00;
                                } else if (str5 != null) {
                                    uriA002 = AbstractC22356AkH.A0A(uriA002.buildUpon(), "target_url", str5);
                                }
                            } else {
                                continue;
                            }
                        }
                        A00 = NativeThirdPartyUriHelper$FbrpcIntent.A00(uriA002, str7);
                    } else {
                        if (str3 == null) {
                            str6 = "";
                        }
                        NativeThirdPartyUriHelper$FbrpcIntent nativeThirdPartyUriHelper$FbrpcIntentA002 = NativeThirdPartyUriHelper$FbrpcIntent.A00(C7b6.A00(str5), AbstractC10760Rg.A0Z("com.facebook.application.", str6));
                        String str8 = nlu2.A06;
                        A00 = nativeThirdPartyUriHelper$FbrpcIntentA002;
                        if (str8 != null) {
                            AbstractC44811L6q.A0u(nativeThirdPartyUriHelper$FbrpcIntentA002, str8, nlu2.A01);
                            A00 = nativeThirdPartyUriHelper$FbrpcIntentA002;
                        }
                    }
                    A00.addFlags(268435456);
                    if (!TextUtils.isEmpty(nlu2.A00)) {
                        A00.putExtra("extra_app_name", nlu2.A00);
                    }
                    List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(A00, 65536);
                    if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                        A00.putExtra("is_app_link", nlu2.A04);
                        if (AnonymousClass001.A1W(ECE.A00(4), A00) || AnonymousClass001.A1W(AbstractC36434HSp.A00(265), A00)) {
                            break;
                        }
                        String str9 = nlu2.A06;
                        String queryParameter8 = uriA02.getQueryParameter("ff");
                        if (!TextUtils.isEmpty(queryParameter8)) {
                            try {
                                String strOptString = C18N.A18(queryParameter8).optString("package_override");
                                if (!TextUtils.isEmpty(strOptString) && (packageManager = context.getPackageManager()) != null && packageManager.getPackageInfo(strOptString, 0).versionCode >= C18N.A0B(C1CO.A08(), 36607243214397586L) && strOptString != null) {
                                    str9 = strOptString;
                                }
                            } catch (Exception e3) {
                                C18960nH.A05(C48450N5p.class, "Error parsing ffData", e3);
                            }
                        }
                        if (A00.getComponent() == null) {
                            Iterator<ResolveInfo> it3 = listQueryIntentActivities.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ActivityInfo activityInfo2 = it3.next().activityInfo;
                                if (activityInfo2 != null) {
                                    String str10 = ((PackageItemInfo) activityInfo2).packageName;
                                    if (str10.equals(str9)) {
                                        AbstractC44811L6q.A0u(A00, str10, ((PackageItemInfo) activityInfo2).name);
                                        break;
                                    }
                                }
                            }
                        }
                        if (A00.getComponent() != null) {
                            A00.A00 = uriA02;
                            List list = nlu2.A07;
                            if (list == null || list.isEmpty()) {
                                break;
                            }
                            try {
                                if (C48450N5p.A00(packageManager2.getPackageInfo(str9, 64), nlu2.A07)) {
                                    break;
                                }
                            } catch (PackageManager.NameNotFoundException unused4) {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            queryParameter2 = uriA02.getQueryParameter("package_name");
            String queryParameter62 = uriA02.getQueryParameter(AbstractC93724aA.A00(32));
            arrayListA0t = AnonymousClass001.A0t();
            i = 0;
            while (true) {
                queryParameter3 = uriA02.getQueryParameter(AbstractC10760Rg.A0V("key_hash", i));
                if (queryParameter3 != null) {
                }
                arrayListA0t.add(queryParameter3);
                i++;
            }
            if (TextUtils.isEmpty(queryParameter2)) {
                if (arrayListA0t.size() != 0) {
                }
                C18960nH.A02(cls, string);
                A00 = 0;
            }
        }
        Parcelable parcelable = A00;
        if (A00 == 0 || !z3) {
            if (!zA022) {
                switch (numA04.intValue()) {
                    case 1:
                    case 2:
                        z5 = false;
                        break;
                    default:
                        z5 = true;
                        break;
                }
                boolean z6 = z5;
                String str11 = null;
                Intent intent = null;
                String str12 = null;
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                PackageManager packageManager3 = context.getPackageManager();
                if (packageManager3 != null) {
                    String queryParameter9 = uriA02.getQueryParameter("app_id");
                    String queryParameter10 = uriA02.getQueryParameter("directinstall_data");
                    HQV hqv = (HQV) C272118f.A01(101306);
                    NativeThirdPartyUriHelper$FbrpcIntent nativeThirdPartyUriHelper$FbrpcIntent2 = null;
                    if (queryParameter10 == null || TextUtils.isEmpty(queryParameter10)) {
                        z4 = false;
                        uriA00 = C7b6.A00(uriA02.getQueryParameter("market_uri"));
                        String queryParameter11 = uriA02.getQueryParameter("ref");
                        queryParameter = uriA02.getQueryParameter("app_name");
                        if (uriA00 == null) {
                            str = null;
                        } else if (z2 && arrayListA0u != null) {
                            Iterator it4 = arrayListA0u.iterator();
                            while (it4.hasNext()) {
                                NLU nlu3 = (NLU) it4.next();
                                uriA00 = C7b6.A00(nlu3.A05);
                                if (uriA00 != null) {
                                    queryParameter = nlu3.A00;
                                    str = nlu3.A04;
                                }
                            }
                        }
                        String queryParameter12 = uriA00.getQueryParameter("id");
                        String str13 = AbstractC47497Mj6.A00;
                        try {
                            if (C24750yX.areEqual(uriA02.getQueryParameter("launch_instant_app"), AbstractC47497Mj6.A00)) {
                                uriA00 = AbstractC22356AkH.A0A(uriA00.buildUpon().appendQueryParameter("launch", "true"), "referrer", "Facebook");
                            }
                        } catch (UnsupportedOperationException unused5) {
                        }
                        nativeThirdPartyUriHelper$FbrpcIntentA00 = NativeThirdPartyUriHelper$FbrpcIntent.A00(uriA00, "android.intent.action.VIEW");
                        if (z4) {
                            String queryParameter13 = uriA02.getQueryParameter("directinstall_fallback_data");
                            if (queryParameter13 != null) {
                                try {
                                    JSONObject jSONObjectA18 = C18N.A18(queryParameter13);
                                    String queryParameter14 = uriA02.getQueryParameter("app_id");
                                    if (queryParameter14 == null) {
                                        queryParameter14 = ConstantsKt.CAMERA_ID_FRONT;
                                    }
                                    String strOptString2 = jSONObjectA18.optString("dso_id");
                                    String strOptString3 = jSONObjectA18.optString("store_id");
                                    String strA002 = AbstractC56223RyW.A00(3);
                                    String strOptString4 = (!jSONObjectA18.has(strA002) || jSONObjectA18.isNull(strA002)) ? null : jSONObjectA18.optString(strA002);
                                    C24750yX.A0J(strOptString2, strOptString3);
                                    NNP nnpA00 = ((C48230Mwg) AbstractC272018e.A05(101228)).A00(null, new C23951BSo(strOptString2, queryParameter14, "", AbstractC47253Mf0.A00(context), 6));
                                    if (strOptString4 != null) {
                                        NNP.A00(EnumC46654MKg.FALLBACK_BACKEND_ELIGIBILITY_FAILED, nnpA00, null, "FALLBACK_CTA_CLICK", strOptString4, null);
                                    } else {
                                        C46077Lpe c46077LpeA01 = NP6.A01(uriA02);
                                        NNP.A00(EnumC46654MKg.FALLBACK_DEVICE_ELIGIBILITY_FAILED, nnpA00, null, "FALLBACK_CTA_CLICK", null, (c46077LpeA01 == null || !c46077LpeA01.A04.equals("neon_android_store")) ? null : NP6.A02());
                                    }
                                } catch (JSONException e4) {
                                    C18O.A0D().softReport("DirectInstallUriHandler", "Exception during parsing directinstall_fallback_data from fbrpc url.", e4);
                                }
                            }
                        } else {
                            NP6.A03(context, nativeThirdPartyUriHelper$FbrpcIntentA00, queryParameter9, str11, str12);
                            nativeThirdPartyUriHelper$FbrpcIntentA00 = new NativeThirdPartyUriHelper$FbrpcIntent(intent);
                            nativeThirdPartyUriHelper$FbrpcIntentA00.setAction("android.intent.action.VIEW");
                        }
                        nativeThirdPartyUriHelper$FbrpcIntentA00.A00 = uriA02;
                        if (str != null) {
                            nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("is_app_link", str);
                        }
                        if (!TextUtils.isEmpty(queryParameter)) {
                            nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("extra_app_name", queryParameter);
                        }
                        if (packageManager3.resolveActivity(nativeThirdPartyUriHelper$FbrpcIntentA00, 65536) == null) {
                            C48630NDe c48630NDeA002 = C48630NDe.A00(uriA02);
                            try {
                                C37991kY c37991kYA00 = C37991kY.A00();
                                C2L6 c2l6A0H = c37991kYA00.A0H();
                                C2L6 c2l6A0H2 = c37991kYA00.A0H();
                                try {
                                    c2l6A0H.A0r(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, "2");
                                    c2l6A0H2.A0r("method", "applink");
                                    c2l6A0H.A0i(c2l6A0H2, "bridge_args");
                                    AbstractC38141kx abstractC38141kxA0H = c48630NDeA002.A00;
                                    if (abstractC38141kxA0H == null) {
                                        abstractC38141kxA0H = c37991kYA00.A0H();
                                    }
                                    c2l6A0H.A0i(abstractC38141kxA0H, "method_args");
                                    if (queryParameter12 != null) {
                                        String strA0T = c37991kYA00.A0T(c2l6A0H);
                                        JSONObject jSONObjectA15 = MNP.A00;
                                        if (jSONObjectA15 == null) {
                                            try {
                                                MNP.A00 = C18N.A18(Charsets.UTF_8.decode(ByteBuffer.wrap(new C101564oY(AnonymousClass001.A0F(context.getFilesDir(), "platform.installdata")).A03())).toString());
                                            } catch (IOException | JSONException unused6) {
                                            }
                                            jSONObjectA15 = MNP.A00;
                                            if (jSONObjectA15 == null) {
                                                jSONObjectA15 = AnonymousClass001.A15();
                                                MNP.A00 = jSONObjectA15;
                                            }
                                        }
                                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                        try {
                                            jSONObjectA152.put("com.facebook.platform.APPLINK_ARGS", strA0T);
                                            jSONObjectA152.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", System.currentTimeMillis());
                                            jSONObjectA15.put(queryParameter12, jSONObjectA152);
                                        } catch (JSONException unused7) {
                                        }
                                        JSONObject jSONObject = MNP.A00;
                                        if (jSONObject != null) {
                                            try {
                                                Files.A04(AnonymousClass001.A0F(context.getFilesDir(), "platform.installdata"), Charsets.UTF_8.encode(CharBuffer.wrap(jSONObject.toString().toCharArray())).array());
                                            } catch (IOException unused8) {
                                            }
                                        } else {
                                            AbstractC44811L6q.A1O("platform.installdata");
                                        }
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    C18960nH.A05(C47166MdW.class, "Error persisting install data", e);
                                    nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra(AbstractC76793hO.A00(22), "app_store");
                                    nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("ref", queryParameter11);
                                    nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("unit_type", "single_app_install");
                                    nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("package_name", queryParameter12);
                                    if (C7b6.A02(uriA02, "overlay_install")) {
                                        nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("callerId", "com.facebook.katana");
                                        nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("overlay", true);
                                        scheme = uriA00.getScheme();
                                        if (scheme != null) {
                                            nativeThirdPartyUriHelper$FbrpcIntentA00.setPackage("com.android.vending");
                                            String queryParameter15 = uriA02.getQueryParameter("market_package_name");
                                            String queryParameter16 = uriA02.getQueryParameter("market_class_name");
                                            String queryParameter17 = uriA02.getQueryParameter("market_class_fallback_name");
                                            if (C18N.A1X(interfaceC90164IoA08, 36316903425585035L)) {
                                            }
                                        } else {
                                            nativeThirdPartyUriHelper$FbrpcIntentA00.setPackage("com.android.vending");
                                            String queryParameter152 = uriA02.getQueryParameter("market_package_name");
                                            String queryParameter162 = uriA02.getQueryParameter("market_class_name");
                                            String queryParameter172 = uriA02.getQueryParameter("market_class_fallback_name");
                                            if (C18N.A1X(interfaceC90164IoA08, 36316903425585035L)) {
                                            }
                                        }
                                    }
                                    return A00;
                                }
                            } catch (Exception e6) {
                                e = e6;
                            }
                            nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra(AbstractC76793hO.A00(22), "app_store");
                            nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("ref", queryParameter11);
                            nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("unit_type", "single_app_install");
                            nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("package_name", queryParameter12);
                            if (!C7b6.A02(uriA02, "overlay_install") || C18N.A1X(interfaceC90164IoA08, 36314597027881542L)) {
                                nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("callerId", "com.facebook.katana");
                                nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("overlay", true);
                            } else {
                                nativeThirdPartyUriHelper$FbrpcIntentA00.addFlags(268435456);
                            }
                            scheme = uriA00.getScheme();
                            if ((scheme != null || !scheme.equals("amzn")) && C18N.A1X(interfaceC90164IoA08, 36314597027750469L)) {
                                nativeThirdPartyUriHelper$FbrpcIntentA00.setPackage("com.android.vending");
                            }
                            String queryParameter1522 = uriA02.getQueryParameter("market_package_name");
                            String queryParameter1622 = uriA02.getQueryParameter("market_class_name");
                            String queryParameter1722 = uriA02.getQueryParameter("market_class_fallback_name");
                            if (C18N.A1X(interfaceC90164IoA08, 36316903425585035L)) {
                                boolean z7 = queryParameter1722 != null;
                                if (!TextUtils.isEmpty(queryParameter1522) && !TextUtils.isEmpty(queryParameter1622) && !z4) {
                                    AbstractC44811L6q.A0u(nativeThirdPartyUriHelper$FbrpcIntentA00, queryParameter1522, queryParameter1622);
                                    nativeThirdPartyUriHelper$FbrpcIntent = nativeThirdPartyUriHelper$FbrpcIntentA00;
                                    if (queryParameter9 != null) {
                                        try {
                                            nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("app_id", Long.parseLong(queryParameter9));
                                        } catch (NumberFormatException unused9) {
                                            nativeThirdPartyUriHelper$FbrpcIntent = null;
                                        }
                                    }
                                    ResolveInfo resolveInfoResolveActivity2 = nativeThirdPartyUriHelper$FbrpcIntent != null ? packageManager3.resolveActivity(nativeThirdPartyUriHelper$FbrpcIntent, 65536) : null;
                                    if (z7) {
                                        if (resolveInfoResolveActivity2 == null) {
                                            if (queryParameter1722 != null) {
                                                AbstractC44811L6q.A0u(nativeThirdPartyUriHelper$FbrpcIntentA00, queryParameter1522, queryParameter1722);
                                                nativeThirdPartyUriHelper$FbrpcIntent = nativeThirdPartyUriHelper$FbrpcIntentA00;
                                                if (queryParameter9 != null) {
                                                    try {
                                                        nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("app_id", Long.parseLong(queryParameter9));
                                                    } catch (NumberFormatException unused10) {
                                                    }
                                                }
                                                resolveInfoResolveActivity2 = packageManager3.resolveActivity(nativeThirdPartyUriHelper$FbrpcIntentA00, 65536);
                                                if (resolveInfoResolveActivity2 == null) {
                                                }
                                            }
                                        }
                                    } else if (resolveInfoResolveActivity2 == null) {
                                        ActivityInfo activityInfo3 = resolveInfoResolveActivity2.activityInfo;
                                        if (activityInfo3 == null || !queryParameter1522.equals(((PackageItemInfo) activityInfo3).packageName)) {
                                        }
                                    }
                                } else if (queryParameter9 != null) {
                                    try {
                                        nativeThirdPartyUriHelper$FbrpcIntentA00.putExtra("app_id", Long.parseLong(queryParameter9));
                                        nativeThirdPartyUriHelper$FbrpcIntent2 = nativeThirdPartyUriHelper$FbrpcIntentA00;
                                    } catch (NumberFormatException unused11) {
                                        nativeThirdPartyUriHelper$FbrpcIntent2 = null;
                                    }
                                } else {
                                    nativeThirdPartyUriHelper$FbrpcIntent2 = nativeThirdPartyUriHelper$FbrpcIntentA00;
                                }
                                nativeThirdPartyUriHelper$FbrpcIntent = nativeThirdPartyUriHelper$FbrpcIntent2;
                            }
                        } else {
                            nativeThirdPartyUriHelper$FbrpcIntent = nativeThirdPartyUriHelper$FbrpcIntent2;
                        }
                    } else {
                        try {
                            JSONObject jSONObjectA182 = C18N.A18(queryParameter10);
                            String string3 = jSONObjectA182.getString("dso_id");
                            String string4 = jSONObjectA182.getString("store_id");
                            String strA003 = AbstractC47253Mf0.A00(context);
                            String strOptString5 = jSONObjectA182.optString("referrer");
                            if (!NP6.A05(context, uriA02, queryParameter9, string3, "", string4) && (intentAu1 = hqv.Au1(context, StringFormatUtil.formatStrLocaleSafe("fbinternal://directinstall/%s?dso_id=%s", queryParameter9, string3))) != null) {
                                intentAu1.putExtra("fbrpc_uri", uriA02.toString());
                                intentAu1.putExtra("tracking_token", "");
                                intentAu1.putExtra("referrer", strOptString5);
                                intentAu1.putExtra("oxygen_app_manager_id", strA003);
                                intentAu1.addFlags(536936448);
                                intent = intentAu1;
                                str11 = string3;
                                str12 = "";
                                z4 = true;
                            }
                        } catch (JSONException e7) {
                            C18O.A0D().softReport("DirectInstallUriHandler", "Exception during parsing direct install JSON.", e7);
                        }
                        uriA00 = C7b6.A00(uriA02.getQueryParameter("market_uri"));
                        String queryParameter112 = uriA02.getQueryParameter("ref");
                        queryParameter = uriA02.getQueryParameter("app_name");
                        if (uriA00 == null) {
                        }
                        String queryParameter122 = uriA00.getQueryParameter("id");
                        String str132 = AbstractC47497Mj6.A00;
                        if (C24750yX.areEqual(uriA02.getQueryParameter("launch_instant_app"), AbstractC47497Mj6.A00)) {
                        }
                        nativeThirdPartyUriHelper$FbrpcIntentA00 = NativeThirdPartyUriHelper$FbrpcIntent.A00(uriA00, "android.intent.action.VIEW");
                        if (z4) {
                        }
                        nativeThirdPartyUriHelper$FbrpcIntentA00.A00 = uriA02;
                        if (str != null) {
                        }
                        if (!TextUtils.isEmpty(queryParameter)) {
                        }
                        if (packageManager3.resolveActivity(nativeThirdPartyUriHelper$FbrpcIntentA00, 65536) == null) {
                        }
                    }
                }
                if (nativeThirdPartyUriHelper$FbrpcIntent != null && z6) {
                    return nativeThirdPartyUriHelper$FbrpcIntent;
                }
                A00 = A00(context, uriA02);
                if (A00 == 0) {
                    if (!z2 || arrayListA0u == null) {
                        A00 = 0;
                    } else {
                        Iterator it5 = arrayListA0u.iterator();
                        while (it5.hasNext()) {
                            Uri uriA003 = C7b6.A00(((NLU) it5.next()).A03);
                            if (uriA003 == null || (A00 = A03(context, uriA003, uriA02)) == 0) {
                            }
                        }
                        A00 = 0;
                    }
                }
                if (A00 != 0) {
                    A00.putExtra(AbstractC93724aA.A00(1143), true);
                    if (C7b6.A02(uriA02, "embed_app_intent")) {
                        if (parcelable != null) {
                            A00.putExtra("extra_app_intent", parcelable);
                            return A00;
                        }
                        if (nativeThirdPartyUriHelper$FbrpcIntent != null) {
                            A00.putExtra("extra_install_intent", nativeThirdPartyUriHelper$FbrpcIntent);
                            return A00;
                        }
                    }
                }
            }
        }
        return A00;
    }
}
