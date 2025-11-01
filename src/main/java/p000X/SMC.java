package p000X;

import android.view.View;
import java.util.List;
import java.util.Set;

/* loaded from: classes11.dex */
public final class SMC extends SMD {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(13);
    public final C2KV A00;

    public SMC(View view, C2KV c2kv, NMM nmm) {
        super(view, nmm, c2kv);
        this.A00 = c2kv;
        A06();
        A05();
    }

    private void A05() {
        TEF tef = A0c().A0u().A00;
        NFD nfd = this.A04;
        CallableC59793Txl.A02(nfd, SX7.A05, this, 75);
        CallableC56303Rzv.A01(nfd, SX7.A0J, tef, this, 11);
        CallableC56303Rzv.A01(nfd, SX7.A0K, tef, this, 12);
        CallableC59793Txl.A02(nfd, SX7.A1J, this, 80);
        CallableC59793Txl.A02(nfd, SX7.A1K, this, 79);
        CallableC59793Txl.A02(nfd, SX7.A1P, this, 78);
        nfd.A01(SX7.A1O, new Txg(this));
        CallableC59793Txl.A02(nfd, SX7.A1M, this, 77);
        CallableC59793Txl.A02(nfd, SX7.A1N, this, 76);
        nfd.A01(SX7.A1I, new CallableC59788Txf(this));
    }

    private void A06() {
        Set set = this.A06;
        set.add(SUN.TEXT);
        set.add(SUN.TEXT_PARENT);
    }

    @Override // p000X.NMM
    public List A0q() {
        C2KV c2kv = this.A00;
        return TII.A01(c2kv.A09, this, c2kv.A0E, null, 0, 0);
    }
}
