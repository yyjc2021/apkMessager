package p000X;

/* renamed from: X.0vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23570vN implements InterfaceC09380Kk {
    public C02l A00;
    public final C0LY A01;

    public C0LY A05(Class cls) {
        C0LY c0ly = this.A01;
        if (cls.isInstance(c0ly)) {
            return c0ly;
        }
        return null;
    }

    public C0NX A06() {
        C02l c02l = this.A00;
        if (c02l == null) {
            return null;
        }
        return (C0NX) c02l.A00.get();
    }

    public AbstractC23570vN(C0LY c0ly) {
        this.A01 = c0ly;
    }

    public void A07(String str) {
        C0NX c0nxA06 = A06();
        if (c0nxA06 != null) {
            InterfaceC09250Jq interfaceC09250JqACl = c0nxA06.ACl(getName(), 817901561);
            interfaceC09250JqACl.A8c("message", str);
            interfaceC09250JqACl.report();
        }
    }

    public void A08(Throwable th) {
        th.getMessage();
        if (A06() != null) {
            InterfaceC09250Jq interfaceC09250JqACm = A06().ACm(AnonymousClass001.A0K(), getName(), 817901561);
            interfaceC09250JqACm.CxF(th);
            interfaceC09250JqACm.report();
        }
    }
}
