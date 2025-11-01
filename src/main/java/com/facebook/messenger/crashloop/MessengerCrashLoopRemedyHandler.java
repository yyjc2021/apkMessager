package com.facebook.messenger.crashloop;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import com.facebook.orca.R;
import com.facebook.sosource.bsod.BSODActivity;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11850Vz;
import p000X.AbstractC12100Xa;
import p000X.AbstractC19000nL;
import p000X.AnonymousClass001;
import p000X.AnonymousClass062;
import p000X.C03L;
import p000X.C09U;
import p000X.C0C4;
import p000X.C0F9;
import p000X.C0PM;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C24370xe;
import p000X.C24560y9;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class MessengerCrashLoopRemedyHandler extends C24370xe {
    public static final Uri A00;
    public static final String[] A01;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0193 A[Catch: IOException -> 0x01dc, IOException -> 0x01e3, all -> 0x01ed, TryCatch #1 {IOException -> 0x01e3, blocks: (B:15:0x006e, B:17:0x007e, B:20:0x008e, B:21:0x0094, B:23:0x009a, B:24:0x00a3, B:28:0x00c3, B:30:0x0100, B:31:0x010e, B:32:0x0117, B:34:0x011d, B:35:0x0121, B:37:0x012b, B:39:0x013c, B:40:0x0144, B:42:0x014a, B:44:0x0156, B:45:0x0160, B:47:0x016c, B:49:0x0176, B:51:0x0180, B:53:0x018a, B:55:0x0193, B:57:0x0199, B:58:0x01a1, B:60:0x01a5, B:62:0x01ad, B:63:0x01b0, B:65:0x01b8, B:66:0x01bb, B:68:0x01c3, B:69:0x01c6, B:71:0x01ce, B:72:0x01d1, B:74:0x01d9, B:56:0x0196, B:76:0x01dd, B:26:0x00b8, B:27:0x00be, B:19:0x0084), top: B:125:0x006e, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0199 A[Catch: IOException -> 0x01dc, IOException -> 0x01e3, all -> 0x01ed, TryCatch #1 {IOException -> 0x01e3, blocks: (B:15:0x006e, B:17:0x007e, B:20:0x008e, B:21:0x0094, B:23:0x009a, B:24:0x00a3, B:28:0x00c3, B:30:0x0100, B:31:0x010e, B:32:0x0117, B:34:0x011d, B:35:0x0121, B:37:0x012b, B:39:0x013c, B:40:0x0144, B:42:0x014a, B:44:0x0156, B:45:0x0160, B:47:0x016c, B:49:0x0176, B:51:0x0180, B:53:0x018a, B:55:0x0193, B:57:0x0199, B:58:0x01a1, B:60:0x01a5, B:62:0x01ad, B:63:0x01b0, B:65:0x01b8, B:66:0x01bb, B:68:0x01c3, B:69:0x01c6, B:71:0x01ce, B:72:0x01d1, B:74:0x01d9, B:56:0x0196, B:76:0x01dd, B:26:0x00b8, B:27:0x00be, B:19:0x0084), top: B:125:0x006e, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0220  */
    @Override // p000X.C24370xe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C24560y9 A03(Context context, int i, int i2) {
        Integer num;
        C24560y9 c24560y9;
        String[] strArr;
        File[] fileArrListFiles;
        HttpURLConnection httpURLConnection;
        String strA03;
        List listA0p;
        String[] strArr2;
        String str;
        C24560y9 c24560y9A03 = super.A03(context, i, i2);
        if (!new File(context.getApplicationInfo().dataDir, "flags/is_employee").exists() && context.getSharedPreferences("crash_loop_critical_data", 0).getLong("backoff_until", 0L) > System.currentTimeMillis()) {
            return c24560y9A03;
        }
        if (new File(context.getApplicationInfo().dataDir, "flags/is_employee").exists()) {
            try {
                A05(context, "Messenger Crash Loop Remedy", i);
            } catch (Throwable th) {
                Log.w("MessengerCrashLoopRemedyHandler", "unable to show notification", th);
            }
        }
        try {
            URL url = new URL("https://graph.facebook.com/messenger_recovery");
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
            num = null;
            try {
                try {
                    String str2 = "";
                    String string = context.getSharedPreferences("crash_loop_critical_data", 0).getString("auth_token", "");
                    if (string == null || string.length() == 0) {
                        string = AbstractC10760Rg.A0b("256002347743983", "374e60f8b9bb6b8cbb30f78030438895", '|');
                    }
                    String strA0Z = AbstractC10760Rg.A0Z("access_token=", string);
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager != null) {
                            str2 = String.format("[FBAN/Orca-Android;FBAV/%s;]", Arrays.copyOf(new Object[]{packageManager.getPackageInfo(context.getPackageName(), 0).versionName}, 1));
                            C24750yX.A0C(str2);
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        AbstractC19000nL.A05("RemediationCodeFetcher", e, "Failed to get package info for user agent");
                    } catch (RuntimeException unused) {
                        Log.e("RemediationCodeFetcher", "Failed getting Messenger package");
                    }
                    C24750yX.A0G(strA0Z, 2);
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    C24750yX.A0K(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("User-Agent", str2);
                    DataOutputStream dataOutputStream = new DataOutputStream(C0F9.A01(httpURLConnection, -817595366));
                    byte[] bytes = strA0Z.getBytes(AnonymousClass062.A05);
                    C24750yX.A0C(bytes);
                    dataOutputStream.write(bytes);
                } catch (IOException e2) {
                    Log.e("RemediationCodeFetcher", "Unable to get remediation code from server", e2);
                }
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (MalformedURLException unused2) {
            Log.w("RemediationCodeFetcher", "Got a malformed url https://graph.facebook.com/messenger_recovery");
            num = C0RG.A00;
        }
        if (httpURLConnection.getResponseCode() == 200) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(C0F9.A00(httpURLConnection, -1866560384), "UTF-8"));
                StringBuilder sbA0k = AnonymousClass001.A0k();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sbA0k.append(line);
                }
                strA03 = C24750yX.A03(sbA0k);
            } catch (IOException e3) {
                Log.e("RemediationCodeFetcher", "Unable to parse server response", e3);
            }
            if (strA03.length() != 0) {
                List listA04 = new C03L("\"").A04(strA03, 0);
                if (!listA04.isEmpty()) {
                    ListIterator listIterator = listA04.listIterator(listA04.size());
                    while (listIterator.hasPrevious()) {
                        if (((String) listIterator.previous()).length() != 0) {
                            listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listA0p = C17700kr.A00;
                    strArr2 = (String[]) listA0p.toArray(new String[0]);
                    if (strArr2.length >= 4 && C24750yX.areEqual(strArr2[0], "{") && C24750yX.areEqual(strArr2[1], "instruction") && C24750yX.areEqual(strArr2[2], ":")) {
                        str = strArr2[3];
                        if (str.length() == 0) {
                            String strA04 = C24750yX.A04(str);
                            switch (strA04.hashCode()) {
                                case -667725652:
                                    if (strA04.equals("clean_mobileconfig_state")) {
                                        num = C0RG.A0Y;
                                        break;
                                    }
                                    break;
                                case -497859813:
                                    if (strA04.equals("clean_state")) {
                                        num = C0RG.A0N;
                                        break;
                                    }
                                    break;
                                case 104988959:
                                    if (strA04.equals("no_op")) {
                                        num = C0RG.A00;
                                        break;
                                    }
                                    break;
                                case 212308314:
                                    if (strA04.equals("clean_recoverable_state")) {
                                        num = C0RG.A0C;
                                        break;
                                    }
                                    break;
                                case 546768611:
                                    if (strA04.equals("launch_url")) {
                                        num = C0RG.A01;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            num = C0RG.A00;
                        }
                    }
                } else {
                    listA0p = C17700kr.A00;
                    strArr2 = (String[]) listA0p.toArray(new String[0]);
                    if (strArr2.length >= 4) {
                        str = strArr2[3];
                        if (str.length() == 0) {
                        }
                    }
                }
                if ((num != null || num == C0RG.A00) && new File(context.getApplicationInfo().dataDir, "flags/is_employee").exists()) {
                }
                if (num != null) {
                    c24560y9 = new C24560y9();
                    c24560y9.A01 = false;
                } else {
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        context.getSharedPreferences("crash_loop_critical_data", 0).edit().putLong("backoff_until", System.currentTimeMillis() + 1800000).commit();
                        return c24560y9A03;
                    }
                    if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            strArr = A01;
                        } else if (iIntValue != 3) {
                            if (iIntValue == 4) {
                                C0PM c0pm = C24370xe.A00;
                                File cacheDir = context.getCacheDir();
                                if (cacheDir != null) {
                                    c0pm.A00(cacheDir, new String[0]);
                                }
                                File filesDir = context.getFilesDir();
                                if (filesDir != null && (fileArrListFiles = filesDir.listFiles()) != null) {
                                    C09U c09u = new C09U(fileArrListFiles);
                                    while (c09u.hasNext()) {
                                        File file = (File) c09u.next();
                                        if (C24750yX.areEqual(file.getName(), "mobileconfig")) {
                                            c0pm.A00(file, new String[0]);
                                        }
                                    }
                                }
                            }
                            c24560y9 = new C24560y9();
                            c24560y9.A01 = true;
                        } else {
                            strArr = new String[0];
                        }
                        C24370xe.A02(context, this, strArr);
                    } else {
                        Intent intentAddFlags = new Intent("android.intent.action.VIEW", A00).addFlags(268435456);
                        C24750yX.A0C(intentAddFlags);
                        context.startActivity(intentAddFlags);
                    }
                    context.getSharedPreferences("crash_loop_critical_data", 0).edit().putLong("backoff_until", System.currentTimeMillis() + 10800000).commit();
                    c24560y9 = new C24560y9();
                    c24560y9.A01 = true;
                }
                c24560y9.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24560y9;
            }
        }
        num = num != null ? C0RG.A0C : C0RG.A0C;
        if (num != null) {
        }
        c24560y9.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24560y9;
    }

    @Override // p000X.C24370xe
    public String[] A06() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC11850Vz.A06(arrayListA0t, C24370xe.A01);
        AbstractC11850Vz.A06(arrayListA0t, new String[]{"instacrash_threshold", "instacrash_interval"});
        return (String[]) arrayListA0t.toArray(new String[0]);
    }

    static {
        Uri uriA04 = C0C4.A04("https://www.facebook.com/help/messenger-app/522894144496549");
        C24750yX.A0C(uriA04);
        A00 = uriA04;
        A01 = new String[]{"user_storage_device_key", "tincan_db.*"};
    }

    @Override // p000X.C24370xe
    public String A04() {
        return "Messenger Crash Loop Remedy";
    }

    @Override // p000X.C24370xe
    public void A05(Context context, String str, int i) throws Resources.NotFoundException {
        BSODActivity.A00(context, R.string._name_removed__res_0x7f140071, R.string._name_removed__res_0x7f140070, R.string._name_removed__res_0x7f14006f, 2132018603);
    }
}
