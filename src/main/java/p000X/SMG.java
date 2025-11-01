package p000X;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes11.dex */
public abstract class SMG extends NMM {
    public SMG(View view, NMM nmm) {
        super(view, nmm);
        A0A();
        A0D();
    }

    private void A0A() {
        TC5 tc5A0u = A0c().A0u();
        NFD nfd = this.A04;
        CallableC56303Rzv.A01(nfd, SX7.A0G, tc5A0u, this, 7);
        CallableC59793Txl.A02(nfd, SX7.A1S, this, 9);
    }

    private void A0D() {
        NFD nfd = this.A04;
        nfd.A03.add(SX7.A0B);
    }

    @Override // p000X.NMM
    public Rect A0n() {
        for (NMM nmmA0Z = this; nmmA0Z != null; nmmA0Z = nmmA0Z.A0Z()) {
            if (nmmA0Z.A0i().contains(SUN.VIEW)) {
                Rect rectA0n = nmmA0Z.A0n();
                Rect rectA0o = A0o();
                rectA0o.offset(rectA0n.left, rectA0n.top);
                return rectA0o;
            }
        }
        return AbstractC36435HSq.A0Y();
    }

    @Override // p000X.NMM
    public Rect A0o() {
        NMM nmmA0Z = A0Z();
        Rect rect = new Rect((Rect) A0d().A00(SX7.A0B));
        if (nmmA0Z != null) {
            Rect rectA0o = nmmA0Z.A0o();
            rect.offset(rectA0o.left, rectA0o.top);
        }
        return rect;
    }
}
