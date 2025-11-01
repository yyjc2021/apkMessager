package p000X;

import com.facebook.common.memory.leaklistener.core.KeyedWeakReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.2dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55422dn implements C4Z8 {
    public final ReferenceQueue A00;
    public final Map A01;
    public final Map A02;
    public final String A03;
    public final String A04;

    public C55422dn(String str) {
        this.A00 = new ReferenceQueue();
        this.A02 = new HashMap();
        this.A01 = new HashMap();
        this.A04 = AbstractC55432do.A00().toString();
        this.A03 = str;
    }

    @Override // p000X.C4Z8
    public void CBV(Collection collection) {
        ReferenceQueue referenceQueue;
        C205489ow c205489ow;
        ArrayList arrayListA0u;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            Object obj = reference.get();
            if (obj != null) {
                arrayListA0t.add(obj);
                if (reference instanceof KeyedWeakReference) {
                    mapA0w.put(obj, Collections.unmodifiableMap(((KeyedWeakReference) reference).mMetadata));
                }
            }
        }
        synchronized (this) {
            referenceQueue = this.A00;
            for (Reference referencePoll = referenceQueue.poll(); referencePoll != null; referencePoll = referenceQueue.poll()) {
                String str = (String) this.A02.remove(referencePoll);
                if (str != null) {
                    Map map = this.A01;
                    AtomicInteger atomicInteger = (AtomicInteger) map.get(str);
                    if (atomicInteger != null && atomicInteger.decrementAndGet() == 0) {
                        map.remove(str);
                    }
                }
            }
        }
        if (arrayListA0t.isEmpty()) {
            return;
        }
        synchronized (this) {
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String strA0Y = AnonymousClass001.A0Y(next);
                Map map2 = this.A01;
                AtomicInteger atomicInteger2 = (AtomicInteger) map2.get(strA0Y);
                if (atomicInteger2 == null) {
                    atomicInteger2 = new AtomicInteger();
                    map2.put(strA0Y, atomicInteger2);
                }
                atomicInteger2.incrementAndGet();
                this.A02.put(new WeakReference(next, referenceQueue), strA0Y);
            }
        }
        String str2 = (String) C80473oP.A00().A0O.get();
        C80473oP c80473oPA00 = C80473oP.A00();
        synchronized (c80473oPA00) {
            if (c80473oPA00.A06 == null) {
                AbstractC11170Te.A02("MemoryManager.getMemoryLeakEventFactory", 1004821411);
                InterfaceC12750aj interfaceC12750aj = c80473oPA00.A0M;
                AnonymousClass066.A00(interfaceC12750aj);
                c80473oPA00.A06 = (C205489ow) interfaceC12750aj.get();
                AbstractC11170Te.A00(-1913443646);
            }
            c205489ow = c80473oPA00.A06;
        }
        synchronized (this) {
            arrayListA0u = AnonymousClass001.A0u(arrayListA0t.size());
            Iterator it3 = arrayListA0t.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                String strA0Y2 = AnonymousClass001.A0Y(next2);
                Map mapEmptyMap = (Map) mapA0w.get(next2);
                AtomicInteger atomicInteger3 = (AtomicInteger) this.A01.get(strA0Y2);
                if (atomicInteger3 != null) {
                    int i = atomicInteger3.get();
                    if (mapEmptyMap == null) {
                        mapEmptyMap = Collections.emptyMap();
                    }
                    C3BH c3bh = new C3BH();
                    c3bh.A01 = strA0Y2;
                    c3bh.A00 = i;
                    c3bh.A02 = mapEmptyMap;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0u.add(c3bh);
                }
            }
        }
        Iterator it4 = arrayListA0u.iterator();
        while (it4.hasNext()) {
            C3BH c3bh2 = (C3BH) it4.next();
            InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) c205489ow.A00.get();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str3 = c3bh2.A01;
            Integer numValueOf = Integer.valueOf(c3bh2.A00);
            String str4 = this.A04;
            String str5 = this.A03;
            Map map3 = c3bh2.A02;
            String strA0c = AnonymousClass001.A0c("endpoint", map3);
            String strA0c2 = AnonymousClass001.A0c("type", map3);
            String strA0c3 = AnonymousClass001.A0c("additional_logged_classname", map3);
            C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "android_memory_leak");
            if (c62112rgA0A.isSampled()) {
                AnonymousClass066.A00(str3);
                c62112rgA0A.A7f("leaked_classname", str3);
                AnonymousClass066.A00(numValueOf);
                c62112rgA0A.A6X("leaked_instance_count", Long.valueOf(numValueOf.longValue()));
                AnonymousClass066.A00(str4);
                c62112rgA0A.A7f("runtime_session_id", str4);
                c62112rgA0A.A7f("user_id", str2);
                c62112rgA0A.A7f("asl_session_id", str5);
                c62112rgA0A.A7f("endpoint", strA0c);
                c62112rgA0A.A7f("leaked_type", strA0c2);
                c62112rgA0A.A7f("additional_logged_classname", strA0c3);
                c62112rgA0A.Beo();
            }
        }
    }

    @Override // p000X.C4Z8
    public boolean isEnabled() {
        C80473oP.A00().A06();
        return false;
    }

    public C55422dn() {
        this(null);
    }
}
