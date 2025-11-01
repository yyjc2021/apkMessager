package p000X;

import android.view.View;

/* renamed from: X.IhR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39151IhR extends AbstractC36482HUz {
    public View A00;

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        this.A00.setOnClickListener(null);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        if (z) {
            K07.A01(this.A00, this, 62);
        }
    }

    public void A0i() {
        C6IC c6ic = ((AbstractC36482HUz) this).A06;
        if (c6ic != null) {
            AbstractC36448HTg.A02(EnumC105054wK.A2g, c6ic);
        }
    }

    public void A0j() {
        C6IC c6ic = ((AbstractC36482HUz) this).A06;
        if (c6ic != null) {
            AbstractC36448HTg.A03(EnumC105054wK.A2g, c6ic, -1);
        }
    }
}
