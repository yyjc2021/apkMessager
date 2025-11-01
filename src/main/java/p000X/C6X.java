package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6X extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "UnreadReelsSettingsFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C124915uM A02;
    public C124925uN A03;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            this.A02 = (C124915uM) C1C7.A05(fbUserSessionA0L, 82737);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A03 = (C124925uN) C1C7.A05(fbUserSession, 82742);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1547578390);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        lithoViewA0Q.setClickable(true);
        this.A01 = lithoViewA0Q;
        C0DX.A08(1693338633, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1317613115);
        super.onDestroyView();
        this.A01 = null;
        C124915uM c124915uM = this.A02;
        if (c124915uM == null) {
            C24750yX.A0O("unreadReelsSettingsRepository");
            throw C0RU.createAndThrow();
        }
        C6FA c6fa = c124915uM.A04;
        if (c6fa != null) {
            c6fa.DGk();
        }
        c124915uM.A04 = null;
        C0DX.A08(765262790, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A03 == null) {
            str = "unreadReelsLogger";
        } else {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_reels_recap_impression_event");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A0B();
                C23312B1s c23312B1s = new C23312B1s();
                AbstractC22360AkL.A14(C2KN.A0Q, c23312B1s);
                c62112rgA0A.A7h(c23312B1s, "surface");
                C23313B1t c23313B1t = new C23313B1t();
                AbstractC22352AkD.A1A(C2KS.A0o, c23313B1t);
                c62112rgA0A.A7h(c23313B1t, "target");
                c62112rgA0A.Beo();
            }
            C124915uM c124915uM = this.A02;
            if (c124915uM != null) {
                C22556Anb.A00(c124915uM.A00(), this, AbstractC22355AkG.A0E(this), 5);
                A1d();
                return;
            }
            str = "unreadReelsSettingsRepository";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
