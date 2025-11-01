package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.base.Preconditions;

/* loaded from: classes10.dex */
public final class RT6 implements Runnable {
    public static final String __redex_internal_original_name = "ProcessingRecorderImpl$3";
    public final /* synthetic */ C174378Ce A00;
    public final /* synthetic */ InterfaceC22086AfT A01;
    public final /* synthetic */ C53876Qhn A02;

    public RT6(C174378Ce c174378Ce, InterfaceC22086AfT interfaceC22086AfT, C53876Qhn c53876Qhn) {
        this.A02 = c53876Qhn;
        this.A00 = c174378Ce;
        this.A01 = interfaceC22086AfT;
    }

    @Override // java.lang.Runnable
    public void run() {
        Handler handler;
        try {
            C53876Qhn c53876Qhn = this.A02;
            C174378Ce c174378Ce = this.A00;
            InterfaceC22086AfT interfaceC22086AfT = this.A01;
            c53876Qhn.A0G = C0RG.A00;
            c53876Qhn.A07 = c174378Ce;
            HandlerThread handlerThread = c53876Qhn.A04;
            Preconditions.checkNotNull(handlerThread);
            handlerThread.start();
            c53876Qhn.A02 = AbstractC36437HSs.A0W(c53876Qhn.A04);
            HandlerThread handlerThread2 = c53876Qhn.A03;
            if (handlerThread2 != null) {
                handlerThread2.start();
                c53876Qhn.A00 = AbstractC36437HSs.A0W(c53876Qhn.A03);
            }
            C53508QKt c53508QKt = new C53508QKt();
            C174378Ce c174378Ce2 = c53876Qhn.A07;
            c53508QKt.A04 = c174378Ce2.A00;
            c53508QKt.A05 = c174378Ce2.A01;
            c53508QKt.A03 = 30;
            c53508QKt.A08 = "baseline";
            R7D r7d = new R7D(c53876Qhn.A02, c53876Qhn.A0D, new C53771Qak(c53508QKt), c53876Qhn.A0E, c53876Qhn.A08.A01.Agb(1006));
            c53876Qhn.A0F = r7d;
            InterfaceC56119RwK interfaceC56119RwK = c53876Qhn.A0A;
            if ((interfaceC56119RwK instanceof InterfaceC56118RwJ) && (handler = c53876Qhn.A00) != null) {
                c53876Qhn.A06 = ((InterfaceC56118RwJ) interfaceC56119RwK).BTZ(handler, c53876Qhn.A05);
            }
            r7d.CiZ(c53876Qhn.A01, new R5X(c53876Qhn, interfaceC22086AfT, 3), "video/avc");
        } catch (Exception e) {
            this.A01.onError(e);
        }
    }
}
