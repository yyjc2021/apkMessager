package p000X;

import android.view.View;

/* loaded from: classes11.dex */
public final class SMA extends SMD {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(10);
    public final C64X A00;

    public SMA(View view, C64X c64x, NMM nmm) {
        super(view, nmm, c64x);
        this.A00 = c64x;
        A02();
        A03();
    }

    private void A02() {
        NFD nfd = this.A04;
        CallableC59793Txl.A02(nfd, SX7.A05, this, 73);
        CallableC59793Txl.A02(nfd, SX7.A09, this, 72);
        CallableC59793Txl.A02(nfd, SX7.A0F, this, 71);
    }

    private void A03() {
        this.A06.add(SUN.BACKGROUND);
    }

    public /* synthetic */ SMA(View view, C64X c64x, C59241Tkk c59241Tkk, NMM nmm) {
        this(view, c64x, nmm);
    }
}
