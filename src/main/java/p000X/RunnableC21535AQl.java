package p000X;

/* renamed from: X.AQl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21535AQl implements Runnable {
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter$pollForProgress$1";
    public final /* synthetic */ C9AM A00;

    public RunnableC21535AQl(C9AM c9am) {
        this.A00 = c9am;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9AM c9am = this.A00;
        C4GG c4ggA0e = C18N.A0e(c9am.A0J);
        boolean z = false;
        while (c4ggA0e.hasNext()) {
            C92Q c92q = (C92Q) c4ggA0e.next();
            C175488Hc c175488Hc = (C175488Hc) AbstractC165617oR.A0n(c9am, 67691);
            if (c175488Hc.A05(c92q.A01()) == EnumC39817IvO.A03) {
                AbstractC93754aD.A0I(c9am.A0G).post(new RunnableC21590ASo(c92q, c9am));
                z = true;
            } else if (c92q instanceof C193779Co) {
                InterfaceC22267Ain interfaceC22267Ain = ((C193779Co) c92q).A00;
                C273418w.A0G(c175488Hc.A08);
                A0S.A00(interfaceC22267Ain);
            }
        }
        if (!z) {
            c9am.A0N = false;
            return;
        }
        c9am.A0N = true;
        Runnable runnable = c9am.A0L;
        if (runnable != null) {
            ((C4C8) C273418w.A0D(c9am.A08)).Cht(runnable, 150L);
        }
    }
}
