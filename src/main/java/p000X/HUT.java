package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class HUT extends AbstractC1521779z {

    /* renamed from: $t */
    public final int f2124$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HUT(C41681s6 c41681s6, InterfaceC44617Kzb interfaceC44617Kzb) {
        this(0);
        this.f2124$t = 0;
        this.A01 = interfaceC44617Kzb;
        this.A00 = c41681s6;
    }

    @Override // p000X.HVH
    public Class A05() {
        switch (this.f2124$t) {
            case 0:
                return C39129Ih1.class;
            case 1:
            case 2:
                return C6IN.class;
            default:
                return null;
        }
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        String str;
        String str2;
        switch (this.f2124$t) {
            case 0:
                InterfaceC44617Kzb interfaceC44617Kzb = (InterfaceC44617Kzb) this.A01;
                if (interfaceC44617Kzb == null || !interfaceC44617Kzb.AQc()) {
                    return;
                }
                if (((C40691qE) C272118f.A01(16691)).A06("reels_interstitial")) {
                    ((C42024Ju1) C272118f.A01(115155)).A08(((C41681s6) this.A00).A0C, new K9G(), null, null, "reels_interstitial");
                    return;
                }
                return;
            case 1:
                C6IN c6inA01 = HVH.A01(interfaceC21871Abq);
                C6IX c6ix = c6inA01.A01;
                if (c6ix == null || (str = c6inA01.A02) == null || !str.equals(((C8uC) this.A01).A03.A03()) || c6ix == C6IX.A03 || c6ix == C6IX.A02) {
                    return;
                }
                ((C2JG) this.A00).A03(c6ix);
                return;
            case 2:
                C6IN c6inA012 = HVH.A01(interfaceC21871Abq);
                C6IX c6ix2 = c6inA012.A01;
                if (c6ix2 == null || (str2 = c6inA012.A02) == null || !str2.equals(((C188288uF) this.A01).A01.A03()) || c6ix2 == C6IX.A03 || c6ix2 == C6IX.A02) {
                    return;
                }
                AbstractC22355AkG.A1P((C2JG) this.A00, !c6ix2.A00());
                return;
            default:
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HUT(int i) {
        super(false);
        this.f2124$t = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HUT(C2JG c2jg, C8uC c8uC) {
        this(1);
        this.f2124$t = 1;
        this.A01 = c8uC;
        this.A00 = c2jg;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HUT(C2JG c2jg, C188288uF c188288uF) {
        this(2);
        this.f2124$t = 2;
        this.A01 = c188288uF;
        this.A00 = c2jg;
    }
}
