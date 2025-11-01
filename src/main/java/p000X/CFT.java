package p000X;

import android.os.Handler;

/* loaded from: classes6.dex */
public final class CFT extends AbstractC1521779z {
    public Handler A00;
    public C0M4 A01;
    public C167207rt A02;
    public AH6 A03;
    public C118825ig A04;
    public HTZ A05;
    public InterfaceC44543KyP A06;
    public InterfaceC44543KyP A07;

    @Override // p000X.HVH
    public Class A05() {
        return C6IN.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        InterfaceC44543KyP interfaceC44543KyP;
        C167327sI c167327sIA04;
        C6IN c6in = (C6IN) interfaceC21871Abq;
        C24750yX.A0G(c6in, 0);
        C0M4 c0m4 = this.A01;
        AH6 ah6 = this.A03;
        if (c0m4 != null && ah6 != null && (c167327sIA04 = ((C131276Fw) c0m4.get()).A08(this.A02).A04()) != null) {
            int iOrdinal = c6in.A01.ordinal();
            if (iOrdinal == 4) {
                c167327sIA04.A1N(ah6);
            } else if (iOrdinal == 7 || iOrdinal == 9) {
                ah6.A00();
            }
        }
        String strA01 = C7Zh.A01(c6in.A01);
        if (strA01 == null || (interfaceC44543KyP = this.A07) == null) {
            return;
        }
        HTZ htz = this.A05;
        C118825ig c118825ig = this.A04;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A04(strA01, 0);
        c36443HSz.A03(c118825ig);
        AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyP);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(InterfaceC44543KyP interfaceC44543KyP) {
        if (this.A06 == null) {
            if (interfaceC44543KyP != null) {
                this.A00 = AnonymousClass001.A09();
                this.A01 = C273518x.A00(66885);
                this.A03 = new CFS(this);
            } else {
                this.A01 = null;
                this.A03 = null;
                this.A00 = null;
            }
        } else if (interfaceC44543KyP == null) {
        }
        this.A06 = interfaceC44543KyP;
    }
}
