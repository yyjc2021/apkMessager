package p000X;

import android.content.Context;

/* renamed from: X.19k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C274519k {
    public static C274519k A03;
    public final Context A00;
    public final C0M4 A01 = new C056602h(new C62302s0(this, 6));
    public final InterfaceC12750aj A02;

    public C274519k(Context context, InterfaceC12750aj interfaceC12750aj) {
        this.A00 = context;
        this.A02 = interfaceC12750aj;
    }

    public static C274519k A00() {
        C274519k c274519k = A03;
        AnonymousClass066.A07(AnonymousClass001.A1S(c274519k), "Call FixieReflectionConfig.init() first");
        return c274519k;
    }

    public InterfaceC09250Jq A01(String str) {
        return ((C0NX) this.A02.get()).ACm(AnonymousClass001.A0K(), str, 817901561);
    }
}
