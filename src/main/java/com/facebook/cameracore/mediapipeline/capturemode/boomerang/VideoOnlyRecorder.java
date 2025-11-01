package com.facebook.cameracore.mediapipeline.capturemode.boomerang;

import android.os.Handler;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p000X.C209449xa;
import p000X.C53771Qak;
import p000X.C54418R5a;
import p000X.InterfaceC22086AfT;
import p000X.InterfaceC55865RrJ;
import p000X.InterfaceC56161Rx0;

/* loaded from: classes10.dex */
public final class VideoOnlyRecorder {
    public int A00;
    public Handler A01;
    public Handler A02;
    public Handler A03;
    public InterfaceC22086AfT A04;
    public C209449xa A05;
    public C53771Qak A06;
    public InterfaceC55865RrJ A07;
    public InterfaceC56161Rx0 A08;
    public File A09;
    public WeakReference A0A;
    public Semaphore A0B;
    public boolean A0C;
    public volatile long A0D;
    public volatile boolean A0E;

    public void A00(Handler handler, InterfaceC22086AfT interfaceC22086AfT) throws InterruptedException {
        if (this.A0D >= 0) {
            try {
                this.A0B.tryAcquire(1000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
        }
        this.A0B.release();
        InterfaceC56161Rx0 interfaceC56161Rx0 = this.A08;
        if (interfaceC56161Rx0 != null) {
            interfaceC56161Rx0.DDA(new C54418R5a(4, handler, this, interfaceC22086AfT), this.A02);
        }
    }
}
