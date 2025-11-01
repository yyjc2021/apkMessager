package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.7r6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7r6 implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00 = EnumC149266xR.A0a;
    public final InterfaceC22181AhA A01;
    public final InterfaceC22136AgM A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C7r6(InterfaceC22181AhA interfaceC22181AhA, InterfaceC22136AgM interfaceC22136AgM, boolean z, boolean z2, boolean z3) {
        this.A01 = interfaceC22181AhA;
        this.A02 = interfaceC22136AgM;
        this.A04 = z;
        this.A03 = z2;
        this.A05 = z3;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        InterfaceC22136AgM interfaceC22136AgM;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        InterfaceC22181AhA interfaceC22181AhA = this.A01;
        if ((interfaceC22181AhA == null || !interfaceC22181AhA.BVO(interfaceC21908AcS)) && ((interfaceC22136AgM = this.A02) == null || !interfaceC22136AgM.BVO(interfaceC21908AcS))) {
            return c1gb;
        }
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return new C169427vv(C1BN.A06(interfaceC90234Iy), c1gb, interfaceC22181AhA, this.A02, null, interfaceC21908AcS, this.A04, this.A03, this.A05);
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
