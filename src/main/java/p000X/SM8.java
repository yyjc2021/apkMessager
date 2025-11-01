package p000X;

import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* loaded from: classes11.dex */
public final class SM8 extends SMD {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(2);
    public final ColorDrawable A00;

    public SM8(ColorDrawable colorDrawable, View view, NMM nmm) {
        super(view, nmm, colorDrawable);
        this.A00 = colorDrawable;
        A02();
        A01();
    }

    private void A01() {
        NFD nfd = this.A04;
        CallableC59793Txl.A02(nfd, SX7.A05, this, 2);
        CallableC59793Txl.A02(nfd, SX7.A09, this, 1);
    }

    private void A02() {
        this.A06.add(SUN.BACKGROUND);
    }

    public /* synthetic */ SM8(ColorDrawable colorDrawable, View view, C59241Tkk c59241Tkk, NMM nmm) {
        this(colorDrawable, view, nmm);
    }
}
