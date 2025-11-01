package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5u, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23373B5u extends C62082rd implements C4EI, C4AH {
    public static final C26317CbQ A0J = new C26317CbQ();
    public static final String __redex_internal_original_name = "CommunityListManagementFragment";
    public DialogInterfaceC37358Hog A00;
    public DialogInterfaceC37358Hog A01;
    public LiveData A02;
    public FbUserSession A03;
    public MigColorScheme A04;
    public boolean A07;
    public InterfaceC875145m A08;
    public LithoView A09;
    public C22937Au9 A0A;
    public CommunityMessagingCommunityType A0B;
    public C4CP A0C;
    public final C273418w A0E = C273318u.A00(115372);
    public final C273418w A0G = C273318u.A00(82444);
    public final C273418w A0H = C273518x.A00(101295);
    public ImmutableList A05 = C18N.A0c();
    public ImmutableList A06 = C18N.A0c();
    public final C273418w A0F = C273318u.A00(82443);
    public final C26796Cjh A0I = new C26796Cjh(this);
    public final Observer A0D = new DGJ(this, 7);

    public static final void A01(C23373B5u c23373B5u) {
        C0M4 c0m4 = c23373B5u.A0H.A00;
        GRh gRh = (GRh) c0m4.get();
        FbUserSession fbUserSession = c23373B5u.A03;
        if (fbUserSession != null) {
            Integer num = C0RG.A0u;
            gRh.A05(fbUserSession, num, false);
            InterfaceC875145m interfaceC875145m = c23373B5u.A08;
            if (interfaceC875145m != null) {
                if (!interfaceC875145m.Baj()) {
                    return;
                }
                InterfaceC875145m interfaceC875145m2 = c23373B5u.A08;
                if (interfaceC875145m2 != null) {
                    interfaceC875145m2.Coh(__redex_internal_original_name);
                    GRh gRh2 = (GRh) c0m4.get();
                    FbUserSession fbUserSession2 = c23373B5u.A03;
                    if (fbUserSession2 != null) {
                        gRh2.A03(fbUserSession2, num);
                        return;
                    }
                    C24750yX.A0O("fbUserSession");
                }
            }
            C24750yX.A0O("contentViewManager");
        } else {
            C24750yX.A0O("fbUserSession");
        }
        throw C0RU.createAndThrow();
    }

    public static final void A02(C23373B5u c23373B5u) {
        String str;
        if (!c23373B5u.A07) {
            LithoView lithoView = c23373B5u.A09;
            str = "lithoView";
            if (lithoView != null) {
                C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                C28261DSh c28261DShA00 = C28261DSh.A00(c23373B5u, 61);
                LithoView lithoView2 = c23373B5u.A09;
                if (lithoView2 != null) {
                    FbUserSession fbUserSession = c23373B5u.A03;
                    if (fbUserSession == null) {
                        str = "fbUserSession";
                    } else {
                        MigColorScheme migColorScheme = c23373B5u.A04;
                        if (migColorScheme != null) {
                            C26796Cjh c26796Cjh = c23373B5u.A0I;
                            ImmutableList immutableList = c23373B5u.A05;
                            AbstractC93754aD.A1M(c26796Cjh, immutableList);
                            C25180Brl c25180Brl = new C25180Brl();
                            c25180Brl.A00 = fbUserSession;
                            c25180Brl.A01 = c41681s6A0O;
                            c25180Brl.A04 = migColorScheme;
                            c25180Brl.A05 = c28261DShA00;
                            c25180Brl.A03 = c26796Cjh;
                            c25180Brl.A07 = immutableList;
                            C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
                            c25180Brl.A02 = c57162hEA0Q;
                            c25180Brl.A06 = new C22947AuK(c41681s6A0O, c57162hEA0Q);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView2.A10(c25180Brl);
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (c23373B5u.A01 != null) {
            return;
        }
        Context contextRequireContext = c23373B5u.requireContext();
        AbstractC272018e.A05(68401);
        String strA0t = C18N.A0t(contextRequireContext, 2132023489);
        String strA0t2 = C18N.A0t(contextRequireContext, 2132023488);
        String strA0t3 = C18N.A0t(contextRequireContext, 2132023487);
        String strA0t4 = C18N.A0t(contextRequireContext, 2132023486);
        MigColorScheme migColorScheme2 = c23373B5u.A04;
        if (migColorScheme2 != null) {
            C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme2);
            c23061AwO.A0P(strA0t);
            c23061AwO.A0J(strA0t2);
            c23061AwO.A04();
            c23061AwO.A06(new DBP(c23373B5u, 1));
            DDF.A01(c23061AwO, strA0t3, c23373B5u, 28);
            DDF.A00(c23061AwO, strA0t4, c23373B5u, 29);
            c23373B5u.A01 = c23061AwO.A03();
            return;
        }
        str = "colorScheme";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final boolean A03(C23373B5u c23373B5u, boolean z) {
        String str;
        if (z || c23373B5u.A06.containsAll(c23373B5u.A05)) {
            C26797Cji c26797Cji = (C26797Cji) C273418w.A0D(c23373B5u.A0F);
            if (c23373B5u.A03 != null) {
                AbstractC22357AkI.A0S(c26797Cji.A00).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "ia_inbox", "messenger", "manage_communities_cancel", null, null, null));
                A01(c23373B5u);
                return true;
            }
            str = "fbUserSession";
        } else {
            Context contextRequireContext = c23373B5u.requireContext();
            AbstractC272018e.A05(68401);
            String strA0t = C18N.A0t(contextRequireContext, 2132019738);
            String strA0t2 = C18N.A0t(contextRequireContext, 2132019737);
            String strA0t3 = C18N.A0t(contextRequireContext, 2132019736);
            String strA0t4 = C18N.A0t(contextRequireContext, 2132019735);
            MigColorScheme migColorScheme = c23373B5u.A04;
            str = "colorScheme";
            if (migColorScheme != null) {
                C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                c23061AwO.A0P(strA0t);
                c23061AwO.A0J(strA0t2);
                DDF.A01(c23061AwO, strA0t3, c23373B5u, 26);
                DDF.A00(c23061AwO, strA0t4, c23373B5u, 27);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA03 = c23061AwO.A03();
                c23373B5u.A00 = dialogInterfaceC37358HogA03;
                Button button = dialogInterfaceC37358HogA03.A00.A0K;
                MigColorScheme migColorScheme2 = c23373B5u.A04;
                if (migColorScheme2 != null) {
                    button.setTextColor(migColorScheme2.B98());
                    return false;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b2  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        LiveData liveDataA01;
        Bundle bundleA00 = ((C70133Jl) C273418w.A0D(this.A0E)).A00(requireContext(), bundle);
        this.A03 = C18P.A0L(this);
        C22937Au9 c22937Au9 = (C22937Au9) C272118f.A01(82551);
        this.A0A = c22937Au9;
        if (c22937Au9 == null) {
            C24750yX.A0O("communityMessagingGatingUtil");
        } else if (C18N.A1X(AbstractC93744aC.A0L(c22937Au9.A02), 36323118243008393L)) {
            C22937Au9 c22937Au92 = this.A0A;
            if (c22937Au92 != null) {
                if (this.A03 != null) {
                    if (C18N.A1X(AbstractC93744aC.A0L(c22937Au92.A02), 36323118243467152L)) {
                        C27563Cxd c27563Cxd = (C27563Cxd) C273418w.A0D(this.A0G);
                        ThreadKey.A09(-14L);
                        liveDataA01 = c27563Cxd.A00(CommunityMessagingCommunityType.A03);
                    }
                    this.A02 = liveDataA01;
                    this.A0B = AbstractC22717AqK.A00(AbstractC22356AkH.A0h(requireArguments(), "ARG_COMMUNITY_TYPE_ENTRY_POINT"));
                    if (bundleA00 == null) {
                    }
                    ((C40461pg) C272118f.A01(65982)).A01(this, new DSS(this, 1));
                    return;
                }
                C24750yX.A0O("fbUserSession");
            }
            C24750yX.A0O("communityMessagingGatingUtil");
        } else {
            C27563Cxd c27563Cxd2 = (C27563Cxd) C273418w.A0D(this.A0G);
            if (this.A03 != null) {
                liveDataA01 = c27563Cxd2.A01(ThreadKey.A09(-14L));
                this.A02 = liveDataA01;
                this.A0B = AbstractC22717AqK.A00(AbstractC22356AkH.A0h(requireArguments(), "ARG_COMMUNITY_TYPE_ENTRY_POINT"));
                if (bundleA00 == null) {
                    this.A07 = bundleA00.getBoolean("BUNDLE_SHOW_HIDDEN_COMMUNITY_WARNING");
                    Parcelable[] parcelableArray = bundleA00.getParcelableArray("BUNDLE_COMMUNITY_ITEM_LIST");
                    if (parcelableArray != null) {
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf(parcelableArray);
                        C24750yX.A0C(immutableListCopyOf);
                        this.A05 = immutableListCopyOf;
                    }
                } else {
                    this.A07 = requireArguments().getBoolean("ARG_SHOW_HIDDEN_COMMUNITY_WARNING", false);
                }
                ((C40461pg) C272118f.A01(65982)).A01(this, new DSS(this, 1));
                return;
            }
            C24750yX.A0O("fbUserSession");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        return !A03(this, false);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A0C = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(606267692);
        Context contextRequireContext = requireContext();
        this.A04 = AbstractC93754aD.A0Y(contextRequireContext);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
        LithoView lithoView = new LithoView(c41681s6A0L);
        this.A09 = lithoView;
        AbstractC165627oS.A1J(new AnonymousClass209(c41681s6A0L), lithoView, false);
        LithoView lithoView2 = this.A09;
        if (lithoView2 == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        C0DX.A08(1614130613, iA02);
        return lithoView2;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putBoolean("BUNDLE_SHOW_HIDDEN_COMMUNITY_WARNING", this.A07);
        bundle.putParcelableArray("BUNDLE_COMMUNITY_ITEM_LIST", (Parcelable[]) this.A05.toArray(new CommunityItem[0]));
        ((C70133Jl) C273418w.A0D(this.A0E)).A01(requireContext(), bundle, "CommunityListManagementFragment_BIG_BUNDLE");
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(2114543104);
        super.onStart();
        LiveData liveData = this.A02;
        if (liveData == null) {
            C24750yX.A0O("communityListResource");
            throw C0RU.createAndThrow();
        }
        liveData.observeForever(this.A0D);
        C0DX.A08(1303976613, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1651472086);
        super.onStop();
        LiveData liveData = this.A02;
        if (liveData == null) {
            C24750yX.A0O("communityListResource");
            throw C0RU.createAndThrow();
        }
        liveData.removeObserver(this.A0D);
        C0DX.A08(-214469111, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LinkedHashMap linkedHashMapA07;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A08 = AbstractC44921yC.A00(view);
        A02(this);
        C26797Cji c26797Cji = (C26797Cji) C273418w.A0D(this.A0F);
        if (this.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        CommunityMessagingCommunityType communityMessagingCommunityType = this.A0B;
        if (communityMessagingCommunityType != null) {
            int iOrdinal = communityMessagingCommunityType.ordinal();
            linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("section", iOrdinal != 1 ? iOrdinal != 0 ? "" : "facebook_groups" : "messenger_standalone_communities"));
        } else {
            linkedHashMapA07 = null;
        }
        AbstractC22357AkI.A0S(c26797Cji.A00).A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "messenger", "manage_communities_list_rendered", "ia_inbox", null, linkedHashMapA07));
    }
}
