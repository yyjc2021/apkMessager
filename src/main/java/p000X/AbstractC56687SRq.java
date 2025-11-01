package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* renamed from: X.SRq */
/* loaded from: classes11.dex */
public abstract class AbstractC56687SRq extends TVA {
    public boolean A00;

    public AbstractC56687SRq(TRs tRs) {
        super.A00 = tRs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static String A06(String str, Object obj) {
        String strValueOf = String.valueOf(obj);
        return strValueOf.length() != 0 ? str.concat(strValueOf) : new String(str);
    }

    public static void A07(TVA tva) {
        C56675SRe c56675SRe = tva.A00.A06;
        TRs.A01(c56675SRe);
        C58400TDc.A00();
        C56685SRo c56685SRo = c56675SRe.A00;
        C58400TDc.A00();
        c56685SRo.A00 = System.currentTimeMillis();
    }

    public static void A08(C56685SRo c56685SRo) {
        C56678SRh c56678SRh = ((TVA) c56685SRo).A00.A0D;
        TRs.A01(c56678SRh);
        C58400TDc.A00();
        c56678SRh.A0N();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = c56678SRh.A01.edit();
        editorEdit.putLong("last_dispatch", jCurrentTimeMillis);
        editorEdit.apply();
        c56678SRh.A00 = jCurrentTimeMillis;
        c56685SRo.A0P();
    }

    public static void A09(String str, Object obj, int i) {
        String str2 = (String) AbstractC58317T9i.A0D.A00;
        if (Log.isLoggable(str2, i)) {
            Log.println(i, str2, TVA.A0D(str, obj, null, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public void A0M() throws XmlPullParserException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, NumberFormatException {
        int i;
        C56681SRk c56681SRk;
        int i2;
        if (!(this instanceof C56677SRg)) {
            if (this instanceof C56678SRh) {
                C56678SRh c56678SRh = (C56678SRh) this;
                c56678SRh.A01 = ((TVA) c56678SRh).A00.A00.getSharedPreferences("com.google.android.gms.analytics.prefs", 0);
                return;
            }
            if (this instanceof C56684SRn) {
                C56684SRn c56684SRn = (C56684SRn) this;
                c56684SRn.A0H("Network initialized. User agent", c56684SRn.A01);
                return;
            }
            if (this instanceof C56681SRk) {
                C56681SRk c56681SRk2 = (C56681SRk) this;
                synchronized (C56681SRk.class) {
                    C56681SRk.A00 = c56681SRk2;
                }
                return;
            }
            if (this instanceof C56680SRj) {
                C56680SRj c56680SRj = (C56680SRj) this;
                try {
                    c56680SRj.A0O();
                    if (AnonymousClass001.A07(AbstractC58317T9i.A0I.A00) > 0) {
                        Context context = ((TVA) c56680SRj).A00.A00;
                        ActivityInfo receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsReceiver"), 0);
                        if (receiverInfo == null || !((ComponentInfo) receiverInfo).enabled) {
                            return;
                        }
                        TVA.A0F(c56680SRj, "Receiver registered for local dispatch.", 2);
                        c56680SRj.A01 = true;
                        return;
                    }
                    return;
                } catch (PackageManager.NameNotFoundException unused) {
                    return;
                }
            }
            if ((this instanceof C56674SRd) || (this instanceof C56679SRi)) {
                return;
            }
            if (this instanceof C56685SRo) {
                C56685SRo c56685SRo = (C56685SRo) this;
                C56686SRp c56686SRp = c56685SRo.A02;
                c56686SRp.A0M();
                ((AbstractC56687SRq) c56686SRp).A00 = true;
                C56684SRn c56684SRn2 = c56685SRo.A06;
                c56684SRn2.A0M();
                ((AbstractC56687SRq) c56684SRn2).A00 = true;
                C56682SRl c56682SRl = c56685SRo.A01;
                c56682SRl.A0M();
                ((AbstractC56687SRq) c56682SRl).A00 = true;
                return;
            }
            if (!(this instanceof C56676SRf)) {
                if ((this instanceof C56686SRp) || (this instanceof C56682SRl) || !(this instanceof C56675SRe)) {
                    return;
                }
                C56685SRo c56685SRo2 = ((C56675SRe) this).A00;
                c56685SRo2.A0M();
                ((AbstractC56687SRq) c56685SRo2).A00 = true;
                return;
            }
            C56676SRf c56676SRf = (C56676SRf) this;
            C58400TDc c58400TDcA0A = TVA.A0A(c56676SRf);
            if (c58400TDcA0A.A05 == null) {
                synchronized (c58400TDcA0A) {
                    if (c58400TDcA0A.A05 == null) {
                        SRV srv = new SRV();
                        Context context2 = c58400TDcA0A.A00;
                        PackageManager packageManager = context2.getPackageManager();
                        String packageName = context2.getPackageName();
                        srv.A02 = packageName;
                        srv.A03 = packageManager.getInstallerPackageName(packageName);
                        String str = null;
                        try {
                            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                            if (packageInfo != null) {
                                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(applicationLabel)) {
                                    packageName = applicationLabel.toString();
                                }
                                str = packageInfo.versionName;
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                            Log.e("GAv4", A06("Error retrieving package info: appName set to ", packageName));
                        }
                        srv.A00 = packageName;
                        srv.A01 = str;
                        c58400TDcA0A.A05 = srv;
                    }
                }
            }
            SRV srv2 = c58400TDcA0A.A05;
            SRV srv3 = c56676SRf.A00;
            srv2.A03(srv3);
            C56677SRg c56677SRg = ((TVA) c56676SRf).A00.A0E;
            TRs.A01(c56677SRg);
            c56677SRg.A0N();
            String str2 = c56677SRg.A01;
            if (str2 != null) {
                srv3.A00 = str2;
            }
            c56677SRg.A0N();
            String str3 = c56677SRg.A02;
            if (str3 != null) {
                srv3.A01 = str3;
                return;
            }
            return;
        }
        C56677SRg c56677SRg2 = (C56677SRg) this;
        Context context3 = ((TVA) c56677SRg2).A00.A00;
        try {
            ApplicationInfo applicationInfo = context3.getPackageManager().getApplicationInfo(context3.getPackageName(), 128);
            if (applicationInfo != null) {
                Bundle bundle = ((PackageItemInfo) applicationInfo).metaData;
                if (bundle == null || (i = bundle.getInt("com.google.android.gms.analytics.globalConfigResource")) <= 0) {
                    return;
                }
                TRs tRs = ((TVA) c56677SRg2).A00;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                int i3 = -1;
                ?? r5 = -1;
                r5 = -1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C1ZW.A02(tRs);
                try {
                    XmlResourceParser xml = tRs.A01.getResources().getXml(i);
                    try {
                        xml.next();
                        int eventType = xml.getEventType();
                        while (eventType != 1) {
                            if (xml.getEventType() == 2) {
                                String lowerCase = xml.getName().toLowerCase(Locale.US);
                                if (lowerCase.equals("screenname")) {
                                    String attributeValue = xml.getAttributeValue(null, "name");
                                    String strTrim = xml.nextText().trim();
                                    if (!TextUtils.isEmpty(attributeValue)) {
                                        TextUtils.isEmpty(strTrim);
                                    }
                                } else if (lowerCase.equals("string")) {
                                    String attributeValue2 = xml.getAttributeValue(null, "name");
                                    String strTrim2 = xml.nextText().trim();
                                    if (!TextUtils.isEmpty(attributeValue2) && strTrim2 != null) {
                                        if ("ga_appName".equals(attributeValue2)) {
                                            str4 = strTrim2;
                                        } else if ("ga_appVersion".equals(attributeValue2)) {
                                            str5 = strTrim2;
                                        } else if ("ga_logLevel".equals(attributeValue2)) {
                                            str6 = strTrim2;
                                        } else {
                                            C56681SRk c56681SRk3 = tRs.A0C;
                                            TRs.A01(c56681SRk3);
                                            c56681SRk3.A0J("String xml configuration name not recognized", attributeValue2);
                                        }
                                    }
                                } else if (lowerCase.equals("bool")) {
                                    String attributeValue3 = xml.getAttributeValue(null, "name");
                                    String strTrim3 = xml.nextText().trim();
                                    if (!TextUtils.isEmpty(attributeValue3) && !TextUtils.isEmpty(strTrim3)) {
                                        try {
                                            boolean z = Boolean.parseBoolean(strTrim3);
                                            if ("ga_dryRun".equals(attributeValue3)) {
                                                r5 = z;
                                            } else {
                                                C56681SRk c56681SRk4 = tRs.A0C;
                                                TRs.A01(c56681SRk4);
                                                c56681SRk4.A0J("Bool xml configuration name not recognized", attributeValue3);
                                            }
                                        } catch (NumberFormatException e) {
                                            C56681SRk c56681SRk5 = tRs.A0C;
                                            if (c56681SRk5 != null) {
                                                TVA.A0G(strTrim3, e, null, "Error parsing bool configuration value", 5);
                                                c56681SRk5.A0P(strTrim3, e, null, "Error parsing bool configuration value", 5);
                                            } else {
                                                TVA.A0G(strTrim3, e, null, "Error parsing bool configuration value", 5);
                                            }
                                        }
                                    }
                                } else if (lowerCase.equals("integer")) {
                                    String attributeValue4 = xml.getAttributeValue(null, "name");
                                    String strTrim4 = xml.nextText().trim();
                                    if (!TextUtils.isEmpty(attributeValue4) && !TextUtils.isEmpty(strTrim4)) {
                                        try {
                                            int i4 = Integer.parseInt(strTrim4);
                                            if ("ga_dispatchPeriod".equals(attributeValue4)) {
                                                i3 = i4;
                                            } else {
                                                C56681SRk c56681SRk6 = tRs.A0C;
                                                TRs.A01(c56681SRk6);
                                                c56681SRk6.A0J("Int xml configuration name not recognized", attributeValue4);
                                            }
                                        } catch (NumberFormatException e2) {
                                            C56681SRk c56681SRk7 = tRs.A0C;
                                            if (c56681SRk7 != null) {
                                                TVA.A0G(strTrim4, e2, null, "Error parsing int configuration value", 5);
                                                c56681SRk7.A0P(strTrim4, e2, null, "Error parsing int configuration value", 5);
                                            } else {
                                                TVA.A0G(strTrim4, e2, null, "Error parsing int configuration value", 5);
                                            }
                                        }
                                    }
                                }
                            }
                            eventType = xml.next();
                            r5 = r5;
                        }
                    } catch (IOException | XmlPullParserException e3) {
                        C56681SRk c56681SRk8 = tRs.A0C;
                        if (c56681SRk8 != null) {
                            A09("Error parsing tracker configuration file", e3, 6);
                            c56681SRk8.A0P(e3, null, null, "Error parsing tracker configuration file", 6);
                        } else {
                            A09("Error parsing tracker configuration file", e3, 6);
                        }
                    }
                    TVA.A0F(c56677SRg2, "Loading global XML config values", 2);
                    if (str4 != null) {
                        c56677SRg2.A01 = str4;
                        c56677SRg2.A0I("XML config - app name", str4);
                    }
                    if (str5 != null) {
                        c56677SRg2.A02 = str5;
                        c56677SRg2.A0I("XML config - app version", str5);
                    }
                    if (str6 != null) {
                        String lowerCase2 = str6.toLowerCase(Locale.US);
                        if ("verbose".equals(lowerCase2)) {
                            i2 = 0;
                        } else if ("info".equals(lowerCase2)) {
                            i2 = 1;
                        } else if ("warning".equals(lowerCase2)) {
                            i2 = 2;
                        } else if ("error".equals(lowerCase2)) {
                            i2 = 3;
                        }
                        c56677SRg2.A0H("XML config - log level", Integer.valueOf(i2));
                    }
                    if (i3 >= 0) {
                        c56677SRg2.A00 = i3;
                        c56677SRg2.A03 = true;
                        c56677SRg2.A0I("XML config - dispatch period (sec)", Integer.valueOf(i3));
                    }
                    if (r5 != -1) {
                        boolean z2 = r5 == 1;
                        c56677SRg2.A05 = z2;
                        c56677SRg2.A04 = true;
                        c56677SRg2.A0I("XML config - dry run", Boolean.valueOf(z2));
                        return;
                    }
                    return;
                } catch (Resources.NotFoundException e4) {
                    if (tRs == null || (c56681SRk = tRs.A0C) == null) {
                        A09("inflate() called with unknown resourceId", e4, 5);
                        return;
                    } else {
                        A09("inflate() called with unknown resourceId", e4, 5);
                        c56681SRk.A0P(e4, null, null, "inflate() called with unknown resourceId", 5);
                        return;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e5) {
            c56677SRg2.A0J("PackageManager doesn't know about the app package", e5);
        }
        TVA.A0F(c56677SRg2, "Couldn't get ApplicationInfo to load global config", 5);
    }

    public final void A0N() {
        if (!this.A00) {
            throw AnonymousClass001.A0P(AbstractC93724aA.A00(808));
        }
    }
}
