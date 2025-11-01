package p000X;

/* loaded from: classes10.dex */
public final class ROO implements Runnable {
    public static final String __redex_internal_original_name = "MediaUploader$cancel$1";
    public final /* synthetic */ RC7 A00;

    public ROO(RC7 rc7) {
        this.A00 = rc7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC55959RtF interfaceC55959RtF = this.A00.A09;
        if (interfaceC55959RtF != null) {
            interfaceC55959RtF.cancel();
        }
    }
}
