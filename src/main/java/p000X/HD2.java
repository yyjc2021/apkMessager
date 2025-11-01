package p000X;

/* loaded from: classes7.dex */
public final class HD2 implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowQplLogger$markBroadcastFlowEnded$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ G4D A01;

    public HD2(G4D g4d, int i) {
        this.A01 = g4d;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G4D g4d = this.A01;
        int i = this.A00;
        C0M4 c0m4 = g4d.A04.A00;
        C18N.A0W(c0m4).markerAnnotate(908402127, i, "total_send_click_count", g4d.A01);
        C18N.A0W(c0m4).markerAnnotate(908402127, i, "total_undo_click_count", g4d.A02);
        C18N.A0W(c0m4).markerEnd(908402127, i, (short) 2);
    }
}
