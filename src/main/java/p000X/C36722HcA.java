package p000X;

import android.os.HandlerThread;
import android.os.Process;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.instagram.common.bloks.componentquery.cache.ComponentQueryDiskCacheRecord;
import com.instagram.common.bloks.payload.BloksACQResources;
import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.HcA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36722HcA {
    public static final InterfaceC44374Kvc A06 = C36723HcB.A00;
    public final HandlerThread A00;
    public final C36720Hc8 A01;
    public final C0Js A02;
    public final L00 A03;
    public final Executor A04;
    public final AtomicReference A05;

    public C36722HcA(C36720Hc8 c36720Hc8, L00 l00) {
        C24750yX.A0G(l00, 2);
        Object obj = A06.get();
        C24750yX.A0C(obj);
        HandlerThread handlerThread = (HandlerThread) obj;
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        C24750yX.A0G(handlerThread, 2);
        this.A01 = c36720Hc8;
        this.A00 = handlerThread;
        this.A03 = l00;
        this.A02 = realtimeSinceBootClock;
        this.A04 = new ExecutorC36719Hc7(AbstractC36437HSs.A0W(handlerThread));
        this.A05 = new AtomicReference(C05A.A0E());
        this.A04.execute(new FutureTask(new CallableC36721Hc9(this, 2)));
    }

    public static final ComponentQueryDiskCacheRecord A00(C36722HcA c36722HcA, LEE lee, ComponentQueryDiskCacheRecord componentQueryDiskCacheRecord) {
        List list;
        if (componentQueryDiskCacheRecord == null) {
            return null;
        }
        try {
            BloksComponentQueryResources bloksComponentQueryResources = componentQueryDiskCacheRecord.resources;
            if (bloksComponentQueryResources != null && (list = bloksComponentQueryResources.asyncComponentQueries) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof BloksACQResources)) {
                        throw AnonymousClass001.A0L(AnonymousClass000.A00(4));
                    }
                }
            }
            return componentQueryDiskCacheRecord;
        } catch (IllegalArgumentException unused) {
            c36722HcA.A04.execute(new FutureTask(new CallableC43214Kaw(c36722HcA, lee, lee.A01(), 0)));
            return null;
        }
    }

    public static final void A01(C36722HcA c36722HcA, Map map) {
        try {
            AbstractC36436HSr.A1W("BloksComponentQueryDiskCache", "flush_metadata");
            C36720Hc8 c36720Hc8 = c36722HcA.A01;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(map);
                objectOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C24750yX.A0C(byteArray);
                c36720Hc8.A00.write("__disk_metadata", byteArray);
                c36722HcA.A05.set(map);
            } finally {
            }
        } finally {
            AbstractC40851qU.A00();
        }
    }

    public J97 A02(LEE lee) throws IllegalArgumentException {
        C39358Inf c39358Inf = new C39358Inf("disk_cache");
        FutureTask futureTask = new FutureTask(new CallableC43214Kaw(this, c39358Inf, lee.A01(), 1));
        this.A04.execute(futureTask);
        int threadId = this.A00.getThreadId();
        int threadPriority = Process.getThreadPriority(Process.myTid());
        C0K4 c0k4 = C2IO.A01;
        int threadPriority2 = Process.getThreadPriority(threadId);
        int i = threadPriority;
        while (threadPriority < threadPriority2) {
            try {
                AbstractC13400bm.A01(threadId, i, 150636396);
            } catch (SecurityException unused) {
                i++;
            }
        }
        try {
            futureTask.run();
            Object obj = futureTask.get();
            AbstractC13400bm.A01(threadId, threadPriority2, -53692192);
            L00 l00 = this.A03;
            c39358Inf.A02("deserialize_start", l00.currentMonotonicTimestamp());
            ComponentQueryDiskCacheRecord componentQueryDiskCacheRecordA00 = A00(this, lee, C41122JcX.A00((byte[]) obj));
            c39358Inf.A02("deserialize_end", l00.currentMonotonicTimestamp());
            C39362Inj c39362Inj = new C39362Inj(C05A.A0A(c39358Inf.A02), C05A.A0A(c39358Inf.A01));
            J97 j97 = new J97();
            j97.A01 = componentQueryDiskCacheRecordA00;
            j97.A00 = c39362Inj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return j97;
        } catch (Throwable th) {
            AbstractC13400bm.A01(threadId, threadPriority2, -2050471048);
            throw th;
        }
    }
}
