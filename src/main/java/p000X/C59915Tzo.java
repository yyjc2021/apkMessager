package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59915Tzo<E> extends AbstractC19080nT<E> implements InterfaceC60215UDx<E> {
    public int A00;
    public int A01;
    public InterfaceC60215UDx A02;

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
        AbstractC58460THd.A00(i, this.A00);
        return this.A02.get(this.A01 + i);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i, int i2) {
        A00(i, i2, this.A00);
        InterfaceC60215UDx interfaceC60215UDx = this.A02;
        int i3 = this.A01;
        int i4 = i + i3;
        int i5 = i3 + i2;
        C59915Tzo c59915Tzo = new C59915Tzo();
        c59915Tzo.A02 = interfaceC60215UDx;
        c59915Tzo.A01 = i4;
        A00(i4, i5, interfaceC60215UDx.size());
        c59915Tzo.A00 = i5 - i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59915Tzo;
    }
}
