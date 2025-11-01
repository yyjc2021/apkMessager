package p000X;

/* loaded from: classes9.dex */
public final class O8W implements Runnable {
    public static final String __redex_internal_original_name = "DDAuthDialogFragment$closeDialog$1";
    public final /* synthetic */ DialogC45229LaH A00;

    public O8W(DialogC45229LaH dialogC45229LaH) {
        this.A00 = dialogC45229LaH;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.dismiss();
        C48658NEx.A00().A01(MG2.INPUT_CODE_STEP);
    }
}
