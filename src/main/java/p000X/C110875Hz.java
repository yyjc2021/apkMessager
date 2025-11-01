package p000X;

import android.R;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat$BigTextStyle;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Arrays;
import java.util.Iterator;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110875Hz {
    public static final AtomicInteger A02 = new AtomicInteger((int) SystemClock.elapsedRealtime());
    public Bundle A00;
    public final Context A01;

    public C110875Hz(Context context) {
        this.A01 = context;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.5Hz) */
    public static final synchronized Bundle A00(C110875Hz c110875Hz) {
        Bundle bundle;
        ApplicationInfo applicationInfo;
        synchronized (c110875Hz) {
            bundle = c110875Hz.A00;
            if (bundle == null) {
                try {
                    applicationInfo = c110875Hz.A01.getPackageManager().getApplicationInfo("com.facebook.orca", 128);
                } catch (PackageManager.NameNotFoundException e) {
                    String strValueOf = String.valueOf(e);
                    Log.w("FirebaseMessaging", C18P.A0n("Couldn't get own application info: ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 35)));
                }
                if (applicationInfo == null || (bundle = ((PackageItemInfo) applicationInfo).metaData) == null) {
                    bundle = Bundle.EMPTY;
                } else {
                    c110875Hz.A00 = bundle;
                }
            }
        }
        return bundle;
    }

    public static final String A01(Bundle bundle, C110875Hz c110875Hz, String str) throws Resources.NotFoundException {
        Object[] objArr;
        String strA02 = A02(bundle, str);
        if (!TextUtils.isEmpty(strA02)) {
            return strA02;
        }
        String strA022 = A02(bundle, String.valueOf(str).concat("_loc_key"));
        String string = null;
        if (!TextUtils.isEmpty(strA022)) {
            Resources resources = c110875Hz.A01.getResources();
            int identifier = RedexResourcesCompat.getIdentifier(resources, strA022, "string", "com.facebook.orca");
            String strValueOf = String.valueOf(str);
            if (identifier != 0) {
                String strA023 = A02(bundle, strValueOf.concat("_loc_args"));
                if (TextUtils.isEmpty(strA023)) {
                    objArr = null;
                } else {
                    try {
                        JSONArray jSONArray = new JSONArray(strA023);
                        int length = jSONArray.length();
                        objArr = new String[length];
                        for (int i = 0; i < length; i++) {
                            objArr[i] = jSONArray.opt(i);
                        }
                    } catch (JSONException unused) {
                        String strSubstring = String.valueOf(str).concat("_loc_args").substring(6);
                        StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(strSubstring) + 41 + C18O.A04(strA023));
                        sbA0l.append("Malformed ");
                        sbA0l.append(strSubstring);
                        sbA0l.append(": ");
                        sbA0l.append(strA023);
                        Log.w("FirebaseMessaging", AnonymousClass001.A0e("  Default value will be used.", sbA0l));
                        objArr = null;
                    }
                }
                if (objArr == null) {
                    return resources.getString(identifier);
                }
                try {
                    string = resources.getString(identifier, objArr);
                    return string;
                } catch (MissingFormatArgumentException e) {
                    String string2 = Arrays.toString(objArr);
                    StringBuilder sbA0l2 = AnonymousClass001.A0l(C18O.A04(str) + 58 + C18O.A04(string2));
                    sbA0l2.append("Missing format argument for ");
                    sbA0l2.append(str);
                    AnonymousClass001.A1F(": ", string2, " Default value will be used.", sbA0l2);
                    Log.w("FirebaseMessaging", sbA0l2.toString(), e);
                    return string;
                }
            }
            String strSubstring2 = strValueOf.concat("_loc_key").substring(6);
            StringBuilder sbA0l3 = AnonymousClass001.A0l(C18O.A04(strSubstring2) + 49 + C18O.A04(str));
            sbA0l3.append(strSubstring2);
            AnonymousClass001.A1F(" resource not found: ", str, " Default value will be used.", sbA0l3);
            Log.w("FirebaseMessaging", sbA0l3.toString());
        }
        return null;
    }

    public static String A02(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    public static void A03(Intent intent, Bundle bundle) {
        Iterator itA0z = AnonymousClass001.A0z(bundle);
        while (itA0z.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0z);
            if (strA0h.startsWith("google.c.a.") || strA0h.equals("from")) {
                intent.putExtra(strA0h, bundle.getString(strA0h));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0345 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7QQ A04(Bundle bundle) throws Resources.NotFoundException {
        String str;
        int identifier;
        Intent launchIntentForPackage;
        Uri uri;
        String strA02;
        Integer numValueOf;
        String strA022;
        Uri defaultUri;
        Context context = this.A01;
        String strA023 = A02(bundle, "gcm.n.android_channel_id");
        PendingIntent activity = null;
        int i = 0;
        try {
            i = context.getPackageManager().getApplicationInfo("com.facebook.orca", 0).targetSdkVersion;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (i < 26) {
            strA023 = null;
        } else {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (TextUtils.isEmpty(strA023)) {
                strA023 = A00(this).getString("com.google.firebase.messaging.default_notification_channel_id");
                if (TextUtils.isEmpty(strA023)) {
                    str = notificationManager.getNotificationChannel(strA023) == null ? "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used." : "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.";
                }
                Log.w("FirebaseMessaging", str);
                strA023 = "fcm_fallback_notification_channel";
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", context.getString(RedexResourcesCompat.getIdentifier(context.getResources(), "fcm_fallback_notification_channel_label", "string", "com.facebook.orca")), 3));
                }
            } else if (notificationManager.getNotificationChannel(strA023) == null) {
                StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(strA023) + 122);
                sbA0l.append("Notification Channel requested (");
                sbA0l.append(strA023);
                Log.w("FirebaseMessaging", AnonymousClass001.A0e(") has not been created by the app. Manifest configuration, or default, value will be used.", sbA0l));
                strA023 = A00(this).getString("com.google.firebase.messaging.default_notification_channel_id");
                if (TextUtils.isEmpty(strA023)) {
                }
                Log.w("FirebaseMessaging", str);
                strA023 = "fcm_fallback_notification_channel";
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                }
            }
        }
        C1518078k c1518078k = new C1518078k(context, strA023);
        c1518078k.A0M(true);
        CharSequence charSequenceA01 = A01(bundle, this, "gcm.n.title");
        if (TextUtils.isEmpty(charSequenceA01)) {
            try {
                charSequenceA01 = context.getPackageManager().getApplicationInfo("com.facebook.orca", 0).loadLabel(context.getPackageManager());
            } catch (PackageManager.NameNotFoundException e) {
                String strValueOf = String.valueOf(e);
                Log.e("FirebaseMessaging", C18P.A0n("Couldn't get own application info: ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 35)));
                charSequenceA01 = "";
            }
        }
        c1518078k.A0K(charSequenceA01);
        String strA01 = A01(bundle, this, "gcm.n.body");
        if (!TextUtils.isEmpty(strA01)) {
            c1518078k.A0J(strA01);
            NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
            notificationCompat$BigTextStyle.A0A(strA01);
            c1518078k.A0I(notificationCompat$BigTextStyle);
        }
        String strA024 = A02(bundle, "gcm.n.icon");
        if (TextUtils.isEmpty(strA024)) {
            identifier = A00(this).getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (identifier == 0) {
                try {
                    identifier = ((PackageItemInfo) context.getPackageManager().getApplicationInfo("com.facebook.orca", 0)).icon;
                } catch (PackageManager.NameNotFoundException e2) {
                    String strValueOf2 = String.valueOf(e2);
                    Log.w("FirebaseMessaging", C18P.A0n("Couldn't get own application info: ", strValueOf2, AnonymousClass001.A0l(C18O.A04(strValueOf2) + 35)));
                }
                if (identifier == 0) {
                    identifier = R.drawable.sym_def_app_icon;
                }
            }
        } else {
            Resources resources = context.getResources();
            identifier = RedexResourcesCompat.getIdentifier(resources, strA024, "drawable", "com.facebook.orca");
            if (identifier == 0 && (identifier = RedexResourcesCompat.getIdentifier(resources, strA024, "mipmap", "com.facebook.orca")) == 0) {
                StringBuilder sbA0l2 = AnonymousClass001.A0l(C18O.A04(strA024) + 61);
                sbA0l2.append("Icon resource ");
                sbA0l2.append(strA024);
                Log.w("FirebaseMessaging", AnonymousClass001.A0e(" not found. Notification will use default icon.", sbA0l2));
                identifier = A00(this).getInt("com.google.firebase.messaging.default_notification_icon", 0);
                if (identifier == 0) {
                }
            }
        }
        c1518078k.A08(identifier);
        String strA025 = A02(bundle, "gcm.n.sound2");
        if (TextUtils.isEmpty(strA025)) {
            strA025 = A02(bundle, "gcm.n.sound");
        }
        if (!TextUtils.isEmpty(strA025)) {
            if ("default".equals(strA025) || RedexResourcesCompat.getIdentifier(context.getResources(), strA025, "raw", "com.facebook.orca") == 0) {
                defaultUri = RingtoneManager.getDefaultUri(2);
            } else {
                StringBuilder sbA0l3 = AnonymousClass001.A0l(C18O.A04("com.facebook.orca") + 24 + C18O.A04(strA025));
                sbA0l3.append("android.resource://");
                sbA0l3.append("com.facebook.orca");
                defaultUri = Uri.parse(C18P.A0n("/raw/", strA025, sbA0l3));
            }
            if (defaultUri != null) {
                c1518078k.A0E(defaultUri);
            }
        }
        String strA026 = A02(bundle, "gcm.n.click_action");
        if (TextUtils.isEmpty(strA026)) {
            String strA027 = A02(bundle, "gcm.n.link_android");
            if (TextUtils.isEmpty(strA027)) {
                strA027 = A02(bundle, "gcm.n.link");
            }
            if (TextUtils.isEmpty(strA027) || (uri = Uri.parse(strA027)) == null) {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.facebook.orca");
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
                c1518078k.A0A(activity);
                if (ConstantsKt.CAMERA_ID_BACK.equals(bundle.getString("google.c.a.e"))) {
                    Intent intentA08 = AnonymousClass001.A08(C18M.A00(C0251MC.android_payment.CONFIG_ID));
                    A03(intentA08, bundle);
                    int iIncrementAndGet = A02.incrementAndGet();
                    Context context2 = this.A01;
                    PendingIntent broadcast = PendingIntent.getBroadcast(context2, iIncrementAndGet, AnonymousClass001.A08(AbstractC76793hO.A00(24)).setComponent(new ComponentName(context2, C18M.A00(371))).putExtra(AbstractC76793hO.A00(100), intentA08), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    if (broadcast != null) {
                        c1518078k.A0B(broadcast);
                    }
                }
                strA02 = A02(bundle, "gcm.n.color");
                if (TextUtils.isEmpty(strA02)) {
                    try {
                        numValueOf = Integer.valueOf(Color.parseColor(strA02));
                    } catch (IllegalArgumentException unused2) {
                        StringBuilder sbA0l4 = AnonymousClass001.A0l(C18O.A04(strA02) + 54);
                        sbA0l4.append("Color ");
                        sbA0l4.append(strA02);
                        Log.w("FirebaseMessaging", AnonymousClass001.A0e(" not valid. Notification will use default color.", sbA0l4));
                    }
                    if (numValueOf != null) {
                        c1518078k.A01 = numValueOf.intValue();
                    }
                } else {
                    int i2 = A00(this).getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i2 != 0) {
                        try {
                            numValueOf = Integer.valueOf(context.getColor(i2));
                            if (numValueOf != null) {
                            }
                        } catch (Resources.NotFoundException unused3) {
                            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                        }
                    }
                }
                strA022 = A02(bundle, "gcm.n.tag");
                if (TextUtils.isEmpty(strA022)) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    StringBuilder sbA0l5 = AnonymousClass001.A0l(37);
                    sbA0l5.append("FCM-Notification:");
                    sbA0l5.append(jUptimeMillis);
                    strA022 = sbA0l5.toString();
                }
                C7QQ c7qq = new C7QQ();
                c7qq.A00 = c1518078k;
                c7qq.A01 = strA022;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c7qq;
            }
            launchIntentForPackage = AbstractC93734aB.A0C();
            launchIntentForPackage.setPackage("com.facebook.orca");
            launchIntentForPackage.setData(uri);
        } else {
            launchIntentForPackage = AnonymousClass001.A08(strA026);
            launchIntentForPackage.setPackage("com.facebook.orca");
            launchIntentForPackage.setFlags(268435456);
        }
        launchIntentForPackage.addFlags(67108864);
        Bundle bundle2 = new Bundle(bundle);
        Iterator itA0z = AnonymousClass001.A0z(bundle2);
        while (itA0z.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0z);
            if (strA0h != null && strA0h.startsWith("google.c.")) {
                itA0z.remove();
            }
        }
        launchIntentForPackage.putExtras(bundle2);
        Iterator itA0z2 = AnonymousClass001.A0z(bundle2);
        while (itA0z2.hasNext()) {
            String strA0h2 = AnonymousClass001.A0h(itA0z2);
            if (strA0h2.startsWith("gcm.n.") || strA0h2.startsWith("gcm.notification.")) {
                launchIntentForPackage.removeExtra(strA0h2);
            }
        }
        AtomicInteger atomicInteger = A02;
        activity = PendingIntent.getActivity(context, atomicInteger.incrementAndGet(), launchIntentForPackage, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        if (ConstantsKt.CAMERA_ID_BACK.equals(bundle.getString("google.c.a.e"))) {
            Intent intentA082 = AnonymousClass001.A08("com.google.firebase.messaging.NOTIFICATION_OPEN");
            A03(intentA082, bundle);
            intentA082.putExtra(C18M.A00(228), activity);
            int iIncrementAndGet2 = atomicInteger.incrementAndGet();
            Context context3 = this.A01;
            activity = PendingIntent.getBroadcast(context3, iIncrementAndGet2, AnonymousClass001.A08(AbstractC76793hO.A00(24)).setComponent(new ComponentName(context3, C18M.A00(371))).putExtra(AbstractC76793hO.A00(100), intentA082), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        }
        c1518078k.A0A(activity);
        if (ConstantsKt.CAMERA_ID_BACK.equals(bundle.getString("google.c.a.e"))) {
        }
        strA02 = A02(bundle, "gcm.n.color");
        if (TextUtils.isEmpty(strA02)) {
        }
        strA022 = A02(bundle, "gcm.n.tag");
        if (TextUtils.isEmpty(strA022)) {
        }
        C7QQ c7qq2 = new C7QQ();
        c7qq2.A00 = c1518078k;
        c7qq2.A01 = strA022;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7qq2;
    }
}
