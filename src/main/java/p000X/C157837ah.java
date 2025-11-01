package p000X;

import java.util.Comparator;
import redex.C$StoreFenceHelper;

/* renamed from: X.7ah */
/* loaded from: classes4.dex */
public final class C157837ah {
    public static String A03;
    public static final Comparator A04 = new C36129HFt(8);
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static final C157837ah A00(C45U c45u) {
        C157837ah c157837ah = new C157837ah();
        c157837ah.A01 = new C271918d((InterfaceC76673fl) null, 49545);
        c157837ah.A00 = C271818c.A00(99369);
        c157837ah.A02 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c157837ah;
    }
}
