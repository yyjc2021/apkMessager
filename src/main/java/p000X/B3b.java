package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class B3b extends C62082rd {
    public static final String __redex_internal_original_name = "PymkSuggestionsSeeAllFragment";
    public FbUserSession A00;
    public C21D A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C0K4 A07;

    public B3b() {
        C22832AsQ c22832AsQ = new C22832AsQ(this, 27);
        C0K4 c0k4A00 = C22832AsQ.A00(C0RG.A0C, new C22832AsQ(this, 29), 30);
        this.A07 = AbstractC22352AkD.A0C(new C22832AsQ(c0k4A00, 31), c22832AsQ, new C29678DwX(4, c0k4A00, null), AbstractC93734aB.A1G(C23155Ay7.class));
        this.A05 = C273518x.A00(66943);
        this.A04 = C273518x.A00(66945);
        this.A03 = C273518x.A00(66942);
        this.A02 = AbstractC22354AkF.A0V(this);
        this.A06 = C273518x.A00(82512);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A01 = (C21D) C1C7.A05(fbUserSessionA0L, 82500);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(78978222);
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(this.A07);
        Context contextRequireContext = requireContext();
        C273418w.A0G(this.A03);
        String str = "fbUserSession";
        if (this.A00 != null) {
            int iA08 = C18N.A08(C1CO.A03(), 72622618460750953L);
            C23155Ay7.A06(c23155Ay7A0c, true);
            c23155Ay7A0c.A07.A05(contextRequireContext, c23155Ay7A0c.A06, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", iA08);
            C273418w c273418wA01 = C273318u.A01(requireContext(), 67082);
            C21D c21d = this.A01;
            if (c21d == null) {
                str = "inboxPymkRepository";
            } else {
                DNB dnb = new DNB(c273418wA01, this, c21d.A02);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    S83 s83A00 = AbstractC57484SoH.A00(fbUserSession, this, __redex_internal_original_name, AbstractC58461THe.A01(new C22476AmG(40, this, dnb), 1581217995, true));
                    AbstractC22363AkO.A0z(s83A00);
                    C0DX.A08(657512863, iA02);
                    return s83A00;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
