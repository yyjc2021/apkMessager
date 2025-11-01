package p000X;

import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.7v2 */
/* loaded from: classes5.dex */
public final class C168897v2 extends C1H4 {
    public final int A00;
    public final int A01;
    public final C89744Gn A02;
    public final C29X A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06 = true;
    public final FbUserSession A07;

    public C168897v2(FbUserSession fbUserSession, C89744Gn c89744Gn, C29X c29x, int i, int i2, boolean z, boolean z2) {
        this.A07 = fbUserSession;
        this.A04 = z;
        this.A05 = z2;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = c89744Gn;
        this.A03 = c29x;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        float f;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "DRAWER_ROTATE_KEY");
        c51932RwA00.A03(C2IU.A02);
        c51932RwA00.A02 = new C2S0(new DecelerateInterpolator(), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        C2S1.A00(c479229a, c51932RwA00);
        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        c2ggA05.A28("android.widget.Button");
        c2ggA05.A16(C01903.attachments_emoji_selector);
        c2ggA05.A1a(new C49332Fj(new C186668qQ(40, c479229a, this)));
        c2ggA05.A17(2132021857);
        c2ggA05.A2P(this.A00);
        c2ggA05.A2S(this.A01);
        c2ggA05.A27("DRAWER_GLYPH_COMPONENT_TAG");
        if (!this.A06) {
            f = this.A04 ? 45.0f : 0.0f;
        }
        c2ggA05.A0j(f);
        c2ggA05.A2C("DRAWER_ROTATE_KEY");
        AbstractC49322Fi.A00(c2ggA05, this.A03);
        c2ggA05.A0D();
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return new C2YA(c2gf, null, c03rArr);
    }
}
