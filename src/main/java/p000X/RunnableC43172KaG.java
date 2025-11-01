package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* renamed from: X.KaG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43172KaG implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSIcon$AbstractBuilder$getDrawable$$inlined$tracePoint$1";
    public final /* synthetic */ Resources A00;
    public final /* synthetic */ JWP A01;
    public final /* synthetic */ K4Z A02;
    public final /* synthetic */ EnumC40079Izt A03;
    public final /* synthetic */ EnumC40081Izv A04;
    public final /* synthetic */ C40334JAd A05;
    public final /* synthetic */ C41797Jnk A06;
    public final /* synthetic */ C41797Jnk A07;
    public final /* synthetic */ I13 A08;
    public final /* synthetic */ C03G A09;

    public RunnableC43172KaG(Resources resources, JWP jwp, K4Z k4z, EnumC40079Izt enumC40079Izt, EnumC40081Izv enumC40081Izv, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I13 i13, C03G c03g) {
        this.A07 = c41797Jnk;
        this.A09 = c03g;
        this.A08 = i13;
        this.A05 = c40334JAd;
        this.A01 = jwp;
        this.A04 = enumC40081Izv;
        this.A03 = enumC40079Izt;
        this.A06 = c41797Jnk2;
        this.A02 = k4z;
        this.A00 = resources;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:2:0x0000, B:4:0x0014, B:6:0x0018, B:8:0x001c, B:10:0x0020, B:12:0x0026, B:13:0x0028, B:14:0x002e, B:19:0x0055, B:23:0x0062, B:26:0x0072, B:29:0x007e, B:31:0x00ad, B:33:0x00cc, B:34:0x00fc, B:35:0x0100, B:15:0x004b, B:17:0x004f), top: B:40:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0100 A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:2:0x0000, B:4:0x0014, B:6:0x0018, B:8:0x001c, B:10:0x0020, B:12:0x0026, B:13:0x0028, B:14:0x002e, B:19:0x0055, B:23:0x0062, B:26:0x0072, B:29:0x007e, B:31:0x00ad, B:33:0x00cc, B:34:0x00fc, B:35:0x0100, B:15:0x004b, B:17:0x004f), top: B:40:0x0000 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        EnumC39823IvU enumC39823IvU;
        int iA00;
        JWP jwp;
        String string;
        String string2;
        String string3;
        Drawable drawableA0K;
        try {
            C41797Jnk c41797Jnk = this.A07;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_icon_get_drawable");
            C03G c03g = this.A09;
            C1CO.A03();
            I13 i13 = this.A08;
            EnumC41571rt enumC41571rt = i13.A04;
            if (enumC41571rt == null || !((enumC41571rt == EnumC41571rt.A1B || enumC41571rt == EnumC41571rt.A1W || enumC41571rt == EnumC41571rt.A1z) && i13.A05 == EnumC39823IvU.A07)) {
                enumC39823IvU = i13.A05;
                if (enumC41571rt == null) {
                    iA00 = i13.A00;
                }
                jwp = this.A01;
                EnumC40081Izv enumC40081Izv = this.A04;
                EnumC40079Izt enumC40079Izt = this.A03;
                C18P.A1I(jwp, enumC40081Izv);
                C24750yX.A0G(enumC39823IvU, 5);
                C40281J8b c40281J8b = new C40281J8b();
                c40281J8b.A01 = jwp;
                c40281J8b.A03 = enumC40081Izv;
                c40281J8b.A02 = enumC40079Izt;
                c40281J8b.A00 = iA00;
                c40281J8b.A04 = enumC39823IvU;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41797Jnk c41797Jnk2 = this.A06;
                string = jwp.toString();
                String str = StrictModeDI.empty;
                if (string == null) {
                    string = StrictModeDI.empty;
                }
                c41797Jnk2.A05("icon_name", string);
                String strA00 = AbstractC50862Ofx.A00(241);
                string2 = enumC40081Izv.toString();
                if (string2 == null) {
                    string2 = StrictModeDI.empty;
                }
                c41797Jnk2.A05(strA00, string2);
                string3 = enumC40079Izt.toString();
                if (string3 != null) {
                    str = string3;
                }
                c41797Jnk2.A05("icon_size", str);
                AbstractC36436HSr.A1M(c41797Jnk2, "cache_current_size", AbstractC41831JpM.A00.A02());
                AbstractC36436HSr.A1M(c41797Jnk2, "cache_max_size", AbstractC41831JpM.A00());
                AbstractC36436HSr.A1M(c41797Jnk2, "cache_utilization_percent", (int) ((r14.A02() / AbstractC41831JpM.A00()) * 100.0f));
                if (jwp.A00 == null) {
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    drawableA0K = AbstractC36436HSr.A0K(new KYV(this.A00, c41797Jnk2, c41797Jnk2, c40281J8b, c03gA0x), "fds_icon_cache_lookup", c03gA0x);
                    if (drawableA0K == null) {
                        C03G c03gA0x2 = AbstractC22352AkD.A0x();
                        drawableA0K = (Drawable) AbstractC36435HSq.A1H(new RunnableC43180KaO(jwp, this.A02, enumC40079Izt, enumC40081Izv, this.A05, c41797Jnk2, c41797Jnk2, i13, c40281J8b, enumC39823IvU, c03gA0x2, iA00), "fds_icon_create_and_cache", c03gA0x2);
                    }
                } else {
                    K4Z k4z = this.A02;
                    C03G c03gA0x3 = AbstractC22352AkD.A0x();
                    drawableA0K = AbstractC36436HSr.A0K(new RunnableC43176KaK(jwp, k4z, enumC40079Izt, enumC40081Izv, c41797Jnk2, c41797Jnk2, i13, c40281J8b, enumC39823IvU, c03gA0x3, iA00), "fds_icon_create_drawable", c03gA0x3);
                }
                AbstractC36438HSt.A1K(c41797Jnk, drawableA0K, "fds_icon_get_drawable", c03g);
            }
            enumC39823IvU = EnumC39823IvU.A03;
            iA00 = this.A05.A00(enumC41571rt);
            jwp = this.A01;
            EnumC40081Izv enumC40081Izv2 = this.A04;
            EnumC40079Izt enumC40079Izt2 = this.A03;
            C18P.A1I(jwp, enumC40081Izv2);
            C24750yX.A0G(enumC39823IvU, 5);
            C40281J8b c40281J8b2 = new C40281J8b();
            c40281J8b2.A01 = jwp;
            c40281J8b2.A03 = enumC40081Izv2;
            c40281J8b2.A02 = enumC40079Izt2;
            c40281J8b2.A00 = iA00;
            c40281J8b2.A04 = enumC39823IvU;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41797Jnk c41797Jnk22 = this.A06;
            string = jwp.toString();
            String str2 = StrictModeDI.empty;
            if (string == null) {
            }
            c41797Jnk22.A05("icon_name", string);
            String strA002 = AbstractC50862Ofx.A00(241);
            string2 = enumC40081Izv2.toString();
            if (string2 == null) {
            }
            c41797Jnk22.A05(strA002, string2);
            string3 = enumC40079Izt2.toString();
            if (string3 != null) {
            }
            c41797Jnk22.A05("icon_size", str2);
            AbstractC36436HSr.A1M(c41797Jnk22, "cache_current_size", AbstractC41831JpM.A00.A02());
            AbstractC36436HSr.A1M(c41797Jnk22, "cache_max_size", AbstractC41831JpM.A00());
            AbstractC36436HSr.A1M(c41797Jnk22, "cache_utilization_percent", (int) ((r14.A02() / AbstractC41831JpM.A00()) * 100.0f));
            if (jwp.A00 == null) {
            }
            AbstractC36438HSt.A1K(c41797Jnk, drawableA0K, "fds_icon_get_drawable", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A07, "fds_icon_get_drawable");
            throw th;
        }
    }
}
