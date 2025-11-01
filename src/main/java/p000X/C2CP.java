package p000X;

import java.util.Set;

/* renamed from: X.2CP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2CP {
    public final Set A00;
    public final C2CL A01;

    public C2CP(C2CL c2cl) {
        this.A01 = c2cl;
        int i = c2cl.A07;
        if (i < 0) {
            throw AbstractC10760Rg.A03(AbstractC76793hO.A00(552), i);
        }
        this.A00 = new C2CS(i);
    }
}
