package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.KZh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43137KZh implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$Companion$maybeAddRing$lambda$6$$inlined$tracePoint$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ C41681s6 A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43137KZh(C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C41681s6 c41681s6, C03G c03g, float f, int i, int i2) {
        this.A04 = c41797Jnk;
        this.A06 = c03g;
        this.A03 = c41797Jnk2;
        this.A02 = i;
        this.A05 = c41681s6;
        this.A00 = f;
        this.A01 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawableA0K;
        try {
            C41797Jnk c41797Jnk = this.A04;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_ring_drawable_creation");
            C03G c03g = this.A06;
            if (this.A02 < EnumC39909Iws.A0E.sizeDip) {
                drawableA0K = null;
            } else {
                C41797Jnk c41797Jnk2 = this.A03;
                C03G c03gA0x = AbstractC22352AkD.A0x();
                drawableA0K = AbstractC36436HSr.A0K(new KYX(c41797Jnk2, this.A05, c03gA0x, this.A00, this.A01), "profile_photo_default_ring_creation", c03gA0x);
            }
            AbstractC36438HSt.A1K(c41797Jnk, drawableA0K, "profile_photo_ring_drawable_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A04, "profile_photo_ring_drawable_creation");
            throw th;
        }
    }
}
