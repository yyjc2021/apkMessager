package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.interstitial.api.FQLFetchInterstitialsParams;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* loaded from: classes9.dex */
public final class MZ4 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;

    public final C1ER A00(FbUserSession fbUserSession, CallerContext callerContext, Collection collection) {
        C24750yX.A0G(fbUserSession, 0);
        ImmutableList immutableListA0d = C18N.A0d(collection);
        FQLFetchInterstitialsParams fQLFetchInterstitialsParams = new FQLFetchInterstitialsParams();
        fQLFetchInterstitialsParams.A00 = immutableListA0d;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable(C18M.A00(1296), fQLFetchInterstitialsParams);
        C1ER c1erA01 = C1EO.A01(bundleA07, fbUserSession, callerContext, ECH.A0A(this.A02), C18M.A00(1425), 0, 1693243560);
        C24750yX.A0C(c1erA01);
        return c1erA01;
    }

    public final C84793wt A01(ImmutableList immutableList, boolean z) {
        C24750yX.A0G(immutableList, 1);
        C273318u.A06(this.A00.A00.A00, 115611);
        C64352vo c64352voA00 = C64352vo.A00(20);
        c64352voA00.A04(immutableList, "nux_ids");
        c64352voA00.A08("device_id", AbstractC44813L6s.A0d(this.A09));
        c64352voA00.A02(((C84883x4) C273418w.A0D(this.A07)).A00(), "nt_context");
        c64352voA00.A09("avatar_nux_image_width", ((HTD) C273418w.A0D(this.A08)).A08());
        c64352voA00.A0B("is_from_internal_tool", z);
        c64352voA00.A0B("is_caa", true);
        String strA03 = ((C30841Pv) C273418w.A0D(this.A03)).A03(C1QL.A0l);
        if (strA03 != null) {
            c64352voA00.A08("family_device_id", strA03);
        }
        c64352voA00.A0B("should_query_for_animation", true);
        c64352voA00.A08("locale", ((C1D3) C273418w.A0D(this.A06)).A01());
        return C84793wt.A00(c64352voA00);
    }
}
