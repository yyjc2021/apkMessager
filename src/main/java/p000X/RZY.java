package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RZY implements InterfaceC44503Kxl {
    public final /* synthetic */ RZF A00;

    public RZY(RZF rzf) {
        this.A00 = rzf;
    }

    @Override // p000X.InterfaceC44503Kxl
    public /* bridge */ /* synthetic */ Object DGB(Object obj, Object obj2) {
        C24750yX.A0G(obj2, 1);
        RZF rzf = this.A00;
        RZZ rzz = rzf.A02.A05;
        List list = rzf.A01;
        Number number = (Number) rzz.DGB(obj, Integer.valueOf(list.indexOf(obj2) + 1));
        if (number != null) {
            return list.get(number.intValue() - 1);
        }
        return null;
    }

    @Override // p000X.InterfaceC44503Kxl
    public String getName() {
        return this.A00.A00;
    }
}
