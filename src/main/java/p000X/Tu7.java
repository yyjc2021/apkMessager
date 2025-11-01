package p000X;

import com.facebook.xapp.messaging.composer.audio.event.RequestSendRecording;
import java.util.Random;

/* loaded from: classes11.dex */
public final class Tu7 implements Runnable {
    public static final String __redex_internal_original_name = "AudioComposerContentView$onTouchUp$1";
    public final /* synthetic */ C56629SMl A00;

    public Tu7(C56629SMl c56629SMl) {
        this.A00 = c56629SMl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C56629SMl c56629SMl = this.A00;
        Random random = C56629SMl.A0i;
        C89744Gn c89744Gn = c56629SMl.A0I;
        if (c89744Gn != null) {
            C170877yM c170877yM = new C170877yM();
            c170877yM.A02(RequestSendRecording.A03);
            c89744Gn.A00(c170877yM);
        }
    }
}
