package p000X;

/* renamed from: X.Ntk */
/* loaded from: classes9.dex */
public final class C49675Ntk implements InterfaceC50511OWd {
    public final /* synthetic */ DialogC45229LaH A00;

    public C49675Ntk(DialogC45229LaH dialogC45229LaH) {
        this.A00 = dialogC45229LaH;
    }

    @Override // p000X.InterfaceC50511OWd
    public void CPy(LlZ llZ, Integer num) {
        DialogC45229LaH dialogC45229LaH = this.A00;
        DialogC37024HhJ dialogC37024HhJ = dialogC45229LaH.A03;
        if (dialogC37024HhJ != null) {
            dialogC37024HhJ.show();
        }
        dialogC45229LaH.A00.removeCallbacksAndMessages(null);
        dialogC45229LaH.dismiss();
    }

    @Override // p000X.InterfaceC50511OWd
    public void CPz(LlZ llZ) {
        if (llZ != null && "IN_PROGRESS".equals(llZ.A0w())) {
            DialogC45229LaH dialogC45229LaH = this.A00;
            dialogC45229LaH.A09 = true;
            DialogC45229LaH.A00(dialogC45229LaH);
        } else {
            DialogC45229LaH dialogC45229LaH2 = this.A00;
            DialogC37024HhJ dialogC37024HhJ = dialogC45229LaH2.A03;
            if (dialogC37024HhJ != null) {
                dialogC37024HhJ.show();
            }
            dialogC45229LaH2.A00.removeCallbacksAndMessages(null);
            dialogC45229LaH2.dismiss();
        }
    }
}
