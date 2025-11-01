package p000X;

/* renamed from: X.4gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96994gV implements InterfaceC24690yR {
    public C0NX A00;

    @Override // p000X.InterfaceC24690yR
    public void Cqx(String str, String str2, int i, String str3) {
        C24750yX.A0G(str3, 3);
        InterfaceC09250Jq interfaceC09250JqACl = this.A00.ACl("content_resolver", 817892585);
        if (interfaceC09250JqACl.isSampled()) {
            interfaceC09250JqACl.A8c("operation", str);
            interfaceC09250JqACl.A8c("authority", str2);
            interfaceC09250JqACl.A8a("callsite_id", i);
            interfaceC09250JqACl.CxF(new C198609Zu(str3));
            interfaceC09250JqACl.report();
        }
    }
}
