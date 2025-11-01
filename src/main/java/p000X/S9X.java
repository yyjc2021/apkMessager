package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S9X extends S9Y implements InterfaceC60179UCj {
    public int A00;
    public int A01;
    public ByteBuffer A02;
    public final C58438TFl A03;

    public S9X(C58438TFl c58438TFl, String str) {
        ((AbstractC59568Tsb) this).A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((S9Y) this).A00 = new LinkedHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c58438TFl;
        this.A00 = 0;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        this.A02 = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        this.A01 = 497;
    }

    public static ArrayList A00(S9Y s9y) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(s9y.A00.values());
        return arrayList;
    }

    public static void A01(S9X s9x) throws C56839SYc {
        int iCapacity = s9x.A02.capacity();
        long j = s9x.A01;
        long j2 = iCapacity;
        if (j < j2) {
            j = j2;
        }
        long jA00 = AbstractC57446SnR.A00(j * 2);
        if (jA00 < 1) {
            throw new C56839SYc("Realloc of Validity buffer failed!");
        }
        int i = (int) jA00;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        for (int i2 = 0; i2 < iCapacity; i2++) {
            byteBufferAllocate.put(i2, s9x.A02.get(i2));
        }
        byteBufferAllocate.position(iCapacity);
        s9x.A02 = byteBufferAllocate;
        s9x.A01 = i;
    }

    public void A02(int i) throws C56839SYc {
        while (i >= AbstractC56226RyZ.A0M(this.A02)) {
            A01(this);
        }
        AbstractC58549TNi.A02(i, this.A02);
    }

    @Override // p000X.S9Y, p000X.InterfaceC60211UDq
    public boolean A8D() {
        try {
            clear();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
            this.A02 = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            this.A01 = i;
            boolean zA8D = super.A8D();
            if (!zA8D) {
            }
            return zA8D;
        } finally {
            clear();
        }
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aeb() {
        return A00(this);
    }

    @Override // p000X.InterfaceC60211UDq
    public C58455TGw Aog() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = A00(this).iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((InterfaceC60211UDq) it.next()).Aog());
        }
        C58455TGw c58455TGw = new C58455TGw(this.A03, ((AbstractC59568Tsb) this).A00, arrayListA0t);
        C58438TFl c58438TFl = c58455TGw.A00;
        return new C58455TGw(new C58438TFl(c58438TFl.A00, c58438TFl.A01, true), c58455TGw.A01, c58455TGw.A02);
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aoi() {
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        arrayListA0u.add(this.A02);
        return arrayListA0u;
    }

    @Override // p000X.InterfaceC60211UDq
    public int B2c() {
        return AbstractC58549TNi.A00(this.A02, this.A00);
    }

    @Override // p000X.InterfaceC60211UDq
    public int BMh() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60179UCj
    public void BU0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C58455TGw c58455TGw = (C58455TGw) it.next();
            String str = c58455TGw.A01;
            C58438TFl c58438TFl = c58455TGw.A00;
            Object obj = ((S9Y) this).A00.get(str);
            if (obj != null) {
                Class<?> cls = obj.getClass();
                if (!InterfaceC60179UCj.class.isAssignableFrom(cls)) {
                    throw AnonymousClass001.A0P(String.format("Vector requested [%s] was different than type stored [%s]. Arrow doesn't yet support heterogenous types.", InterfaceC60179UCj.class.getSimpleName(), cls.getSimpleName()));
                }
                Object objCast = InterfaceC60179UCj.class.cast(obj);
                if (objCast != null) {
                    throw AnonymousClass001.A0P(String.format("Vector already exists: Existing[%s], Requested[%s] ", AnonymousClass001.A0X(objCast), c58438TFl));
                }
            }
            InterfaceC60179UCj interfaceC60179UCjA00 = c58438TFl.A00.A00().A00(c58438TFl, str);
            ((S9Y) this).A00.put(str, interfaceC60179UCjA00);
            interfaceC60179UCjA00.BU0(c58455TGw.A02);
        }
    }

    @Override // p000X.InterfaceC60211UDq
    public void D00(int i) {
        this.A01 = (i + 7) >> 3;
        Iterator it = iterator();
        while (it.hasNext()) {
            ((InterfaceC60211UDq) it.next()).D00(i);
        }
    }

    @Override // p000X.InterfaceC60211UDq
    public void D64(int i) throws C56839SYc {
        if (i < 0) {
            throw new C56839SYc("Value Count cannot be Negative!");
        }
        while (i > AbstractC56226RyZ.A0M(this.A02)) {
            A01(this);
        }
        Iterator it = A00(this).iterator();
        while (it.hasNext()) {
            ((InterfaceC60211UDq) it.next()).D64(i);
        }
        this.A00 = i;
        this.A00 = i;
        this.A02.position((i + 7) >> 3);
    }

    @Override // p000X.InterfaceC60211UDq
    public void clear() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        this.A02 = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        Iterator it = A00(this).iterator();
        while (it.hasNext()) {
            ((InterfaceC60211UDq) it.next()).clear();
        }
        this.A00 = 0;
    }

    @Override // p000X.S9Y, p000X.AbstractC59568Tsb, p000X.InterfaceC60211UDq, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        this.A02 = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        ArrayList arrayListA00 = A00(this);
        Iterator it = arrayListA00.iterator();
        while (it.hasNext()) {
            ((InterfaceC60211UDq) it.next()).close();
        }
        arrayListA00.clear();
        this.A00 = 0;
        super.close();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return Collections.unmodifiableCollection(((S9Y) this).A00.values()).iterator();
    }
}
