package p000X;

import android.content.Context;
import android.os.Looper;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes9.dex */
public abstract class L7H {
    public static final Set A00 = Collections.newSetFromMap(new WeakHashMap());

    public Context A02() {
        return ((M8F) this).A02;
    }

    public Looper A03() {
        return ((M8F) this).A03;
    }

    public InterfaceC880048b A04(C1c2 c1c2) {
        if (!(this instanceof M8F)) {
            throw AnonymousClass001.A0p();
        }
        InterfaceC880048b interfaceC880048b = (InterfaceC880048b) ((M8F) this).A0G.get(c1c2);
        C1ZW.A03(interfaceC880048b, "Appropriate Api was not requested.");
        return interfaceC880048b;
    }

    public MYS A05() {
        M8F m8f = (M8F) this;
        C1ZW.A09(m8f.A0D(), "GoogleApiClient is not connected yet.");
        Integer num = m8f.A0E;
        boolean z = true;
        if (num != null && num.intValue() == 2) {
            z = false;
        }
        C1ZW.A09(z, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        M8O m8o = new M8O(m8f);
        if (m8f.A0G.containsKey(AbstractC47610MlF.A00)) {
            m8f.A06(new MAq(AbstractC47610MlF.A01, m8f)).A05(new O2O(m8f, m8o, m8f, false));
            return m8o;
        }
        AtomicReference atomicReference = new AtomicReference();
        O29 o29 = new O29(m8o, m8f, atomicReference);
        O2G o2g = new O2G(m8o);
        Context context = m8f.A02;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        C06A c06aA0E = ECF.A0E(0);
        C06A c06aA0E2 = ECF.A0E(0);
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        L7I l7i = AbstractC47626MlV.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        context.getMainLooper();
        context.getPackageName();
        String strA0Y = AnonymousClass001.A0Y(context);
        C33511cA c33511cA = AbstractC47610MlF.A01;
        C1ZW.A03(c33511cA, "Api must not be null");
        AbstractC44815L6u.A1J(c33511cA, null, c06aA0E2, hashSetA0x2, hashSetA0x);
        arrayListA0t.add(o29);
        arrayListA0t2.add(o2g);
        MBX mbx = m8f.A07;
        C1ZW.A03(mbx, "Handler must not be null");
        M8F m8fA00 = AbstractC47419Mho.A00(context, mbx.getLooper(), googleApiAvailability, l7i, strA0Y, arrayListA0t, arrayListA0t2, c06aA0E, c06aA0E2, hashSetA0x, hashSetA0x2);
        atomicReference.set(m8fA00);
        m8fA00.A07();
        return m8o;
    }

    public M8Q A06(M8Q m8q) {
        M8F m8f = (M8F) this;
        Map map = m8f.A0G;
        C33511cA c33511cA = m8q.A01;
        C1ZW.A08(map.containsKey(m8q.A00), AbstractC10760Rg.A0k("GoogleApiClient is not configured to use ", c33511cA != null ? c33511cA.A02 : "the API", " required for this call."));
        Lock lock = m8f.A0K;
        lock.lock();
        try {
            InterfaceC50560OYp interfaceC50560OYp = m8f.A09;
            if (interfaceC50560OYp == null) {
                throw AnonymousClass001.A0P("GoogleApiClient is not connected yet.");
            }
            if (m8f.A0L) {
                Queue queue = m8f.A0I;
                queue.add(m8q);
                while (!queue.isEmpty()) {
                    M8Q m8q2 = (M8Q) queue.remove();
                    NDC ndc = m8f.A0A;
                    ndc.A01.add(m8q2);
                    m8q2.A0B.set(ndc.A00);
                    m8q2.Cyy(Status.A06);
                }
            } else {
                m8q = interfaceC50560OYp.DN0(m8q);
            }
            return m8q;
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0077 A[Catch: all -> 0x0298, TryCatch #1 {all -> 0x0298, blocks: (B:323:0x006a, B:325:0x0077, B:326:0x007d, B:328:0x0081, B:329:0x0089, B:331:0x008f, B:335:0x00a8, B:340:0x00b5, B:341:0x00dd, B:343:0x00e3, B:346:0x00f5, B:348:0x00ff, B:349:0x0103, B:350:0x0107, B:351:0x011e, B:353:0x0124, B:355:0x0132, B:356:0x013a, B:358:0x0140, B:359:0x0148, B:404:0x0297, B:360:0x0150, B:362:0x015f, B:364:0x016d, B:368:0x017c, B:365:0x0171, B:367:0x0179, B:403:0x0291, B:369:0x017f, B:370:0x01eb, B:372:0x01f1, B:373:0x01fb, B:374:0x0203, B:376:0x0209, B:377:0x0213, B:383:0x025a, B:382:0x022e, B:380:0x0220, B:381:0x0227, B:384:0x025c, B:332:0x00a0, B:402:0x0286), top: B:414:0x006a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0081 A[Catch: all -> 0x0298, TryCatch #1 {all -> 0x0298, blocks: (B:323:0x006a, B:325:0x0077, B:326:0x007d, B:328:0x0081, B:329:0x0089, B:331:0x008f, B:335:0x00a8, B:340:0x00b5, B:341:0x00dd, B:343:0x00e3, B:346:0x00f5, B:348:0x00ff, B:349:0x0103, B:350:0x0107, B:351:0x011e, B:353:0x0124, B:355:0x0132, B:356:0x013a, B:358:0x0140, B:359:0x0148, B:404:0x0297, B:360:0x0150, B:362:0x015f, B:364:0x016d, B:368:0x017c, B:365:0x0171, B:367:0x0179, B:403:0x0291, B:369:0x017f, B:370:0x01eb, B:372:0x01f1, B:373:0x01fb, B:374:0x0203, B:376:0x0209, B:377:0x0213, B:383:0x025a, B:382:0x022e, B:380:0x0220, B:381:0x0227, B:384:0x025c, B:332:0x00a0, B:402:0x0286), top: B:414:0x006a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x00a0 A[Catch: all -> 0x0298, TryCatch #1 {all -> 0x0298, blocks: (B:323:0x006a, B:325:0x0077, B:326:0x007d, B:328:0x0081, B:329:0x0089, B:331:0x008f, B:335:0x00a8, B:340:0x00b5, B:341:0x00dd, B:343:0x00e3, B:346:0x00f5, B:348:0x00ff, B:349:0x0103, B:350:0x0107, B:351:0x011e, B:353:0x0124, B:355:0x0132, B:356:0x013a, B:358:0x0140, B:359:0x0148, B:404:0x0297, B:360:0x0150, B:362:0x015f, B:364:0x016d, B:368:0x017c, B:365:0x0171, B:367:0x0179, B:403:0x0291, B:369:0x017f, B:370:0x01eb, B:372:0x01f1, B:373:0x01fb, B:374:0x0203, B:376:0x0209, B:377:0x0213, B:383:0x025a, B:382:0x022e, B:380:0x0220, B:381:0x0227, B:384:0x025c, B:332:0x00a0, B:402:0x0286), top: B:414:0x006a, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07() {
        Integer num;
        C49886O2n c49886O2n;
        M8F m8f = (M8F) this;
        Lock lock = m8f.A0K;
        lock.lock();
        try {
            int i = 2;
            boolean z = false;
            if (m8f.A00 >= 0) {
                C1ZW.A09(AnonymousClass001.A1S(m8f.A0E), "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num2 = m8f.A0E;
                if (num2 == null) {
                    Iterator itA0u = C18O.A0u(m8f.A0G);
                    boolean zCrm = false;
                    while (itA0u.hasNext()) {
                        zCrm |= ((InterfaceC880048b) itA0u.next()).Crm();
                    }
                    m8f.A0E = Integer.valueOf(zCrm ? 1 : 3);
                } else if (num2.intValue() == 2) {
                    throw AnonymousClass001.A0P("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            Integer num3 = m8f.A0E;
            C1ZW.A02(num3);
            int iIntValue = num3.intValue();
            lock.lock();
            try {
                if (iIntValue != 3 && iIntValue != 1) {
                    if (iIntValue != 2) {
                        i = iIntValue;
                    }
                    C1ZW.A08(z, AbstractC10760Rg.A0V("Illegal sign-in mode: ", i));
                    num = m8f.A0E;
                    if (num != null) {
                        m8f.A0E = Integer.valueOf(i);
                    } else {
                        int iIntValue2 = num.intValue();
                        if (iIntValue2 != i) {
                            throw AnonymousClass001.A0P(AbstractC10760Rg.A0x("Cannot use sign-in mode: ", i != 1 ? i != 2 ? i != 3 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED", ". Mode was already set to ", iIntValue2 != 1 ? iIntValue2 != 2 ? iIntValue2 != 3 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED"));
                        }
                    }
                    if (m8f.A09 == null) {
                        Map map = m8f.A0G;
                        Iterator itA0u2 = C18O.A0u(map);
                        boolean zCrm2 = false;
                        boolean zCjk = false;
                        while (itA0u2.hasNext()) {
                            InterfaceC880048b interfaceC880048b = (InterfaceC880048b) itA0u2.next();
                            zCrm2 |= interfaceC880048b.Crm();
                            zCjk |= interfaceC880048b.Cjk();
                        }
                        int iIntValue3 = m8f.A0E.intValue();
                        if (iIntValue3 != 1) {
                            if (iIntValue3 == 2 && zCrm2) {
                                Context context = m8f.A02;
                                Lock lock2 = m8f.A0K;
                                Looper looper = m8f.A03;
                                GoogleApiAvailability googleApiAvailability = m8f.A04;
                                C34951f2 c34951f2 = m8f.A0B;
                                Map map2 = m8f.A0H;
                                L7I l7i = m8f.A05;
                                ArrayList arrayList = m8f.A0F;
                                C06A c06aA0E = ECF.A0E(0);
                                C06A c06aA0E2 = ECF.A0E(0);
                                Iterator itA12 = AnonymousClass001.A12(map);
                                InterfaceC880048b interfaceC880048b2 = null;
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    InterfaceC880048b interfaceC880048b3 = (InterfaceC880048b) entryA13.getValue();
                                    if (true == interfaceC880048b3.Cjk()) {
                                        interfaceC880048b2 = interfaceC880048b3;
                                    }
                                    boolean zCrm3 = interfaceC880048b3.Crm();
                                    Object key = entryA13.getKey();
                                    if (zCrm3) {
                                        c06aA0E.put(key, interfaceC880048b3);
                                    } else {
                                        c06aA0E2.put(key, interfaceC880048b3);
                                    }
                                }
                                C1ZW.A09(!c06aA0E.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
                                C06A c06aA0E3 = ECF.A0E(0);
                                C06A c06aA0E4 = ECF.A0E(0);
                                Iterator itA0v = C18O.A0v(map2);
                                while (itA0v.hasNext()) {
                                    C33511cA c33511cA = (C33511cA) itA0v.next();
                                    C1c2 c1c2 = c33511cA.A01;
                                    if (c06aA0E.containsKey(c1c2)) {
                                        c06aA0E3.put(c33511cA, map2.get(c33511cA));
                                    } else {
                                        if (!c06aA0E2.containsKey(c1c2)) {
                                            throw AnonymousClass001.A0P("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                                        }
                                        c06aA0E4.put(c33511cA, map2.get(c33511cA));
                                    }
                                }
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    O2C o2c = (O2C) arrayList.get(i2);
                                    if (c06aA0E3.containsKey(o2c.A00)) {
                                        arrayListA0t.add(o2c);
                                    } else {
                                        if (!c06aA0E4.containsKey(o2c.A00)) {
                                            throw AnonymousClass001.A0P("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                                        }
                                        arrayListA0t2.add(o2c);
                                    }
                                }
                                C49885O2m c49885O2m = new C49885O2m();
                                c49885O2m.A0B = Collections.newSetFromMap(new WeakHashMap());
                                c49885O2m.A04 = null;
                                c49885O2m.A05 = null;
                                c49885O2m.A0D = false;
                                c49885O2m.A00 = 0;
                                c49885O2m.A01 = context;
                                c49885O2m.A07 = m8f;
                                c49885O2m.A0C = lock2;
                                c49885O2m.A03 = looper;
                                c49885O2m.A06 = interfaceC880048b2;
                                c49885O2m.A08 = new C49886O2n(context, looper, googleApiAvailability, null, m8f, new C49883O2k(c49885O2m), null, arrayListA0t2, c06aA0E2, c06aA0E4, lock2);
                                c49885O2m.A09 = new C49886O2n(context, looper, googleApiAvailability, l7i, m8f, new C49884O2l(c49885O2m), c34951f2, arrayListA0t, c06aA0E, c06aA0E3, lock2);
                                C06A c06aA0E5 = ECF.A0E(0);
                                Iterator it = c06aA0E2.keySet().iterator();
                                while (it.hasNext()) {
                                    c06aA0E5.put(it.next(), c49885O2m.A08);
                                }
                                Iterator it2 = c06aA0E.keySet().iterator();
                                while (it2.hasNext()) {
                                    c06aA0E5.put(it2.next(), c49885O2m.A09);
                                }
                                c49885O2m.A0A = Collections.unmodifiableMap(c06aA0E5);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c49886O2n = c49885O2m;
                            }
                            m8f.A09 = c49886O2n;
                        } else {
                            if (!zCrm2) {
                                throw AnonymousClass001.A0P("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                            }
                            if (zCjk) {
                                throw AnonymousClass001.A0P("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                            }
                        }
                        c49886O2n = new C49886O2n(m8f.A02, m8f.A03, m8f.A04, m8f.A05, m8f, m8f, m8f.A0B, m8f.A0F, map, m8f.A0H, m8f.A0K);
                        m8f.A09 = c49886O2n;
                    }
                    M8F.A00(m8f);
                    lock.unlock();
                    return;
                }
                i = iIntValue;
                C1ZW.A08(z, AbstractC10760Rg.A0V("Illegal sign-in mode: ", i));
                num = m8f.A0E;
                if (num != null) {
                }
                if (m8f.A09 == null) {
                }
                M8F.A00(m8f);
                lock.unlock();
                return;
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
            z = true;
        } finally {
            lock.unlock();
        }
    }

    public void A08() {
        boolean z;
        M8F m8f = (M8F) this;
        Lock lock = m8f.A0K;
        lock.lock();
        try {
            Set set = m8f.A0A.A01;
            for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
                basePendingResult.A0B.set(null);
                synchronized (basePendingResult.A07) {
                    if (((L7H) basePendingResult.A08.get()) == null || !basePendingResult.A04) {
                        basePendingResult.A07();
                    }
                    z = basePendingResult.A03;
                }
                if (z) {
                    set.remove(basePendingResult);
                }
            }
            InterfaceC50560OYp interfaceC50560OYp = m8f.A09;
            if (interfaceC50560OYp != null) {
                interfaceC50560OYp.DN6();
            }
            Set<MTA> set2 = m8f.A06.A00;
            for (MTA mta : set2) {
                mta.A02 = null;
                mta.A01 = null;
            }
            set2.clear();
            Queue<M8Q> queue = m8f.A0I;
            for (M8Q m8q : queue) {
                m8q.A0B.set(null);
                m8q.A07();
            }
            queue.clear();
            if (m8f.A09 != null) {
                m8f.A0E();
                NRR nrr = m8f.A0D;
                nrr.A08 = false;
                nrr.A06.incrementAndGet();
            }
        } finally {
            lock.unlock();
        }
    }

    public void A09(C4H9 c4h9) {
        NRR nrr = ((M8F) this).A0D;
        C1ZW.A02(c4h9);
        synchronized (nrr.A02) {
            if (!nrr.A04.remove(c4h9)) {
                AbstractC44811L6q.A1P("unregisterConnectionCallbacks(): listener ", String.valueOf(c4h9), " not found", "GmsClientEvents");
            } else if (nrr.A07) {
                nrr.A03.add(c4h9);
            }
        }
    }

    public void A0A(InterfaceC881648u interfaceC881648u) {
        NRR nrr = ((M8F) this).A0D;
        C1ZW.A02(interfaceC881648u);
        synchronized (nrr.A02) {
            if (!nrr.A05.remove(interfaceC881648u)) {
                AbstractC44811L6q.A1P("unregisterConnectionFailedListener(): listener ", String.valueOf(interfaceC881648u), " not found", "GmsClientEvents");
            }
        }
    }

    public void A0B(M8Q m8q) {
        M8F m8f = (M8F) this;
        C33511cA c33511cA = m8q.A01;
        C1ZW.A08(m8f.A0G.containsKey(m8q.A00), AbstractC10760Rg.A0k("GoogleApiClient is not configured to use ", c33511cA != null ? c33511cA.A02 : "the API", " required for this call."));
        Lock lock = m8f.A0K;
        lock.lock();
        try {
            InterfaceC50560OYp interfaceC50560OYp = m8f.A09;
            if (interfaceC50560OYp == null) {
                m8f.A0I.add(m8q);
            } else {
                interfaceC50560OYp.DMz(m8q);
            }
        } finally {
            lock.unlock();
        }
    }

    public void A0C(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        M8F m8f = (M8F) this;
        printWriter.append((CharSequence) str).append("mContext=").println(m8f.A02);
        printWriter.append((CharSequence) str).append("mResuming=").print(m8f.A0L);
        printWriter.append(" mWorkQueue.size()=").print(m8f.A0I.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(m8f.A0A.A01.size());
        InterfaceC50560OYp interfaceC50560OYp = m8f.A09;
        if (interfaceC50560OYp != null) {
            interfaceC50560OYp.DN7(str, fileDescriptor, printWriter, strArr);
        }
    }

    public boolean A0D() {
        InterfaceC50560OYp interfaceC50560OYp = ((M8F) this).A09;
        return interfaceC50560OYp != null && interfaceC50560OYp.DN9();
    }
}
