package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.NBb */
/* loaded from: classes9.dex */
public abstract class AbstractC48586NBb {
    public static C36624HaZ A00;
    public static HTZ A01;

    @NeverInline
    public static final void A00(C44871L9k c44871L9k, int i) {
        InterfaceC44543KyP interfaceC44543KyPAnO;
        C36624HaZ c36624HaZ;
        HTZ htz = A01;
        if (htz == null || (interfaceC44543KyPAnO = htz.AnO(i)) == null || (c36624HaZ = A00) == null) {
            return;
        }
        AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyPAnO);
    }

    public static final void A01(String str) {
        A00(AbstractC44812L6r.A0x(str), 45);
    }
}
