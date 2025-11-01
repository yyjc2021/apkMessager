package p000X;

import androidx.compose.p002ui.unit.Constraints;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Tb3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58691Tb3 implements UCI {
    public final InterfaceC60139UAf A00;
    public final Integer A01;
    public final Integer A02;

    public C58691Tb3(InterfaceC60139UAf interfaceC60139UAf, Integer num, Integer num2) {
        this.A00 = interfaceC60139UAf;
        this.A01 = num;
        this.A02 = num2;
    }

    @Override // p000X.InterfaceC60139UAf
    public Object B4Q() {
        return this.A00.B4Q();
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biw(int i) {
        return this.A00.Biw(i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biz(int i) {
        return this.A00.Biz(i);
    }

    @Override // p000X.UCI
    public TUX Bju(long j) {
        int i;
        C56442S6r c56442S6r;
        long jA0I;
        long j2;
        Integer num = this.A02;
        Integer num2 = C0RG.A00;
        Integer num3 = this.A01;
        Integer num4 = C0RG.A01;
        if (num == num2) {
            InterfaceC60139UAf interfaceC60139UAf = this.A00;
            int iA00 = Constraints.A00(j);
            int iBiz = num3 == num4 ? interfaceC60139UAf.Biz(iA00) : interfaceC60139UAf.BkK(iA00);
            i = Constraints.A05(j) ? iA00 : 32767;
            c56442S6r = new C56442S6r();
            jA0I = AbstractC56224RyX.A0I(iBiz);
            j2 = i;
        } else {
            InterfaceC60139UAf interfaceC60139UAf2 = this.A00;
            int iA01 = Constraints.A01(j);
            int iBiw = num3 == num4 ? interfaceC60139UAf2.Biw(iA01) : interfaceC60139UAf2.BkH(iA01);
            i = Constraints.A06(j) ? iA01 : 32767;
            c56442S6r = new C56442S6r();
            jA0I = AbstractC56224RyX.A0I(i);
            j2 = iBiw;
        }
        c56442S6r.A0U((j2 & KeyPairVersion.UINT32MAX) | jA0I);
        return c56442S6r;
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkH(int i) {
        return this.A00.BkH(i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkK(int i) {
        return this.A00.BkK(i);
    }
}
