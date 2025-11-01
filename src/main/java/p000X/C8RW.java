package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.8RW */
/* loaded from: classes5.dex */
public abstract class C8RW {
    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public static final AbstractC63382tr A00(String str, AbstractC63382tr abstractC63382tr) {
        InterfaceC22154Age interfaceC22154Age;
        if (str == null) {
            return abstractC63382tr;
        }
        C21856AbV c21856AbV = new C21856AbV();
        if (!(abstractC63382tr instanceof InterfaceC22154Age) || (interfaceC22154Age = (InterfaceC22154Age) abstractC63382tr) == null) {
            interfaceC22154Age = AbstractC119315jt.A00;
        }
        c21856AbV.A02 = interfaceC22154Age;
        c21856AbV.A01 = abstractC63382tr;
        c21856AbV.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21856AbV;
    }

    public static final void A01(int i) {
        if (i < 1) {
            throw AbstractC10760Rg.A03("Expected positive parallelism level, but got ", i);
        }
    }
}
