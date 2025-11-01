package p000X;

import android.view.ViewOutlineProvider;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KA0 implements InterfaceC75743dY {
    public final int A00;
    public final int A01;
    public final long A02;
    public final ViewOutlineProvider A03;
    public final JA5 A04;

    public KA0(ViewOutlineProvider viewOutlineProvider, int i, int i2, long j) {
        this.A02 = j;
        this.A03 = viewOutlineProvider;
        this.A00 = i;
        this.A01 = i2;
        JA5 ja5 = new JA5();
        ja5.A02 = j;
        ja5.A03 = viewOutlineProvider;
        ja5.A00 = i;
        ja5.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = ja5;
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        C24750yX.A0I(c41681s6, anonymousClass205);
        anonymousClass205.A0H(AbstractC22356AkH.A01(c41681s6, this.A02));
        anonymousClass205.A0S(this.A03);
        int i = this.A00;
        C42051so c42051soA02 = AnonymousClass205.A02(anonymousClass205);
        c42051soA02.A0H |= 134217728;
        c42051soA02.A06 = i;
        int i2 = this.A01;
        C42051so c42051soA022 = AnonymousClass205.A02(anonymousClass205);
        c42051soA022.A0H |= 268435456;
        c42051soA022.A07 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KA0) {
                KA0 ka0 = (KA0) obj;
                if (this.A02 != ka0.A02 || !C24750yX.areEqual(this.A03, ka0.A03) || this.A00 != ka0.A00 || this.A01 != ka0.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A03, AbstractC22358AkJ.A03(this.A02)) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShadowStyleItem(elevation=");
        AbstractC36439HSu.A0t(this.A02, sbA0k);
        sbA0k.append(", outlineProvider=");
        sbA0k.append(this.A03);
        sbA0k.append(", ambientShadowColor=");
        sbA0k.append(this.A00);
        sbA0k.append(", spotShadowColor=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
