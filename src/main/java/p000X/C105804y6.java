package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.4y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105804y6 {
    public boolean A00;
    public final C056302e A01;
    public final C60842pM A02;
    public final Executor A03;
    public final boolean A04;

    public C105804y6(C056302e c056302e, C60842pM c60842pM, Executor executor, boolean z) {
        C24750yX.A0G(c056302e, 1);
        C24750yX.A0G(c60842pM, 2);
        C24750yX.A0G(executor, 3);
        this.A01 = c056302e;
        this.A02 = c60842pM;
        this.A03 = executor;
        this.A04 = z;
    }

    public static final void A00(C105804y6 c105804y6) {
        C06F c06fAQD = c105804y6.A01.A00("AppModules::NeedToFallbackDownload").AQD();
        c06fAQD.A0C("key::NeedFallback", false);
        c06fAQD.A05();
    }
}
