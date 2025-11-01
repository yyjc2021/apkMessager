package p000X;

import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.4R1 */
/* loaded from: classes3.dex */
public final class C4R1 extends AbstractC91864Qo {
    public int A00;
    public AbstractC78133k5[] A01;

    public static C4R1 A00(AbstractC78133k5 abstractC78133k5, AbstractC78133k5 abstractC78133k52) {
        AbstractC78133k5[] abstractC78133k5Arr;
        if (abstractC78133k52 instanceof C4R1) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(abstractC78133k5);
            ((C4R1) abstractC78133k52).A01(arrayListA0t);
            abstractC78133k5Arr = (AbstractC78133k5[]) arrayListA0t.toArray(new AbstractC78133k5[arrayListA0t.size()]);
        } else {
            abstractC78133k5Arr = new AbstractC78133k5[]{abstractC78133k5, abstractC78133k52};
        }
        AbstractC78133k5 abstractC78133k53 = abstractC78133k5Arr[0];
        C4R1 c4r1 = new C4R1();
        ((AbstractC91864Qo) c4r1).A00 = abstractC78133k53;
        c4r1.A01 = abstractC78133k5Arr;
        c4r1.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4r1;
    }

    private void A01(List list) {
        AbstractC78133k5[] abstractC78133k5Arr = this.A01;
        int length = abstractC78133k5Arr.length;
        for (int i = this.A00 - 1; i < length; i++) {
            AbstractC78133k5 abstractC78133k5 = abstractC78133k5Arr[i];
            if (abstractC78133k5 instanceof C4R1) {
                ((C4R1) abstractC78133k5).A01(list);
            } else {
                list.add(abstractC78133k5);
            }
        }
    }

    @Override // p000X.AbstractC91864Qo, p000X.AbstractC78133k5
    public AbstractC78133k5 A2B() {
        EnumC39391nP enumC39391nPA2C = ((AbstractC91864Qo) this).A00.A2C();
        if (enumC39391nPA2C == EnumC39391nP.A06 || enumC39391nPA2C == EnumC39391nP.A05) {
            int i = 1;
            while (true) {
                EnumC39391nP enumC39391nPA22 = A22();
                if (enumC39391nPA22 == null) {
                    break;
                }
                if (enumC39391nPA22._isStructStart) {
                    i++;
                } else if (enumC39391nPA22._isStructEnd && i - 1 == 0) {
                    return this;
                }
            }
        }
        return this;
    }
}
