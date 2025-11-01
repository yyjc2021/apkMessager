package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.smartcapture.logging.SmartCaptureQpl;

/* loaded from: classes9.dex */
public final class OES implements Runnable {
    public static final String __redex_internal_original_name = "UploadServiceMethod$upload$uploadListener$1$onCompletion$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C49023NfD A01;
    public final /* synthetic */ C53928Qj7 A02;
    public final /* synthetic */ BSX A03;

    public OES(FbUserSession fbUserSession, C49023NfD c49023NfD, C53928Qj7 c53928Qj7, BSX bsx) {
        this.A02 = c53928Qj7;
        this.A03 = bsx;
        this.A01 = c49023NfD;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.A02.A05;
        MZ6 mz6 = (MZ6) this.A03.A01;
        if (str != null) {
            mz6.A01(str);
            ((SmartCaptureQpl) C273418w.A0D(this.A01.A03)).scpUploadSuccess(this.A00);
        } else {
            mz6.A00();
            ((SmartCaptureQpl) C273418w.A0D(this.A01.A03)).scpUploadFail(this.A00);
        }
    }
}
