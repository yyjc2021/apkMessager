package p000X;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class NFD {
    public final MZI A00;
    public final Map A01;
    public final Map A02;
    public final Set A03;
    public final /* synthetic */ NMM A04;

    public NFD(NMM nmm) {
        this.A04 = nmm;
        MZI mzi = new MZI();
        mzi.A01 = AnonymousClass001.A0w();
        mzi.A00 = nmm;
        this.A00 = mzi;
        this.A02 = AnonymousClass001.A0w();
        this.A01 = AnonymousClass001.A0w();
        this.A03 = AnonymousClass001.A0x();
    }

    public static void A00(NFD nfd, SX7 sx7) {
        Callable callable = (Callable) nfd.A02.get(sx7);
        if (callable == null) {
            throw AnonymousClass001.A0T("null callable");
        }
        nfd.A00.A01(sx7, callable.call());
    }

    public void A01(SX7 sx7, Callable callable) {
        this.A02.put(sx7, callable);
    }
}
