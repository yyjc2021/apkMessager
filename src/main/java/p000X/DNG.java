package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DNG implements InterfaceC76173ec {

    /* renamed from: $t */
    public final int f1253$t;
    public final Object A00;

    public DNG(Object obj, int i) {
        this.f1253$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76173ec
    public void C4R() {
        switch (this.f1253$t) {
            case 0:
                B60 b60 = (B60) this.A00;
                b60.A09 = false;
                B60.A02(b60);
                break;
            case 1:
                C23155Ay7.A05((C23155Ay7) this.A00, false);
                break;
            case 2:
                C5J c5j = (C5J) this.A00;
                c5j.A03(BSb.A00(BTS.A00(((D96) c5j).A04), null, null, 2045, false, false));
                break;
        }
    }

    @Override // p000X.InterfaceC76173ec
    public void onSuccess() {
        Integer num;
        switch (this.f1253$t) {
            case 0:
                B60 b60 = (B60) this.A00;
                b60.A09 = false;
                B60.A02(b60);
                return;
            case 1:
                C23155Ay7 c23155Ay7 = (C23155Ay7) this.A00;
                AbstractC22356AkH.A1U(c23155Ay7.A0C, new BTN(TSj.A00(C23155Ay7.A00(c23155Ay7)), 5, false));
                return;
            case 2:
                C5J c5j = (C5J) this.A00;
                ImmutableList immutableListA02 = ((C477828k) C273418w.A0D(c5j.A02)).A02();
                BSb bSbA00 = BTS.A00(((D96) c5j).A04);
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c5j.A03);
                int iA08 = C18N.A1X(C1CO.A03(), 72342595184436138L) ? C18N.A08(C1CO.A03(), 72624070159697456L) : 0;
                C24750yX.A0G(immutableListA02, 0);
                List listA0p = AbstractC12100Xa.A0p(immutableListA02, Math.min(iA08, immutableListA02.size()));
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
                int i = 0;
                for (Object obj : listA0p) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C122265pH c122265pH = (C122265pH) obj;
                    String str = c122265pH.A03;
                    String str2 = c122265pH.A06;
                    String str3 = c122265pH.A05;
                    int iIntValue = c122265pH.A02.intValue();
                    if (iIntValue == 0) {
                        num = C0RG.A01;
                    } else if (iIntValue == 1) {
                        num = C0RG.A0C;
                    } else {
                        if (iIntValue != 2) {
                            throw C18N.A16();
                        }
                        num = C0RG.A0N;
                    }
                    InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(c122265pH.A07);
                    AbstractC165637oT.A1P(str, str2, num);
                    C24750yX.A0G(interfaceC60216UDyA00, 5);
                    BVt bVt = new BVt();
                    bVt.A01 = str;
                    bVt.A03 = str2;
                    bVt.A02 = str3;
                    bVt.A00 = num;
                    bVt.A04 = interfaceC60216UDyA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(bVt);
                    i = i2;
                }
                int size = immutableListA02.size();
                c0m4A0I.get();
                c5j.A03(BSb.A00(bSbA00, Boolean.valueOf(AbstractC165627oS.A1W(size, C18N.A1X(C1CO.A03(), 72342595184436138L) ? C18N.A08(C1CO.A03(), 72624070159697456L) : 0)), arrayListA1R, 2040, false, false));
                return;
            default:
                return;
        }
    }
}
