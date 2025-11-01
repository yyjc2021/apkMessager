package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes6.dex */
public final class D3R {
    public FbUserSession A00;
    public C27188CqJ A01;
    public C26567Cfq A02;
    public List A03;
    public InterfaceC880948m A04;
    public boolean A05;

    public static final void A00(D3R d3r) {
        A01(d3r, true);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        d3r.A04 = AbstractC42681u7.A02(null, null, new C43330KdX(d3r, null, 14, 3000L), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
    }

    public static final void A01(D3R d3r, boolean z) {
        if (d3r.A05 != z) {
            d3r.A05 = z;
            C27188CqJ c27188CqJ = d3r.A01;
            if (c27188CqJ != null) {
                AbstractC22355AkG.A1P(c27188CqJ.A01, z);
            }
        }
    }
}
