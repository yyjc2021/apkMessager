package p000X;

import android.media.MediaFormat;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.RBp */
/* loaded from: classes10.dex */
public final class C54580RBp implements InterfaceC55826RqM {
    public MediaFormat A00;
    public RB6 A01;
    public ArrayList A02;
    public LinkedBlockingQueue A03;
    public volatile boolean A07;
    public final LinkedBlockingQueue A05 = new LinkedBlockingQueue();
    public final LinkedBlockingQueue A06 = new LinkedBlockingQueue();
    public final CountDownLatch A04 = new CountDownLatch(1);
    public volatile boolean A08 = true;

    @Override // p000X.InterfaceC55826RqM
    public InterfaceC56003Ru7 AK3() {
        this.A03 = new LinkedBlockingQueue();
        return new C54573RBi(this);
    }

    @Override // p000X.InterfaceC55826RqM
    public InterfaceC56014RuK AKF() {
        return new C54577RBm(this);
    }
}
