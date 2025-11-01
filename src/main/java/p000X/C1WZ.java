package p000X;

import android.content.SharedPreferences;
import android.util.Base64;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Strings;
import com.google.common.base.Supplier;
import com.google.common.base.Ticker;
import com.google.common.util.concurrent.ListenableFuture;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1WZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1WZ {
    public long A00;
    public Integer A01;
    public final C4IN A02;
    public final Object A03;
    public final String A04;
    public final ArrayList A05;
    public final Map A06;
    public final Ticker A07;
    public final Executor A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0182 A[Catch: Exception -> 0x01b6, TRY_LEAVE, TryCatch #1 {Exception -> 0x01b6, blocks: (B:41:0x0109, B:43:0x0111, B:46:0x0121, B:48:0x0130, B:49:0x0132, B:50:0x0138, B:52:0x014a, B:53:0x0152, B:55:0x0158, B:57:0x0164, B:58:0x016e, B:61:0x0182, B:62:0x0185, B:63:0x018c, B:65:0x0192, B:69:0x01a5, B:67:0x019a, B:72:0x01ae, B:68:0x019e, B:71:0x01a7, B:59:0x017d), top: B:85:0x0109, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1WZ(final C1WX c1wx, final C1WW c1ww, final Ticker ticker, String str, final Executor executor, long j, boolean z, boolean z2) throws Throwable {
        ?? arrayList;
        List listA0p;
        Throwable unknownHostException;
        InetAddress byAddress;
        long j2 = j;
        C24750yX.A0G(executor, 1);
        HashMap map = new HashMap();
        this.A06 = map;
        this.A05 = new ArrayList();
        this.A03 = new Object();
        this.A01 = C0RG.A00;
        this.A04 = str;
        this.A07 = ticker;
        this.A08 = executor;
        j2 = j == 0 ? 1000000000L : j2;
        long nanos = -1;
        long nanos2 = -1;
        Supplier supplier = C31701Wa.A0F;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (z2) {
            if (!(j2 > 0)) {
                throw new IllegalArgumentException(Strings.lenientFormat("duration must be positive: %s %s", Long.valueOf(j2), timeUnit));
            }
            nanos2 = timeUnit.toNanos(j2);
        } else {
            if (!(j2 >= 0)) {
                throw new IllegalArgumentException(Strings.lenientFormat("duration cannot be negative: %s %s", Long.valueOf(j2), timeUnit));
            }
            nanos = timeUnit.toNanos(j2);
        }
        final long j3 = j2;
        this.A02 = new C31851Ww(new ConcurrentMapC31751Wg(supplier, ticker, new C3Jf() { // from class: X.1Wf
            @Override // p000X.C3Jf
            public /* bridge */ /* synthetic */ ListenableFuture A00(Object obj, Object obj2) {
                final String str2 = (String) obj;
                C24750yX.A0G(str2, 0);
                final C1WX c1wx2 = c1wx;
                final C1WZ c1wz = this.A01;
                final Ticker ticker2 = ticker;
                final C1WW c1ww2 = c1ww;
                C54802cN c54802cN = new C54802cN(new Callable() { // from class: X.2cM
                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() throws Throwable {
                        C1WX c1wx3 = c1wx2;
                        String str3 = str2;
                        List listA02 = c1wx3.A02(str3, "cache_reload");
                        C1WZ c1wz2 = c1wz;
                        Ticker ticker3 = ticker2;
                        c1wz2.A00 = ticker3.read();
                        C54452bl c54452blA00 = AbstractC54442bk.A00();
                        String strA00 = AbstractC54822cP.A00(c1wx3.A00);
                        synchronized (c54452blA00.A03) {
                            c54452blA00.A02 = strA00;
                        }
                        C1WW c1ww3 = c1ww2;
                        String strA002 = AbstractC55972ek.A00(ticker3.read(), listA02);
                        C24750yX.A0G(strA002, 1);
                        SharedPreferences sharedPreferences = c1ww3.A00.getSharedPreferences("act_dns_cache", 0);
                        C24750yX.A0C(sharedPreferences);
                        sharedPreferences.edit().putString(str3, strA002).apply();
                        return listA02;
                    }
                });
                executor.execute(c54802cN);
                return c54802cN;
            }

            @Override // p000X.C3Jf
            public /* bridge */ /* synthetic */ Object A01(Object obj) throws Throwable {
                Object objRemove;
                String str2 = (String) obj;
                C24750yX.A0G(str2, 0);
                C1WZ c1wz = this.A01;
                Map map2 = c1wz.A06;
                synchronized (map2) {
                    objRemove = map2.remove(str2);
                }
                C31861Wx c31861Wx = (C31861Wx) objRemove;
                if (c31861Wx != null) {
                    long j4 = j3;
                    Ticker ticker2 = ticker;
                    long j5 = c31861Wx.A00;
                    if (j5 + j4 < ticker2.read()) {
                        ArrayList arrayList2 = c1wz.A05;
                        synchronized (arrayList2) {
                            arrayList2.add(str2);
                        }
                    }
                    synchronized (c1wz.A03) {
                        c1wz.A01 = C0RG.A0u;
                    }
                    c1wz.A00 = j5;
                    return c31861Wx.A01;
                }
                C1WX c1wx2 = c1wx;
                List listA02 = c1wx2.A02(str2, "cache_load");
                synchronized (c1wz.A03) {
                    c1wz.A01 = c1wx2.A00;
                }
                C1WW c1ww2 = c1ww;
                String strA00 = AbstractC55972ek.A00(ticker.read(), listA02);
                C24750yX.A0G(strA00, 1);
                SharedPreferences sharedPreferences = c1ww2.A00.getSharedPreferences("act_dns_cache", 0);
                C24750yX.A0C(sharedPreferences);
                sharedPreferences.edit().putString(str2, strA00).apply();
                return listA02;
            }
        }, new C4LO() { // from class: X.1We
            @Override // p000X.C4LO
            public void CP2(C54772cK c54772cK) {
                if (c54772cK.cause != EnumC55982el.A03) {
                    C1WW c1ww2 = c1ww;
                    String str2 = (String) c54772cK.getKey();
                    SharedPreferences sharedPreferences = c1ww2.A00.getSharedPreferences("act_dns_cache", 0);
                    C24750yX.A0C(sharedPreferences);
                    sharedPreferences.edit().remove(str2).apply();
                }
            }
        }, nanos, nanos2));
        if (z) {
            long j4 = ticker.read();
            SharedPreferences sharedPreferences = c1ww.A00.getSharedPreferences("act_dns_cache", 0);
            C24750yX.A0C(sharedPreferences);
            Map<String, ?> all = sharedPreferences.getAll();
            if (all != null && !all.isEmpty()) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key == null) {
                        C24750yX.A0K(key, "null cannot be cast to non-null type kotlin.String");
                    } else if (value == null) {
                        C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.String");
                    } else {
                        map2.put(key, value);
                    }
                    throw C0RU.createAndThrow();
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    String str3 = (String) entry2.getValue();
                    long j5 = j4;
                    C24750yX.A0G(str2, 1);
                    if (str3 != null && str3.length() != 0) {
                        try {
                            int iA04 = AbstractC18130li.A04(str3, ';', 0);
                            if (iA04 != -1) {
                                String strSubstring = str3.substring(0, iA04);
                                C24750yX.A0C(strSubstring);
                                long j6 = Long.parseLong(strSubstring);
                                j5 = j6 <= j4 ? j6 : j5;
                                String strSubstring2 = str3.substring(iA04 + 1);
                                C24750yX.A0C(strSubstring2);
                                if (strSubstring2.length() == 0) {
                                    arrayList = C17700kr.A00;
                                } else {
                                    List listA04 = new C03L(";").A04(strSubstring2, 0);
                                    if (listA04.isEmpty()) {
                                        listA0p = C17700kr.A00;
                                        String[] strArr = (String[]) listA0p.toArray(new String[0]);
                                        arrayList = new ArrayList(strArr.length);
                                        while (i < r10) {
                                        }
                                    } else {
                                        ListIterator listIterator = listA04.listIterator(listA04.size());
                                        while (listIterator.hasPrevious()) {
                                            if (((String) listIterator.previous()).length() != 0) {
                                                listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                                                break;
                                            }
                                        }
                                        listA0p = C17700kr.A00;
                                        String[] strArr2 = (String[]) listA0p.toArray(new String[0]);
                                        arrayList = new ArrayList(strArr2.length);
                                        for (String str4 : strArr2) {
                                            try {
                                                try {
                                                    byte[] bArrDecode = Base64.decode(str4, 3);
                                                    C24750yX.A0C(bArrDecode);
                                                    byAddress = InetAddress.getByAddress(str2, bArrDecode);
                                                } catch (UnknownHostException e) {
                                                    C18960nH.A0H("InetAddressUtils", "Failed to decode InetAddress", e);
                                                }
                                            } catch (IllegalArgumentException unused) {
                                                unknownHostException = new UnknownHostException("Failed to decodeSingleAddress an InetAddress");
                                            }
                                            if (byAddress == null) {
                                                C24750yX.A08();
                                                unknownHostException = C0RU.createAndThrow();
                                                throw unknownHostException;
                                            }
                                            arrayList.add(byAddress);
                                        }
                                    }
                                }
                                map.put(str2, new C31861Wx(arrayList, j5));
                            } else {
                                continue;
                            }
                        } catch (Exception e2) {
                            C18960nH.A0H("DnsCacheEntry", "Failed to deserialize cache entry", e2);
                        }
                    }
                }
            }
            map.size();
        }
        A00(this, str);
    }

    public static final void A00(final C1WZ c1wz, String str) {
        for (final String str2 : AbstractC18130li.A0N(str, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0)) {
            if (str2.length() != 0) {
                C31861Wx c31861Wx = (C31861Wx) c1wz.A06.remove(str2);
                if (c31861Wx != null) {
                    c1wz.A02.Cju(str2, c31861Wx.A01);
                }
                c1wz.A08.execute(new Runnable() { // from class: X.3Y4
                    public static final String __redex_internal_original_name = "DnsResolver$preWarmUpHost$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        this.A00.A02.Clq(str2);
                    }
                });
            }
        }
    }

    public final List A01(String str) throws Throwable {
        try {
            try {
                Object obj = this.A03;
                synchronized (obj) {
                    try {
                        this.A01 = C0RG.A0j;
                    } finally {
                    }
                }
                C4IN c4in = this.A02;
                Object obj2 = c4in.get(str);
                C24750yX.A0C(obj2);
                List list = (List) obj2;
                if (this.A00 != 0) {
                    AbstractC54442bk.A00().A00 = this.A07.read() - this.A00;
                }
                ArrayList arrayList = this.A05;
                synchronized (arrayList) {
                    try {
                        if (!arrayList.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList(arrayList);
                            arrayList.clear();
                            Iterator it = arrayList2.iterator();
                            C24750yX.A0C(it);
                            while (it.hasNext()) {
                                Object next = it.next();
                                C24750yX.A0C(next);
                                c4in.Clq(next);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                synchronized (obj) {
                    C54452bl c54452blA00 = AbstractC54442bk.A00();
                    String strA00 = AbstractC54822cP.A00(this.A01);
                    synchronized (c54452blA00.A03) {
                        c54452blA00.A01 = strA00;
                    }
                }
                return list;
            } catch (Throwable th2) {
                synchronized (this.A03) {
                    C54452bl c54452blA002 = AbstractC54442bk.A00();
                    String strA002 = AbstractC54822cP.A00(this.A01);
                    synchronized (c54452blA002.A03) {
                        c54452blA002.A01 = strA002;
                        throw th2;
                    }
                }
            }
        } catch (ExecutionException e) {
            synchronized (this.A03) {
                try {
                    this.A01 = C0RG.A00;
                    Throwable cause = e.getCause();
                    while (cause != null && (cause instanceof ExecutionException)) {
                        cause = ((ExecutionException) cause).getCause();
                    }
                    if (cause instanceof UnknownHostException) {
                        throw cause;
                    }
                    throw new UnknownHostException(cause != null ? cause.getMessage() : null);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }
}
