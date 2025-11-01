package p000X;

/* renamed from: X.50M, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C50M implements InterfaceC162007i2 {
    @Override // p000X.InterfaceC162007i2
    public /* bridge */ /* synthetic */ void Cr2(C7N1 c7n1, InterfaceC161357gz interfaceC161357gz) {
        AnonymousClass502 anonymousClass502 = (AnonymousClass502) c7n1;
        AbstractC1069850r.A00(interfaceC161357gz, anonymousClass502.A05, "total_bytes_freed");
        AbstractC1069850r.A00(interfaceC161357gz, anonymousClass502.A04, "total_alloc_count_bytes");
        AbstractC1069850r.A00(interfaceC161357gz, anonymousClass502.A02, "gc_count");
        AbstractC1069850r.A00(interfaceC161357gz, anonymousClass502.A03, "gc_time");
        AbstractC1069850r.A00(interfaceC161357gz, anonymousClass502.A00, "blocking_gc_count");
        AbstractC1069850r.A00(interfaceC161357gz, anonymousClass502.A01, "blocking_gc_time");
        String str = anonymousClass502.A07;
        if (interfaceC161357gz != null && str != null) {
            ((C50T) interfaceC161357gz).A01.A0D("gc_count_rate_histogram", str);
        }
        String str2 = anonymousClass502.A06;
        if (interfaceC161357gz == null || str2 == null) {
            return;
        }
        ((C50T) interfaceC161357gz).A01.A0D("gc_blocking_gc_count_rate_histogram", str2);
    }
}
