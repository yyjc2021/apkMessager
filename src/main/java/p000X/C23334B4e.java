package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4e, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23334B4e extends C62082rd {
    public static final C27389CuC A0P = new C27389CuC();
    public static final String __redex_internal_original_name = "CommunityCreationEditFragment";
    public Uri A00;
    public LiveData A01;
    public FbUserSession A02;
    public C34820Gfu A03;
    public ThreadKey A04;
    public Boolean A05;
    public Boolean A06;
    public Long A07;
    public Long A08;
    public String A0B;
    public InterfaceC875145m A0E;
    public LithoView A0F;
    public final Observer A0G;
    public final C26794Cjf A0N;
    public final C28146DNw A0O;
    public final C273418w A0H = AbstractC22354AkF.A0V(this);
    public final C273418w A0L = C273318u.A00(82446);
    public final C0K4 A0M = AnonymousClass016.A01(C29673DwS.A00(this, 41));
    public final C273418w A0J = C273318u.A02(this, 82473);
    public final C273418w A0I = AbstractC22354AkF.A0S();
    public final C273418w A0K = C273518x.A00(16414);
    public String A0D = "";
    public String A0A = "";
    public String A0C = "";
    public String A09 = "";

    public C23334B4e() {
        Uri uri = Uri.EMPTY;
        C24750yX.A0D(uri);
        this.A00 = uri;
        this.A0G = new DGJ(this, 3);
        this.A0N = new C26794Cjf(this);
        this.A0O = new C28146DNw(this, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Uri uri, C23334B4e c23334B4e) {
        C0X0 childFragmentManager;
        boolean z;
        String str;
        if (c23334B4e.getContext() == null || !c23334B4e.isAdded() || (childFragmentManager = c23334B4e.getChildFragmentManager()) == null) {
            return;
        }
        LithoView lithoView = c23334B4e.A0F;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            FbUserSession fbUserSession = c23334B4e.A02;
            if (fbUserSession != null) {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23334B4e.A0H);
                Long l = c23334B4e.A07;
                Long l2 = c23334B4e.A08;
                String str2 = c23334B4e.A0A;
                String str3 = c23334B4e.A09;
                if (l2 != null) {
                    z = C1289065j.A01(l, l2.longValue());
                }
                Boolean bool = c23334B4e.A05;
                boolean z2 = (!AbstractC93744aC.A0r(c23334B4e.A0A).equals(c23334B4e.A0D) && AbstractC93744aC.A0r(c23334B4e.A0A).length() > 0) || (!AbstractC93744aC.A0r(c23334B4e.A09).equals(c23334B4e.A0C) && AbstractC93744aC.A0r(c23334B4e.A0A).length() > 0) || ((C24750yX.areEqual(c23334B4e.A06, c23334B4e.A05) ^ true) && AbstractC93744aC.A0r(c23334B4e.A0A).length() > 0);
                C26794Cjf c26794Cjf = c23334B4e.A0N;
                C28261DSh c28261DShA00 = C28261DSh.A00(c23334B4e, 58);
                C24750yX.A0G(migColorSchemeA0o, 2);
                AbstractC22360AkL.A1P(str2, str3);
                C24750yX.A0G(c26794Cjf, 12);
                C24831Bm8 c24831Bm8 = new C24831Bm8();
                c24831Bm8.A02 = fbUserSession;
                c24831Bm8.A04 = migColorSchemeA0o;
                c24831Bm8.A01 = childFragmentManager;
                c24831Bm8.A07 = l;
                c24831Bm8.A08 = l2;
                c24831Bm8.A0A = str2;
                c24831Bm8.A09 = str3;
                c24831Bm8.A00 = uri;
                c24831Bm8.A0C = z;
                c24831Bm8.A06 = bool;
                c24831Bm8.A0B = z2;
                c24831Bm8.A03 = c26794Cjf;
                c24831Bm8.A05 = c28261DShA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A10(c24831Bm8);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(C23334B4e c23334B4e) {
        InterfaceC875145m interfaceC875145m = c23334B4e.A0E;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            AbstractC1072652a.A01(c23334B4e.mView);
            InterfaceC875145m interfaceC875145m2 = c23334B4e.A0E;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C23334B4e c23334B4e, MediaResource mediaResource) {
        String str;
        C26794Cjf c26794Cjf = c23334B4e.A0N;
        Uri uri = mediaResource.A0G;
        C24750yX.A0G(uri, 0);
        C23334B4e c23334B4e2 = c26794Cjf.A00;
        c23334B4e2.A00 = uri;
        A01(uri, c23334B4e2);
        if (c23334B4e.A07 != null) {
            ((C93814aK) c23334B4e.A0M.getValue()).A02();
            C27390CuD c27390CuD = (C27390CuD) C273418w.A0D(c23334B4e.A0L);
            Context contextRequireContext = c23334B4e.requireContext();
            FbUserSession fbUserSession = c23334B4e.A02;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                Long l = c23334B4e.A07;
                if (l == null) {
                    throw AnonymousClass001.A0O();
                }
                c27390CuD.A00(contextRequireContext, fbUserSession, mediaResource, l.longValue(), true);
                FbUserSession fbUserSession2 = c23334B4e.A02;
                if (fbUserSession2 != null) {
                    C30392ELa c30392ELa = (C30392ELa) C1C7.A05(fbUserSession2, 100309);
                    C34820Gfu c34820Gfu = c23334B4e.A03;
                    if (c34820Gfu != null) {
                        c34820Gfu.ABM();
                        Long l2 = c23334B4e.A07;
                        if (l2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        LiveData liveDataA00 = c30392ELa.A00(l2.longValue());
                        c23334B4e.A01 = liveDataA00;
                        if (liveDataA00 != null) {
                            liveDataA00.observe(c23334B4e.getViewLifecycleOwner(), c23334B4e.A0G);
                            return;
                        }
                        return;
                    }
                    str = "dialogBasedProgressIndicator";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A04(C23334B4e c23334B4e, String str) {
        AbstractC22357AkI.A0S(c23334B4e.A0I).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(c23334B4e.A07), null, null, null, str, "community_edit_sheet", "community_edit", "community_settings", null, null));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof PickMediaDialogFragment) {
            ((PickMediaDialogFragment) fragment).A08 = this.A0O;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-486418312);
        this.A02 = C18P.A0L(this);
        this.A0F = AbstractC22360AkL.A0Q(this);
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        LithoView lithoView = this.A0F;
        if (lithoView != null) {
            AbstractC165627oS.A1J(new AnonymousClass209(c41681s6A0I), lithoView, false);
            LithoView lithoView2 = this.A0F;
            if (lithoView2 != null) {
                C0DX.A08(741224270, iA02);
                return lithoView2;
            }
        }
        C24750yX.A0O("lithoView");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1254106369);
        super.onDestroy();
        LiveData liveData = this.A01;
        if (liveData != null) {
            liveData.removeObserver(this.A0G);
        }
        C0DX.A08(599625451, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("community_id", requireArguments().getLong("community_id"));
        bundle.putString("community_initial_name", this.A0D);
        bundle.putString("community_name", this.A0A);
        bundle.putString("community_initial_description", this.A0C);
        bundle.putString("community_description", this.A09);
        bundle.putParcelable("community_image_uri", this.A00);
        ThreadKey threadKey = this.A04;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("THREAD_KEY", threadKey);
        Boolean bool = this.A06;
        if (bool != null) {
            bundle.putBoolean("community_initial_unpin_state", bool.booleanValue());
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Bundle bundleRequireArguments = bundle;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundleRequireArguments);
        this.A0E = AbstractC44921yC.A00(view);
        this.A03 = ((GDQ) C273418w.A0D(this.A0J)).A01(requireContext(), 2132020495);
        if (bundle != null) {
            this.A07 = AbstractC22356AkH.A0j(bundleRequireArguments, "community_id");
            String string = bundleRequireArguments.getString("community_initial_name");
            if (string != null) {
                this.A0D = string;
            }
            this.A06 = AbstractC22355AkG.A0m(bundleRequireArguments, "community_initial_unpin_state");
            String string2 = bundleRequireArguments.getString("community_name");
            if (string2 != null) {
                this.A0A = string2;
            }
            String string3 = bundleRequireArguments.getString("community_initial_description");
            if (string3 != null) {
                this.A0C = string3;
            }
            String string4 = bundleRequireArguments.getString("community_description");
            if (string4 != null) {
                this.A09 = string4;
            }
            Uri uri = (Uri) bundleRequireArguments.getParcelable("community_image_uri");
            if (uri != null) {
                this.A00 = uri;
            }
            ThreadKey threadKeyA0a = AbstractC22352AkD.A0a(bundleRequireArguments, "THREAD_KEY");
            if (this.A04 == null && threadKeyA0a != null) {
                this.A04 = threadKeyA0a;
            }
        } else {
            bundleRequireArguments = requireArguments();
            Parcelable parcelable = bundleRequireArguments.getParcelable("THREAD_KEY");
            if (parcelable == null) {
                throw AnonymousClass001.A0O();
            }
            this.A04 = (ThreadKey) parcelable;
            this.A07 = AbstractC22356AkH.A0j(bundleRequireArguments, "community_id");
        }
        this.A08 = AbstractC22356AkH.A0j(bundleRequireArguments, "group_id");
        if (this.A07 != null && this.A0D.length() != 0 && !this.A00.equals(Uri.EMPTY) && this.A06 != null) {
            A01(this.A00, this);
            return;
        }
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession != null) {
            C30392ELa c30392ELa = (C30392ELa) C1C7.A02(null, fbUserSession, 100309);
            ThreadKey threadKey = this.A04;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                c30392ELa.A02(this, threadKey.A0w()).A01(new C28097DLr(this, 0));
                Long l = this.A08;
                if (l == null) {
                    return;
                }
                if (!C1289065j.A01(this.A07, l.longValue())) {
                    return;
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                String strValueOf = String.valueOf(this.A07);
                C24750yX.A0G(strValueOf, 0);
                graphQlQueryParamSetA0U.A06("community_id", strValueOf);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BAT.class, null, "CommunityIntroCardPinStateTaskQuery", null, "fbandroid", null, 1742921026, 0, 350752375L, 350752375L, false, true));
                FbUserSession fbUserSession2 = this.A02;
                if (fbUserSession2 != null) {
                    requireContext();
                    SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F);
                    C273418w.A0J(this.A0K, C28534DcO.A00(this, 15), settableFutureA0T);
                    return;
                }
                str = "fbUserSession";
            }
        } else {
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
