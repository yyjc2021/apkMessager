package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.51J */
/* loaded from: classes4.dex */
public final class C51J {
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public Boolean A00;
    public final C0M4 A01;
    public final C273418w A02 = C273518x.A00(65663);
    public final C1Ae A03;

    static {
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        A05 = c28061Ce.A06("watch_video_cache_eviction_prefix/");
        A04 = c28061Ce.A06("feed_video_cache_eviction_prefix/");
    }

    @NeverInline
    public C51J(C1Ae c1Ae) {
        this.A03 = c1Ae;
        this.A01 = C27791Ba.A00((Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026), 147526);
    }
}
