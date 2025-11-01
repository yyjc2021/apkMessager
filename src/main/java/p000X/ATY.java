package p000X;

/* loaded from: classes5.dex */
public final class ATY implements Runnable {
    public static final String __redex_internal_original_name = "RemoteEffectSharedStateImpl$scheduleEffectDownload$1";
    public final /* synthetic */ C175468Ha A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public ATY(C175468Ha c175468Ha, String str, String str2) {
        this.A00 = c175468Ha;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C175468Ha c175468Ha = this.A00;
        A14 a14 = (A14) C273418w.A0D(c175468Ha.A0D);
        A14.A00(c175468Ha.A00, new AAX(c175468Ha), a14, null, this.A01, null, false);
        c175468Ha.A0J.remove(this.A02);
    }
}
