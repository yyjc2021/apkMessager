package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qhn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53876Qhn {
    public Handler A00;
    public Handler A01;
    public Handler A02;
    public HandlerThread A03;
    public HandlerThread A04;
    public InterfaceC55786Rpb A05;
    public InterfaceC22332Ajt A06;
    public C174378Ce A07;
    public C174348Cb A08;
    public QHB A09;
    public InterfaceC56119RwK A0A;
    public C9CA A0B;
    public QNZ A0C;
    public InterfaceC22229Ai7 A0D;
    public InterfaceC55865RrJ A0E;
    public InterfaceC56161Rx0 A0F;
    public Integer A0G;
    public volatile C209449xa A0H;

    public static void A00(Handler handler, InterfaceC22086AfT interfaceC22086AfT, C53876Qhn c53876Qhn) {
        Surface surfaceAtJ = c53876Qhn.A0F.AtJ();
        C174378Ce c174378Ce = c53876Qhn.A07;
        C9CA c9ca = new C9CA(surfaceAtJ, C8DT.A06, c174378Ce.A01, c174378Ce.A00);
        c53876Qhn.A0B = c9ca;
        c53876Qhn.A09.A00.A0M(c9ca);
        c53876Qhn.A0G = C0RG.A01;
        QSe.A00(handler, interfaceC22086AfT);
    }

    public static void A01(Handler handler, InterfaceC22086AfT interfaceC22086AfT, C53876Qhn c53876Qhn) {
        c53876Qhn.A0G = C0RG.A0u;
        try {
            if (c53876Qhn.A0H.A00(new int[1]) == 0) {
                QSe.A00(handler, interfaceC22086AfT);
                return;
            }
            C9TU c9tu = new C9TU();
            c9tu.mErrorCode = 21001;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            QSe.A01(handler, interfaceC22086AfT, c9tu);
        } catch (IOException e) {
            QSe.A01(handler, interfaceC22086AfT, e);
        }
    }

    public static void A02(C53876Qhn c53876Qhn, Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            c53876Qhn.A01.post(runnable);
        }
    }
}
