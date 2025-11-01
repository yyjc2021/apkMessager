package p000X;

import android.content.res.Resources;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.70i */
/* loaded from: classes4.dex */
public final class C1508970i implements InterfaceC165467o1 {
    public static final C1508970i A02 = new C1508970i(new C1509370m(C01882._name_removed__res_0x7f19001b));
    public final InterfaceC21901AcL A00 = EnumC149266xR.A0Q;
    public final InterfaceC22037AeZ A01;

    public C1508970i(InterfaceC22037AeZ interfaceC22037AeZ) {
        this.A01 = interfaceC22037AeZ;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        int iCs9;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C6ER c6er = ((C131016Ek) interfaceC21908AcS).A01.A02;
        if (c6er == C6ER.A02 || c6er == C6ER.A05) {
            InterfaceC22037AeZ interfaceC22037AeZ = this.A01;
            Resources resources = c44101wk.A0C.getResources();
            C24750yX.A0C(resources);
            iCs9 = interfaceC22037AeZ.Cs9(resources);
        } else {
            iCs9 = 0;
        }
        C2GO c2goA00 = C2GL.A00(c44101wk);
        c2goA00.A2P(c1gb);
        c2goA00.A20(AnonymousClass277.TOP, iCs9);
        return c2goA00.A2N();
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
