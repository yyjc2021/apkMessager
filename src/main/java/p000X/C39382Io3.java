package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Io3 */
/* loaded from: classes8.dex */
public final class C39382Io3 extends JA7 {
    public final HYN A00;
    public final J7S A01;
    public final Map A02;
    public final Map A03;
    public final Map A04;
    public final Map A05;
    public final C0K4 A06;

    public C39382Io3(C40216J5f c40216J5f, J7S j7s, J7S j7s2) {
        super.A02 = c40216J5f;
        super.A03 = c40216J5f.A02;
        super.A01 = c40216J5f.A01;
        super.A00 = c40216J5f.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = j7s2;
        this.A02 = j7s2.A02;
        this.A05 = j7s2.A03;
        this.A04 = new C43208Kaq();
        this.A03 = j7s.A03;
        this.A06 = AnonymousClass016.A00(C0RG.A0C, C43501KgU.A00);
        this.A00 = c40216J5f.A00;
    }
}
