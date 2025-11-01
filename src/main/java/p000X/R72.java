package p000X;

import android.content.Context;
import android.opengl.GLES20;
import android.os.Handler;
import com.facebook.cameracore.mediapipeline.capturemode.boomerang.VideoOnlyRecorder;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R72 implements InterfaceC55935Rsm {
    public static final InterfaceC22086AfT A0I = new R29();
    public Handler A00;
    public Handler A01;
    public C174378Ce A02;
    public R3H A03;
    public VideoOnlyRecorder A04;
    public C9CB A05;
    public InterfaceC22228Ai6 A06;
    public C53771Qak A07;
    public Integer A08;
    public List A09;
    public boolean A0A;
    public final Context A0B;
    public final Handler A0C;
    public final QHH A0D;
    public final QEN A0E = new QEN(this);
    public final InterfaceC22331Ajs A0F;
    public final WeakReference A0G;
    public final WeakReference A0H;

    public R72(Context context, Handler handler, InterfaceC55790Rpg interfaceC55790Rpg, QHH qhh, InterfaceC22331Ajs interfaceC22331Ajs, InterfaceC22229Ai7 interfaceC22229Ai7) {
        AnonymousClass066.A06(interfaceC55790Rpg != null, "Null output provider passsed in");
        this.A0B = context;
        this.A0G = AbstractC93734aB.A1C(interfaceC22229Ai7);
        this.A0H = AbstractC93734aB.A1C(interfaceC55790Rpg);
        this.A0C = handler;
        this.A08 = C0RG.A0u;
        this.A0F = interfaceC22331Ajs;
        this.A0D = qhh;
        this.A09 = C18N.A11();
        this.A0A = false;
    }

    public static void A00(InterfaceC22086AfT interfaceC22086AfT, R72 r72, C53771Qak c53771Qak, boolean z) throws InterruptedException {
        Integer num = r72.A08;
        if (num != C0RG.A0u && num != C0RG.A01) {
            interfaceC22086AfT.onError(AnonymousClass001.A0P(String.format(null, "prepareRecordingVideo can't be called in %s state", AbstractC52934Pvw.A00(num))));
            A01(r72);
            return;
        }
        Integer num2 = C0RG.A01;
        if (num == num2 && c53771Qak.equals(r72.A07)) {
            Handler handler = r72.A0C;
            r72.A08 = num2;
            QSe.A00(handler, interfaceC22086AfT);
            if (z) {
                A02(r72);
                return;
            }
            return;
        }
        r72.A07 = c53771Qak;
        r72.A02 = new C174378Ce(c53771Qak.A05, c53771Qak.A04);
        r72.A08 = C0RG.A00;
        C8E9 c8e9 = C8E9.A02;
        r72.A01 = C8E9.A00(null, c8e9, "VideoRecordingThread", 0);
        r72.A00 = C8E9.A00(null, c8e9, "RecorderFrameHandler", 0);
        Handler handler2 = r72.A01;
        AnonymousClass066.A00(handler2);
        Handler handler3 = r72.A0C;
        WeakReference weakReference = r72.A0G;
        int iAgb = r72.A0F.Agb(1006);
        VideoOnlyRecorder videoOnlyRecorder = new VideoOnlyRecorder();
        videoOnlyRecorder.A0D = -1L;
        videoOnlyRecorder.A0B = new Semaphore(1);
        R7A r7a = new R7A(videoOnlyRecorder);
        videoOnlyRecorder.A07 = r7a;
        videoOnlyRecorder.A06 = c53771Qak;
        videoOnlyRecorder.A03 = handler2;
        videoOnlyRecorder.A02 = handler3;
        videoOnlyRecorder.A0A = weakReference;
        videoOnlyRecorder.A00 = iAgb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r72.A04 = videoOnlyRecorder;
        R2B r2b = new R2B(interfaceC22086AfT, r72, z);
        if (videoOnlyRecorder.A08 != null) {
            QSe.A01(handler3, r2b, AnonymousClass001.A0P("Cannot call prepare() again until stopping"));
            return;
        }
        InterfaceC22229Ai7 r75 = (InterfaceC22229Ai7) weakReference.get();
        if (r75 == null) {
            r75 = new R75(videoOnlyRecorder);
        }
        R7D r7d = new R7D(handler2, r75, c53771Qak, r7a, iAgb);
        videoOnlyRecorder.A08 = r7d;
        r7d.CiZ(videoOnlyRecorder.A02, new C54418R5a(3, handler3, videoOnlyRecorder, r2b), "video/avc");
    }

    public static void A01(R72 r72) throws InterruptedException {
        VideoOnlyRecorder videoOnlyRecorder = r72.A04;
        if (videoOnlyRecorder != null) {
            videoOnlyRecorder.A00(r72.A0C, A0I);
            r72.A04 = null;
        }
        R3H r3h = r72.A03;
        if (r3h != null) {
            R3H.A01(r3h, 4);
            R3H.A00(r3h);
            r72.A03 = null;
        }
        C8E9.A01(r72.A01, true, false);
        r72.A01 = null;
        C8E9.A01(r72.A00, true, false);
        r72.A00 = null;
        r72.A0A = false;
        r72.A09.clear();
        r72.A08 = C0RG.A0u;
    }

    public static void A02(R72 r72) {
        r72.A0A = false;
        List list = r72.A09;
        if (list.isEmpty()) {
            return;
        }
        Object objRemove = list.remove(0);
        AnonymousClass066.A00(objRemove);
        r72.A0A = true;
        ((Runnable) objRemove).run();
    }

    public static void A03(R72 r72) {
        C9CB c9cb;
        InterfaceC55790Rpg interfaceC55790Rpg = (InterfaceC55790Rpg) r72.A0H.get();
        if (interfaceC55790Rpg != null && (c9cb = r72.A05) != null) {
            interfaceC55790Rpg.CpL(c9cb);
        }
        r72.A05 = null;
    }

    public static void A04(R72 r72) throws InterruptedException {
        if (r72.A08 != C0RG.A0u) {
            VideoOnlyRecorder videoOnlyRecorder = r72.A04;
            if (videoOnlyRecorder != null && r72.A01 != null) {
                videoOnlyRecorder.A00(r72.A0C, new R2A(r72, 3));
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (videoOnlyRecorder == null) {
                sbA0k.append("mRecorder ");
            }
            if (r72.A01 == null) {
                sbA0k.append("mVideoHandler ");
            }
            A06(r72, new C9TU(20000, AbstractC10760Rg.A0k("RecorderCoordinatorImpl field (", sbA0k.toString(), ") unexpectedly null before stopping")));
        }
    }

    public static void A05(R72 r72, InterfaceC22228Ai6 interfaceC22228Ai6, File file) throws InterruptedException {
        Integer num = r72.A08;
        if (num == C0RG.A0Y) {
            A01(r72);
            throw AnonymousClass001.A0P("Recording video has already started");
        }
        if (num != C0RG.A01) {
            A01(r72);
            String strA00 = AbstractC165597oP.A00(685);
            Integer num2 = r72.A08;
            throw C18O.A0W(strA00, num2 != null ? AbstractC52934Pvw.A00(num2) : StrictModeDI.empty);
        }
        VideoOnlyRecorder videoOnlyRecorder = r72.A04;
        if (videoOnlyRecorder == null) {
            A01(r72);
            throw AnonymousClass001.A0P("recorder not ready. prepare must be called before start");
        }
        r72.A08 = C0RG.A0N;
        r72.A06 = interfaceC22228Ai6;
        R2C r2c = new R2C(r72, file, 2);
        Handler handler = r72.A0C;
        InterfaceC56161Rx0 interfaceC56161Rx0 = videoOnlyRecorder.A08;
        if (interfaceC56161Rx0 == null) {
            QSe.A01(handler, r2c, AnonymousClass001.A0P("Cannot call start() before prepare"));
            return;
        }
        videoOnlyRecorder.A09 = file;
        videoOnlyRecorder.A04 = r2c;
        videoOnlyRecorder.A01 = handler;
        if (videoOnlyRecorder.A0C) {
            return;
        }
        videoOnlyRecorder.A0C = true;
        interfaceC56161Rx0.DBd(new C54418R5a(5, handler, videoOnlyRecorder, r2c), videoOnlyRecorder.A02);
    }

    public static void A06(R72 r72, C9TU c9tu) throws InterruptedException {
        A07(r72, c9tu, "boomerang_failed", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, "stop");
        A01(r72);
        InterfaceC22228Ai6 interfaceC22228Ai6 = r72.A06;
        if (interfaceC22228Ai6 != null) {
            interfaceC22228Ai6.BtX(c9tu);
            r72.A06 = null;
        }
    }

    public static void A07(R72 r72, C9TU c9tu, String str, String str2, String str3) {
        InterfaceC22229Ai7 interfaceC22229Ai7 = (InterfaceC22229Ai7) r72.A0G.get();
        if (interfaceC22229Ai7 != null) {
            interfaceC22229Ai7.Bgo(c9tu, str, "com.facebook.cameracore.mediapipeline.capturemode.boomerang.BoomerangRecorderCoordinatorImpl", "boomerang", str2, str3, AbstractC165607oQ.A06(r72));
        }
    }

    public static void A08(R72 r72, Runnable runnable) {
        if (r72.A0A) {
            r72.A09.add(runnable);
        } else {
            r72.A0A = true;
            runnable.run();
        }
    }

    public static void A09(R72 r72, boolean z) throws InterruptedException {
        Integer num;
        Integer num2 = r72.A08;
        if (num2 != C0RG.A0u && num2 != (num = C0RG.A0j)) {
            if (num2 != C0RG.A01) {
                r72.A08 = num;
                R3H r3h = r72.A03;
                if (r3h == null) {
                    A04(r72);
                    return;
                }
                if (z) {
                    R3H.A01(r3h, 4);
                    R3H.A00(r3h);
                    return;
                } else {
                    if (r3h.A01 == 2) {
                        GLES20.glFinish();
                        if (r3h.A01 == 2) {
                            R3H.A01(r3h, 3);
                            r3h.A06.post(new RunnableC54749RLt(r3h));
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            A01(r72);
        }
        A02(r72);
    }

    @Override // p000X.InterfaceC55935Rsm
    public Integer B93() {
        return this.A08;
    }

    @Override // p000X.InterfaceC55935Rsm
    public void Cyu(InterfaceC22010Ae8 interfaceC22010Ae8) {
    }

    @Override // p000X.InterfaceC55935Rsm
    public void DCc(C203519kw c203519kw, C52667PrK c52667PrK, InterfaceC22228Ai6 interfaceC22228Ai6, List list) {
        final R2D r2d = new R2D(0, this, c52667PrK, interfaceC22228Ai6);
        Iterator it = list.iterator();
        R76 r76 = null;
        while (it.hasNext()) {
            InterfaceC22014AeC interfaceC22014AeC = (InterfaceC22014AeC) it.next();
            if (interfaceC22014AeC.BLP() == C8EM.VIDEO) {
                r76 = (R76) interfaceC22014AeC;
            }
        }
        if (r76 == null) {
            throw AnonymousClass001.A0T("Missing VIDEO track config for Boomerang");
        }
        final C53771Qak c53771Qak = r76.A02;
        A08(this, new Runnable() { // from class: X.RTD
            public static final String __redex_internal_original_name = "BoomerangRecorderCoordinatorImpl$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                R72.A00(r2d, this, c53771Qak, true);
            }
        });
    }

    @Override // p000X.InterfaceC55935Rsm
    public void DDN(final boolean z) {
        A08(this, new Runnable() { // from class: X.RQF
            public static final String __redex_internal_original_name = "BoomerangRecorderCoordinatorImpl$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                R72.A09(this.A00, z);
            }
        });
    }

    @Override // p000X.InterfaceC55935Rsm
    public void release() {
        A08(this, new Runnable() { // from class: X.RLv
            public static final String __redex_internal_original_name = "BoomerangRecorderCoordinatorImpl$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                R72.A09(this.A00, true);
            }
        });
    }
}
