package p000X;

import android.os.RemoteException;
import java.io.StringWriter;

/* loaded from: classes10.dex */
public final class RV1 implements Runnable {
    public static final String __redex_internal_original_name = "VideoRealtimeMsgPipe$publishMsg$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ QMe A01;
    public final /* synthetic */ C53506QKr A02;
    public final /* synthetic */ StringWriter A03;

    public RV1(QMe qMe, C53506QKr c53506QKr, StringWriter stringWriter, int i) {
        this.A02 = c53506QKr;
        this.A03 = stringWriter;
        this.A00 = i;
        this.A01 = qMe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C53506QKr c53506QKr = this.A02;
        byte[] bArrA1Z = AbstractC44812L6r.A1Z(C24750yX.A03(this.A03));
        int i = this.A00;
        QMe qMe = this.A01;
        try {
            C81243pv c81243pvCfH = ((HOL) c53506QKr.A04.get()).CfH();
            try {
                int iA03 = c81243pvCfH.A03(new C54496R8e(qMe, c53506QKr, i), C0RG.A00, "/video_rt_pipe", bArrA1Z);
                if (qMe != null && iA03 == -1) {
                    qMe.A00(null);
                }
            } finally {
                c81243pvCfH.A07();
            }
        } catch (RemoteException e) {
            if (qMe != null) {
                qMe.A00(e.getMessage());
            }
        }
    }
}
