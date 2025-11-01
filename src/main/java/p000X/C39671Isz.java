package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Isz */
/* loaded from: classes8.dex */
public final class C39671Isz extends KL1 {
    public final AnonymousClass473 A00;
    public final InterfaceC44496Kxd A01;
    public final C40982JaC A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C39671Isz(AnonymousClass473 anonymousClass473, InterfaceC44496Kxd interfaceC44496Kxd, C40982JaC c40982JaC) {
        super(anonymousClass473, C0RG.A00, 16);
        C24750yX.A0G(c40982JaC, 2);
        this.A00 = anonymousClass473;
        this.A02 = c40982JaC;
        this.A01 = interfaceC44496Kxd;
    }

    @NeverInline
    public static C41779JnP A00(AbstractC37438Hqe abstractC37438Hqe) {
        return ((KL3) abstractC37438Hqe.A07()).A00.A02.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39671Isz) {
                C39671Isz c39671Isz = (C39671Isz) obj;
                if (!C24750yX.areEqual(this.A00, c39671Isz.A00) || !C24750yX.areEqual(this.A02, c39671Isz.A02) || !C24750yX.areEqual(this.A01, c39671Isz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, C18N.A06(this.A00)) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAITaskArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A00);
        sbA0k.append(this.A02);
        sbA0k.append(", callback=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
