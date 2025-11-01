package p000X;

/* renamed from: X.TmF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59322TmF implements U8a {
    public C58519TKp A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SNL) {
            C58519TKp c58519TKp = this.A00;
            String str = ((SNL) abstractC57240SjS).A00;
            C1BN.A0B();
            C70393Ku c70393Ku = (C70393Ku) c58519TKp.A00.get();
            C24750yX.A0G(str, 1);
            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C273418w.A0D(c70393Ku.A00), "zero_enter_unknown_state");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("reason", str);
                c62112rgA0A.Beo();
            }
        }
    }
}
