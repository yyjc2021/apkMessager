package p000X;

/* loaded from: classes10.dex */
public final class RU2 implements Runnable {
    public static final String __redex_internal_original_name = "Transcoder$enqueueOperation$1";
    public final /* synthetic */ InterfaceC55874RrT A00;
    public final /* synthetic */ C54539RAa A01;
    public final /* synthetic */ QNK A02;

    public RU2(InterfaceC55874RrT interfaceC55874RrT, C54539RAa c54539RAa, QNK qnk) {
        this.A00 = interfaceC55874RrT;
        this.A02 = qnk;
        this.A01 = c54539RAa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.run();
        } catch (Exception e) {
            Q8F.A00(this.A02.A00, e, "videolite-transcoder", "resizeOperation failed");
        }
        C54539RAa c54539RAa = this.A01;
        c54539RAa.A00.countDown();
        ((AbstractC879847y) c54539RAa.A01).A0U(C0Es.A00);
        c54539RAa.A02 = null;
    }
}
