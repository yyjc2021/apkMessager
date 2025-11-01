package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SKS extends AbstractC882549g {
    public final C0M4 A00 = C271818c.A00(65883);

    @NeverInline
    public SKS() {
    }

    public static C0EF A00(C0EF c0ef, QuickEventImpl quickEventImpl, String str, int i, int i2) {
        c0ef.A02(str, i - i2);
        return quickEventImpl.B04();
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        C0M4 c0m4 = this.A00;
        int i = ((C1HN) c0m4.get()).A07.get();
        int i2 = ((C1HN) c0m4.get()).A01.get();
        int i3 = ((C1HN) c0m4.get()).A06.get();
        int i4 = ((C1HN) c0m4.get()).A02.get();
        int i5 = ((C1HN) c0m4.get()).A04.get();
        int i6 = ((C1HN) c0m4.get()).A03.get();
        int i7 = ((C1HN) c0m4.get()).A08.get();
        int i8 = ((C1HN) c0m4.get()).A05.get();
        int i9 = ((C1HN) c0m4.get()).A00.get();
        C57205Sin c57205Sin = new C57205Sin();
        c57205Sin.A07 = i;
        c57205Sin.A00 = i2;
        c57205Sin.A06 = i3;
        c57205Sin.A01 = i4;
        c57205Sin.A03 = i5;
        c57205Sin.A02 = i6;
        c57205Sin.A08 = i7;
        c57205Sin.A04 = i8;
        c57205Sin.A05 = i9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57205Sin;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        ListenableFuture listenableFuture;
        C57205Sin c57205Sin = (C57205Sin) obj;
        C57205Sin c57205Sin2 = (C57205Sin) obj2;
        synchronized (this) {
            if (c57205Sin == null || c57205Sin2 == null) {
                listenableFuture = C1FJ.A01;
            } else {
                A00(A00(A00(A00(A00(A00(A00(A00(quickEventImpl.B04(), quickEventImpl, "start_op_count", c57205Sin2.A07, c57205Sin.A07), quickEventImpl, "activity_listener_count", c57205Sin2.A00, c57205Sin.A00), quickEventImpl, "quick_event_listener_count", c57205Sin2.A06, c57205Sin.A06), quickEventImpl, "broadcast_receiver_count", c57205Sin2.A01, c57205Sin.A01), quickEventImpl, "executed_app_job_count", c57205Sin2.A03, c57205Sin.A03), quickEventImpl, "controller_callback_count", c57205Sin2.A02, c57205Sin.A02), quickEventImpl, "tigon_request_count", c57205Sin2.A08, c57205Sin.A08), quickEventImpl, "pigeon_write_count", c57205Sin2.A04, c57205Sin.A04).A02("qpl_listener_count", c57205Sin2.A05);
                listenableFuture = C1FJ.A01;
            }
        }
        return listenableFuture;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "fb4a_startup_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 28;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C57205Sin.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }
}
