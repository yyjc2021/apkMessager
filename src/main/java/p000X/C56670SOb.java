package p000X;

import com.facebook.inject.FbInjector;

/* renamed from: X.SOb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56670SOb extends THF {
    public C56670SOb() {
        super(FbInjector.A00());
    }

    @Override // p000X.THF
    public Integer A00(String str) {
        Integer num;
        synchronized (this.A09) {
            AbstractC93744aC.A17(this.A07);
            boolean zA04 = false;
            if (!C18N.A0Q(this.A08).Ac7((C28051Cd) C18O.A0N().A0B.getValue(), false) && !str.equals(C18M.A00(523)) && !str.equals(C18M.A00(324)) && !str.equals("on_login") && !str.equals("configs_fetch")) {
                zA04 = super.A04();
            }
            if (zA04) {
                num = "periodic".equals(this.A06) ? C0RG.A0C : C0RG.A01;
            } else if (this.A05) {
                num = "periodic".equals(this.A06) ? C0RG.A0Y : C0RG.A0N;
            } else {
                C1BN.A0B();
                num = C0RG.A00;
                A03(new C59354Tmq(this), num, str);
            }
        }
        return num;
    }
}
