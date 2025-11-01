package p000X;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.3ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80803ox implements InterfaceC24060wq {
    public final InterfaceC12750aj A00;
    public final InterfaceC12750aj A01;
    public volatile InterfaceC88984Cy A02;
    public volatile InterfaceC88864Cj A03;

    public C80803ox(InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2) {
        this.A01 = interfaceC12750aj;
        this.A00 = interfaceC12750aj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    @Override // p000X.InterfaceC24060wq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection getDataPoints() {
        HashMap mapA0w;
        if (this.A03 != null) {
            if (this.A02 == null) {
            }
            ArrayList arrayList = new ArrayList();
            C0G0 c0g0 = C0G0.A0I;
            if (this.A02 == null) {
            }
            if (this.A02 != null) {
            }
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        synchronized (this) {
            if (this.A03 == null) {
                this.A03 = ((C2CI) this.A00.get()).A07();
            }
        }
        if (this.A02 == null) {
            synchronized (this) {
                if (this.A02 == null) {
                    this.A02 = ((C2CI) this.A00.get()).A06();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        C0G0 c0g02 = C0G0.A0I;
        long j = this.A02 == null ? r1.Ayo().A02 / 1024 : -1L;
        if (this.A02 != null) {
            arrayList2.add(new C10460Pt(c0g02, j, r1.getSizeInBytes() / 1024));
            C0G0 c0g03 = C0G0.A0H;
            if (this.A02 != null) {
                arrayList2.add(new C10460Pt(c0g03, -1L, r1.Asj() / 1024));
                C0G0 c0g04 = C0G0.A0K;
                long j2 = this.A03 instanceof InterfaceC88984Cy ? ((InterfaceC88984Cy) r2).Ayo().A02 / 1024 : -1L;
                if (this.A03 != null) {
                    arrayList2.add(new C10460Pt(c0g04, j2, r1.getSizeInBytes() / 1024));
                    C4E1 c4e1 = (C4E1) this.A01.get();
                    C4AP c4apA00 = c4e1 != null ? c4e1.A00() : null;
                    if (c4apA00 instanceof AbstractC89634Gc) {
                        AbstractC89634Gc abstractC89634Gc = (AbstractC89634Gc) c4apA00;
                        synchronized (abstractC89634Gc) {
                            mapA0w = AnonymousClass001.A0w();
                            SparseArray sparseArray = abstractC89634Gc.A00;
                            int size = sparseArray.size();
                            for (int i = 0; i < size; i++) {
                                int iKeyAt = sparseArray.keyAt(i);
                                Object objValueAt = sparseArray.valueAt(i);
                                if (objValueAt == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                AnonymousClass001.A1E(AbstractC10760Rg.A0V("buckets_used_", iKeyAt), mapA0w, ((C2DV) objValueAt).A00);
                            }
                            C2DW c2dw = abstractC89634Gc.A03;
                            AnonymousClass001.A1E("used_count", mapA0w, c2dw.A00);
                            AnonymousClass001.A1E("used_bytes", mapA0w, c2dw.A01);
                            C2DW c2dw2 = abstractC89634Gc.A02;
                            AnonymousClass001.A1E("free_count", mapA0w, c2dw2.A00);
                            AnonymousClass001.A1E("free_bytes", mapA0w, c2dw2.A01);
                        }
                        Number number = (Number) mapA0w.get("hard_cap");
                        Number number2 = (Number) mapA0w.get("used_bytes");
                        Number number3 = (Number) mapA0w.get("free_bytes");
                        if (number2 != null && number3 != null && number != null) {
                            arrayList2.add(new C10460Pt(C0G0.A0J, number.intValue() / 1024, (number2.intValue() / 1024) + (number3.intValue() / 1024)));
                        }
                    }
                    return arrayList2;
                }
            }
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ Map getIndexedDataPoints() {
        return null;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & 65536) != 0;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean supportsIndexedDataPoints() {
        return false;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
        return AbstractC10450Ps.A00(enumC10440Pr, this, i);
    }
}
