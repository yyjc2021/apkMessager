package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3IE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3IE {
    public final int A00;
    public final long A01;
    public final InterfaceC25060zl A02;
    public final AtomicInteger A03;

    @NeverInline
    public C3IE(InterfaceC25060zl interfaceC25060zl, int i, int i2, long j) {
        this.A01 = j;
        this.A00 = i;
        this.A03 = new AtomicInteger(i2);
        this.A02 = interfaceC25060zl;
    }
}
