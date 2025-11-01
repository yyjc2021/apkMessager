package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1IB */
/* loaded from: classes2.dex */
public final class C1IB {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Map A03;
    public final Map A04;
    public final int[] A05;
    public final InterfaceC90234Iy A06;

    public C1IB() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        this.A06 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = C1BN.A06(interfaceC90234Iy);
        this.A02 = C273518x.A00(68118);
        this.A01 = C273518x.A00(131091);
        this.A04 = new HashMap();
        C1IC c1ic = C1IC.A03;
        List list = C1ID.A02;
        C03R c03r = new C03R(5505026, new C1IE(c1ic, list, new C61772r7(this, 13)));
        C03R c03r2 = new C03R(5505028, new C1IE(c1ic, list, new C61772r7(this, 22)));
        C1IC c1ic2 = C1IC.A02;
        C03R c03r3 = new C03R(5505027, new C1IE(c1ic2, list, new C61772r7(this, 23)));
        C03R c03r4 = new C03R(544416960, new C1IE(c1ic2, list, new C61772r7(this, 24)));
        C03R c03r5 = new C03R(544413960, new C1IE(c1ic2, list, new C61772r7(this, 25), new C61772r7(this, 26)));
        C03R c03r6 = new C03R(544421695, new C1IE(c1ic, list, new C61772r7(this, 27), new C61772r7(this, 28)));
        C03R c03r7 = new C03R(544423579, new C1IE(c1ic, list, new C61772r7(this, 29), new C61772r7(this, 3)));
        C1IC c1ic3 = C1IC.A07;
        List list2 = C1ID.A03;
        C03R c03r8 = new C03R(544413868, new C1IE(c1ic3, list2, new C61772r7(this, 4), new C61772r7(this, 5)));
        C03R c03r9 = new C03R(544409900, new C1IE(c1ic3, list2, new C61772r7(this, 6), new C61772r7(this, 7)));
        C03R c03r10 = new C03R(544419979, new C1IE(c1ic3, list2, new C61772r7(this, 8), new C61772r7(this, 9)));
        C1IC c1ic4 = C1IC.A05;
        List list3 = C1ID.A00;
        C03R c03r11 = new C03R(5505081, new C1IE(c1ic4, list3, new C61772r7(this, 10)));
        C03R c03r12 = new C03R(5505032, new C1IE(c1ic3, list2, new C61772r7(this, 11)));
        C03R c03r13 = new C03R(5510864, new C1IE(c1ic3, list2, new C61772r7(this, 12)));
        C03R c03r14 = new C03R(937170214, new C1IE(c1ic3, list2, new C61772r7(this, 14), new C61772r7(this, 15)));
        C03R c03r15 = new C03R(937167256, new C1IE(c1ic3, list2, new C61772r7(this, 16), new C61772r7(this, 17)));
        C03R c03r16 = new C03R(5505105, new C1IE(c1ic4, list3, new C61772r7(this, 18)));
        C1IC c1ic5 = C1IC.A06;
        Map mapA0D = C05A.A0D(c03r, c03r2, c03r3, c03r4, c03r5, c03r6, c03r7, c03r8, c03r9, c03r10, c03r11, c03r12, c03r13, c03r14, c03r15, c03r16, new C03R(5520807, new C1IE(c1ic5, list2, new C61772r7(this, 19))), new C03R(5505076, new C1IE(c1ic5, list2, new C61772r7(this, 20))), new C03R(144192964, new C1IE(C1IC.A04, list, C1IH.A00, new C61772r7(this, 21))));
        this.A03 = mapA0D;
        this.A05 = AbstractC12100Xa.A18(mapA0D.keySet());
    }
}
