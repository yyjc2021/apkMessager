package p000X;

import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120855mo {
    public C873844v A00;
    public InterfaceC164447mC A01;

    @NeverInline
    public final RecyclerView A00() {
        C873844v c873844v = this.A00;
        if (c873844v != null) {
            return c873844v.A02();
        }
        return null;
    }

    @NeverInline
    public final void A01(int i, int i2) {
        InterfaceC164447mC interfaceC164447mC = this.A01;
        if (interfaceC164447mC != null) {
            interfaceC164447mC.CuD(i, i2);
        }
    }

    public final void A02(Integer num, int i, int i2) {
        C24750yX.A0G(num, 2);
        InterfaceC164447mC interfaceC164447mC = this.A01;
        if (interfaceC164447mC != null) {
            interfaceC164447mC.DBB(num, i, i2);
        }
    }

    public final void A03(Integer num, Object obj) {
        AbstractC93754aD.A1K(obj, num);
        InterfaceC164447mC interfaceC164447mC = this.A01;
        if (interfaceC164447mC != null) {
            interfaceC164447mC.DBA(num, obj);
        }
    }

    @NeverInline
    public final void A04(Function1 function1) {
        C873844v c873844v = this.A00;
        if (c873844v != null) {
            c873844v.A02 = new C28941DjH(function1);
        }
    }
}
