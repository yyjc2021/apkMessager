package p000X;

/* renamed from: X.50Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C50Q implements InterfaceC162007i2 {
    @Override // p000X.InterfaceC162007i2
    public /* bridge */ /* synthetic */ void Cr2(C7N1 c7n1, InterfaceC161357gz interfaceC161357gz) {
        C50A c50a = (C50A) c7n1;
        AnonymousClass066.A00(interfaceC161357gz);
        C50T c50t = (C50T) interfaceC161357gz;
        c50t.A01.A0C("app_process_info_importance", Integer.valueOf(c50a.A00));
        c50t.A01.A0C("app_process_info_importance_reason_code", Integer.valueOf(c50a.A01));
        c50t.A01.A0C("app_process_info_last_trim_level", Integer.valueOf(c50a.A02));
        c50t.A01.A0C("app_process_info_lru", Integer.valueOf(c50a.A03));
        c50t.A01.A0B("app_process_info_low_memory", Boolean.valueOf(c50a.A05));
        c50t.A01.A0C("app_process_info_threshold_kb", Long.valueOf(c50a.A04));
    }
}
