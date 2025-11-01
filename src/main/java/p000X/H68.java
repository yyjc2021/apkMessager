package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class H68 implements HOV {
    public HOV A00;
    public HOV A01;
    public HOV A02;

    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        List list = (List) this.A02.A4k(obj, obj2);
        if (list.isEmpty()) {
            return C17700kr.A00;
        }
        Object objA4k = this.A01.A4k(obj, obj2);
        Object objA4k2 = this.A00.A4k(obj, obj2);
        List listA1F = AbstractC16250gj.A1F(objA4k);
        if (objA4k2 == null) {
            return AbstractC12100Xa.A0e(list, listA1F);
        }
        return AbstractC12100Xa.A0e(C24750yX.A07(objA4k2), AbstractC12100Xa.A0e(list, listA1F));
    }
}
