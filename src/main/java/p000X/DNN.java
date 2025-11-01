package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class DNN implements InterfaceC88664Bi {

    /* renamed from: $t */
    public final int f1255$t;
    public final Object A00;

    public DNN(Object obj, int i) {
        this.f1255$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC88664Bi
    public void C4R() {
        Object value;
        ImmutableList immutableList;
        switch (this.f1255$t) {
            case 0:
                B60 b60 = (B60) this.A00;
                b60.A0A = false;
                B60.A02(b60);
                break;
            case 1:
                C23155Ay7.A06((C23155Ay7) this.A00, false);
                break;
            case 2:
                C23333B4d c23333B4d = (C23333B4d) this.A00;
                c23333B4d.A06 = false;
                C23333B4d.A03(c23333B4d);
                break;
            case 3:
                C23352B4y c23352B4y = (C23352B4y) this.A00;
                c23352B4y.A07 = false;
                C23352B4y.A02(c23352B4y);
                break;
            case 4:
                C0WC c0wc = ((C23148Ay0) this.A00).A08;
                do {
                    value = c0wc.getValue();
                    immutableList = (ImmutableList) BTN.A00(c0wc);
                    C24750yX.A0G(immutableList, 0);
                } while (!c0wc.AH4(value, new BTN(immutableList, false)));
        }
    }

    @Override // p000X.InterfaceC88664Bi
    public void CYD(C0MK c0mk) {
        Object value;
        ImmutableList immutableList;
        switch (this.f1255$t) {
            case 0:
                B60 b60 = (B60) this.A00;
                b60.A0A = false;
                B60.A02(b60);
                break;
            case 1:
                C23155Ay7 c23155Ay7 = (C23155Ay7) this.A00;
                AbstractC22356AkH.A1U(c23155Ay7.A0E, new BTN(TSj.A00(C23155Ay7.A01(c23155Ay7)), 6, false));
                break;
            case 2:
                C23333B4d c23333B4d = (C23333B4d) this.A00;
                c23333B4d.A06 = false;
                C23333B4d.A03(c23333B4d);
                break;
            case 3:
                C23352B4y c23352B4y = (C23352B4y) this.A00;
                c23352B4y.A07 = false;
                C23352B4y.A02(c23352B4y);
                break;
            case 4:
                C0WC c0wc = ((C23148Ay0) this.A00).A08;
                do {
                    value = c0wc.getValue();
                    immutableList = (ImmutableList) c0mk.first;
                    C24750yX.A0G(immutableList, 0);
                } while (!c0wc.AH4(value, new BTN(immutableList, false)));
            default:
                C27791D4j c27791D4j = (C27791D4j) this.A00;
                c27791D4j.A08 = C27791D4j.A00(((C21D) C273418w.A0D(c27791D4j.A02)).A01(AbstractC22359AkK.A04(((C21D) C273418w.A0D(c27791D4j.A02)).A01)));
                C27791D4j.A01(c27791D4j);
                break;
        }
    }

    @Override // p000X.InterfaceC88664Bi
    public /* synthetic */ void onSuccess() {
    }
}
