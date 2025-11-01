package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.KaO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43180KaO implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSIcon$AbstractBuilder$getDrawable$lambda$2$$inlined$tracePoint$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ JWP A01;
    public final /* synthetic */ K4Z A02;
    public final /* synthetic */ EnumC40079Izt A03;
    public final /* synthetic */ EnumC40081Izv A04;
    public final /* synthetic */ C40334JAd A05;
    public final /* synthetic */ C41797Jnk A06;
    public final /* synthetic */ C41797Jnk A07;
    public final /* synthetic */ I13 A08;
    public final /* synthetic */ C40281J8b A09;
    public final /* synthetic */ EnumC39823IvU A0A;
    public final /* synthetic */ C03G A0B;

    public RunnableC43180KaO(JWP jwp, K4Z k4z, EnumC40079Izt enumC40079Izt, EnumC40081Izv enumC40081Izv, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I13 i13, C40281J8b c40281J8b, EnumC39823IvU enumC39823IvU, C03G c03g, int i) {
        this.A07 = c41797Jnk;
        this.A0B = c03g;
        this.A08 = i13;
        this.A05 = c40334JAd;
        this.A02 = k4z;
        this.A01 = jwp;
        this.A04 = enumC40081Izv;
        this.A03 = enumC40079Izt;
        this.A00 = i;
        this.A09 = c40281J8b;
        this.A0A = enumC39823IvU;
        this.A06 = c41797Jnk2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068 A[PHI: r2
      0x0068: PHI (r2v3 boolean) = (r2v2 boolean), (r2v5 boolean) binds: [B:8:0x0062, B:10:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Drawable.ConstantState constantState;
        try {
            C41797Jnk c41797Jnk = this.A07;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_icon_create_and_cache");
            C03G c03g = this.A0B;
            C17340kF c17340kF = AbstractC41831JpM.A00;
            int iA02 = c17340kF.A02();
            int iA00 = AbstractC41831JpM.A00();
            I13 i13 = this.A08;
            K4Z k4z = this.A02;
            JWP jwp = this.A01;
            EnumC40081Izv enumC40081Izv = this.A04;
            EnumC40079Izt enumC40079Izt = this.A03;
            int i = this.A00;
            C40281J8b c40281J8b = this.A09;
            EnumC39823IvU enumC39823IvU = this.A0A;
            C41797Jnk c41797Jnk2 = this.A06;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            Drawable drawableA0K = AbstractC36436HSr.A0K(new RunnableC43176KaK(jwp, k4z, enumC40079Izt, enumC40081Izv, c41797Jnk2, c41797Jnk2, i13, c40281J8b, enumC39823IvU, c03gA0x, i), "fds_icon_create_drawable", c03gA0x);
            if (drawableA0K != null && (constantState = drawableA0K.getConstantState()) != null) {
                c17340kF.A05(c40281J8b, constantState);
            }
            int iA022 = c17340kF.A02();
            boolean z = true;
            boolean z2 = false;
            if (iA02 >= iA00) {
                z2 = true;
                if (iA022 != iA02) {
                    z = false;
                }
            }
            c41797Jnk2.A05("cache_eviction_occurred", String.valueOf(z));
            c41797Jnk2.A05("cache_was_full", String.valueOf(z2));
            AbstractC36438HSt.A1K(c41797Jnk, drawableA0K, "fds_icon_create_and_cache", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A07, "fds_icon_create_and_cache");
            throw th;
        }
    }
}
