package p000X;

import java.util.ArrayList;

/* renamed from: X.1Ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29261Ih {
    public final C0NH A00;
    public final C1FT A01;
    public final InterfaceC12750aj A02;

    public C29261Ih(C0NH c0nh, C1FT c1ft, InterfaceC12750aj interfaceC12750aj) {
        this.A02 = interfaceC12750aj;
        this.A00 = c0nh;
        this.A01 = c1ft;
    }

    public static String[] A00(AbstractC78133k5 abstractC78133k5) {
        if (abstractC78133k5.A22() != EnumC39391nP.A05) {
            throw C18Q.A0E(abstractC78133k5, "Unsupported format: expecting array of strings at ", AnonymousClass001.A0k());
        }
        ArrayList arrayListA0q = null;
        while (abstractC78133k5.A22() != EnumC39391nP.A01) {
            if (abstractC78133k5.A19() != EnumC39391nP.A0C) {
                throw C18Q.A0E(abstractC78133k5, "expecting array of strings at ", AnonymousClass001.A0k());
            }
            String strA25 = abstractC78133k5.A25();
            arrayListA0q = C18O.A0q(arrayListA0q);
            arrayListA0q.add(strA25);
        }
        if (arrayListA0q != null) {
            return C18O.A1b(arrayListA0q, 0);
        }
        return null;
    }
}
