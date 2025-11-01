package p000X;

import android.content.Context;
import java.util.List;

/* renamed from: X.7vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169387vr implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC22290AjA A01;
    public final InterfaceC22279Aiz A02;

    public C169387vr(InterfaceC22290AjA interfaceC22290AjA, InterfaceC22279Aiz interfaceC22279Aiz) {
        C24750yX.A0G(interfaceC22279Aiz, 1);
        C24750yX.A0G(interfaceC22290AjA, 2);
        this.A02 = interfaceC22279Aiz;
        this.A01 = interfaceC22290AjA;
        this.A00 = EnumC149266xR.A0K;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        C6ER c6er = c131016Ek.A01.A02;
        InterfaceC22290AjA interfaceC22290AjA = this.A01;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        C169397vs c169397vsAz6 = interfaceC22290AjA.Az6(context, interfaceC164647mX);
        if (c169397vsAz6 == null) {
            c169397vsAz6 = C169397vs.A02;
        }
        return new C169407vt(c1gb, this.A02.Agk(c6er, ((AbstractC187088rA) interfaceC164647mX).A0F), c169397vsAz6.A00, Double.doubleToRawLongBits(c169397vsAz6.A01));
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
