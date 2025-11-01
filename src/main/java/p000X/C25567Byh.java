package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Byh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25567Byh extends AbstractC64162vT {

    @Comparable(type = 13)
    public C45441zC A00;

    @Comparable(type = 13)
    public InterfaceC30086E7x A01;

    @Comparable(type = 13)
    public InterfaceC30087E7y A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            InterfaceC30086E7x interfaceC30086E7x = this.A01;
            InterfaceC30087E7y interfaceC30087E7y = this.A02;
            InterfaceC30086E7x interfaceC30086E7x2 = (InterfaceC30086E7x) objArr[0];
            InterfaceC30087E7y interfaceC30087E7y2 = (InterfaceC30087E7y) objArr[1];
            C24750yX.A0G(interfaceC30086E7x2, 2);
            if (!interfaceC30086E7x2.equals(interfaceC30086E7x) || !C24750yX.areEqual(interfaceC30087E7y2, interfaceC30087E7y)) {
                interfaceC30086E7x = interfaceC30086E7x2;
                interfaceC30087E7y = interfaceC30087E7y2;
            }
            this.A01 = interfaceC30086E7x;
            this.A02 = interfaceC30087E7y;
        }
    }
}
