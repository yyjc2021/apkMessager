package p000X;

import android.net.Uri;
import com.facebook.video.exoserviceclient.FbVpsController;
import java.io.File;

/* renamed from: X.RUx */
/* loaded from: classes10.dex */
public final class RunnableC54967RUx implements Runnable {
    public static final String __redex_internal_original_name = "MsysPrefetchHelper$saveTo$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ InterfaceC55815RqB A01;
    public final /* synthetic */ QNI A02;
    public final /* synthetic */ File A03;

    public RunnableC54967RUx(Uri uri, InterfaceC55815RqB interfaceC55815RqB, QNI qni, File file) {
        this.A01 = interfaceC55815RqB;
        this.A00 = uri;
        this.A02 = qni;
        this.A03 = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C116265dO c116265dO;
        InterfaceC55815RqB interfaceC55815RqB = this.A01;
        Uri uri = this.A00;
        FbVpsController fbVpsController = (FbVpsController) C273418w.A0D(this.A02.A00);
        File file = this.A03;
        C115635cD c115635cD = fbVpsController.A0Y;
        if (c115635cD == null || (c116265dO = c115635cD.A06) == null || !c116265dO.A08(uri, file, null, false)) {
            interfaceC55815RqB.CRK(uri);
        } else {
            interfaceC55815RqB.CRL(uri);
        }
    }
}
