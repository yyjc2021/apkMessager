package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.GIx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34341GIx {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public AbstractC32578FQc A03;
    public InterfaceC36404HRe A04;
    public C32829Fcw A05;

    @NeverInline
    public static final void A00(FTB ftb, InterfaceC36310HNl interfaceC36310HNl, C34341GIx c34341GIx) {
        InterfaceC36404HRe interfaceC36404HRe = c34341GIx.A04;
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A09 = interfaceC36310HNl;
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
        EW4 ew4 = (EW4) ftb.A00.get();
        if (ew4 != null) {
            GQ0 gq0 = ew4.A0J;
            ECF.A0M(gq0.A03).A06(new HB8(gq0));
        }
    }

    @NeverInline
    public static final void A01(FTB ftb, C34341GIx c34341GIx, Integer num, Throwable th) {
        if (th != null) {
            C18960nH.A0J("PreviewEnvironment", "Error loading preview", th);
        } else {
            C18960nH.A0G("PreviewEnvironment", "Error loading preview");
        }
        A00(ftb, new C35452GsW(), c34341GIx);
        InterfaceC36404HRe interfaceC36404HRe = c34341GIx.A04;
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A0S = num;
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
    }
}
