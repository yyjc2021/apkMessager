package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Parcelable;
import android.os.PowerManager;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass410;
import p000X.C0DX;
import p000X.C0HQ;
import p000X.C0HT;
import p000X.C18P;
import p000X.C32301Zf;
import p000X.C34181dW;
import p000X.C46940MXe;
import p000X.C865140y;
import p000X.NR8;
import p000X.RunnableC49967O6e;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes3.dex */
public final class FirebaseInstanceIdReceiver extends BroadcastReceiver {
    public static int A00 = 1;
    public static NR8 A01;
    public static final SparseArray A02 = new SparseArray();

    public FirebaseInstanceIdReceiver(int i) {
    }

    public static int A00(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        NR8 nr8;
        if (broadcastReceiver.isOrderedBroadcast()) {
            broadcastReceiver.setResultCode(-1);
        }
        synchronized (FirebaseInstanceIdReceiver.class) {
            nr8 = A01;
            if (nr8 == null) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0, new AnonymousClass410("Firebase-FirebaseInstanceIdServiceConnection"));
                nr8 = new NR8();
                nr8.A02 = new ArrayDeque();
                nr8.A04 = false;
                Context applicationContext = context.getApplicationContext();
                nr8.A00 = applicationContext;
                nr8.A01 = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
                nr8.A03 = scheduledThreadPoolExecutor;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A01 = nr8;
            }
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = broadcastReceiver.goAsync();
        AsyncBroadcastReceiverObserver.goAsync(broadcastReceiver, pendingResultGoAsync);
        synchronized (nr8) {
            Queue queue = nr8.A02;
            ScheduledExecutorService scheduledExecutorService = nr8.A03;
            C46940MXe c46940MXe = new C46940MXe();
            c46940MXe.A03 = false;
            c46940MXe.A01 = intent;
            c46940MXe.A00 = pendingResultGoAsync;
            RunnableC49967O6e runnableC49967O6e = new RunnableC49967O6e();
            runnableC49967O6e.A01 = c46940MXe;
            runnableC49967O6e.A00 = intent;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c46940MXe.A02 = scheduledExecutorService.schedule(runnableC49967O6e, 9000L, TimeUnit.MILLISECONDS);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            queue.add(c46940MXe);
            NR8.A00(nr8);
        }
        return -1;
    }

    private final void A01(Context context, Intent intent) {
        String str;
        int iA00;
        String str2;
        String strA0n;
        ServiceInfo serviceInfo;
        String strConcat;
        intent.setComponent(null);
        intent.setPackage(context.getPackageName());
        if ("google.com/iid".equals(intent.getStringExtra("from"))) {
            String stringExtra = intent.getStringExtra("CMD");
            if (stringExtra != null) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String strValueOf = String.valueOf(intent.getExtras());
                    String.valueOf(stringExtra);
                    String.valueOf(strValueOf);
                }
                if ("RST".equals(stringExtra) || "RST_FULL".equals(stringExtra)) {
                    FirebaseInstanceId.getInstance(C32301Zf.A00()).A06();
                } else if ("SYNC".equals(stringExtra)) {
                    FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance(C32301Zf.A00());
                    C34181dW c34181dW = FirebaseInstanceId.A08;
                    synchronized (c34181dW) {
                        String strConcat2 = String.valueOf("").concat("|T|");
                        SharedPreferences sharedPreferences = c34181dW.A01;
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        Iterator<String> it = sharedPreferences.getAll().keySet().iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            if (strA0h.startsWith(strConcat2)) {
                                editorEdit.remove(strA0h);
                            }
                        }
                        editorEdit.commit();
                    }
                    FirebaseInstanceId.A03(firebaseInstanceId);
                }
            }
            iA00 = -1;
        } else {
            String stringExtra2 = intent.getStringExtra("gcm.rawData64");
            if (stringExtra2 != null) {
                intent.putExtra("rawData", Base64.decode(stringExtra2, 0));
                intent.removeExtra("gcm.rawData64");
            }
            boolean z = context.getApplicationInfo().targetSdkVersion >= 26;
            boolean z2 = (intent.getFlags() & 268435456) != 0;
            if (!z || z2) {
                C865140y c865140yA00 = C865140y.A00();
                c865140yA00.A03.offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (c865140yA00) {
                    str = c865140yA00.A01;
                    if (str == null) {
                        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                        str = null;
                        if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                            str2 = "FirebaseInstanceId";
                            strA0n = "Failed to resolve target intent service, skipping classname enforcement";
                        } else {
                            String packageName = context.getPackageName();
                            String str3 = ((PackageItemInfo) serviceInfo).packageName;
                            if (!packageName.equals(str3) || (strConcat = ((PackageItemInfo) serviceInfo).name) == null) {
                                str2 = "FirebaseInstanceId";
                                String str4 = ((PackageItemInfo) serviceInfo).name;
                                StringBuilder sbA0l = AnonymousClass001.A0l(String.valueOf(str3).length() + 94 + String.valueOf(str4).length());
                                sbA0l.append("Error resolving target intent service, skipping classname enforcement. Resolved service was: ");
                                sbA0l.append(str3);
                                strA0n = C18P.A0n("/", str4, sbA0l);
                            } else {
                                if (strConcat.startsWith(".")) {
                                    String strValueOf2 = String.valueOf(context.getPackageName());
                                    String strValueOf3 = String.valueOf(((PackageItemInfo) serviceInfo).name);
                                    strConcat = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
                                }
                                c865140yA00.A01 = strConcat;
                                str = strConcat;
                            }
                        }
                        Log.e(str2, strA0n);
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        String.valueOf(str);
                    }
                    intent2.setClassName(context.getPackageName(), str);
                }
                try {
                    if (c865140yA00.A01(context)) {
                        SparseArray sparseArray = A02;
                        synchronized (sparseArray) {
                            int i = A00;
                            int i2 = i + 1;
                            A00 = i2;
                            if (i2 <= 0) {
                                A00 = 1;
                            }
                            intent2.putExtra("androidx.contentpager.content.wakelockid", i);
                            ComponentName componentNameStartService = context.startService(intent2);
                            if (componentNameStartService == null) {
                                Log.e("FirebaseInstanceId", "Error while delivering the message: ServiceIntent not found.");
                                iA00 = 404;
                            } else {
                                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                                String strA0Z = AbstractC10760Rg.A0Z("androidx.core:wake:", componentNameStartService.flattenToShortString());
                                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, strA0Z);
                                C0HQ.A02(wakeLockNewWakeLock, strA0Z);
                                C0HT.A02(wakeLockNewWakeLock);
                                wakeLockNewWakeLock.acquire(60000L);
                                C0HQ.A01(wakeLockNewWakeLock, 60000L);
                                sparseArray.put(i, wakeLockNewWakeLock);
                                iA00 = -1;
                            }
                        }
                    } else if (context.startService(intent2) == null) {
                        Log.e("FirebaseInstanceId", "Error while delivering the message: ServiceIntent not found.");
                        iA00 = 404;
                    } else {
                        iA00 = -1;
                    }
                } catch (IllegalStateException e) {
                    String strValueOf4 = String.valueOf(e);
                    Log.e("FirebaseInstanceId", C18P.A0n("Failed to start service while in background: ", strValueOf4, AnonymousClass001.A0l(String.valueOf(strValueOf4).length() + 45)));
                } catch (SecurityException e2) {
                    Log.e("FirebaseInstanceId", "Error while delivering the message to the serviceIntent", e2);
                    iA00 = 401;
                }
                if (iA00 == 402) {
                    A00(this, context, intent);
                    iA00 = 403;
                }
            } else {
                iA00 = A00(this, context, intent);
            }
        }
        if (isOrderedBroadcast()) {
            setResultCode(iA00);
        }
    }

    public static void A02(Intent intent) {
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra != 0) {
            SparseArray sparseArray = A02;
            synchronized (sparseArray) {
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray.get(intExtra);
                if (wakeLock != null) {
                    C0HT.A01(wakeLock);
                    sparseArray.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", AbstractC10760Rg.A0V("No active wake lock id #", intExtra));
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        Intent intent2;
        int iA01 = C0DX.A01(-952371940);
        if (intent == null) {
            i = 7726294;
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
            if (!(parcelableExtra instanceof Intent) || (intent2 = (Intent) parcelableExtra) == null) {
                A01(context, intent);
                i = -1700168424;
            } else {
                A01(context, intent2);
                i = 928610916;
            }
        }
        C0DX.A0D(i, iA01, intent);
    }

    public FirebaseInstanceIdReceiver() {
    }
}
