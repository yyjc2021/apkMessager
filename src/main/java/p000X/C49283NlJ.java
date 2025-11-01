package p000X;

/* renamed from: X.NlJ */
/* loaded from: classes9.dex */
public final class C49283NlJ implements InterfaceC162087iA {
    public int A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;
    public InterfaceC12750aj A05;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        if (p000X.ND6.A01(r2, p000X.C0RG.A01, "CCU_BACKGROUND_PING").A02 != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C49283NlJ c49283NlJ) {
        if (C18N.A1X(AbstractC93744aC.A0L(((C51G) c49283NlJ.A02.get()).A00), 2342164362225010153L)) {
            ND6 nd6A00 = AbstractC47396MhR.A00(ECF.A0A(c49283NlJ.A04));
            if (nd6A00 != null) {
                C18960nH.A0F("XCCU", "updater not null, starting batch upload in conditional worker");
            }
            int i = c49283NlJ.A00;
            c49283NlJ.A00 = i + 1;
            c49283NlJ.A03.get();
            if (i < 3) {
                return false;
            }
            c49283NlJ.A00 = 0;
            return true;
        }
        return true;
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        ((C51E) this.A05.get()).A00(AbstractC93724aA.A00(1070), "run_on_required_states", null);
        if (!c51k.A01()) {
            return false;
        }
        c51k.A00();
        return A00(this);
    }
}
