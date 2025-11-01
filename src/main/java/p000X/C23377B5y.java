package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.B5y, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23377B5y extends C62082rd implements C4EI, C4IY {
    public static final String __redex_internal_original_name = "FriendRequestsHomeComposeFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C27136CpS A02;
    public CKX A03;
    public C4CP A04;
    public String A05;
    public C21D A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C34831en A0E;

    public C23377B5y() {
        Integer num = C0RG.A0C;
        this.A0D = C22832AsQ.A00(num, this, 15);
        this.A03 = CKX.A0I;
        this.A08 = C273518x.A00(66942);
        this.A0A = C273518x.A00(66943);
        this.A09 = C273518x.A00(66945);
        this.A0E = (C34831en) C272118f.A01(68049);
        this.A07 = AbstractC22354AkF.A0V(this);
        this.A0B = C273518x.A00(82512);
        C22832AsQ c22832AsQ = new C22832AsQ(this, 14);
        C0K4 c0k4A00 = C22832AsQ.A00(num, new C22832AsQ(this, 19), 20);
        this.A0C = AbstractC22352AkD.A0C(new C22832AsQ(c0k4A00, 21), c22832AsQ, new C29678DwX(1, c0k4A00, null), AbstractC93734aB.A1G(C23155Ay7.class));
    }

    public static final void A01(C23931BRi c23931BRi, C23377B5y c23377B5y) {
        C273318u.A01(c23377B5y.requireContext(), 67082);
        FragmentActivity activity = c23377B5y.getActivity();
        if (activity != null) {
            activity.findViewById(R.id._name_removed__res_0x7f0b09ef);
        }
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(c23377B5y.A0C);
        c23377B5y.requireContext();
        String str = c23377B5y.A05;
        Object obj = c23931BRi.A01;
        C23155Ay7.A02(c23931BRi, EnumC25917CJp.A02, c23155Ay7A0c);
        C477828k c477828k = c23155Ay7A0c.A04;
        String str2 = c23931BRi.A05;
        C22496Ama c22496AmaA00 = C22496Ama.A00(obj, c23155Ay7A0c, c23931BRi, 24);
        C24750yX.A0G(str2, 1);
        EZI ezi = new EZI(19);
        ezi.A0A("friend_requester_id", str2);
        ezi.A0A("friending_channel", "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV");
        if (str != null) {
            ezi.A0A("origin", str);
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0U, new C84803wu(BCE.class, "MSGRFriendsRequestAcceptQuery", null, "input", "fbandroid", 132411272, 384, 1033624592L, 1033624592L, false, true));
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        int iA03 = AbstractC08010Dg.A01.A03();
        quickPerformanceLoggerA0m.markerStart(89336187, iA03, "surface", "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV");
        C1E6.A0E(new C28519Dc9(quickPerformanceLoggerA0m, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", c22496AmaA00, iA03), AbstractC93744aC.A0T(c477828k.A05, c99824lLA00), c477828k.A0A);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        ((C124375tN) AbstractC22356AkH.A0l(this, 82511)).A00(new FolderNameDrawerFolderKey(EnumC28011By.A0J));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A06 = (C21D) C1C7.A05(fbUserSessionA0L, 82500);
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new FolderNameDrawerFolderKey(EnumC28011By.A0J);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        C24750yX.A0G(c4cp, 0);
        this.A04 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewFindViewById;
        int iA02 = C0DX.A02(-1657236653);
        C24750yX.A0G(layoutInflater, 0);
        C0K4 c0k4 = this.A0C;
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(c0k4);
        Context contextRequireContext = requireContext();
        C477828k c477828k = c23155Ay7A0c.A04;
        if (!c477828k.A01) {
            C23155Ay7.A05(c23155Ay7A0c, true);
            c477828k.A04(contextRequireContext);
        }
        C23155Ay7 c23155Ay7A0c2 = AbstractC22353AkE.A0c(c0k4);
        Context contextRequireContext2 = requireContext();
        C37601jo c37601joA0W = AbstractC22357AkI.A0W(this.A0A);
        String str = "fbUserSession";
        if (this.A00 != null) {
            int iA08 = C18N.A08(C37601jo.A00(c37601joA0W), 36604554564934895L);
            C23155Ay7.A06(c23155Ay7A0c2, true);
            c23155Ay7A0c2.A07.A03(contextRequireContext2, c23155Ay7A0c2.A06, null, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", iA08, true, false, false);
            C273418w c273418wA01 = C273318u.A01(requireContext(), 67082);
            FragmentActivity activity = getActivity();
            if (activity == null || (viewFindViewById = activity.findViewById(R.id._name_removed__res_0x7f0b09ef)) == null) {
                viewFindViewById = this.mView;
            }
            C21D c21d = this.A06;
            if (c21d == null) {
                str = "inboxPymkRepository";
            } else {
                String str2 = c21d.A02;
                CKX ckx = this.A03;
                EnumC131656Hr enumC131656Hr = (ckx == CKX.A0D || ckx == CKX.A0G) ? EnumC131656Hr.A0F : EnumC131656Hr.A08;
                DNA dna = new DNA(enumC131656Hr, this);
                DNC dnc = new DNC(viewFindViewById, enumC131656Hr, c273418wA01, this, str2);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    S83 s83A00 = AbstractC57484SoH.A00(fbUserSession, this, __redex_internal_original_name, AbstractC58461THe.A01(new C22608AoS(15, dnc, this, dna), 1976414507, true));
                    AbstractC22363AkO.A0z(s83A00);
                    C0DX.A08(1558543546, iA02);
                    return s83A00;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        CKX ckx = this.A03;
        this.A05 = ckx == CKX.A0F ? "NOTIF_FRIEND_REQUEST_JEWEL_MESSENGER" : (ckx == CKX.A0D || ckx == CKX.A0G) ? null : "NOTIF_FRIEND_REQUEST_PUSH_MESSENGER";
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        String string;
        super.setArguments(bundle);
        if (bundle == null || (string = bundle.getString("FriendRequestsHomeComposeFragment.friend_requests_folder_entry_point")) == null) {
            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        this.A03 = CKX.valueOf(string);
    }
}
