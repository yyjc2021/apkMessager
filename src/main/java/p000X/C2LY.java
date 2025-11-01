package p000X;

import java.io.File;

/* renamed from: X.2LY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2LY implements C4B7 {
    public final C2F5 A00;

    public C2LY(C2F5 c2f5) {
        C24750yX.A0G(c2f5, 1);
        this.A00 = c2f5;
    }

    @Override // p000X.C4B7
    public InterfaceC164917my AW2(C2F0 c2f0) {
        C24750yX.A0G(c2f0, 0);
        Object obj = c2f0.A09.get();
        C24750yX.A0C(obj);
        return new C5KE(this.A00, (File) obj);
    }
}
