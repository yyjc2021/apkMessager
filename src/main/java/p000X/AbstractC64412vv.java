package p000X;

import com.google.common.base.Preconditions;
import com.google.common.cache.LocalCache$Segment;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.2vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64412vv implements Iterator {
    public int A00;
    public int A01 = -1;
    public LocalCache$Segment A02;
    public C123555rh A03;
    public C123555rh A04;
    public AnonymousClass441 A05;
    public AtomicReferenceArray A06;
    public final /* synthetic */ ConcurrentMapC31751Wg A07;

    public AbstractC64412vv(final ConcurrentMapC31751Wg this$0) {
        this.A07 = this$0;
        this.A00 = this$0.A0L.length - 1;
        A00(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x003a, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(AbstractC64412vv abstractC64412vv) {
        LocalCache$Segment localCache$Segment;
        abstractC64412vv.A04 = null;
        AnonymousClass441 anonymousClass441 = abstractC64412vv.A05;
        if (anonymousClass441 != null) {
            while (true) {
                AnonymousClass441 anonymousClass441B1s = anonymousClass441.B1s();
                abstractC64412vv.A05 = anonymousClass441B1s;
                if (anonymousClass441B1s == null) {
                    break;
                } else if (abstractC64412vv.A01(anonymousClass441B1s)) {
                    return;
                } else {
                    anonymousClass441 = abstractC64412vv.A05;
                }
            }
        }
        while (true) {
            int i = abstractC64412vv.A01;
            if (i >= 0) {
                AtomicReferenceArray atomicReferenceArray = abstractC64412vv.A06;
                abstractC64412vv.A01 = i - 1;
                AnonymousClass441 anonymousClass4412 = (AnonymousClass441) atomicReferenceArray.get(i);
                abstractC64412vv.A05 = anonymousClass4412;
                if (anonymousClass4412 == null) {
                    continue;
                } else {
                    if (abstractC64412vv.A01(anonymousClass4412)) {
                        return;
                    }
                    AnonymousClass441 anonymousClass4413 = abstractC64412vv.A05;
                    if (anonymousClass4413 != null) {
                        while (true) {
                            AnonymousClass441 anonymousClass441B1s2 = anonymousClass4413.B1s();
                            abstractC64412vv.A05 = anonymousClass441B1s2;
                            if (anonymousClass441B1s2 != null) {
                                if (abstractC64412vv.A01(anonymousClass441B1s2)) {
                                    return;
                                } else {
                                    anonymousClass4413 = abstractC64412vv.A05;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                do {
                    int i2 = abstractC64412vv.A00;
                    if (i2 < 0) {
                        return;
                    }
                    LocalCache$Segment[] localCache$SegmentArr = abstractC64412vv.A07.A0L;
                    abstractC64412vv.A00 = i2 - 1;
                    localCache$Segment = localCache$SegmentArr[i2];
                    abstractC64412vv.A02 = localCache$Segment;
                } while (localCache$Segment.count == 0);
                abstractC64412vv.A06 = abstractC64412vv.A02.table;
                abstractC64412vv.A01 = r0.length() - 1;
            }
        }
    }

    private boolean A01(AnonymousClass441 entry) {
        Object obj;
        try {
            ConcurrentMapC31751Wg concurrentMapC31751Wg = this.A07;
            long j = concurrentMapC31751Wg.A0C.read();
            Object key = entry.getKey();
            if (entry.getKey() == null || (obj = entry.BMl().get()) == null || concurrentMapC31751Wg.A02(entry, j)) {
                this.A02.A0P();
                return false;
            }
            this.A04 = new C123555rh(concurrentMapC31751Wg, key, obj);
            this.A02.A0P();
            return true;
        } catch (Throwable th) {
            this.A02.A0P();
            throw th;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A04 != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        boolean z = this instanceof C37R;
        C123555rh c123555rh = this.A04;
        if (z) {
            if (c123555rh == null) {
                throw AnonymousClass001.A14();
            }
            this.A03 = c123555rh;
            A00(this);
            return this.A03.getValue();
        }
        if (c123555rh == null) {
            throw AnonymousClass001.A14();
        }
        this.A03 = c123555rh;
        A00(this);
        return this.A03;
    }

    @Override // java.util.Iterator
    public void remove() {
        C123555rh c123555rh = this.A03;
        Preconditions.checkState(AnonymousClass001.A1S(c123555rh));
        this.A07.remove(c123555rh.getKey());
        this.A03 = null;
    }
}
