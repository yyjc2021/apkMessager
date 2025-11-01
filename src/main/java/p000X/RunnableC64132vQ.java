package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.io.IOException;

/* renamed from: X.2vQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC64132vQ implements Runnable {
    public static final String __redex_internal_original_name = "zzax";
    public final FirebaseInstanceId A00;
    public final long A01;
    public final PowerManager.WakeLock A02;
    public final C36951ie A03;

    public RunnableC64132vQ(FirebaseInstanceId firebaseInstanceId, C36951ie c36951ie, long j) {
        this.A00 = firebaseInstanceId;
        this.A03 = c36951ie;
        this.A01 = j;
        C32301Zf c32301Zf = firebaseInstanceId.A02;
        C32301Zf.A01(c32301Zf);
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) c32301Zf.A00.getSystemService("power")).newWakeLock(1, "fiid-sync");
        C0HQ.A02(wakeLockNewWakeLock, "fiid-sync");
        this.A02 = wakeLockNewWakeLock;
        C0HT.A02(wakeLockNewWakeLock);
    }

    public final boolean A00() {
        NetworkInfo activeNetworkInfo;
        C32301Zf c32301Zf = this.A00.A02;
        C32301Zf.A01(c32301Zf);
        ConnectivityManager connectivityManager = (ConnectivityManager) c32301Zf.A00.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x01fb, code lost:
    
        throw p000X.AnonymousClass001.A0H("token not available");
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws IOException {
        C865140y c865140yA00;
        String strConcat;
        String strA05;
        C36951ie c36951ie;
        AnonymousClass415 anonymousClass415;
        try {
            C865140y c865140yA002 = C865140y.A00();
            FirebaseInstanceId firebaseInstanceId = this.A00;
            C32301Zf c32301Zf = firebaseInstanceId.A02;
            C32301Zf.A01(c32301Zf);
            Context context = c32301Zf.A00;
            if (c865140yA002.A01(context)) {
                C0HT.A00(this.A02);
            }
            synchronized (firebaseInstanceId) {
                try {
                    firebaseInstanceId.A01 = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            C36911ia c36911ia = firebaseInstanceId.A00;
            if (AnonymousClass001.A1N(c36911ia.A01.A03())) {
                C865140y c865140yA003 = C865140y.A00();
                C32301Zf.A01(c32301Zf);
                Boolean boolValueOf = c865140yA003.A00;
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf(AnonymousClass001.A1O(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE")));
                    c865140yA003.A00 = boolValueOf;
                }
                if (!boolValueOf.booleanValue() || A00()) {
                    C37721k4 c37721k4A00 = FirebaseInstanceId.A00(C34161dT.A01(c32301Zf), "*");
                    if (firebaseInstanceId.A08(c37721k4A00)) {
                        try {
                            strA05 = firebaseInstanceId.A05(C34161dT.A01(c32301Zf), "*");
                        } catch (IOException | SecurityException e) {
                            String strValueOf = String.valueOf(e.getMessage());
                            strConcat = strValueOf.length() != 0 ? "Token retrieval failed: ".concat(strValueOf) : new String("Token retrieval failed: ");
                            Log.e("FirebaseInstanceId", strConcat);
                            firebaseInstanceId.A07(this.A01);
                            c865140yA00 = C865140y.A00();
                            C32301Zf.A01(c32301Zf);
                            if (c865140yA00.A01(context)) {
                            }
                        }
                        if (strA05 == null) {
                            Log.e("FirebaseInstanceId", "Token retrieval failed: null");
                            firebaseInstanceId.A07(this.A01);
                        } else {
                            if (c37721k4A00 == null || !strA05.equals(c37721k4A00.A01)) {
                                Intent intentA08 = AnonymousClass001.A08("com.google.firebase.messaging.NEW_TOKEN");
                                intentA08.putExtra("token", strA05);
                                C32301Zf.A01(c32301Zf);
                                String strA00 = AbstractC76793hO.A00(24);
                                Intent intentA0E = C18N.A0E(context, FirebaseInstanceIdReceiver.class);
                                intentA0E.setAction(strA00);
                                intentA0E.putExtra(AbstractC76793hO.A00(100), intentA08);
                                context.sendBroadcast(intentA0E);
                            }
                            c36951ie = this.A03;
                            while (true) {
                                synchronized (c36951ie) {
                                    try {
                                        String strA002 = C36951ie.A00(c36951ie);
                                        if (strA002 == null) {
                                            break;
                                        }
                                        String[] strArrSplit = strA002.split("!");
                                        if (strArrSplit.length == 2) {
                                            String str = strArrSplit[0];
                                            String str2 = strArrSplit[1];
                                            try {
                                                int iHashCode = str.hashCode();
                                                if (iHashCode == 83) {
                                                    if (str.equals("S")) {
                                                        C37721k4 c37721k4A002 = FirebaseInstanceId.A00(C34161dT.A01(c32301Zf), "*");
                                                        if (firebaseInstanceId.A08(c37721k4A002)) {
                                                            break;
                                                        }
                                                        String strA02 = FirebaseInstanceId.A02();
                                                        String str3 = c37721k4A002.A01;
                                                        Bundle bundleA0G = C18N.A0G();
                                                        String strValueOf2 = String.valueOf(str2);
                                                        bundleA0G.putString("gcm.topic", strValueOf2.length() != 0 ? "/topics/".concat(strValueOf2) : new String("/topics/"));
                                                        C36911ia.A01(C36911ia.A00(bundleA0G, c36911ia, strA02, str3, C18Q.A0H("/topics/", str2)), firebaseInstanceId, c36911ia);
                                                    }
                                                } else if (iHashCode == 85 && str.equals("U")) {
                                                    C37721k4 c37721k4A003 = FirebaseInstanceId.A00(C34161dT.A01(c32301Zf), "*");
                                                    if (firebaseInstanceId.A08(c37721k4A003)) {
                                                        throw AnonymousClass001.A0H("token not available");
                                                    }
                                                    String strA022 = FirebaseInstanceId.A02();
                                                    String str4 = c37721k4A003.A01;
                                                    Bundle bundleA0G2 = C18N.A0G();
                                                    String strValueOf3 = String.valueOf(str2);
                                                    bundleA0G2.putString("gcm.topic", strValueOf3.length() != 0 ? "/topics/".concat(strValueOf3) : new String("/topics/"));
                                                    bundleA0G2.putString("delete", ConstantsKt.CAMERA_ID_BACK);
                                                    C36911ia.A01(C36911ia.A00(bundleA0G2, c36911ia, strA022, str4, C18Q.A0H("/topics/", str2)), firebaseInstanceId, c36911ia);
                                                }
                                            } catch (IOException e2) {
                                                String strValueOf4 = String.valueOf(e2.getMessage());
                                                strConcat = strValueOf4.length() != 0 ? "Topic sync failed: ".concat(strValueOf4) : new String("Topic sync failed: ");
                                                Log.e("FirebaseInstanceId", strConcat);
                                                firebaseInstanceId.A07(this.A01);
                                                c865140yA00 = C865140y.A00();
                                                C32301Zf.A01(c32301Zf);
                                                if (c865140yA00.A01(context)) {
                                                }
                                            }
                                        }
                                        synchronized (c36951ie) {
                                            try {
                                                anonymousClass415 = (AnonymousClass415) c36951ie.A02.remove(Integer.valueOf(c36951ie.A00));
                                                C34181dW c34181dW = c36951ie.A01;
                                                synchronized (c34181dW) {
                                                    SharedPreferences sharedPreferences = c34181dW.A01;
                                                    String string = sharedPreferences.getString("topic_operation_queue", "");
                                                    String strValueOf5 = String.valueOf(strA002);
                                                    if (string.startsWith(strValueOf5.length() != 0 ? InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1.concat(strValueOf5) : new String(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1))) {
                                                        sharedPreferences.edit().putString("topic_operation_queue", string.substring(C18Q.A0H(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, strA002).length())).apply();
                                                    }
                                                }
                                                c36951ie.A00++;
                                            } finally {
                                            }
                                        }
                                        if (anonymousClass415 != null) {
                                            anonymousClass415.A02(null);
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    } else {
                        c36951ie = this.A03;
                        while (true) {
                            synchronized (c36951ie) {
                            }
                        }
                    }
                } else {
                    C65832yW c65832yW = new C65832yW();
                    c65832yW.A00 = this;
                    IntentFilter intentFilter = new IntentFilter(AnonymousClass000.A00(24));
                    C32301Zf c32301Zf2 = c65832yW.A00.A00.A02;
                    C32301Zf.A01(c32301Zf2);
                    c32301Zf2.A00.registerReceiver(c65832yW, intentFilter);
                }
            } else {
                synchronized (firebaseInstanceId) {
                    try {
                        firebaseInstanceId.A01 = false;
                    } finally {
                    }
                }
            }
            c865140yA00 = C865140y.A00();
            C32301Zf.A01(c32301Zf);
            if (c865140yA00.A01(context)) {
                C0HT.A01(this.A02);
            }
        } catch (Throwable th2) {
            C865140y c865140yA004 = C865140y.A00();
            C32301Zf c32301Zf3 = this.A00.A02;
            C32301Zf.A01(c32301Zf3);
            if (c865140yA004.A01(c32301Zf3.A00)) {
                C0HT.A01(this.A02);
            }
            throw th2;
        }
    }
}
