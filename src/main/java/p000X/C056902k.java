package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import com.facebook.common.dextricks.StringTreeSet;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.02k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C056902k implements InterfaceC056402f {
    public static C0NJ A0E;
    public static final Object A0F = new Object();
    public static final Handler A0G = new Handler(Looper.getMainLooper());
    public Throwable A00;
    public final int A01;
    public final C057102n A02;
    public final C057002m A03;
    public final Object A04;
    public final String A05;
    public final Thread A06;
    public final Map A07;
    public final Map A08;
    public final Map A09;
    public final CountDownLatch A0A;
    public final Executor A0B;
    public final AtomicBoolean A0C;
    public volatile boolean A0D;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.02k) */
    public static final synchronized void A04(C056902k c056902k, Set set) {
        synchronized (c056902k) {
            Throwable th = new Throwable("commit stack");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                c056902k.A06(th, c056902k.A07);
                Map map = (Map) c056902k.A09.get(str);
                if (map != null) {
                    c056902k.A06(th, map);
                }
            }
            c056902k.A00 = null;
        }
    }

    @Override // p000X.InterfaceC056402f
    public double AkM(String str, double d) {
        C24750yX.A0G(str, 0);
        A03(this);
        synchronized (this.A04) {
            try {
                Double d2 = (Double) this.A08.get(str);
                if (d2 != null) {
                    d = d2.doubleValue();
                }
            } catch (ClassCastException e) {
                throw A00(e, str);
            }
        }
        return d;
    }

    @Override // p000X.InterfaceC056402f
    public boolean contains(String str) {
        boolean zContainsKey;
        C24750yX.A0G(str, 0);
        A03(this);
        synchronized (this.A04) {
            zContainsKey = this.A08.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // p000X.InterfaceC056402f
    public float getFloat(String str, float f) {
        C24750yX.A0G(str, 0);
        A03(this);
        synchronized (this.A04) {
            try {
                Float f2 = (Float) this.A08.get(str);
                if (f2 != null) {
                    f = f2.floatValue();
                }
            } catch (ClassCastException e) {
                throw A00(e, str);
            }
        }
        return f;
    }

    @Override // p000X.InterfaceC056402f
    public int getInt(String str, int i) {
        C24750yX.A0G(str, 0);
        A03(this);
        synchronized (this.A04) {
            try {
                Integer num = (Integer) this.A08.get(str);
                if (num != null) {
                    i = num.intValue();
                }
            } catch (ClassCastException e) {
                throw A00(e, str);
            }
        }
        return i;
    }

    @Override // p000X.InterfaceC056402f
    public long getLong(String str, long j) {
        C24750yX.A0G(str, 0);
        A03(this);
        synchronized (this.A04) {
            try {
                Long l = (Long) this.A08.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            } catch (ClassCastException e) {
                throw A00(e, str);
            }
        }
        return j;
    }

    @Override // p000X.InterfaceC056402f
    public String getString(String str, String str2) {
        C24750yX.A0G(str, 0);
        A03(this);
        synchronized (this.A04) {
            try {
                String str3 = (String) this.A08.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            } catch (ClassCastException e) {
                throw A00(e, str);
            }
        }
        return str2;
    }

    @Override // p000X.InterfaceC056402f
    public Set getStringSet(String str, Set set) {
        C24750yX.A0G(str, 0);
        A03(this);
        synchronized (this.A04) {
            try {
                Set set2 = (Set) this.A08.get(str);
                if (set2 != null) {
                    set = set2;
                }
            } catch (ClassCastException e) {
                throw A00(e, str);
            }
        }
        return set;
    }

    public /* synthetic */ C056902k(String str, Executor executor, InterfaceC12750aj interfaceC12750aj, int i, boolean z) {
        C057002m c057002m = new C057002m();
        C24750yX.A0G(str, 1);
        this.A05 = str;
        this.A03 = c057002m;
        this.A04 = new Object();
        this.A02 = new C057102n(interfaceC12750aj);
        this.A09 = new HashMap();
        this.A07 = new HashMap();
        this.A08 = new HashMap();
        this.A0C = new AtomicBoolean(false);
        this.A0B = executor;
        this.A01 = i;
        this.A0A = new CountDownLatch(1);
        if (z) {
            this.A06 = null;
            A02(this);
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.02o
            public static final String __redex_internal_original_name = "LightSharedPreferencesImpl$1";

            @Override // java.lang.Runnable
            public final void run() {
                C056902k c056902k = this.A00;
                Thread thread = c056902k.A03.A00;
                thread.setPriority(thread.getPriority());
                C056902k.A02(c056902k);
            }
        };
        String strA0Z = AbstractC10760Rg.A0Z("LSP-", A01(str));
        C24750yX.A0G(strA0Z, 1);
        Thread thread = new Thread(runnable, strA0Z);
        this.A06 = thread;
        A05(thread, Math.max(c057002m.A00.getPriority() - 1, 1));
        thread.start();
    }

    private final RuntimeException A00(Exception exc, String str) {
        return new RuntimeException(AbstractC10760Rg.A0x("LightSharedPreferences threw an exception for Key: ", str, "; Raw file: ", this.A02.A02()), exc);
    }

    public static final void A02(C056902k c056902k) {
        AbstractC11170Te.A02("LightSharedPreferences.tryLoadSharedPreference", -920483182);
        String strA0Z = AbstractC10760Rg.A0Z("LightSharedPreferences.init: ", A01(c056902k.A05));
        String strSubstring = strA0Z.substring(0, Math.min(strA0Z.length(), StringTreeSet.OFFSET_BASE_ENCODING));
        C24750yX.A0C(strSubstring);
        AbstractC11170Te.A02(strSubstring, 1892377166);
        try {
            synchronized (c056902k.A04) {
                c056902k.A02.A03(c056902k.A08);
            }
            c056902k.A0D = true;
            c056902k.A0A.countDown();
            AbstractC11170Te.A00(1833888170);
            AbstractC11170Te.A00(-618759441);
        } catch (Throwable th) {
            c056902k.A0D = true;
            c056902k.A0A.countDown();
            AbstractC11170Te.A00(1811264345);
            AbstractC11170Te.A00(1130815603);
            throw th;
        }
    }

    public static final void A03(C056902k c056902k) {
        if (c056902k.A0D) {
            return;
        }
        CountDownLatch countDownLatch = c056902k.A0A;
        if (countDownLatch.getCount() == 1) {
            StrictMode.noteSlowCall("Blocked on LightSharedPreferences Init");
        }
        String strA0Z = AbstractC10760Rg.A0Z("LightSharedPreferences.waitIfNotLoaded: ", A01(c056902k.A05));
        String strSubstring = strA0Z.substring(0, Math.min(strA0Z.length(), StringTreeSet.OFFSET_BASE_ENCODING));
        C24750yX.A0C(strSubstring);
        AbstractC11170Te.A02(strSubstring, 1141194875);
        while (!c056902k.A0D) {
            Thread thread = c056902k.A06;
            if (thread != null && thread.getState() != Thread.State.TERMINATED) {
                int priority = c056902k.A03.A00.getPriority();
                synchronized (c056902k) {
                    if (priority > thread.getPriority()) {
                        A05(thread, priority);
                    }
                }
            }
            try {
                continue;
                countDownLatch.await();
                break;
            } catch (InterruptedException unused) {
            }
        }
        C0NJ c0nj = A0E;
        if (c0nj != null) {
            c0nj.Ced(c056902k);
        }
        AbstractC11170Te.A00(319702124);
    }

    public static final String A01(String str) {
        boolean z;
        StringBuilder sb = new StringBuilder(str.length());
        char[] charArray = str.toCharArray();
        C24750yX.A0C(charArray);
        int length = charArray.length;
        int i = 0;
        boolean z2 = false;
        while (i < length) {
            char c = charArray[i];
            if (C24750yX.A00(c, 57) > 0 || C24750yX.A00(c, 48) < 0) {
                z = false;
            } else {
                z = true;
                if (z2) {
                    i++;
                    z2 = z;
                } else {
                    c = '#';
                }
            }
            sb.append(c);
            i++;
            z2 = z;
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    public static final void A05(Thread thread, int i) {
        try {
            thread.setPriority(i);
        } catch (IllegalArgumentException e) {
            if (thread.getState() != Thread.State.TERMINATED) {
                throw new IllegalArgumentException(AbstractC10760Rg.A0H(i, "Failed to set thread priority - thread state:", thread.getState().name(), " priority:"), e);
            }
        }
    }

    private final void A06(final Throwable th, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            entryA13.getKey();
            ((Handler) entryA13.getValue()).post(new Runnable() { // from class: X.0n8
                public static final String __redex_internal_original_name = "LightSharedPreferencesImpl$notifyListeners$1";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A00 = th;
                    throw AnonymousClass001.A0R("onSharedPreferenceChanged");
                }
            });
        }
    }

    @Override // p000X.InterfaceC056402f
    public C06F AQD() {
        A03(this);
        return new C06F(this);
    }

    @Override // p000X.InterfaceC056402f
    public HashMap AYZ() {
        HashMap map;
        A03(this);
        synchronized (this.A04) {
            map = new HashMap(this.A08);
        }
        return map;
    }

    @Override // p000X.InterfaceC056402f
    public boolean getBoolean(String str, boolean z) {
        A03(this);
        synchronized (this.A04) {
            try {
                Boolean bool = (Boolean) this.A08.get(str);
                if (bool != null) {
                    z = bool.booleanValue();
                }
            } catch (ClassCastException e) {
                throw A00(e, str);
            }
        }
        return z;
    }
}
