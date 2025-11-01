package p000X;

import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jqg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41860Jqg {
    public String A03;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public int A00 = -1;
    public int A01 = 1;
    public Set A04 = AnonymousClass001.A0x();
    public int A02 = 0;

    public C41860Jqg() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final void A00(C41860Jqg c41860Jqg) {
        Iterator it = c41860Jqg.A04.iterator();
        while (it.hasNext()) {
            ((InterfaceC44286Ku7) it.next()).Bu2(c41860Jqg);
        }
    }

    public static void A01(C41860Jqg c41860Jqg, Object obj) {
        C24750yX.A0G(obj, 0);
        c41860Jqg.A04.add(obj);
    }
}
