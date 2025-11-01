package p000X;

/* loaded from: classes9.dex */
public final class OAN implements Runnable {
    public static final String __redex_internal_original_name = "ContactFieldInteractionActionHandler$tryToShowSoftKeyboardInsteadOfBottomsheet$1";
    public final /* synthetic */ NG9 A00;
    public final /* synthetic */ BTP A01;

    public OAN(NG9 ng9, BTP btp) {
        this.A00 = ng9;
        this.A01 = btp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NG9 ng9 = this.A00;
        C46979MYz c46979MYz = ng9.A0A;
        if (c46979MYz == null) {
            AbstractC48723NNk.A03(ng9, this.A01, C0RG.A05, null);
            return;
        }
        ng9.A07.A08.A00 = this.A01;
        c46979MYz.A01(AbstractC48725NNn.A01(ng9));
    }
}
