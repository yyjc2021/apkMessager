package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59917Tzq<E> extends AbstractC19080nT<E> implements InterfaceC60216UDy<E> {
    public int A00;
    public int A01;
    public InterfaceC60216UDy A02;

    public static final void A00(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0s("fromIndex: ", ", toIndex: ", ", size: ", i, i2, i3));
        }
        if (i > i2) {
            throw AbstractC50864Ofz.A0p("fromIndex: ", " > toIndex: ", i, i2);
        }
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00;
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public Object get(int i) {
        TIU.A00(i, this.A00);
        return this.A02.get(this.A01 + i);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i, int i2) {
        A00(i, i2, this.A00);
        InterfaceC60216UDy interfaceC60216UDy = this.A02;
        int i3 = this.A01;
        int i4 = i + i3;
        int i5 = i3 + i2;
        C24750yX.A0G(interfaceC60216UDy, 1);
        C59917Tzq c59917Tzq = new C59917Tzq();
        c59917Tzq.A02 = interfaceC60216UDy;
        c59917Tzq.A01 = i4;
        A00(i4, i5, interfaceC60216UDy.size());
        c59917Tzq.A00 = i5 - i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59917Tzq;
    }
}
