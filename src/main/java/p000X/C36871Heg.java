package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Heg */
/* loaded from: classes8.dex */
public final class C36871Heg {
    public final C36624HaZ A00;
    public final InterfaceC44543KyP A01;
    public final List A02;
    public final Function1 A03;

    public C36871Heg(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        this.A01 = interfaceC44543KyP;
        this.A00 = c36624HaZ;
        this.A03 = null;
        this.A02 = null;
    }

    public final Object A00(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Function1 function1 = this.A03;
        if (function1 != null) {
            return function1.invoke(c44871L9k);
        }
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        if (interfaceC44543KyP != null) {
            C36624HaZ c36624HaZA01 = this.A00;
            if (c36624HaZA01 == null) {
                List list = this.A02;
                if (list != null && c36624HaZ != null) {
                    c36624HaZA01 = AbstractC36765Hcv.A01(c36624HaZ, list);
                }
            }
            return AbstractC36680HbT.A00(c36624HaZA01, c44871L9k, interfaceC44543KyP);
        }
        AbstractC36971HgL.A02("BloksCallback", "An attempt to invoke an invalid callback");
        return null;
    }

    public C36871Heg(Function1 function1) {
        this.A01 = null;
        this.A00 = null;
        this.A03 = function1;
        this.A02 = null;
    }

    public C36871Heg(InterfaceC44543KyP interfaceC44543KyP, List list) {
        this.A01 = interfaceC44543KyP;
        this.A00 = null;
        this.A03 = null;
        this.A02 = list;
    }
}
