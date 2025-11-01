package p000X;

import java.util.List;

/* renamed from: X.0vO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23580vO {
    public C0LY A00;
    public C02l A01;

    public abstract List A01(C0LY c0ly, Integer num);

    private void A00(Throwable th) {
        C18960nH.A0I("Fixie", "exception in FixieInitializer", th);
        C02l c02l = this.A01;
        if (c02l == null || c02l.A00.get() == null) {
            return;
        }
        C02l c02l2 = this.A01;
        InterfaceC09250Jq interfaceC09250JqACm = (c02l2 == null ? null : (C0NX) c02l2.A00.get()).ACm(AnonymousClass001.A0K(), "FixieInitializer", 817901561);
        interfaceC09250JqACm.CxF(th);
        interfaceC09250JqACm.report();
    }

    public final void A02(InterfaceC09380Kk interfaceC09380Kk) {
        try {
            C02l c02l = this.A01;
            if (c02l != null) {
                ((AbstractC23570vN) interfaceC09380Kk).A00 = c02l;
            }
            interfaceC09380Kk.init();
        } catch (Throwable th) {
            A00(th);
        }
    }

    public final void A03(Integer num) {
        try {
            List<InterfaceC09380Kk> listA01 = A01(this.A00, num);
            if (listA01 != null) {
                for (InterfaceC09380Kk interfaceC09380Kk : listA01) {
                    if (interfaceC09380Kk != null) {
                        A02(interfaceC09380Kk);
                    }
                }
            }
        } catch (Throwable th) {
            A00(th);
        }
    }
}
