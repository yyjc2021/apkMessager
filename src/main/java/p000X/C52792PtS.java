package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;

/* renamed from: X.PtS */
/* loaded from: classes10.dex */
public final class C52792PtS {
    public int A00;
    public C52796PtW A01;
    public VpsEventCallback A02;
    public C52689Prh A03;
    public C139526g2 A04;
    public AbstractC52879Puz A05;
    public Integer A06;
    public String A07;

    public void A00(Integer num) {
        synchronized (this.A06) {
            if (this.A06 == C0RG.A00) {
                this.A06 = num;
                this.A05.A01();
            }
        }
    }
}
