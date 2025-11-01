package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KYR implements Runnable {
    public static final String __redex_internal_original_name = "FDSThemeInternalApi$typography$$inlined$tracePoint$1";
    public final /* synthetic */ EnumC39850Ivv A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ C03G A04;

    public KYR(EnumC39850Ivv enumC39850Ivv, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, List list, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A03 = list;
        this.A01 = c41797Jnk2;
        this.A00 = enumC39850Ivv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2I2 c2i2;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_theme_internal_api_typography");
            C03G c03g = this.A04;
            Iterator it = this.A03.iterator();
            while (true) {
                if (!it.hasNext()) {
                    C41797Jnk c41797Jnk2 = this.A01;
                    c41797Jnk2.A05("used_default_theme", "true");
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    c2i2 = (C2I2) AbstractC36435HSq.A1H(new KW8(this.A00, c41797Jnk2, c03gA0x), "fds_theme_default_typography_lookup", c03gA0x);
                    break;
                }
                EnumC84963xC enumC84963xC = (EnumC84963xC) it.next();
                C41797Jnk c41797Jnk3 = this.A01;
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                InterfaceC44605KzP interfaceC44605KzP = (InterfaceC44605KzP) AbstractC36435HSq.A1H(new KW7(enumC84963xC, c41797Jnk3, c03gA0x2), "fds_theme_object_lookup", c03gA0x2);
                C03G c03gA0x3 = AbstractC22352AkD.A0x();
                c2i2 = (C2I2) AbstractC36435HSq.A1H(new KXX(interfaceC44605KzP, this.A00, c41797Jnk3, c03gA0x3), "fds_theme_typography_lookup", c03gA0x3);
                if (c2i2 != null) {
                    c41797Jnk3.A05("resolved_at_theme", enumC84963xC.name());
                    break;
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, c2i2, "fds_theme_internal_api_typography", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "fds_theme_internal_api_typography");
            throw th;
        }
    }
}
