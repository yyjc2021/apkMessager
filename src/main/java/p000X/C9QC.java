package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.9QC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9QC extends AbstractC64162vT {

    @Comparable(type = 13)
    public EnumC168787uq A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Integer num;
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            InterfaceC164877mu interfaceC164877mu = (InterfaceC164877mu) objArr[0];
            EnumC168787uq enumC168787uq = (EnumC168787uq) objArr[1];
            C24750yX.A0G(enumC168787uq, 2);
            if (enumC168787uq == EnumC168787uq.A02) {
                if (interfaceC164877mu != null) {
                    num = C0RG.A0u;
                    interfaceC164877mu.AAb(num);
                }
            } else if (interfaceC164877mu != null) {
                num = C0RG.A15;
                interfaceC164877mu.AAb(num);
            }
            this.A00 = enumC168787uq;
        }
    }
}
