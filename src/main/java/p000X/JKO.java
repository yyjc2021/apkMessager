package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKO {
    public final J41 A00;

    public JKO(InterfaceC36419HRz interfaceC36419HRz, String str) {
        if (!str.equals("ViewIndexableList")) {
            throw C18P.A0h(str);
        }
        J41 j41 = new J41();
        j41.A00 = C1Y9.A02;
        j41.A02 = C1YE.A01;
        j41.A01 = interfaceC36419HRz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = j41;
    }
}
