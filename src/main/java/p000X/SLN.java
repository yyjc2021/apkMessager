package p000X;

import android.os.SystemClock;
import android.util.SparseArray;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SLN extends C13J {
    public static final Map A05 = Collections.unmodifiableMap(new C59897TzW(0));
    public static final Map A06 = Collections.unmodifiableMap(new C59897TzW(1));
    public C58162j1 A00;
    public JYH A01;
    public SkX A02;
    public C59158TjM A03;
    public C10l A04;

    /* JADX WARN: Removed duplicated region for block: B:57:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C11L A00(SLN sln, AnonymousClass130 anonymousClass130, AnonymousClass132 anonymousClass132, Integer num, String str, String str2, byte[] bArr, int i, int i2, long j) {
        C59153TjH c59153TjH;
        int iIntValue;
        if ("/send_message2".equals(str) || "/t_sm".equals(str)) {
            ((AtomicLong) ((AnonymousClass121) sln.A0E.A05(C12A.class)).A01(AnonymousClass129.MessageSendAttempt)).incrementAndGet();
        }
        C14F c14f = sln.A12;
        Number numberA0m = C18N.A0m(str, A05);
        if (i2 > 0) {
            numberA0m = Integer.valueOf(i2);
        }
        if (numberA0m == null || (iIntValue = numberA0m.intValue()) <= 0) {
            c59153TjH = null;
        } else {
            SkX skX = sln.A02;
            Number number = (Number) A06.get(str);
            if (number != null) {
                long jLongValue = number.longValue();
                if (jLongValue == 0) {
                    jLongValue = -1;
                }
                int andIncrement = skX.A03.getAndIncrement();
                long jNow = skX.A01.now();
                c59153TjH = new C59153TjH();
                c59153TjH.A09 = AbstractC36437HSs.A16();
                c59153TjH.A08 = str;
                c59153TjH.A0A = bArr;
                c59153TjH.A06 = num;
                c59153TjH.A05 = anonymousClass132;
                c59153TjH.A01 = i;
                c59153TjH.A04 = j;
                c59153TjH.A00 = andIncrement;
                c59153TjH.A07 = str2;
                c59153TjH.A02 = jNow;
                c59153TjH.A03 = jLongValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                SparseArray sparseArray = skX.A00;
                synchronized (sparseArray) {
                    sparseArray.put(c59153TjH.A00, c59153TjH);
                }
                C12O c12oSchedule = skX.A02.schedule(new RunnableC59665Tuv(c59153TjH, skX), TimeUnit.SECONDS, c59153TjH.A01);
                C11M.A01(c12oSchedule);
                C11M.A02(AnonymousClass001.A1T(c59153TjH.A0B));
                c59153TjH.A0B = c12oSchedule;
                if (c14f != null && c14f.A06()) {
                    sln.A06(c59153TjH, c14f, iIntValue);
                }
            }
        }
        return c59153TjH != null ? C11L.A01(c59153TjH) : super.A0Q(anonymousClass130, anonymousClass132, num, str, str2, bArr, i, j);
    }

    private boolean A06(C59153TjH c59153TjH, C14F c14f, int i) {
        String str = c59153TjH.A08;
        EnumC262814n enumC262814n = EnumC262814n.PUBACK;
        int andIncrement = C14F.A0j.getAndIncrement() & 65535;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = c59153TjH.A00;
        int i3 = c59153TjH.A09.get();
        final C259213c c259213c = new C259213c(c14f, enumC262814n, str, andIncrement, jElapsedRealtime);
        c259213c.A00 = i2;
        c259213c.A01 = i3;
        Integer num = c59153TjH.A06;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            final C13V c13v = this.A0P;
            int i4 = c59153TjH.A01;
            RunnableC59690Tvc runnableC59690Tvc = new RunnableC59690Tvc(this, c59153TjH, c259213c);
            Map map = c13v.A05;
            synchronized (map) {
                Integer numValueOf = Integer.valueOf(((C13R) c259213c).A01);
                if (map.containsKey(numValueOf)) {
                    return true;
                }
                map.put(numValueOf, c259213c);
                C12O c12oSchedule = c13v.A04.schedule(new Runnable() { // from class: X.13U
                    public static final String __redex_internal_original_name = "MqttOperationManager$3";

                    @Override // java.lang.Runnable
                    public void run() {
                        C13V.A00(c259213c, c13v);
                    }
                }, TimeUnit.SECONDS, i4);
                c259213c.A02(c12oSchedule);
                c12oSchedule.addListener(runnableC59690Tvc, c13v.A03);
            }
        }
        if (i > 0) {
            c259213c.A02 = this.A02.A02.schedule(new RunnableC59691Tvd(this, c59153TjH, c259213c), TimeUnit.MILLISECONDS, i);
        }
        C254511h c254511hA00 = this.A0B.A00();
        try {
            c14f.A05(c254511hA00, c59153TjH.A05, num, str, c59153TjH.A07, c59153TjH.A0A, ((C13R) c259213c).A01, c59153TjH.A04);
            if (num != num2) {
                c259213c.A00();
                this.A02.A01(c59153TjH.A00);
            }
            return true;
        } catch (C14W e) {
            C18960nH.A0R("MqttConnectionManager", e, "exception/publish");
            A0A(c14f, C14T.A0J, num2);
            return false;
        }
    }

    @Override // p000X.C13J
    public C11L A0Q(AnonymousClass130 anonymousClass130, AnonymousClass132 anonymousClass132, Integer num, String str, String str2, byte[] bArr, int i, long j) {
        return A00(this, anonymousClass130, anonymousClass132, num, str, str2, bArr, i, 0, j);
    }

    @Override // p000X.C13J
    public synchronized List A0R() {
        ArrayList arrayListA0t;
        arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.A02.A00().iterator();
        while (it.hasNext()) {
            it.next();
        }
        return arrayListA0t;
    }

    @Override // p000X.C13J
    public void A0S(Boolean bool) {
        if (bool != null) {
            this.A01.A02(bool.booleanValue(), false);
        }
    }

    @Override // p000X.C13J
    public void A0T(Boolean bool) {
        if (bool != null) {
            this.A01.A02(bool.booleanValue(), false);
        }
    }

    @Override // p000X.C13J
    public void A0U(Boolean bool) {
        if (bool != null) {
            JYH jyh = this.A01;
            boolean zBooleanValue = bool.booleanValue();
            jyh.A02(zBooleanValue, true);
            this.A00.A03(C1BN.A06(C18Q.A09()), zBooleanValue);
        }
    }

    @Override // p000X.C13J
    public void A0V(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("publishId");
        }
    }

    @Override // p000X.C13J
    public void A0W(List list) {
        C14F c14f = this.A12;
        if (c14f != null) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            if (list != null) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("publishId");
                }
            }
            Iterator it2 = this.A02.A00().iterator();
            while (it2.hasNext()) {
                C59153TjH c59153TjH = (C59153TjH) it2.next();
                if (!hashSetA0x.contains(Integer.valueOf(c59153TjH.A00))) {
                    c59153TjH.A09.incrementAndGet();
                    if (!A06(c59153TjH, c14f, 0)) {
                        return;
                    }
                }
            }
        }
    }

    @Override // p000X.C13J
    public boolean A0X(List list) {
        return A0Z(0, list);
    }

    @Override // p000X.C13J
    public boolean A0Y(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(((SubscribeTopic) it.next()).A01);
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Object obj = C0C5.A01.get(next);
                if (obj != null) {
                    arrayListA0t2.add(obj);
                } else {
                    arrayListA0t3.add(next);
                }
            }
            C59193Tjv c59193Tjv = new C59193Tjv();
            c59193Tjv.unsubscribeTopics = arrayListA0t2;
            c59193Tjv.unsubscribeGenericTopics = arrayListA0t3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                C11L c11lA00 = A00(this, null, null, C0RG.A01, "/unsubscribe", null, ECI.A0e().A00(c59193Tjv), this.A0F.A03().A0M, 0, 0L);
                boolean zA04 = c11lA00.A04();
                if (zA04) {
                    this.A14.CaP(list, ((C13Q) c11lA00.A03()).B3N());
                    return zA04;
                }
            } catch (C79233mE e) {
                throw new UnsupportedOperationException(e);
            }
        } catch (C14W | UnsupportedOperationException unused) {
            if (0 != 0) {
                return false;
            }
        }
        return super.A0Y(list);
    }

    public boolean A0Z(int i, List list) {
        C59192Tju c59192Tju;
        if (list == null || list.isEmpty()) {
            return false;
        }
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SubscribeTopic subscribeTopic = (SubscribeTopic) it.next();
                String str = subscribeTopic.A01;
                Object obj = C0C5.A01.get(str);
                if (obj != null) {
                    arrayListA0t.add(obj);
                } else {
                    Integer numValueOf = Integer.valueOf(subscribeTopic.A00);
                    C59191Tjt c59191Tjt = new C59191Tjt();
                    c59191Tjt.topicName = str;
                    c59191Tjt.qualityOfService = numValueOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t2.add(c59191Tjt);
                }
            }
            c59192Tju = new C59192Tju();
            c59192Tju.subscribeTopics = arrayListA0t;
            c59192Tju.subscribeGenericTopics = arrayListA0t2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } catch (C14W | UnsupportedOperationException unused) {
            if (0 != 0) {
                return false;
            }
        }
        try {
            byte[] bArrA00 = ECI.A0e().A00(c59192Tju);
            if (bArrA00 != null) {
                C11L c11lA00 = A00(this, null, null, C0RG.A01, AnonymousClass000.A00(164), null, bArrA00, this.A0F.A03().A0M, i, 0L);
                boolean zA04 = c11lA00.A04();
                if (zA04) {
                    this.A14.CaO(list, ((C13Q) c11lA00.A03()).B3N());
                    return zA04;
                }
            }
            return super.A0X(list);
        } catch (C79233mE e) {
            throw new UnsupportedOperationException(e);
        }
    }
}
