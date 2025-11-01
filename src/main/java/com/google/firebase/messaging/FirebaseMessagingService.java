package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat$BigPictureStyle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC165597oP;
import p000X.AbstractC76793hO;
import p000X.AbstractServiceC44856L8s;
import p000X.AnonymousClass001;
import p000X.AnonymousClass412;
import p000X.AnonymousClass416;
import p000X.C110875Hz;
import p000X.C1518078k;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1ZW;
import p000X.C32301Zf;
import p000X.C41N;
import p000X.C5Hy;
import p000X.C7QQ;
import p000X.InterfaceC75493d9;
import p000X.O63;

/* loaded from: classes2.dex */
public class FirebaseMessagingService extends AbstractServiceC44856L8s {
    public static final Queue A00 = new ArrayDeque(10);

    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Intent intent, String str) {
        Bundle bundleA0G = C18N.A0G();
        String stringExtra = intent.getStringExtra("google.c.a.c_id");
        if (stringExtra != null) {
            bundleA0G.putString("_nmid", stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("google.c.a.c_l");
        if (stringExtra2 != null) {
            bundleA0G.putString("_nmn", stringExtra2);
        }
        String stringExtra3 = intent.getStringExtra("google.c.a.m_l");
        if (!TextUtils.isEmpty(stringExtra3)) {
            bundleA0G.putString("label", stringExtra3);
        }
        String stringExtra4 = intent.getStringExtra("google.c.a.m_c");
        if (!TextUtils.isEmpty(stringExtra4)) {
            bundleA0G.putString("message_channel", stringExtra4);
        }
        String stringExtra5 = intent.getStringExtra("from");
        if (stringExtra5 != null && stringExtra5.startsWith("/topics/")) {
            bundleA0G.putString("_nt", stringExtra5);
        }
        if (intent.hasExtra("google.c.a.ts")) {
            try {
                bundleA0G.putInt("_nmt", Integer.parseInt(intent.getStringExtra("google.c.a.ts")));
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
            }
        }
        if (intent.hasExtra("google.c.a.udt")) {
            try {
                bundleA0G.putInt("_ndt", Integer.parseInt(intent.getStringExtra("google.c.a.udt")));
            } catch (NumberFormatException e2) {
                Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e2);
            }
        }
        if ("_nr".equals(str) || "_nf".equals(str)) {
            if (intent.getExtras() != null) {
                Bundle extras = intent.getExtras();
                String str2 = (ConstantsKt.CAMERA_ID_BACK.equals(C110875Hz.A02(extras, "gcm.n.e")) || C110875Hz.A02(extras, "gcm.n.icon") != null) ? "display" : "data";
                bundleA0G.putString("_nmc", str2);
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            String strValueOf = String.valueOf(bundleA0G);
            String.valueOf(str);
            String.valueOf(strValueOf);
        }
        C32301Zf c32301ZfA00 = C32301Zf.A00();
        C32301Zf.A01(c32301ZfA00);
        c32301ZfA00.A02.A02(InterfaceC75493d9.class);
        Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
    }

    public static boolean A01(Intent intent) {
        if (AnonymousClass001.A1W("com.google.firebase.messaging.RECEIVE_DIRECT_BOOT", intent)) {
            return false;
        }
        return ConstantsKt.CAMERA_ID_BACK.equals(intent.getStringExtra("google.c.a.e"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0140  */
    @Override // p000X.AbstractServiceC44856L8s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(Intent intent) {
        int i;
        AnonymousClass416 anonymousClass416A00;
        String stringExtra;
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(action) && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            if ("com.google.firebase.messaging.NOTIFICATION_DISMISS".equals(action)) {
                if (A01(intent)) {
                    A00(intent, "_nd");
                    return;
                }
                return;
            } else if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
                A07(intent.getStringExtra("token"));
                return;
            } else {
                String.valueOf(intent.getAction());
                return;
            }
        }
        String stringExtra2 = intent.getStringExtra("google.message_id");
        if (TextUtils.isEmpty(stringExtra2)) {
            anonymousClass416A00 = new AnonymousClass416();
            anonymousClass416A00.A0D(null);
        } else {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("google.message_id", stringExtra2);
            AnonymousClass412 anonymousClass412A01 = AnonymousClass412.A01(this);
            synchronized (anonymousClass412A01) {
                i = anonymousClass412A01.A00;
                anonymousClass412A01.A00 = i + 1;
            }
            anonymousClass416A00 = AnonymousClass412.A00(anonymousClass412A01, new C5Hy(bundleA0G, i, 2));
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            Queue queue = A00;
            if (!queue.contains(stringExtra2)) {
                if (queue.size() >= 10) {
                    queue.remove();
                }
                queue.add(stringExtra2);
                stringExtra = intent.getStringExtra("message_type");
                if (stringExtra == null) {
                    stringExtra = "gcm";
                }
                switch (stringExtra.hashCode()) {
                    case -2062414158:
                        if (!stringExtra.equals("deleted_messages")) {
                            String strValueOf = String.valueOf(stringExtra);
                            Log.w("FirebaseMessaging", strValueOf.length() != 0 ? "Received message with unknown type: ".concat(strValueOf) : new String("Received message with unknown type: "));
                            break;
                        } else {
                            A05();
                            break;
                        }
                    case 102161:
                        if (stringExtra.equals("gcm")) {
                            if (A01(intent)) {
                                A00(intent, "_nr");
                            }
                            Bundle extras = intent.getExtras();
                            if (extras == null) {
                                extras = C18N.A0G();
                            }
                            extras.remove("androidx.contentpager.content.wakelockid");
                            if (!ConstantsKt.CAMERA_ID_BACK.equals(C110875Hz.A02(extras, "gcm.n.e")) && C110875Hz.A02(extras, "gcm.n.icon") == null) {
                                RemoteMessage remoteMessage = new RemoteMessage();
                                remoteMessage.A00 = extras;
                                A06(remoteMessage);
                                break;
                            } else {
                                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                                getPackageName();
                                C110875Hz c110875Hz = new C110875Hz(this);
                                try {
                                    if (!ConstantsKt.CAMERA_ID_BACK.equals(C110875Hz.A02(extras, "gcm.n.noui"))) {
                                        if (!((KeyguardManager) getSystemService(AbstractC165597oP.A00(201))).inKeyguardRestrictedInputMode()) {
                                            int iMyPid = Process.myPid();
                                            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses();
                                            if (runningAppProcesses != null) {
                                                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        ActivityManager.RunningAppProcessInfo next = it.next();
                                                        if (next.pid == iMyPid) {
                                                            if (next.importance == 100) {
                                                                executorServiceNewSingleThreadExecutor.shutdown();
                                                                if (A01(intent)) {
                                                                    A00(intent, "_nf");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        O63 o63A00 = O63.A00(C110875Hz.A02(extras, "gcm.n.image"));
                                        if (o63A00 != null) {
                                            o63A00.A01(executorServiceNewSingleThreadExecutor);
                                        }
                                        C7QQ c7qqA04 = c110875Hz.A04(extras);
                                        C1518078k c1518078k = c7qqA04.A00;
                                        if (o63A00 != null) {
                                            try {
                                                try {
                                                    AnonymousClass416 anonymousClass416 = o63A00.A00;
                                                    C1ZW.A02(anonymousClass416);
                                                    Bitmap bitmap = (Bitmap) C41N.A01(anonymousClass416, TimeUnit.SECONDS, 5L);
                                                    c1518078k.A0D(bitmap);
                                                    NotificationCompat$BigPictureStyle notificationCompat$BigPictureStyle = new NotificationCompat$BigPictureStyle();
                                                    notificationCompat$BigPictureStyle.A01 = bitmap == null ? null : IconCompat.A01(bitmap);
                                                    notificationCompat$BigPictureStyle.A00 = null;
                                                    notificationCompat$BigPictureStyle.A02 = true;
                                                    c1518078k.A0I(notificationCompat$BigPictureStyle);
                                                } catch (ExecutionException unused) {
                                                } catch (TimeoutException unused2) {
                                                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                                                    o63A00.close();
                                                }
                                            } catch (InterruptedException unused3) {
                                                Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                                                o63A00.close();
                                                AnonymousClass001.A16();
                                            }
                                        }
                                        ((NotificationManager) getSystemService("notification")).notify(c7qqA04.A01, 0, c1518078k.A06());
                                    }
                                    break;
                                } finally {
                                    executorServiceNewSingleThreadExecutor.shutdown();
                                }
                            }
                        }
                        break;
                    case 814694033:
                        if (stringExtra.equals(AbstractC76793hO.A00(217))) {
                            if (intent.getStringExtra("google.message_id") == null) {
                                intent.getStringExtra("message_id");
                            }
                            final String stringExtra3 = intent.getStringExtra("error");
                            new Exception(stringExtra3) { // from class: X.39j
                                public final int errorCode;

                                /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
                                {
                                    String str;
                                    super(stringExtra3);
                                    int i2 = 0;
                                    if (stringExtra3 != null) {
                                        String lowerCase = stringExtra3.toLowerCase(Locale.US);
                                        switch (lowerCase.hashCode()) {
                                            case -1743242157:
                                                if (lowerCase.equals("service_not_available")) {
                                                    i2 = 3;
                                                    break;
                                                }
                                                break;
                                            case -1290953729:
                                                if (lowerCase.equals("toomanymessages")) {
                                                    i2 = 4;
                                                    break;
                                                }
                                                break;
                                            case -920906446:
                                                str = "invalid_parameters";
                                                if (lowerCase.equals(str)) {
                                                    i2 = 1;
                                                    break;
                                                }
                                                break;
                                            case -617027085:
                                                if (lowerCase.equals("messagetoobig")) {
                                                    i2 = 2;
                                                    break;
                                                }
                                                break;
                                            case -95047692:
                                                str = "missing_to";
                                                if (lowerCase.equals(str)) {
                                                }
                                                break;
                                        }
                                    }
                                    this.errorCode = i2;
                                }
                            };
                            break;
                        }
                        break;
                    case 814800675:
                        if (stringExtra.equals("send_event")) {
                            intent.getStringExtra("google.message_id");
                            break;
                        }
                        break;
                }
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                String.valueOf(stringExtra2);
            }
        } else {
            stringExtra = intent.getStringExtra("message_type");
            if (stringExtra == null) {
            }
            switch (stringExtra.hashCode()) {
                case -2062414158:
                    break;
                case 102161:
                    break;
                case 814694033:
                    break;
                case 814800675:
                    break;
            }
        }
        try {
            C41N.A01(anonymousClass416A00, TimeUnit.SECONDS, 1L);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            String strValueOf2 = String.valueOf(e);
            Log.w("FirebaseMessaging", C18P.A0n("Message ack failed: ", strValueOf2, AnonymousClass001.A0l(C18O.A04(strValueOf2) + 20)));
        }
    }

    @Override // p000X.AbstractServiceC44856L8s
    public final boolean A04(Intent intent) throws PendingIntent.CanceledException {
        if (!AnonymousClass001.A1W("com.google.firebase.messaging.NOTIFICATION_OPEN", intent)) {
            return false;
        }
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("FirebaseMessaging", "Notification pending intent canceled");
            }
        }
        if (!A01(intent)) {
            return true;
        }
        if (ConstantsKt.CAMERA_ID_BACK.equals(intent.getStringExtra("google.c.a.tc"))) {
            C32301Zf c32301ZfA00 = C32301Zf.A00();
            C32301Zf.A01(c32301ZfA00);
            c32301ZfA00.A02.A02(InterfaceC75493d9.class);
            Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
        }
        A00(intent, "_no");
        return true;
    }

    public void A05() {
    }

    public void A06(RemoteMessage remoteMessage) {
    }

    public void A07(String str) {
    }
}
