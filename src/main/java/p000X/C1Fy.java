package p000X;

/* renamed from: X.1Fy */
/* loaded from: classes2.dex */
public final class C1Fy {
    public final C273418w A00 = C273318u.A00(66216);

    public void A00(String str, String str2, Throwable th) {
        String str3 = C24750yX.areEqual(str2, "Multiple records in cursor") ? "multiple_records" : "exception";
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(this.A00)).ACl("fdid_sync_soft_error", 632567271);
        interfaceC09250JqACl.A8c("category", str);
        interfaceC09250JqACl.A8c("type", str3);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.report();
    }
}
