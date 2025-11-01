package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5o, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23368B5o extends C62082rd implements C4EI {
    public static final String __redex_internal_original_name = "PeopleFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C273418w A02;
    public LithoView A03;
    public C4CP A04;
    public C27286Cs0 A05;
    public C27791D4j A06;
    public C27559CxY A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;

    public C23368B5o() {
        C22415AlF c22415AlFA00 = C22415AlF.A00(this, 48);
        C0K4 c0k4A00 = C22590Ao9.A00(C0RG.A0C, C22415AlF.A00(this, 49), 0);
        this.A0D = AbstractC22352AkD.A0C(new C22590Ao9(c0k4A00, 1), c22415AlFA00, new C22490AmU(21, c0k4A00, (Object) null), AbstractC93734aB.A1G(C23106AxD.class));
        this.A09 = AbstractC22354AkF.A0V(this);
        this.A0C = AnonymousClass016.A00(C0RG.A01, C22415AlF.A00(this, 47));
        this.A08 = C273318u.A00(147899);
        this.A0B = C273518x.A00(82999);
        this.A0A = C273518x.A00(66949);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            AbstractC29061Hl.A02(fbUserSessionA0L, 82500);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A07 = (C27559CxY) C1C7.A02(null, fbUserSession, 82997);
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    this.A05 = (C27286Cs0) C1C7.A02(null, fbUserSession2, 82995);
                    Context contextRequireContext = requireContext();
                    FbUserSession fbUserSession3 = this.A00;
                    if (fbUserSession3 != null) {
                        C0K4 c0k4 = this.A0D;
                        C23106AxD c23106AxD = (C23106AxD) c0k4.getValue();
                        C43081up c43081upA13 = AbstractC22356AkH.A13(this);
                        C24750yX.A0G(c23106AxD, 3);
                        C27791D4j c27791D4j = new C27791D4j();
                        c27791D4j.A00 = contextRequireContext;
                        c27791D4j.A01 = fbUserSession3;
                        c27791D4j.A07 = c23106AxD;
                        c27791D4j.A0A = c43081upA13;
                        c27791D4j.A02 = AbstractC29061Hl.A02(fbUserSession3, 82500);
                        c27791D4j.A03 = C273518x.A00(66949);
                        c27791D4j.A04 = C273318u.A00(67289);
                        c27791D4j.A08 = C18N.A0c();
                        c27791D4j.A09 = new ConcurrentHashMap();
                        c27791D4j.A06 = new DNN(c27791D4j, 5);
                        c27791D4j.A05 = new DNL(c27791D4j, 6);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A06 = c27791D4j;
                        ((C21D) C273418w.A0D(c27791D4j.A02)).A08(c27791D4j.A05);
                        ((C21D) C273418w.A0D(c27791D4j.A02)).A03(c27791D4j.A00, c27791D4j.A06, null, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", ((C34841eo) C273418w.A0D(c27791D4j.A03)).A01(c27791D4j.A01), true, false, false);
                        C27286Cs0 c27286Cs0 = this.A05;
                        if (c27286Cs0 != null) {
                            EnumC25965CLl enumC25965CLl = EnumC25965CLl.A02;
                            if (c27286Cs0.A01) {
                                C18960nH.A0F("PeopleTabTTRCLogger", "Attempting to start a trace when one is already active");
                            } else {
                                C125245uy c125245uyA02 = ((C125205uu) C273418w.A0D(c27286Cs0.A03)).A02(enumC25965CLl.markerId);
                                c125245uyA02.A7P(enumC25965CLl.identifier, enumC25965CLl.timeUnit, enumC25965CLl.cacheRecencyThreshold);
                                c125245uyA02.Bib("presence_status_enabled", AbstractC22360AkL.A1W(c27286Cs0.A02.A00));
                                c27286Cs0.A00 = c125245uyA02;
                                c27286Cs0.A01 = true;
                            }
                            this.A02 = new C273418w(new DJ4(this));
                            DN0.A00(this, 7);
                            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22597AoG.A00(this, 28));
                            C22597AoG c22597AoGA00 = C22597AoG.A00(this, 31);
                            E52 e52 = new E52(this, 1);
                            C22597AoG c22597AoGA002 = C22597AoG.A00(this, 29);
                            C49332Fj c49332FjA0b2 = AbstractC165607oQ.A0b(C22597AoG.A00(this, 30));
                            DOO doo = new DOO(this);
                            C22415AlF c22415AlFA00 = C22415AlF.A00(this, 46);
                            AbstractC42681u7.A02(null, null, new C29043Dm5(c49332FjA0b, c49332FjA0b2, doo, this, null, c22415AlFA00, c22597AoGA00, c22597AoGA002, e52, 3), AbstractC22356AkH.A13(this), 3);
                            C23106AxD c23106AxD2 = (C23106AxD) c0k4.getValue();
                            if (((C34841eo) C273418w.A0D(c23106AxD2.A01)).A06(c23106AxD2.A00)) {
                                CV6 cv6 = c23106AxD2.A04;
                                HP2 hp2 = (HP2) C273418w.A0D(cv6.A02);
                                EnumC476227t enumC476227t = EnumC476227t.A04;
                                hp2.DC7(cv6.A01, cv6.A03, enumC476227t);
                            }
                            c23106AxD2.A03((CLL) c23106AxD2.A0A.getValue());
                            return;
                        }
                        str = "peopleTabTTRCLogger";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A04 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2142351097);
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        AbstractC22359AkK.A19(lithoViewA0G);
        this.A03 = lithoViewA0G;
        C0DX.A08(3807998, iA02);
        return lithoViewA0G;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(-1657107726);
        super.onDestroyView();
        this.A03 = null;
        C27791D4j c27791D4j = this.A06;
        if (c27791D4j == null) {
            str = "peopleTabPYMKHandler";
        } else {
            ((C21D) C273418w.A0D(c27791D4j.A02)).A09(c27791D4j.A05);
            C27559CxY c27559CxY = this.A07;
            if (c27559CxY != null) {
                InterfaceC880948m interfaceC880948m = c27559CxY.A05;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c27559CxY.A05 = null;
                c27559CxY.A06.D60(null);
                c27559CxY.A0B = false;
                c27559CxY.A04 = null;
                c27559CxY.A09 = false;
                c27559CxY.A08 = false;
                for (D96 d96 : ((C23106AxD) this.A0D.getValue()).A07) {
                    if (d96 instanceof C5J) {
                        C5J c5j = (C5J) d96;
                        C477828k c477828k = (C477828k) C273418w.A0D(c5j.A02);
                        C07260Aa.A00(c477828k.A09).remove(c5j.A04);
                    }
                }
                C0DX.A08(1109796983, iA02);
                return;
            }
            str = "activeNowDataProvider";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
