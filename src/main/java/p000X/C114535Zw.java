package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Zw */
/* loaded from: classes4.dex */
public final class C114535Zw implements C4C6, C0JR, C0KZ {
    public final C2DL A01 = new C2DL();
    public final InterfaceC90164Io A02 = C1CO.A08();
    public C04O A00 = C04O.GREEN;

    @NeverInline
    public C114535Zw() {
    }

    @Override // p000X.C4C6
    public double BLC(C4K0 c4k0) {
        InterfaceC90164Io interfaceC90164Io;
        long j;
        C24750yX.A0G(c4k0, 0);
        int iOrdinal = c4k0.ordinal();
        if (iOrdinal == 0) {
            return 0.0d;
        }
        if (iOrdinal != 5) {
            return this.A01.BLC(c4k0);
        }
        int iOrdinal2 = this.A00.ordinal();
        if (iOrdinal2 != 1) {
            interfaceC90164Io = this.A02;
            j = iOrdinal2 != 2 ? 37158364829712809L : 37158364829647272L;
        } else {
            interfaceC90164Io = this.A02;
            j = 37158364829385124L;
        }
        return ((MobileConfigUnsafeContext) interfaceC90164Io).AkJ(j);
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        C24750yX.A0G(c04o, 0);
    }

    @Override // p000X.C0KZ
    public void CZ6(C04O c04o) {
        C24750yX.A0G(c04o, 0);
        this.A00 = c04o;
    }
}
