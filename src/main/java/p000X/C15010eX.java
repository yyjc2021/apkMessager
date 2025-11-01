package p000X;

/* renamed from: X.0eX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15010eX implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0JA c0ja = (C0JA) abstractC14600ds;
        long j = c0ja.javaHeapMaxSizeKb;
        if (j != 0) {
            interfaceC14920eO.A53("java_heap_max_size_kb", j);
        }
        long j2 = c0ja.javaHeapAllocatedKb;
        if (j2 != 0) {
            interfaceC14920eO.A53("java_heap_allocated_size_kb", j2);
        }
        long j3 = c0ja.nativeHeapSizeKb;
        if (j3 != 0) {
            interfaceC14920eO.A53("native_heap_size_kb", j3);
        }
        long j4 = c0ja.nativeHeapAllocatedKb;
        if (j4 != 0) {
            interfaceC14920eO.A53("native_heap_allocated_size_kb", j4);
        }
        long j5 = c0ja.vmSizeKb;
        if (j5 != 0) {
            interfaceC14920eO.A53("vm_size_kb", j5);
        }
        long j6 = c0ja.vmRssKb;
        if (j6 != 0) {
            interfaceC14920eO.A53("vm_rss_kb", j6);
        }
    }
}
