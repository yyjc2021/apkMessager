package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.QyS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54214QyS implements InterfaceC56100Rvq {

    /* renamed from: $t */
    public final int f3152$t;
    public final Object A00;

    public C54214QyS(Object obj, int i) {
        this.f3152$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC56100Rvq
    public final void accept(Object obj) {
        switch (this.f3152$t) {
            case 0:
                ((ImmutableList.Builder) this.A00).add(obj);
                break;
            case 1:
                InterfaceC56100Rvq interfaceC56100Rvq = (InterfaceC56100Rvq) this.A00;
                if (obj instanceof C6K2) {
                    interfaceC56100Rvq.accept(obj);
                    break;
                }
                break;
            default:
                C54659RHj c54659RHj = (C54659RHj) this.A00;
                C53488QJr c53488QJr = (C53488QJr) obj;
                long j = c53488QJr.A02;
                byte[] bArrA00 = AbstractC53287QAo.A00(c53488QJr.A03, c53488QJr.A00);
                RKA rka = new RKA();
                rka.A00 = j;
                rka.A01 = bArrA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54659RHj.A06.add(rka);
                long j2 = c54659RHj.A02;
                if (j2 == -9223372036854775807L || c53488QJr.A01 >= j2) {
                    InterfaceC56102Rvs interfaceC56102Rvs = c54659RHj.A04;
                    AbstractC116205dI.A02(interfaceC56102Rvs);
                    byte[] bArr = rka.A01;
                    int length = bArr.length;
                    C6OJ c6oj = c54659RHj.A03;
                    c6oj.A0Z(bArr, length);
                    interfaceC56102Rvs.CtJ(c6oj, length);
                    InterfaceC56102Rvs.A01(c54659RHj.A04, length, rka.A00);
                    break;
                }
                break;
        }
    }
}
