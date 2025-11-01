package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes6.dex */
public final class B44 extends C62082rd {
    public static final String __redex_internal_original_name = "FriendRequestsSeeAllFragment";
    public FbUserSession A00;
    public final C273418w A01 = AbstractC22354AkF.A0V(this);
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C0K4 A06;

    public B44() {
        C22832AsQ c22832AsQ = new C22832AsQ(this, 22);
        C0K4 c0k4A00 = C22832AsQ.A00(C0RG.A0C, new C22832AsQ(this, 24), 25);
        this.A06 = AbstractC22352AkD.A0C(new C22832AsQ(c0k4A00, 26), c22832AsQ, new C29678DwX(3, c0k4A00, null), AbstractC93734aB.A1G(C23155Ay7.class));
        this.A04 = C273518x.A00(66943);
        this.A05 = C273518x.A00(82512);
        this.A03 = C273518x.A00(66945);
        this.A02 = C273518x.A00(66942);
    }

    public static final void A01(C23931BRi c23931BRi, B44 b44) {
        C273318u.A01(b44.requireContext(), 67082);
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(b44.A06);
        b44.requireContext();
        Object obj = c23931BRi.A01;
        C23155Ay7.A02(c23931BRi, EnumC25917CJp.A02, c23155Ay7A0c);
        C477828k c477828k = c23155Ay7A0c.A04;
        String str = c23931BRi.A05;
        C22496Ama c22496AmaA00 = C22496Ama.A00(obj, c23155Ay7A0c, c23931BRi, 24);
        C24750yX.A0G(str, 1);
        EZI ezi = new EZI(19);
        ezi.A0A("friend_requester_id", str);
        ezi.A0A("friending_channel", "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0U, new C84803wu(BCE.class, "MSGRFriendsRequestAcceptQuery", null, "input", "fbandroid", 132411272, 384, 1033624592L, 1033624592L, false, true));
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        int iA03 = AbstractC08010Dg.A01.A03();
        quickPerformanceLoggerA0m.markerStart(89336187, iA03, "surface", "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV");
        C1E6.A0E(new C28519Dc9(quickPerformanceLoggerA0m, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", c22496AmaA00, iA03), AbstractC93744aC.A0T(c477828k.A05, c99824lLA00), c477828k.A0A);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1377105760);
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(this.A06);
        Context contextRequireContext = requireContext();
        C477828k c477828k = c23155Ay7A0c.A04;
        if (!c477828k.A01) {
            C23155Ay7.A05(c23155Ay7A0c, true);
            c477828k.A04(contextRequireContext);
        }
        DN9 dn9 = new DN9(this);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        S83 s83A00 = AbstractC57484SoH.A00(fbUserSession, this, __redex_internal_original_name, AbstractC58461THe.A01(new C22476AmG(39, this, dn9), -847820979, true));
        AbstractC22363AkO.A0z(s83A00);
        C0DX.A08(1256719926, iA02);
        return s83A00;
    }
}
