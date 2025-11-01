package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.KaK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43176KaK implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSIcon$AbstractBuilder$createDrawable$$inlined$tracePoint$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ JWP A01;
    public final /* synthetic */ K4Z A02;
    public final /* synthetic */ EnumC40079Izt A03;
    public final /* synthetic */ EnumC40081Izv A04;
    public final /* synthetic */ C41797Jnk A05;
    public final /* synthetic */ C41797Jnk A06;
    public final /* synthetic */ I13 A07;
    public final /* synthetic */ C40281J8b A08;
    public final /* synthetic */ EnumC39823IvU A09;
    public final /* synthetic */ C03G A0A;

    public RunnableC43176KaK(JWP jwp, K4Z k4z, EnumC40079Izt enumC40079Izt, EnumC40081Izv enumC40081Izv, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I13 i13, C40281J8b c40281J8b, EnumC39823IvU enumC39823IvU, C03G c03g, int i) {
        this.A06 = c41797Jnk;
        this.A0A = c03g;
        this.A07 = i13;
        this.A05 = c41797Jnk2;
        this.A09 = enumC39823IvU;
        this.A02 = k4z;
        this.A01 = jwp;
        this.A04 = enumC40081Izv;
        this.A03 = enumC40079Izt;
        this.A00 = i;
        this.A08 = c40281J8b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fA06;
        float fA062;
        float fA063;
        float fA064;
        float f;
        IF6 if6;
        int i;
        try {
            C41797Jnk c41797Jnk = this.A06;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_icon_create_drawable");
            C03G c03g = this.A0A;
            I13 i13 = this.A07;
            Resources resourcesA0E = AbstractC22358AkJ.A0E(((AbstractC37931I1b) i13).A04);
            C41797Jnk c41797Jnk2 = this.A05;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            K4Z k4z = this.A02;
            Drawable drawable = (Drawable) AbstractC36435HSq.A1H(new RunnableC43165Ka9(resourcesA0E, this.A01, k4z, this.A03, this.A04, c41797Jnk2, i13, c03gA0x, this.A00), "fds_icon_base_creation", c03gA0x);
            if (drawable == null) {
                drawable = null;
            } else {
                EnumC39823IvU enumC39823IvU = this.A09;
                C4A5 c4a5A03 = C1CO.A03();
                int iOrdinal = enumC39823IvU.ordinal();
                if (iOrdinal == 2) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                    fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224089407592L);
                    fA062 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224093077618L);
                    fA063 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224089276518L);
                    fA064 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224089342055L);
                    f = 2.0f;
                } else if (iOrdinal != 5) {
                    if6 = new IF6(0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                    float f2 = if6.A00;
                    c41797Jnk2.A05("needs_shadow", String.valueOf(C18O.A1T((f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1)))));
                    String strA00 = AnonymousClass000.A00(202);
                    i = Build.VERSION.SDK_INT;
                    AbstractC36436HSr.A1M(c41797Jnk2, strA00, i);
                    c41797Jnk2.A05("shadow_blur_radius", String.valueOf(f2));
                    if (i >= 31 && f2 > 0.0f) {
                        C03G c03gA0x2 = AbstractC22352AkD.A0x();
                        drawable = (Drawable) AbstractC36435HSq.A1H(new KZF(drawable, c41797Jnk2, if6, i13, this.A08, c03gA0x2), "fds_icon_drop_shadow_creation", c03gA0x2);
                    }
                } else {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c4a5A03;
                    fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224093339764L);
                    fA062 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224093274227L);
                    fA063 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224093405301L);
                    fA064 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224093470838L);
                    f = 1.0f;
                }
                if6 = new IF6(f, fA06, fA062, fA064, fA063);
                float f22 = if6.A00;
                c41797Jnk2.A05("needs_shadow", String.valueOf(C18O.A1T((f22 > 0.0f ? 1 : (f22 == 0.0f ? 0 : -1)))));
                String strA002 = AnonymousClass000.A00(202);
                i = Build.VERSION.SDK_INT;
                AbstractC36436HSr.A1M(c41797Jnk2, strA002, i);
                c41797Jnk2.A05("shadow_blur_radius", String.valueOf(f22));
                if (i >= 31) {
                    C03G c03gA0x22 = AbstractC22352AkD.A0x();
                    drawable = (Drawable) AbstractC36435HSq.A1H(new KZF(drawable, c41797Jnk2, if6, i13, this.A08, c03gA0x22), "fds_icon_drop_shadow_creation", c03gA0x22);
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, drawable, "fds_icon_create_drawable", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A06, "fds_icon_create_drawable");
            throw th;
        }
    }
}
