package p000X;

/* loaded from: classes9.dex */
public final class NjW implements InterfaceC162007i2 {
    public static void A00(InterfaceC161357gz interfaceC161357gz, Integer num, String str) {
        if (interfaceC161357gz == null || num == null) {
            return;
        }
        ((C50T) interfaceC161357gz).A01.A0C(str, Integer.valueOf(num.intValue()));
    }

    @Override // p000X.InterfaceC162007i2
    public /* bridge */ /* synthetic */ void Cr2(C7N1 c7n1, InterfaceC161357gz interfaceC161357gz) {
        LWP lwp = (LWP) c7n1;
        A00(interfaceC161357gz, lwp.A08, "total_pd");
        A00(interfaceC161357gz, lwp.A0A, "total_pss");
        A00(interfaceC161357gz, lwp.A0B, "total_sd");
        A00(interfaceC161357gz, lwp.A08, "total_pc");
        A00(interfaceC161357gz, lwp.A0B, "total_sc");
        A00(interfaceC161357gz, lwp.A0C, "total_swappable");
        A00(interfaceC161357gz, lwp.A09, "dalvik_pd");
        A00(interfaceC161357gz, lwp.A00, "dalvik_pss");
        A00(interfaceC161357gz, lwp.A01, "dalvik_sd");
        A00(interfaceC161357gz, lwp.A02, "native_pd");
        A00(interfaceC161357gz, lwp.A03, "native_pss");
        A00(interfaceC161357gz, lwp.A04, "native_sd");
        A00(interfaceC161357gz, lwp.A05, "other_pd");
        A00(interfaceC161357gz, lwp.A06, "other_pss");
        A00(interfaceC161357gz, lwp.A07, "other_sd");
    }
}
