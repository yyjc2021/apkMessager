package p000X;

import com.google.common.base.Objects;

/* renamed from: X.8cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179658cT {
    public C178368a2 A00;
    public final C178378a3 A01;
    public final C178378a3 A02;

    public C179658cT(C178378a3 c178378a3) {
        C178378a3 c178378a32;
        synchronized (c178378a3) {
            c178378a32 = new C178378a3(c178378a3.A07, c178378a3.A08, c178378a3.A09, c178378a3.A0A, c178378a3.A04);
            c178378a32.A00(c178378a3.A00);
            boolean z = c178378a3.A06;
            synchronized (c178378a32) {
                try {
                    c178378a32.A06 = z;
                } catch (Throwable th) {
                    throw th;
                }
            }
            InterfaceC12750aj interfaceC12750aj = c178378a3.A02;
            String str = c178378a3.A01;
            boolean z2 = c178378a3.A05;
            boolean z3 = c178378a3.A03;
            boolean z4 = c178378a3.A04;
            synchronized (c178378a32) {
                try {
                    c178378a32.A02 = interfaceC12750aj;
                    c178378a32.A01 = str;
                    c178378a32.A05 = z2;
                    c178378a32.A03 = z3;
                    c178378a32.A04 = z4;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.A02 = c178378a32;
        this.A01 = c178378a3;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C179658cT c179658cT) {
        boolean z;
        C178378a3 c178378a3 = c179658cT.A02;
        C178378a3 c178378a32 = c179658cT.A01;
        synchronized (c178378a3) {
            if (Objects.equal(c178378a3.A01, c178378a32.A01) && c178378a3.A05 == c178378a32.A05 && c178378a3.A03 == c178378a32.A03 && c178378a3.A04 == c178378a32.A04) {
                z = true;
                if (c178378a3.A06 != c178378a32.A06) {
                }
            } else {
                z = false;
            }
        }
        return !z;
    }
}
