package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DiC */
/* loaded from: classes6.dex */
public final class RunnableC28875DiC implements Runnable {
    public static final String __redex_internal_original_name = "EbRestoreComprehensionBottomSheetController$checkChatHasBeenActive$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C26863Ckn A02;
    public final /* synthetic */ C21u A03;
    public final /* synthetic */ ThreadKey A04;

    @NeverInline
    public RunnableC28875DiC(C273418w c273418w, C26863Ckn c26863Ckn, C21u c21u, ThreadKey threadKey, long j) {
        this.A04 = threadKey;
        this.A00 = j;
        this.A01 = c273418w;
        this.A03 = c21u;
        this.A02 = c26863Ckn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37781kC c37781kC = (C37781kC) C273418w.A0D(this.A01);
        long j = this.A04.A01;
        long j2 = this.A00;
        C22463Am3 c22463Am3A00 = C22463Am3.A00(this.A02, this.A03, 48);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(c22463Am3A00, c1070751e, "runTamClientDoesThreadHaveActivitySinceTimestamp");
        C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C28288DTi(c1070751e, c37781kC, iA00, 3, j, j2), false), iA00);
    }
}
