package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.11u */
/* loaded from: classes.dex */
public final class C255811u {
    public Context A00;
    public C07870Cq A01;
    public RealtimeSinceBootClock A02;
    public C07900Ct A03;
    public C10l A04;
    public C254711j A05;
    public C256011w A06;
    public C256712d A07;
    public C256912f A08;
    public C06W A09;
    public String A0A;
    public HashMap A0B;
    public HashMap A0C;
    public ConcurrentMap A0D;
    public boolean A0E;
    public volatile Integer A0F;
    public volatile String A0G;
    public volatile String A0H;
    public volatile String A0I;
    public volatile String A0J;
    public volatile String A0K;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.11u) */
    public static synchronized AtomicLong A04(EnumC255711t enumC255711t, C255811u c255811u) {
        AtomicLong atomicLong;
        synchronized (c255811u) {
            HashMap map = c255811u.A0B;
            if (!map.containsKey(enumC255711t)) {
                map.put(enumC255711t, new AtomicLong());
            }
            atomicLong = (AtomicLong) map.get(enumC255711t);
        }
        return atomicLong;
    }

    public synchronized AnonymousClass120 A05(Class cls) {
        String name;
        HashMap map;
        Object c12b;
        try {
            name = cls.getName();
            map = this.A0C;
            if (!map.containsKey(name)) {
                if (cls == AnonymousClass124.class) {
                    Context context = this.A00;
                    String str = this.A0A;
                    c12b = new AnonymousClass124(context, this.A02, this.A03, str, "du", this.A0E);
                } else if (cls == C12C.class) {
                    Context context2 = this.A00;
                    String str2 = this.A0A;
                    c12b = new C12C(context2, this.A02, this.A03, str2, PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, this.A0E);
                } else if (cls == C12B.class) {
                    Context context3 = this.A00;
                    String str3 = this.A0A;
                    c12b = new C12B(context3, this.A02, this.A03, str3, "tp", this.A0E);
                } else {
                    c12b = (AnonymousClass120) cls.newInstance();
                }
                map.put(name, c12b);
            }
        } catch (Exception e) {
            throw new RuntimeException("Incorrect stat category used:", e);
        }
        return (AnonymousClass120) map.get(name);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AnonymousClass126 A00(C255811u c255811u) {
        String networkCountryIso;
        String upperCase;
        NetworkInfo networkInfoA03;
        String subtypeName;
        String upperCase2;
        AnonymousClass126 anonymousClass126 = (AnonymousClass126) c255811u.A05(AnonymousClass126.class);
        anonymousClass126.A03(AnonymousClass125.ServiceName, c255811u.A0A);
        anonymousClass126.A03(AnonymousClass125.ClientCoreName, c255811u.A0G);
        anonymousClass126.A03(AnonymousClass125.NotificationStoreName, c255811u.A0I);
        C07870Cq c07870Cq = c255811u.A01;
        Context context = c255811u.A00;
        C11T c11tA00 = AbstractC07930Cw.A00(context, c07870Cq, C0RG.A01);
        anonymousClass126.A03(AnonymousClass125.YearClass, String.valueOf(c11tA00.getInt("year_class", 0)));
        anonymousClass126.A03(AnonymousClass125.MqttGKs, A03(AbstractC07930Cw.A00(context, c07870Cq, C0RG.A02).getAll()));
        anonymousClass126.A03(AnonymousClass125.MqttFlags, A03(AbstractC07930Cw.A00(context, c07870Cq, C0RG.A0Y).getAll()));
        C10l c10l = c255811u.A04;
        if (c10l != null) {
            anonymousClass126.A03(AnonymousClass125.AppState, C10l.A00(c10l) ? "fg" : "bg");
        }
        anonymousClass126.A03(AnonymousClass125.ScreenState, c255811u.A08.A00() ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        C11L c11lA00 = c255811u.A05.A00(TelephonyManager.class, "phone");
        AnonymousClass125 anonymousClass125 = AnonymousClass125.Country;
        if (c11lA00.A04()) {
            networkCountryIso = ((TelephonyManager) c11lA00.A03()).getNetworkCountryIso();
            if (networkCountryIso == null) {
                upperCase = null;
            }
            anonymousClass126.A03(anonymousClass125, upperCase);
            AnonymousClass125 anonymousClass1252 = AnonymousClass125.NetworkType;
            C256712d c256712d = c255811u.A07;
            anonymousClass126.A03(anonymousClass1252, C11P.A00(c256712d.A04().A02).toUpperCase());
            AnonymousClass125 anonymousClass1253 = AnonymousClass125.NetworkSubtype;
            networkInfoA03 = c256712d.A03();
            if (networkInfoA03 == null && !TextUtils.isEmpty(networkInfoA03.getSubtypeName())) {
                subtypeName = networkInfoA03.getSubtypeName();
                if (subtypeName == null) {
                    upperCase2 = null;
                }
                anonymousClass126.A03(anonymousClass1253, upperCase2);
                anonymousClass126.A03(AnonymousClass125.IsEmployee, Boolean.valueOf(c11tA00.getBoolean("is_employee", false)));
                anonymousClass126.A03(AnonymousClass125.ValidCompatibleApps, c255811u.A0K);
                anonymousClass126.A03(AnonymousClass125.EnabledCompatibleApps, c255811u.A0H);
                anonymousClass126.A03(AnonymousClass125.RegisteredApps, c255811u.A0J);
                return anonymousClass126;
            }
            subtypeName = "none";
            upperCase2 = subtypeName.toUpperCase();
            anonymousClass126.A03(anonymousClass1253, upperCase2);
            anonymousClass126.A03(AnonymousClass125.IsEmployee, Boolean.valueOf(c11tA00.getBoolean("is_employee", false)));
            anonymousClass126.A03(AnonymousClass125.ValidCompatibleApps, c255811u.A0K);
            anonymousClass126.A03(AnonymousClass125.EnabledCompatibleApps, c255811u.A0H);
            anonymousClass126.A03(AnonymousClass125.RegisteredApps, c255811u.A0J);
            return anonymousClass126;
        }
        networkCountryIso = "";
        upperCase = networkCountryIso.toUpperCase();
        anonymousClass126.A03(anonymousClass125, upperCase);
        AnonymousClass125 anonymousClass12522 = AnonymousClass125.NetworkType;
        C256712d c256712d2 = c255811u.A07;
        anonymousClass126.A03(anonymousClass12522, C11P.A00(c256712d2.A04().A02).toUpperCase());
        AnonymousClass125 anonymousClass12532 = AnonymousClass125.NetworkSubtype;
        networkInfoA03 = c256712d2.A03();
        if (networkInfoA03 == null) {
            subtypeName = "none";
            upperCase2 = subtypeName.toUpperCase();
        }
        anonymousClass126.A03(anonymousClass12532, upperCase2);
        anonymousClass126.A03(AnonymousClass125.IsEmployee, Boolean.valueOf(c11tA00.getBoolean("is_employee", false)));
        anonymousClass126.A03(AnonymousClass125.ValidCompatibleApps, c255811u.A0K);
        anonymousClass126.A03(AnonymousClass125.EnabledCompatibleApps, c255811u.A0H);
        anonymousClass126.A03(AnonymousClass125.RegisteredApps, c255811u.A0J);
        return anonymousClass126;
    }

    public static C12A A01(C255811u c255811u, long j) {
        C12A c12a = (C12A) c255811u.A05(C12A.class);
        ((AtomicLong) c12a.A01(AnonymousClass129.MqttDurationMs)).set(j);
        AtomicLong atomicLong = (AtomicLong) c12a.A01(AnonymousClass129.NetworkDurationMs);
        C256712d c256712d = c255811u.A07;
        long jA00 = C256712d.A00(c256712d);
        atomicLong.set(jA00 != 0 ? SystemClock.elapsedRealtime() - jA00 : 0L);
        AtomicLong atomicLong2 = (AtomicLong) c12a.A01(AnonymousClass129.NetworkTotalDurationMs);
        long j2 = c256712d.A09.get();
        long jA002 = C256712d.A00(c256712d);
        atomicLong2.set(j2 + (jA002 != 0 ? SystemClock.elapsedRealtime() - jA002 : 0L));
        ((AtomicLong) c12a.A01(AnonymousClass129.ServiceDurationMs)).set(SystemClock.elapsedRealtime() - A04(EnumC255711t.A01, c255811u).get());
        return c12a;
    }

    public void A06(String str, String str2, String str3, boolean z) {
        String str4;
        long j;
        AnonymousClass123 anonymousClass123;
        String[] strArr;
        C10l c10l = this.A04;
        boolean zA00 = c10l == null ? false : C10l.A00(c10l);
        C0E5 c0e5 = C0E5.A03;
        boolean z2 = SystemClock.elapsedRealtime() - c0e5.A01 > 17000;
        String str5 = c0e5.A02;
        if (str5 != null && (z ? "PINGRESP".equals(str) : "PINGREQ".equals(str))) {
            str = AbstractC10760Rg.A0k(str, "_", str5);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (zA00) {
            sbA0k.append(str);
            str4 = "_FG";
        } else {
            sbA0k.append(str);
            str4 = "_BG";
        }
        String strA0e = AnonymousClass001.A0e(str4, sbA0k);
        String str6 = "fg";
        if (z2) {
            if (zA00) {
                anonymousClass123 = (AnonymousClass123) A05(C12C.class);
                strArr = new String[]{"tc", "fg", "rw", str3};
                j = 1;
            } else {
                j = 1;
                anonymousClass123 = (AnonymousClass123) A05(C12C.class);
                strArr = new String[]{"tc", "bg", "rw", str3};
            }
            anonymousClass123.A03(strArr, j);
            if (!zA00) {
                str6 = "bg";
            }
        } else if (zA00) {
            ((AnonymousClass123) A05(C12C.class)).A03(new String[]{"tc", "fg", "nw", str3}, 1L);
        } else {
            ((AnonymousClass123) A05(C12C.class)).A03(new String[]{"tc", "bg", "nw", str3}, 1L);
            str6 = "bg";
        }
        if (!TextUtils.isEmpty(str2)) {
            strA0e = str2.startsWith("/") ? str2.substring(1) : str2;
        }
        ((AnonymousClass123) A05(C12B.class)).A03(new String[]{strA0e, str6}, 1L);
        c0e5.A00(z);
    }

    public static String A02(List list) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            Map map = ((C07890Cs) AbstractC07800Ch.A00).A07;
            if (map.containsKey(next)) {
                listIterator.set(String.valueOf(map.get(next)));
            } else {
                C18960nH.A0O("MqttHealthStatsHelper", "appPkgName %s not found in encoding map", next);
            }
        }
        return TextUtils.join(";", list);
    }

    public static String A03(Map map) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA12 = AnonymousClass001.A12(map);
        boolean z = true;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (z) {
                z = false;
            } else {
                sbA0k.append(";");
            }
            sbA0k.append(AnonymousClass001.A0j(entryA13));
            sbA0k.append("|");
            sbA0k.append(entryA13.getValue());
        }
        return sbA0k.toString();
    }
}
