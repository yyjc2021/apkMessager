package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Oh6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50924Oh6 {
    public int A00;
    public int A01;
    public InterfaceC55951Rt7 A02;
    public C52368Pm6 A03;
    public C52369Pm7 A04;
    public C152267Aj A05;
    public C4KU A06;
    public Map A07;
    public Set A08;
    public ConcurrentHashMap A09;
    public volatile int A0A;
    public volatile boolean A0B;

    public static final int A00(InterfaceC55951Rt7 interfaceC55951Rt7) {
        long millis = TimeUnit.SECONDS.toMillis(1L) / (interfaceC55951Rt7.AxV() / interfaceC55951Rt7.getFrameCount());
        if (millis < 1) {
            millis = 1;
        }
        return (int) millis;
    }

    public static final void A01(C50924Oh6 c50924Oh6, int i, int i2) {
        if (c50924Oh6.A0B) {
            return;
        }
        c50924Oh6.A0B = true;
        ThreadFactory threadFactory = AbstractC53319QCa.A01;
        AbstractC53319QCa.A00.execute(new RunnableC51027Oil(c50924Oh6, i, i2));
    }

    public void A02(int i) {
        InterfaceC55951Rt7 interfaceC55951Rt7 = this.A02;
        int iAxV = interfaceC55951Rt7.AxV();
        int loopCount = interfaceC55951Rt7.getLoopCount();
        if (loopCount < 1) {
            loopCount = 1;
        }
        int i2 = iAxV * loopCount;
        C52368Pm6 c52368Pm6 = this.A03;
        int frameCount = interfaceC55951Rt7.getFrameCount();
        int iA00 = A00(interfaceC55951Rt7);
        if (i > iA00) {
            i = iA00;
        }
        if (i < 1) {
            i = 1;
        }
        int i3 = c52368Pm6.A00;
        if (i > i3) {
            i = i3;
        }
        float f = i * (i2 / 1000.0f);
        if (f < 0.0f) {
            f = 0.0f;
        }
        float f2 = frameCount;
        if (f > f2) {
            f = f2;
        }
        float f3 = f2 / f;
        int i4 = 0;
        C066307b c066307bA09 = AbstractC066207a.A09(0, frameCount);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(c066307bA09));
        for (Object obj : c066307bA09) {
            int iA01 = AnonymousClass001.A01(obj);
            if (((int) (iA01 % f3)) == 0) {
                i4 = iA01;
            }
            C18N.A1N(obj, linkedHashMap, i4);
        }
        this.A07 = linkedHashMap;
        this.A08 = AbstractC12100Xa.A0x(linkedHashMap.values());
    }
}
