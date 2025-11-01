package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4y, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23352B4y extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "PeopleYouMayKnowSeeMoreFragment";
    public C2KN A00;
    public FbUserSession A01;
    public InterfaceC88664Bi A03;
    public C21D A04;
    public C22710AqA A05;
    public MigColorScheme A06;
    public boolean A07;
    public InterfaceC875145m A08;
    public LithoView A09;
    public EAV A0A;
    public C4KS A0B;
    public final C273418w A0D = C273518x.A00(66943);
    public final C273418w A0C = C273518x.A00(66945);
    public CK9 A02 = CK9.A06;
    public final C273418w A0E = C273518x.A00(82512);

    public static final String A01(C23352B4y c23352B4y) {
        int iOrdinal = c23352B4y.A02.ordinal();
        return iOrdinal != 3 ? iOrdinal != 2 ? iOrdinal != 4 ? "PYMK_MESSENGER_INBOX" : "PYMK_MESSENGER_JEWEL" : "PYMK_MESSENGER_INBOX_ALL_COUNT" : "PYMK_MESSENGER_HIGHLIGHTS_TAB";
    }

    public static final void A02(C23352B4y c23352B4y) {
        ImmutableList immutableListA0c;
        C21D c21d = c23352B4y.A04;
        String str = "inboxPymkRepository";
        if (c21d != null) {
            if (c21d.A0A()) {
                C21D c21d2 = c23352B4y.A04;
                if (c21d2 != null) {
                    C37601jo c37601joA0W = AbstractC22357AkI.A0W(c23352B4y.A0D);
                    if (c23352B4y.A01 == null) {
                        str = "fbUserSession";
                    } else {
                        immutableListA0c = c21d2.A01(C18N.A08(C37601jo.A00(c37601joA0W), 36604460075982010L));
                        if (immutableListA0c == null) {
                            throw AnonymousClass001.A0O();
                        }
                    }
                }
            } else {
                immutableListA0c = C18N.A0c();
            }
            c23352B4y.A03(immutableListA0c);
            return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A03(ImmutableList immutableList) {
        String str;
        LithoView lithoView = this.A09;
        if (lithoView != null) {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = this.A06;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C21D c21d = this.A04;
                    if (c21d == null) {
                        str = "inboxPymkRepository";
                    } else {
                        EAV eav = this.A0A;
                        if (eav != null) {
                            boolean z = this.A07;
                            C29102DnB c29102DnB = new C29102DnB(this, 0);
                            boolean zA1W = C18O.A1W(CK9.A02, this.A02);
                            C24730BkV c24730BkV = new C24730BkV();
                            c24730BkV.A00 = fbUserSession;
                            c24730BkV.A04 = immutableList;
                            c24730BkV.A03 = migColorScheme;
                            c24730BkV.A02 = c21d;
                            c24730BkV.A01 = eav;
                            c24730BkV.A07 = z;
                            c24730BkV.A05 = c29102DnB;
                            c24730BkV.A06 = zA1W;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A10(c24730BkV);
                            return;
                        }
                        str = "actionListener";
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        int iOrdinal;
        int i;
        CK9 ck9;
        String str;
        this.A01 = C18P.A0L(this);
        this.A06 = AbstractC22361AkM.A0V(this);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            this.A04 = (C21D) C1C7.A05(fbUserSession, 82500);
            this.A05 = ((C22711AqC) C272118f.A01(83094)).A00(requireContext());
            Context contextA02 = AbstractC22354AkF.A02(this, 82508);
            C0X0 c0x0 = this.mFragmentManager;
            C21D c21d = this.A04;
            if (c21d != null) {
                C27809D5j c27809D5jA00 = D0X.A00(contextA02, c0x0, c21d);
                Bundle bundle2 = this.mArguments;
                Object obj = bundle2 != null ? bundle2.get("PeopleYouMayKnowSeeMoreFragmentSurfaceKey") : null;
                if ((obj instanceof CK9) && (ck9 = (CK9) obj) != null) {
                    iOrdinal = ck9.ordinal();
                    if (iOrdinal != 3) {
                        i = 15;
                        if (iOrdinal != 2) {
                        }
                    } else {
                        i = 7;
                    }
                    this.A0A = new DN7(CK9.A02 != this.A02 ? EnumC131656Hr.A0Z : EnumC131656Hr.A0a, c27809D5jA00, this, i);
                    this.A0B = new DNL(this, 3);
                    this.A03 = new DNN(this, 3);
                    return;
                }
                iOrdinal = -1;
                i = 3;
                if (iOrdinal == 4) {
                    i = 17;
                }
                this.A0A = new DN7(CK9.A02 != this.A02 ? EnumC131656Hr.A0Z : EnumC131656Hr.A0a, c27809D5jA00, this, i);
                this.A0B = new DNL(this, 3);
                this.A03 = new DNN(this, 3);
                return;
            }
            str = "inboxPymkRepository";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        String str;
        InterfaceC875145m interfaceC875145m = this.A08;
        if (interfaceC875145m == null) {
            str = "contentViewManager";
        } else {
            interfaceC875145m.Coh(__redex_internal_original_name);
            C272118f.A01(66945);
            str = "fbUserSession";
            if (this.A01 != null) {
                if (!C18N.A1X(C1CO.A03(), 72341349643656011L)) {
                    return true;
                }
                GQ2 gq2 = GQ2.A00;
                C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
                if (this.A01 != null) {
                    gq2.A01(c0x0A09, C39E.PYMK_VIEW, "");
                    return true;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1832317588);
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        AbstractC22359AkK.A19(lithoViewA0G);
        this.A09 = lithoViewA0G;
        C0DX.A08(-1433199807, iA02);
        return lithoViewA0G;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1390872575);
        super.onDestroyView();
        C21D c21d = this.A04;
        String str = "inboxPymkRepository";
        if (c21d != null) {
            C4KS c4ks = this.A0B;
            if (c4ks == null) {
                str = "itemChangeListener";
            } else {
                c21d.A09(c4ks);
                C21D c21d2 = this.A04;
                if (c21d2 != null) {
                    c21d2.A08 = true;
                    this.A09 = null;
                    C0DX.A08(662469087, iA02);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        CK9 ck9;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A08 = AbstractC44921yC.A00(view);
        Bundle bundle2 = this.mArguments;
        Object obj = bundle2 != null ? bundle2.get("PeopleYouMayKnowSeeMoreFragmentSurfaceKey") : null;
        if (!(obj instanceof CK9) || (ck9 = (CK9) obj) == null) {
            ck9 = CK9.A06;
        }
        this.A02 = ck9;
        this.A00 = CK9.A05 == ck9 ? C2KN.A0F : null;
        A03(C18N.A0c());
        this.A07 = true;
        String strA01 = A01(this);
        C21D c21d = this.A04;
        if (c21d != null) {
            Context contextRequireContext = requireContext();
            C0M4 c0m4 = this.A0D.A00;
            C37601jo c37601jo = (C37601jo) c0m4.get();
            if (this.A01 != null) {
                int iA08 = C18N.A08(C37601jo.A00(c37601jo), 36604460075982010L);
                InterfaceC88664Bi interfaceC88664Bi = this.A03;
                if (interfaceC88664Bi == null) {
                    str = "networkResultListener";
                } else {
                    c21d.A05(contextRequireContext, interfaceC88664Bi, strA01, iA08);
                    C2KN c2kn = this.A00;
                    if (c2kn != null) {
                        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(this.A0E);
                        C2KL c2kl = C2KL.ONE_PX_IMPRESSION;
                        C2KO c2ko = C2KO.A0y;
                        C2KS c2ks = C2KS.A0m;
                        C37601jo c37601jo2 = (C37601jo) c0m4.get();
                        if (this.A01 != null) {
                            c22833AsRA0R.A06(null, null, c2kn, c2ko, c2ks, c2kl, null, C18N.A0l(C18N.A08(C37601jo.A00(c37601jo2), 36604460075982010L)), null, null, null);
                        }
                        str = "fbUserSession";
                    }
                    C21D c21d2 = this.A04;
                    if (c21d2 != null) {
                        C4KS c4ks = this.A0B;
                        if (c4ks != null) {
                            c21d2.A08(c4ks);
                            return;
                        }
                        str = "itemChangeListener";
                    } else {
                        str = "inboxPymkRepository";
                    }
                }
            } else {
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
