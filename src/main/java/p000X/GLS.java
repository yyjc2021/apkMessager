package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GLS {
    public long A00;
    public String A0A;
    public int A0B;
    public HMV A0G;
    public long A01 = -1;
    public C0Js A09 = AwakeTimeSinceBootClock.INSTANCE;
    public C06A A0E = ECF.A0E(0);
    public C06A A0C = ECF.A0E(0);
    public C06A A0D = ECF.A0E(0);
    public C06A A08 = ECF.A0E(0);
    public C06A A05 = ECF.A0E(0);
    public C06A A06 = ECF.A0E(0);
    public C06A A04 = ECF.A0E(0);
    public C06A A02 = ECF.A0E(0);
    public C06A A03 = ECF.A0E(0);
    public C06A A07 = ECF.A0E(0);
    public C0SN A0F = new C0SN(0);

    private long A00(Long l, Object obj, String str) {
        C06A c06a = this.A0D;
        Number number = (Number) c06a.get(str);
        if (number == null) {
            return 0L;
        }
        long jLongValue = l.longValue() - number.longValue();
        c06a.remove(str);
        if (this.A0B != 0) {
            long jMax = jLongValue;
            C06A c06a2 = this.A05;
            Number number2 = (Number) c06a2.get(str);
            if (number2 != null) {
                jMax = Math.max(number2.longValue(), jLongValue);
            }
            c06a2.put(str, Long.valueOf(jMax));
            long jLongValue2 = jLongValue;
            C06A c06a3 = this.A08;
            Number number3 = (Number) c06a3.get(str);
            if (number3 != null) {
                jLongValue2 = jLongValue + number3.longValue();
            }
            c06a3.put(str, Long.valueOf(jLongValue2));
            C06A c06a4 = this.A02;
            if (!c06a4.containsKey(str)) {
                c06a4.put(str, Long.valueOf(jLongValue));
            }
            this.A03.put(str, Long.valueOf(jLongValue));
            this.A07.put(str, Long.valueOf(this.A01 != -1 ? TimeUnit.MILLISECONDS.toMillis(this.A09.now() - this.A01) : -1L));
            if (this.A0B != 1) {
                return jLongValue;
            }
            this.A0E.put(str, obj);
            return jLongValue;
        }
        this.A0E.put(str, obj);
        C06A c06a5 = this.A06;
        int iA01 = c06a5.get(str) != null ? AnonymousClass001.A01(c06a5.get(str)) : -1;
        C06A c06a6 = this.A04;
        int iA012 = c06a6.get(str) != null ? AnonymousClass001.A01(c06a6.get(str)) : -1;
        if (jLongValue < this.A00) {
            return jLongValue;
        }
        String str2 = this.A0A;
        Preconditions.checkNotNull(str2);
        C24750yX.A0G(str2, 1);
        Preconditions.checkNotNull(obj);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0F.contains(str);
        long millis = this.A01 != -1 ? TimeUnit.MILLISECONDS.toMillis(this.A09.now() - this.A01) : -1L;
        C34075G3l c34075G3l = new C34075G3l();
        c34075G3l.A03 = jLongValue;
        c34075G3l.A01 = iA01;
        c34075G3l.A00 = iA012;
        c34075G3l.A04 = obj;
        c34075G3l.A02 = millis;
        this.A0G.DLp(c34075G3l);
        return jLongValue;
    }

    public long A01(Long l, Object obj, String str) {
        Preconditions.checkNotNull(this.A0G, "Must init with a valid delegate first!");
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(l);
        if (this.A0A != null) {
            return A00(l, obj, str);
        }
        return 0L;
    }

    public void A02() {
        Preconditions.checkNotNull(this.A0G, "Must init with a valid delegate first!");
        if (this.A0A == null) {
            this.A0A = UUID.randomUUID().toString();
            this.A01 = this.A09.now();
        }
    }

    public void A03(HMV hmv, int i, long j) {
        this.A0G = hmv;
        this.A0B = i;
        this.A00 = j;
    }

    public void A04(Integer num, Integer num2, Long l, Object obj, String str) {
        Preconditions.checkNotNull(this.A0G, "Must init with a valid delegate first!");
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(l);
        if (this.A0A != null) {
            int iIntValue = num.intValue();
            C06A c06a = this.A06;
            Number number = (Number) c06a.get(str);
            if (number != null) {
                iIntValue = Math.max(number.intValue(), iIntValue);
            }
            c06a.put(str, Integer.valueOf(iIntValue));
            int iIntValue2 = num2.intValue();
            C06A c06a2 = this.A04;
            Number number2 = (Number) c06a2.get(str);
            if (number2 != null) {
                iIntValue2 = Math.max(number2.intValue(), iIntValue2);
            }
            c06a2.put(str, Integer.valueOf(iIntValue2));
            C06A c06a3 = this.A0D;
            if (c06a3.containsKey(str)) {
                C18960nH.A0F("RankingImpressionLoggingManager", "Previous impression has not stopped yet, check your logging logic");
                return;
            }
            c06a3.put(str, l);
            C06A c06a4 = this.A0C;
            Number number3 = (Number) c06a4.get(str);
            c06a4.put(str, Integer.valueOf(number3 != null ? 1 + number3.intValue() : 1));
            if (this.A0B == 0 || !this.A0E.containsKey(str)) {
                this.A0E.put(str, obj);
            }
        }
    }

    public void A05(Long l) {
        Preconditions.checkNotNull(this.A0G, "Must init with a valid delegate first!");
        Preconditions.checkNotNull(l, "Timestamp is null!");
        if (this.A0A != null) {
            C06A c06a = this.A0E;
            Iterator it = c06a.keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                Object obj = c06a.get(strA0h);
                A00(l, obj, strA0h);
                if (this.A0B != 0) {
                    this.A0C.get(strA0h);
                    this.A05.get(strA0h);
                    C06A c06a2 = this.A06;
                    int iA01 = c06a2.get(strA0h) != null ? AnonymousClass001.A01(c06a2.get(strA0h)) : -1;
                    C06A c06a3 = this.A04;
                    int iA012 = c06a3.get(strA0h) != null ? AnonymousClass001.A01(c06a3.get(strA0h)) : -1;
                    long jA07 = AnonymousClass001.A07(this.A08.get(strA0h));
                    this.A02.get(strA0h);
                    this.A03.get(strA0h);
                    C06A c06a4 = this.A07;
                    long jA072 = c06a4.containsKey(strA0h) ? AnonymousClass001.A07(c06a4.get(strA0h)) : -1L;
                    if (jA07 >= this.A00) {
                        String str = this.A0A;
                        Preconditions.checkNotNull(str);
                        C24750yX.A0G(str, 1);
                        Preconditions.checkNotNull(obj);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0F.contains(strA0h);
                        C34075G3l c34075G3l = new C34075G3l();
                        c34075G3l.A03 = jA07;
                        c34075G3l.A01 = iA01;
                        c34075G3l.A00 = iA012;
                        c34075G3l.A04 = obj;
                        c34075G3l.A02 = jA072;
                        this.A0G.DLp(c34075G3l);
                    }
                }
            }
            this.A0A = null;
            c06a.clear();
            this.A0C.clear();
            this.A0D.clear();
            this.A08.clear();
            this.A05.clear();
            this.A06.clear();
            this.A04.clear();
            this.A02.clear();
            this.A03.clear();
            this.A0F.clear();
        }
    }
}
