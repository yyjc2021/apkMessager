package p000X;

import android.net.Uri;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.facebook.cameracore.mediapipeline.capturemode.boomerang.VideoOnlyRecorder;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.google.common.base.Preconditions;
import java.io.File;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R2C implements InterfaceC22086AfT {

    /* renamed from: $t */
    public final int f3161$t;
    public final Object A00;
    public final Object A01;

    public R2C(Object obj, Object obj2, int i) {
        this.f3161$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) throws InterruptedException {
        switch (this.f3161$t) {
            case 2:
                C9TU c9tu = new C9TU("Failed to start video recording", th);
                R72 r72 = (R72) this.A00;
                InterfaceC22228Ai6 interfaceC22228Ai6 = r72.A06;
                if (interfaceC22228Ai6 != null) {
                    interfaceC22228Ai6.BtX(c9tu);
                }
                R72.A07(r72, c9tu, "boomerang_failed", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, "start");
                R72.A01(r72);
                return;
            case 3:
                QQ4 qq4 = (QQ4) this.A00;
                synchronized (qq4) {
                    qq4.A02 = true;
                    QSe.A01(qq4.A03, qq4.A04, th);
                    while (true) {
                        LinkedList linkedList = qq4.A05;
                        if (!linkedList.isEmpty()) {
                            Runnable runnable = (Runnable) linkedList.pop();
                            Preconditions.checkNotNull(runnable);
                            runnable.run();
                        }
                    }
                }
                return;
            default:
                QNZ qnz = (QNZ) this.A00;
                if (qnz != null) {
                    qnz.A00();
                    return;
                }
                return;
        }
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() throws InterruptedException {
        InterfaceC56161Rx0 interfaceC56161Rx0;
        Surface surfaceAtJ;
        File file;
        switch (this.f3161$t) {
            case 0:
                return;
            case 1:
                QNZ qnz = (QNZ) this.A00;
                if (qnz == null || (file = (File) this.A01) == null) {
                    return;
                }
                Uri uriFromFile = Uri.fromFile(file);
                C24750yX.A0G(uriFromFile, 0);
                C174378Ce c174378Ce = qnz.A00;
                int i = c174378Ce.A01;
                int i2 = c174378Ce.A00;
                int i3 = i >= i2 ? 0 : 1;
                QNB qnb = qnz.A01;
                qnb.A00();
                qnb.A00.Bp2(uriFromFile, i, i2, i3);
                qnz.A02.A0K = null;
                return;
            case 2:
                R72 r72 = (R72) this.A00;
                InterfaceC55790Rpg interfaceC55790Rpg = (InterfaceC55790Rpg) r72.A0H.get();
                if (interfaceC55790Rpg != null) {
                    VideoOnlyRecorder videoOnlyRecorder = r72.A04;
                    if (videoOnlyRecorder == null || (interfaceC56161Rx0 = videoOnlyRecorder.A08) == null || (surfaceAtJ = interfaceC56161Rx0.AtJ()) == null) {
                        onError(AnonymousClass001.A0P("Recording surface not available. Make sure prepare is called"));
                        return;
                    }
                    C174378Ce c174378Ce2 = r72.A02;
                    if (c174378Ce2 == null) {
                        onError(AnonymousClass001.A0P("Video Recording Size not available. Make sure prepare is finished"));
                        return;
                    }
                    File file2 = (File) this.A01;
                    Handler handler = r72.A00;
                    AnonymousClass066.A00(handler);
                    QHH qhh = r72.A0D;
                    R3H r3h = r72.A03;
                    if (r3h != null) {
                        R3H.A01(r3h, 4);
                        R3H.A00(r3h);
                    }
                    QEO qeo = new QEO(r72);
                    Handler handler2 = r72.A0C;
                    int i4 = r72.A0F.BXU(75) ? 3 : 2;
                    R3H r3h2 = new R3H();
                    float[] fArr = new float[16];
                    r3h2.A0H = fArr;
                    float[] fArr2 = new float[16];
                    r3h2.A0G = fArr2;
                    r3h2.A0D = new C8DF();
                    r3h2.A0E = file2;
                    r3h2.A06 = handler;
                    r3h2.A09 = qeo;
                    r3h2.A05 = handler2;
                    r3h2.A08 = qhh;
                    r3h2.A0C = new C8D8(false);
                    Matrix.setIdentityM(fArr, 0);
                    AbstractC53948Qjf.A02(fArr);
                    Matrix.setIdentityM(fArr2, 0);
                    r3h2.A0A = C8DM.A01(i4);
                    r3h2.A0F = AnonymousClass001.A0t();
                    r3h2.A07 = surfaceAtJ;
                    r3h2.A01 = 1;
                    r3h2.A04 = -qhh.A00;
                    r3h2.A03 = 0L;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r72.A03 = r3h2;
                    C9CB c9cb = new C9CB(r3h2, new C8D5(r72.A0E.A00.A0B.getResources()), c174378Ce2.A01, c174378Ce2.A00, false);
                    r72.A05 = c9cb;
                    interfaceC55790Rpg.A7D(new R25(r72), c9cb);
                    r72.A08 = C0RG.A0Y;
                    InterfaceC22228Ai6 interfaceC22228Ai6 = r72.A06;
                    if (interfaceC22228Ai6 != null) {
                        interfaceC22228Ai6.Bti(interfaceC22228Ai6.now());
                    }
                    R72.A02(r72);
                    return;
                }
                return;
            default:
                QQ4 qq4 = (QQ4) this.A00;
                synchronized (qq4) {
                    int iAddAndGet = qq4.A06.addAndGet(1);
                    if (qq4.A02) {
                        Runnable runnable = (Runnable) this.A01;
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else if (qq4.A01 && iAddAndGet == qq4.A00) {
                        Object obj = this.A01;
                        if (obj != null) {
                            qq4.A05.add(obj);
                        }
                        QSe.A00(qq4.A03, qq4.A04);
                    } else {
                        Object obj2 = this.A01;
                        if (obj2 != null) {
                            qq4.A05.add(obj2);
                        }
                    }
                }
                return;
        }
    }
}
