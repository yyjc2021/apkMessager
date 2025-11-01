package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.C4m, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25691C4m extends EW8 {
    public static final String __redex_internal_original_name = "MontageViewerBirthdaySparkCardFragment";
    public View A00;
    public FbUserSession A01;
    public LithoView A02;
    public ThreadKey A03;
    public C26940Cm3 A04;
    public MontageViewerControlsContainer A05;
    public FhG A06;
    public MontageProgressIndicatorView A07;
    public MigColorScheme A08;
    public C33151bO A09;
    public User A0A;
    public C43961wV A0B;
    public ImmutableList A0C;
    public String A0D;
    public String A0E;
    public InterfaceC880948m A0F;
    public boolean A0G;
    public MontageViewerQuickRepliesOverlay A0H;
    public final Handler A0J = AbstractC22358AkJ.A0H();
    public final InterfaceC17960lN A0K = C18P.A0P();
    public final HXO A0L = (HXO) AbstractC272018e.A05(100821);
    public final GFE A0M = (GFE) AbstractC272018e.A05(83294);
    public final C35206Gmr A0I = new C35206Gmr(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
        this.A08 = AbstractC22361AkM.A0W(this);
        Bundle bundle2 = this.mArguments;
        this.A0A = bundle2 != null ? (User) bundle2.getParcelable("montage_user") : null;
        Bundle bundle3 = this.mArguments;
        this.A0E = bundle3 != null ? bundle3.getString("montage_name") : null;
        Bundle bundle4 = this.mArguments;
        this.A0D = bundle4 != null ? bundle4.getString("montage_age") : null;
        User user = this.A0A;
        if (user == null) {
            throw AnonymousClass001.A0O();
        }
        long jA0B = AbstractC22358AkJ.A0B(user);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            this.A03 = ThreadKey.A0N(jA0B, AbstractC76803hP.A01(fbUserSession));
            FbUserSession fbUserSession2 = this.A01;
            if (fbUserSession2 != null) {
                this.A09 = (C33151bO) C1C7.A02(null, fbUserSession2, 68393);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EW8
    public long A1X() {
        return 10000L;
    }

    @Override // p000X.EW8
    public Handler A1Y() {
        return this.A0J;
    }

    @Override // p000X.EW8
    public View A1Z() {
        return this.A00;
    }

    @Override // p000X.EW8
    public InterfaceC17960lN A1a() {
        return this.A0K;
    }

    @Override // p000X.EW8
    public HXO A1b() {
        return this.A0L;
    }

    @Override // p000X.EW8
    public MontageViewerControlsContainer A1c() {
        return this.A05;
    }

    @Override // p000X.EW8
    public MontageProgressIndicatorView A1d() {
        return this.A07;
    }

    @Override // p000X.EW8
    public void A1g(View view) {
        String str;
        Context contextA0B = AbstractC93734aB.A0B(view);
        C33151bO c33151bO = this.A09;
        if (c33151bO == null) {
            str = "darkModeUtils";
        } else {
            MontageProgressIndicatorView montageProgressIndicatorView = new MontageProgressIndicatorView(contextA0B, c33151bO.A00(), false);
            this.A07 = montageProgressIndicatorView;
            montageProgressIndicatorView.setPosition(0, 1);
            MontageProgressIndicatorView montageProgressIndicatorView2 = this.A07;
            if (montageProgressIndicatorView2 != null) {
                montageProgressIndicatorView2.A06(10000L);
            }
            MontageProgressIndicatorView montageProgressIndicatorView3 = this.A07;
            if (montageProgressIndicatorView3 != null) {
                montageProgressIndicatorView3.A02();
            }
            ((ViewGroup) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0230)).addView(this.A07);
            MontageViewerControlsContainer montageViewerControlsContainer = (MontageViewerControlsContainer) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b022e);
            this.A05 = montageViewerControlsContainer;
            if (montageViewerControlsContainer != null) {
                montageViewerControlsContainer.A04 = false;
                montageViewerControlsContainer.A02 = false;
                montageViewerControlsContainer.A02(false);
            }
            this.A02 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0590);
            this.A01 = C18P.A0L(this);
            this.A00 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0480);
            if (this.A01 != null) {
                User user = this.A0A;
                String str2 = user != null ? user.A17 : null;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1631));
                if (!c62112rgA0A.isSampled() || str2 == null) {
                    return;
                }
                c62112rgA0A.A0B();
                B0J b0j = new B0J();
                AbstractC22360AkL.A14(C2KN.A04, b0j);
                b0j.A01(EnumC131656Hr.A0D, "entry_point");
                c62112rgA0A.A7h(b0j, "surface");
                B0K b0k = new B0K();
                AbstractC22352AkD.A1A(C2KS.A13, b0k);
                C18O.A10(new B0N(), b0k, C18O.A0c(str2));
                B0L b0l = new B0L();
                b0l.A06("id", C18O.A0Z());
                b0k.A02(b0l, "message_thread");
                B0M b0m = new B0M();
                AbstractC22358AkJ.A17(b0m, 6L);
                AbstractC22360AkL.A15(b0k, b0m, c62112rgA0A, "ranking");
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A1h() {
        String str;
        C43961wV c43961wV = this.A0B;
        if (c43961wV != null) {
            View viewA09 = AbstractC93744aC.A09(c43961wV);
            if (viewA09.getVisibility() != 0) {
                AbstractC22359AkK.A1O(this);
                viewA09.setVisibility(0);
                MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = this.A0H;
                if (montageViewerQuickRepliesOverlay != null) {
                    montageViewerQuickRepliesOverlay.A0A();
                }
                MontageViewerControlsContainer montageViewerControlsContainer = this.A05;
                if (montageViewerControlsContainer != null) {
                    montageViewerControlsContainer.A02(false);
                }
                this.A0G = false;
                return;
            }
            A1e();
            viewA09.setVisibility(4);
            MontageViewerControlsContainer montageViewerControlsContainer2 = this.A05;
            if (montageViewerControlsContainer2 != null) {
                montageViewerControlsContainer2.A02(true);
            }
            MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay2 = this.A0H;
            if (montageViewerQuickRepliesOverlay2 != null) {
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    montageViewerQuickRepliesOverlay2.A0B(fbUserSession);
                }
            }
            MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay3 = this.A0H;
            if (montageViewerQuickRepliesOverlay3 != null) {
                montageViewerQuickRepliesOverlay3.A0C(false, true);
            }
            this.A0G = true;
            return;
        }
        str = "reactionsComposerViewStubHolder";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EW8, p000X.C4Ib
    public boolean ADi(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(863627806);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater.cloneInContext(requireContext()), viewGroup, C01932._name_removed__res_0x7f1e0477, false);
        C0DX.A08(1376648552, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1662117769);
        super.onDestroyView();
        this.A07 = null;
        this.A00 = null;
        this.A02 = null;
        this.A05 = null;
        InterfaceC880948m interfaceC880948m = this.A0F;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A0H = null;
        C0DX.A08(1509473792, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c6  */
    @Override // p000X.EW8, p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        User user;
        String str;
        Drawable drawable;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A02 == null || this.A0E == null || this.A0A == null) {
            return;
        }
        this.A04 = new C26940Cm3(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            lithoView.setLayoutParams(layoutParams);
        }
        LithoView lithoView2 = this.A02;
        if (lithoView2 == null) {
            Object objA0l = AbstractC165617oR.A0l(this, 99188);
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            user = this.A0A;
            if (user != null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this.A0F = AbstractC22353AkE.A16(AbstractC22353AkE.A14(), new C29049DmB(AbstractC22355AkG.A0i(c1cpA0g, user.A17), (InterfaceC09350Kg) null, this, objA0l, 4), AbstractC22356AkH.A13(getViewLifecycleOwner()));
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC165617oR.A0l(this, 65603);
            User user2 = this.A0A;
            if (user2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str2 = user2.A17;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35640Gwp(mailboxFeature, mailboxFutureImplA04, str2, 15), false);
            this.A0B = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b12e5);
            View viewA01 = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1275).A01();
            C24750yX.A0K(viewA01, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay");
            MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = (MontageViewerQuickRepliesOverlay) viewA01;
            this.A0H = montageViewerQuickRepliesOverlay;
            if (montageViewerQuickRepliesOverlay != null) {
                montageViewerQuickRepliesOverlay.A02 = new C29959E3a(this, 14);
            }
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
            User user3 = this.A0A;
            if (user3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Uri uri = (Uri) c36571hz.A0K(user3.A0n).BMH(0, 0).get(0);
            Object objAK9 = C1075053c.A01().AK9(null);
            C24750yX.A0K(objAK9, "null cannot be cast to non-null type com.facebook.fresco.vito.core.FrescoDrawableInterface");
            C53G c53gA0E = AbstractC165607oQ.A0E();
            ((HTF) c53gA0E).A0B = AnonymousClass001.A0K();
            AbstractC22364AkP.A0w(c53gA0E);
            AbstractC22352AkD.A1F(c53gA0E);
            C64U c64u = new C64U(C18N.A0F(view.getContext()), (C7n7) objAK9, null, c53gA0E, C5LL.A01(uri, null), __redex_internal_original_name);
            C64W.A00(c64u);
            Object obj = c64u.A05;
            if (!(obj instanceof Drawable) || (drawable = (Drawable) obj) == null) {
                view.setBackgroundColor(-14935758);
            } else {
                view.setBackground(drawable);
            }
            C43961wV c43961wV = this.A0B;
            str = "reactionsComposerViewStubHolder";
            if (c43961wV != null) {
                MontageViewerReactionsComposerView montageViewerReactionsComposerView = (MontageViewerReactionsComposerView) AbstractC93744aC.A09(c43961wV);
                montageViewerReactionsComposerView.A0U();
                LinearLayout linearLayout = montageViewerReactionsComposerView.A00;
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                C24750yX.A0K(layoutParams2, AbstractC165597oP.A00(9));
                layoutParams2.width = -1;
                linearLayout.setLayoutParams(layoutParams2);
                montageViewerReactionsComposerView.A02.A01 = this.A0I;
                C43961wV c43961wV2 = this.A0B;
                if (c43961wV2 != null) {
                    c43961wV2.A04();
                    AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0dea).setVisibility(8);
                    return;
                }
            }
        } else {
            FbUserSession fbUserSession2 = this.A01;
            if (fbUserSession2 == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = this.A08;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    ThreadKey threadKey = this.A03;
                    if (threadKey == null) {
                        str = "threadKey";
                    } else {
                        User user4 = this.A0A;
                        if (user4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        UserKey userKey = user4.A0n;
                        C24750yX.A0C(userKey);
                        String str3 = this.A0E;
                        if (str3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String str4 = this.A0D;
                        ImmutableList immutableList = this.A0C;
                        C26940Cm3 c26940Cm3 = this.A04;
                        if (c26940Cm3 == null) {
                            str = "suggestionsClickListener";
                        } else {
                            C24790BlT c24790BlT = new C24790BlT();
                            c24790BlT.A02 = fbUserSession2;
                            c24790BlT.A05 = migColorScheme;
                            c24790BlT.A01 = this;
                            c24790BlT.A03 = threadKey;
                            c24790BlT.A06 = userKey;
                            c24790BlT.A09 = str3;
                            c24790BlT.A08 = str4;
                            c24790BlT.A07 = immutableList;
                            c24790BlT.A00 = view;
                            c24790BlT.A04 = c26940Cm3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView2.A10(c24790BlT);
                            Object objA0l2 = AbstractC165617oR.A0l(this, 99188);
                            C1CP c1cpA0g2 = AbstractC22352AkD.A0g();
                            user = this.A0A;
                            if (user != null) {
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
