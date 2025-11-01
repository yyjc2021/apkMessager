package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class SMD extends SMG {
    public Drawable A00;

    public SMD(View view, NMM nmm, Object obj) {
        super(view, nmm);
        this.A00 = (Drawable) obj;
        A09();
        A08();
    }

    private List A07() {
        Object objA00 = A0d().A00(SX7.A0C);
        C06D.A02(objA00);
        return Collections.singletonList(((Class) objA00).getName());
    }

    private void A08() {
        C69703Gz c69703Gz = A0c().A0u().A01;
        NFD nfd = this.A04;
        CallableC59793Txl.A02(nfd, SX7.A05, this, 6);
        CallableC59793Txl.A02(nfd, SX7.A0B, this, 5);
        CallableC59793Txl.A02(nfd, SX7.A0C, this, 4);
        CallableC56303Rzv.A01(nfd, SX7.A0O, c69703Gz, this, 6);
        CallableC56303Rzv.A01(nfd, SX7.A0R, c69703Gz, this, 5);
        CallableC56303Rzv.A01(nfd, SX7.A0Q, c69703Gz, this, 4);
        CallableC56303Rzv.A01(nfd, SX7.A0P, c69703Gz, this, 3);
        CallableC59793Txl.A02(nfd, SX7.A0N, this, 3);
    }

    private void A09() {
        NFD nfd = this.A04;
        nfd.A03.add(SX7.A0C);
    }

    @Override // p000X.NMM
    public String A0p() {
        return (String) C18N.A0p(A07());
    }

    @Override // p000X.NMM
    public boolean A0r() {
        return true;
    }
}
