package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.82l */
/* loaded from: classes5.dex */
public final class C82l {
    public int A00;
    public C2BM A01;
    public ThreadSummary A02;
    public C2BO A03;
    public C51b A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C273418w A0B = C273318u.A00(16396);
    public final C273418w A0A = C273518x.A00(66086);

    public final void A00() {
        AbstractC93754aD.A0I(this.A0B).removeCallbacks(new C3WM(this));
        this.A07 = false;
        this.A06 = false;
        this.A08 = false;
        this.A01 = null;
        this.A02 = null;
        this.A05 = null;
        this.A03 = null;
    }

    @NeverInline
    public final void A01() {
        AbstractC93754aD.A0I(this.A0B).removeCallbacks(new C3WL(this));
    }
}
