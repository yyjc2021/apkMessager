package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.3iz */
/* loaded from: classes3.dex */
public final class C77573iz {
    public static final AnonymousClass289 A0H;
    public InterfaceC76223ei A00;
    public AbstractC89004Da A01;
    public Function1 A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C77593j3 A09;
    public final C3j2 A0A;
    public final Map A0B;
    public final Map A0C;
    public final Map A0D;
    public final Set A0E;
    public final Set A0F;
    public final ReentrantReadWriteLock A0G;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0H = new AnonymousClass289(C77583j0.class, "TypingIndicator");
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.3j3] */
    public C77573iz(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A08 = C273318u.A00(68266);
        this.A07 = C273518x.A00(65608);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 16585);
        Integer num = C1C7.A00;
        this.A0A = ((C3j1) new C29931Lm(fbUserSession, 69089).get()).A00;
        this.A05 = C273518x.A00(16436);
        this.A0G = new ReentrantReadWriteLock();
        this.A0D = new LinkedHashMap();
        this.A0F = new LinkedHashSet();
        this.A0B = new LinkedHashMap();
        this.A0E = new LinkedHashSet();
        this.A0C = new LinkedHashMap();
        this.A09 = new AnonymousClass499() { // from class: X.3j3
            @Override // p000X.AnonymousClass499
            public AnonymousClass289 Auy() {
                return C77573iz.A0H;
            }

            @Override // p000X.AnonymousClass499
            public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) {
                C24750yX.A0G(threadSummary, 0);
                C77573iz c77573iz = this.A00;
                ThreadKey threadKey = threadSummary.A0i;
                C24750yX.A0C(threadKey);
                if (!c77573iz.A02(threadKey)) {
                    return null;
                }
                C77583j0 c77583j0 = new C77583j0();
                c77583j0.A00 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c77583j0;
            }
        };
    }

    public static final AbstractC89004Da A00(final C77573iz c77573iz) {
        AbstractC89004Da abstractC89004Da = c77573iz.A01;
        if (abstractC89004Da != null) {
            return abstractC89004Da;
        }
        C02M.A05("TypingIndicatorStore.createPresenceListener", 1599269533);
        try {
            AbstractC89004Da abstractC89004Da2 = new AbstractC89004Da() { // from class: X.2vB
                /* JADX WARN: Finally extract failed */
                @Override // p000X.AbstractC89004Da
                public boolean A00(C56K c56k, UserKey userKey) {
                    int readHoldCount;
                    Function1 function1;
                    C24750yX.A0G(c56k, 1);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C77573iz c77573iz2 = this.A00;
                    AnonymousClass289 anonymousClass289 = C77573iz.A0H;
                    ReentrantReadWriteLock reentrantReadWriteLock = c77573iz2.A0G;
                    ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                    int i = 0;
                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                        readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                        for (int i2 = 0; i2 < readHoldCount; i2++) {
                            lock.unlock();
                        }
                    } else {
                        readHoldCount = 0;
                    }
                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                    writeLock.lock();
                    try {
                        for (ThreadKey threadKey : c77573iz2.A0F) {
                            boolean zA00 = c56k.A00(threadKey);
                            Map map = c77573iz2.A0D;
                            if (zA00 != C18O.A1Y(map.get(threadKey), true)) {
                                C18N.A1O(threadKey, zA00, map);
                                arrayListA0t.add(threadKey);
                            }
                        }
                        while (i < readHoldCount) {
                            lock.lock();
                            i++;
                        }
                        writeLock.unlock();
                        if (!arrayListA0t.isEmpty() && (function1 = c77573iz2.A02) != null) {
                            function1.invoke(arrayListA0t);
                        }
                        return true;
                    } catch (Throwable th) {
                        while (i < readHoldCount) {
                            lock.lock();
                            i++;
                        }
                        writeLock.unlock();
                        throw th;
                    }
                }
            };
            C02M.A00(2052681860);
            c77573iz.A01 = abstractC89004Da2;
            return abstractC89004Da2;
        } catch (Throwable th) {
            C02M.A00(1094413717);
            throw th;
        }
    }

    public static final void A01(C77573iz c77573iz, List list, Set set, Set set2) {
        Object obj;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long lValueOf = Long.valueOf(AnonymousClass001.A07(it.next()));
            if (!set2.contains(lValueOf) && (obj = c77573iz.A0B.get(lValueOf)) != null) {
                list.add(obj);
            }
        }
    }

    public final boolean A02(ThreadKey threadKey) {
        boolean zBooleanValue;
        ReentrantReadWriteLock.ReadLock lock = this.A0G.readLock();
        lock.lock();
        try {
            if (threadKey.A12()) {
                zBooleanValue = this.A0E.contains(Long.valueOf(threadKey.A01));
            } else {
                Boolean bool = (Boolean) this.A0D.get(threadKey);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            lock.unlock();
        }
    }
}
