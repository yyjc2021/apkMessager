package p000X;

/* renamed from: X.ABg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21176ABg implements E7V {
    public final /* synthetic */ C176248Ks A00;
    public final /* synthetic */ String A01;

    public C21176ABg(C176248Ks c176248Ks, String str) {
        this.A01 = str;
        this.A00 = c176248Ks;
    }

    @Override // p000X.E7V
    public final void AIF() throws NumberFormatException {
        C21314AGu c21314AGu;
        C21314AGu c21314AGu2;
        String strA0m;
        long j = Long.parseLong(this.A01);
        C176248Ks c176248Ks = this.A00;
        C8IF c8if = (C8IF) C273418w.A0D(c176248Ks.A0C);
        Long lValueOf = Long.valueOf(j);
        EnumC198529Zj enumC198529Zj = EnumC198529Zj.STARTED;
        BOE boe = AbstractC165627oS.A0g(c176248Ks.A0B).A00;
        Long lA0c = (boe == null || (strA0m = boe.A0m()) == null) ? null : C18O.A0c(strA0m);
        C21312AGs c21312AGs = AbstractC165627oS.A0g(c176248Ks.A0B).A02;
        Long l = (c21312AGs == null || (c21314AGu2 = c21312AGs.matchState) == null) ? null : c21314AGu2.creatorId;
        C21312AGs c21312AGs2 = AbstractC165627oS.A0g(c176248Ks.A0B).A02;
        c8if.A01(enumC198529Zj, (c21312AGs2 == null || (c21314AGu = c21312AGs2.matchState) == null) ? null : c21314AGu.matchStatus, lValueOf, lA0c, l);
        AbstractC165627oS.A0g(c176248Ks.A0B).A07(C0RG.A0C);
        AbstractC165627oS.A0g(c176248Ks.A0B).A07 = false;
        C176248Ks.A03(c176248Ks);
    }
}
