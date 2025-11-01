package p000X;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.17N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C17N extends BroadcastReceiver {

    /* renamed from: $t */
    public final int f27$t;
    public final Object A00;

    public C17N(Object obj, int i) {
        this.f27$t = i;
        this.A00 = obj;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        int iA01;
        int i;
        C256712d c256712d;
        ArrayList arrayListA0v;
        int i2;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        boolean booleanExtra;
        String str;
        switch (this.f27$t) {
            case 0:
                iA01 = C0DX.A01(869533612);
                ((C15400fC) this.A00).A00();
                i = -424912613;
                C0DX.A0D(i, iA01, intent);
                return;
            case 1:
                iA01 = C0DX.A01(-1282877687);
                Bundle extras = intent.getExtras();
                String string = extras != null ? extras.getString("reason") : null;
                C0O3 c0o3 = (C0O3) this.A00;
                if (c0o3.A03) {
                    C12430a1 c12430a1A00 = C12430a1.A00();
                    synchronized (c12430a1A00.A08) {
                        C22740ts c22740ts = c12430a1A00.A01;
                        if (c22740ts != null) {
                            C22800u2 c22800u2 = c22740ts.A00;
                            C20650qH c20650qH = c22800u2.A0C;
                            if (c20650qH != null) {
                                synchronized (c20650qH) {
                                    try {
                                        AnonymousClass001.A18(c20650qH, C0RG.A0C);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                            C20430po c20430po = c22800u2.A00;
                            if (c20430po != null) {
                                synchronized (c20430po.A02) {
                                    try {
                                        c20430po.A01.A00.put(202, (byte) 49);
                                        C20430po.A02(c20430po);
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                c22800u2.A0A.A0A(C19700oY.A00(), EnumC20320pd.CRITICAL_REPORT, c22800u2, C0RG.A00);
                            }
                        }
                    }
                }
                synchronized (c0o3) {
                }
                C18960nH.A0C(C0O3.class, "CLOSE_SYSTEM_DIALOGS received, likely heading to background: %s", string);
                i = 639595187;
                C0DX.A0D(i, iA01, intent);
                return;
            case 2:
                iA01 = C0DX.A01(613356678);
                String action = intent.getAction();
                C12Z c12z = (C12Z) this.A00;
                if (C0C3.A00(action, c12z.A07)) {
                    C12Z.A01(c12z);
                    i = 594548573;
                } else {
                    i = -33443813;
                }
                C0DX.A0D(i, iA01, intent);
                return;
            case 3:
                iA01 = C0DX.A01(2071197917);
                if (!AnonymousClass001.A1W("android.net.conn.CONNECTIVITY_CHANGE", intent)) {
                    c256712d = (C256712d) this.A00;
                    if (c256712d.A0C && AnonymousClass001.A1W("android.os.action.DEVICE_IDLE_MODE_CHANGED", intent)) {
                        c256712d.A05();
                    }
                    i = 893513987;
                    C0DX.A0D(i, iA01, intent);
                    return;
                }
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                c256712d = (C256712d) this.A00;
                C256712d.A01(networkInfo, c256712d);
                if (isInitialStickyBroadcast()) {
                    i = -1812383513;
                    C0DX.A0D(i, iA01, intent);
                    return;
                }
                C11Q c11qA04 = c256712d.A04();
                Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                intentA08.putExtra("com.facebook.mqtt.EXTRA_NETWORK_TYPE", c11qA04.A00);
                synchronized (c256712d) {
                    arrayListA0v = AnonymousClass001.A0v(c256712d.A07);
                }
                Iterator it = arrayListA0v.iterator();
                while (it.hasNext()) {
                    ((InterfaceC256612c) it.next()).CH3(intentA08);
                }
                i = 893513987;
                C0DX.A0D(i, iA01, intent);
                return;
            case 4:
                iA01 = C0DX.A01(1323576756);
                String action2 = intent.getAction();
                C258312t c258312t = (C258312t) this.A00;
                if (C0C3.A00(action2, c258312t.A0J)) {
                    synchronized (c258312t) {
                        try {
                            long jElapsedRealtime = SystemClock.elapsedRealtime() - c258312t.A01;
                            intent.getAction();
                            if (jElapsedRealtime > 0) {
                                c258312t.A0H.A0H("mqtt_keepalive_delay", C10W.A01("keepalive_delay_ms", Long.toString(jElapsedRealtime)));
                            }
                            long j = c258312t.A00;
                            if (j >= c258312t.A05) {
                                i = -1985198;
                            } else {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() + j;
                                c258312t.A01 = jElapsedRealtime2;
                                if (c258312t.A03) {
                                    C258312t.A01(c258312t.A08, c258312t, jElapsedRealtime2);
                                }
                                c258312t.A0P.run();
                                i = 126072304;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i2 = 997965508;
                            break;
                        }
                    }
                } else {
                    i = 1252561378;
                }
                C0DX.A0D(i, iA01, intent);
                return;
            case 5:
                iA01 = C0DX.A01(1654585752);
                String action3 = intent.getAction();
                C258312t c258312t2 = (C258312t) this.A00;
                if (C0C3.A00(action3, c258312t2.A0K)) {
                    synchronized (c258312t2) {
                        try {
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - c258312t2.A01;
                            intent.getAction();
                            if (jElapsedRealtime3 > 0) {
                                c258312t2.A0H.A0H("mqtt_keepalive_delay", C10W.A01("keepalive_delay_ms", Long.toString(jElapsedRealtime3)));
                            }
                            boolean z = c258312t2.A0M;
                            if (!z && (pendingIntent2 = c258312t2.A07) != null) {
                                c258312t2.A0G.A04(c258312t2.A06, pendingIntent2);
                            }
                            long jElapsedRealtime4 = SystemClock.elapsedRealtime() + c258312t2.A02;
                            if (c258312t2.A03 && c258312t2.A04 >= 23 && z && (pendingIntent = c258312t2.A09) != null) {
                                c258312t2.A0G.A03(c258312t2.A06, 2, jElapsedRealtime4, pendingIntent);
                            }
                            if (c258312t2.A00 < c258312t2.A05) {
                                i = 1454019520;
                            } else {
                                c258312t2.A01 = jElapsedRealtime4;
                                if (c258312t2.A03 && !z) {
                                    C258312t.A01(c258312t2.A07, c258312t2, jElapsedRealtime4 + 20000);
                                }
                                c258312t2.A0P.run();
                                i = 1475794416;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i2 = -1367302429;
                            break;
                        }
                    }
                } else {
                    i = -345939171;
                }
                C0DX.A0D(i, iA01, intent);
                return;
            case 6:
                iA01 = C0DX.A01(1313512656);
                String action4 = intent.getAction();
                C258312t c258312t3 = (C258312t) this.A00;
                if (C0C3.A00(action4, c258312t3.A0I)) {
                    synchronized (c258312t3) {
                        try {
                            intent.getAction();
                            SystemClock.elapsedRealtime();
                            long j2 = c258312t3.A00;
                            if (j2 < c258312t3.A05) {
                                i = 241978215;
                            } else {
                                long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                                if (jElapsedRealtime5 < c258312t3.A01) {
                                    i = -93760644;
                                } else {
                                    c258312t3.A01 = jElapsedRealtime5 + j2;
                                    PendingIntent pendingIntent3 = c258312t3.A09;
                                    if (pendingIntent3 != null) {
                                        c258312t3.A0G.A04(c258312t3.A06, pendingIntent3);
                                    }
                                    if (c258312t3.A03) {
                                        C258312t.A02(pendingIntent3, c258312t3, c258312t3.A01);
                                        C258312t.A01(c258312t3.A07, c258312t3, c258312t3.A01 + 20000);
                                    }
                                    c258312t3.A0P.run();
                                    i = -1176191247;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            i2 = 360025332;
                            break;
                        }
                    }
                } else {
                    i = 1497845056;
                }
                C0DX.A0D(i, iA01, intent);
                return;
            case 7:
                iA01 = C0DX.A01(1202724665);
                String action5 = intent.getAction();
                C258512v c258512v = (C258512v) this.A00;
                if (C0C3.A00(action5, c258512v.A09)) {
                    intent.getAction();
                    c258512v.A0C.run();
                    i = 1290445616;
                } else {
                    i = 1895660206;
                }
                C0DX.A0D(i, iA01, intent);
                return;
            case 8:
                iA01 = C0DX.A01(1023952170);
                C13J c13j = (C13J) this.A00;
                if (intent == null) {
                    i = 319323235;
                } else if (C0C3.A00(intent.getAction(), "android.os.action.POWER_SAVE_MODE_CHANGED")) {
                    C13J.A01(intent, c13j);
                    i = -1641493495;
                } else {
                    i = 584287127;
                }
                C0DX.A0D(i, iA01, intent);
                return;
            case 9:
                iA01 = C0DX.A01(-1722511978);
                if (intent == null) {
                    i = -1872801073;
                } else {
                    C13J c13j2 = (C13J) this.A00;
                    intent.getAction();
                    C13J.A01(intent, c13j2);
                    i = 727581135;
                }
                C0DX.A0D(i, iA01, intent);
                return;
            default:
                iA01 = C0DX.A01(-1961278261);
                AbstractC259413e abstractC259413e = (AbstractC259413e) this.A00;
                if (intent == null) {
                    abstractC259413e.A07(null, "no_intent_present");
                    i = -1937770337;
                } else {
                    C072109v c072109v = abstractC259413e.A05;
                    String strA00 = C072109v.A00(intent);
                    if (C0C3.A00(intent.getAction(), "com.facebook.rti.intent.ACTION_NOTIFICATION_ACK")) {
                        if (intent.hasExtra("is_secure_ipc_enabled")) {
                            booleanExtra = intent.getBooleanExtra("is_secure_ipc_enabled", false);
                            if (booleanExtra) {
                                C11M.A01(c072109v);
                                C11B c11b = new C11B();
                                c11b.A01 = c072109v;
                                c11b.A00 = intent;
                                c11b.A02 = "FBNS_DEFAULT_DOMAIN";
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (!c11b.BcY()) {
                                    abstractC259413e.A07(strA00, "secure_sender_not_verified");
                                    i = 1705175804;
                                }
                            }
                        } else {
                            booleanExtra = false;
                        }
                        if (((C07890Cs) AbstractC07800Ch.A00).A00(intent, c072109v).BcY()) {
                            String stringExtra = intent.getStringExtra("extra_notification_id");
                            if (!TextUtils.isEmpty(stringExtra)) {
                                if (!intent.getBooleanExtra("extra_processor_completed", true)) {
                                    String stringExtra2 = intent.getStringExtra("processor_failed_reason");
                                    abstractC259413e.A07(strA00, TextUtils.isEmpty(stringExtra2) ? "processor_failed" : AbstractC10760Rg.A0Z("processor_failed_", stringExtra2));
                                }
                                str = abstractC259413e.A09(stringExtra, strA00) ? "notif_id_not_present_in_intent" : "not_found_in_fbns_notif_store";
                                i = 1341752853;
                            }
                            abstractC259413e.A07(strA00, str);
                            i = 1341752853;
                        } else {
                            abstractC259413e.A07(strA00, String.format("%s | isSecureIPCEnabled: %b", "sender_not_verified", Boolean.valueOf(booleanExtra)));
                            i = 1435405643;
                        }
                    } else {
                        abstractC259413e.A07(strA00, "incorrect_intent_action");
                        i = 764955254;
                    }
                }
                C0DX.A0D(i, iA01, intent);
                return;
        }
        C0DX.A0D(i2, iA01, intent);
        throw th;
    }
}
