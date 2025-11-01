package p000X;

/* renamed from: X.3Cb, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Cb {
    public InterfaceC90164Io A00;
    public InterfaceC12750aj A01;

    public void A00(String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A01.get(), "async_tcp_probe_errors");
        if (c62112rgA0A.isSampled()) {
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("action", str);
            c62112rgA0A.A7f("exception_msg", str2);
            c62112rgA0A.Beo();
        }
    }
}
