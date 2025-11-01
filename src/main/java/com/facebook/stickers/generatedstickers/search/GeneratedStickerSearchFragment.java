package com.facebook.stickers.generatedstickers.search;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.generativeai.suggestions.model.GeneratedStickerSuggestion;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000X.A7n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC16950jO;
import p000X.AbstractC202359ip;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC43401vU;
import p000X.AbstractC474926y;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass271;
import p000X.AnonymousClass273;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1071551n;
import p000X.C139276fd;
import p000X.C146606sq;
import p000X.C187868si;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C22886AtI;
import p000X.C22887AtJ;
import p000X.C24155BbE;
import p000X.C24156BbF;
import p000X.C24750yX;
import p000X.C25073Bq2;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29T;
import p000X.C29V;
import p000X.C2I4;
import p000X.C2J0;
import p000X.C2O6;
import p000X.C33291be;
import p000X.C33331bj;
import p000X.C37816Hxy;
import p000X.C39341InO;
import p000X.C41113JcM;
import p000X.C41681s6;
import p000X.C41847JqS;
import p000X.C42131JyC;
import p000X.C42672KGq;
import p000X.C42703KHx;
import p000X.C43411vV;
import p000X.C45761zk;
import p000X.C4K3;
import p000X.C50202Iy;
import p000X.C50888OgQ;
import p000X.C5NW;
import p000X.C5VY;
import p000X.C62112rg;
import p000X.C64X;
import p000X.C71T;
import p000X.C79503mi;
import p000X.C93974ab;
import p000X.C93994ad;
import p000X.C9OK;
import p000X.CO5;
import p000X.Cg0;
import p000X.ECG;
import p000X.EnumC34121dP;
import p000X.EnumC34131dQ;
import p000X.InterfaceC78153k7;
import p000X.K07;
import p000X.KEF;
import p000X.RunnableC43077KWz;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class GeneratedStickerSearchFragment extends AbstractC48312Ay {
    public EditText A00;
    public FbUserSession A01;
    public LithoView A02;
    public InterfaceC78153k7 A03;
    public ThreadKey A04;
    public FbFrameLayout A05;
    public FbImageButton A06;
    public FbImageButton A07;
    public FbLinearLayout A08;
    public FbLinearLayout A09;
    public C37816Hxy A0A;
    public StickerGridView A0B;
    public AnimatedHintsTextLayout A0C;
    public CustomFrameLayout A0D;
    public BetterTextView A0E;
    public ImmutableList A0F;
    public ListenableFuture A0G;
    public ListenableFuture A0H;
    public String A0J;
    public String A0K;
    public String A0L;
    public boolean A0M;
    public ScheduledFuture A0N;
    public final C42672KGq A0Z = new C42672KGq(this);
    public final C273418w A0P = AbstractC22354AkF.A0V(this);
    public final C273418w A0U = C273318u.A00(115517);
    public final C273418w A0S = C273318u.A00(83238);
    public final C273418w A0b = C273518x.A00(68452);
    public final C273418w A0X = C273518x.A00(16426);
    public final C273418w A0Q = C273318u.A00(151);
    public final C273418w A0V = AbstractC165607oQ.A0M();
    public final C273418w A0T = C273318u.A00(115516);
    public final C273418w A0R = C273318u.A00(69267);
    public final C273418w A0W = C273318u.A00(69266);
    public final C273418w A0O = AbstractC93734aB.A0W();
    public final C0K4 A0a = AnonymousClass016.A01(new C50888OgQ(this, 15));
    public final C29T A0Y = C29T.A0C;
    public Integer A0I = C0RG.A00;

    public static final C146606sq A06(GeneratedStickerSearchFragment generatedStickerSearchFragment) {
        return (C146606sq) C273418w.A0D(generatedStickerSearchFragment.A0b);
    }

    private final List A08() {
        List list;
        Gson gson = new Gson();
        Type type = new C39341InO().type;
        C146606sq c146606sqA06 = A06(this);
        try {
            list = (List) gson.A07(C18N.A1X(C146606sq.A00(c146606sqA06), 36319566307737024L) ? C18O.A0k(C146606sq.A00(c146606sqA06), 36882516261012861L) : "", type);
        } catch (C79503mi e) {
            C18960nH.A0H("GeneratedStickerSearchFragment", AbstractC22351AkC.A00(308), e);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            GeneratedStickerSuggestion generatedStickerSuggestion = (GeneratedStickerSuggestion) obj;
            String str = generatedStickerSuggestion.uri;
            if (str != null && str.length() != 0 && !((C139276fd) C273418w.A0D(this.A0W)).A0B(C0C4.A04(generatedStickerSuggestion.uri))) {
                arrayListA0t.add(obj);
            }
        }
        return AbstractC16950jO.A1N(arrayListA0t);
    }

    private final void A09() {
        C37816Hxy c37816Hxy = this.A0A;
        if (c37816Hxy != null) {
            c37816Hxy.dispose();
        }
        C71T c71t = (C71T) C273418w.A0D(this.A0S);
        if (this.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ((C4K3) C273418w.A0D(c71t.A03)).AEE();
        ScheduledFuture scheduledFuture = this.A0N;
        if (scheduledFuture != null && !scheduledFuture.isCancelled() && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        ListenableFuture listenableFuture = this.A0H;
        if (listenableFuture == null || listenableFuture.isCancelled() || listenableFuture.isDone()) {
            return;
        }
        listenableFuture.cancel(true);
    }

    public static final void A0A(GeneratedStickerSearchFragment generatedStickerSearchFragment) {
        String str;
        generatedStickerSearchFragment.A0M = true;
        A0F(generatedStickerSearchFragment, generatedStickerSearchFragment.A1R(), true);
        EditText editText = generatedStickerSearchFragment.A00;
        if (editText != null) {
            Context context = generatedStickerSearchFragment.getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            C24750yX.A0K(systemService, AbstractC22351AkC.A00(3));
            AbstractC22359AkK.A1A(editText, (InputMethodManager) systemService);
        }
        C41847JqS c41847JqS = (C41847JqS) C273418w.A0D(generatedStickerSearchFragment.A0T);
        if (generatedStickerSearchFragment.A01 == null) {
            str = "fbUserSession";
        } else {
            ThreadKey threadKey = generatedStickerSearchFragment.A04;
            String str2 = generatedStickerSearchFragment.A0K;
            if (str2 != null) {
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41847JqS.A00), "msg_click_ai_sticker_try_again");
                if (c62112rgA0A.isSampled()) {
                    AbstractC36435HSq.A1T(c62112rgA0A, str2);
                    c62112rgA0A.A5q(CO5.A03, "send_source");
                    c62112rgA0A.A6X("thread_id", Long.valueOf((threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w()));
                    AbstractC93734aB.A1K(AbstractC202359ip.A00(threadKey, false), c62112rgA0A);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            str = "promptSessionId";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0B(GeneratedStickerSearchFragment generatedStickerSearchFragment) {
        FbImageButton fbImageButton = generatedStickerSearchFragment.A07;
        if (fbImageButton != null) {
            fbImageButton.setEnabled(true);
            AbstractC36436HSr.A1H(fbImageButton, EnumC34131dQ.A2a, AbstractC165617oR.A0D(generatedStickerSearchFragment.A0V), AbstractC165627oS.A0o(generatedStickerSearchFragment.A0P).B7L());
        }
    }

    public static final void A0C(GeneratedStickerSearchFragment generatedStickerSearchFragment, CharSequence charSequence) {
        StickerGridView stickerGridView = generatedStickerSearchFragment.A0B;
        if (stickerGridView != null) {
            stickerGridView.A0Y();
        }
        generatedStickerSearchFragment.A0G(charSequence.toString());
        StickerGridView stickerGridView2 = generatedStickerSearchFragment.A0B;
        if (stickerGridView2 != null) {
            AbstractC36438HSt.A1A(stickerGridView2.A03);
            int iA0D = AbstractC36437HSs.A0D(stickerGridView2.A04);
            RecyclerView recyclerView = stickerGridView2.A02;
            if (recyclerView != null) {
                recyclerView.setVisibility(iA0D);
            }
            BetterTextView betterTextView = stickerGridView2.A08;
            if (betterTextView != null) {
                betterTextView.setVisibility(iA0D);
            }
        }
        A0D(generatedStickerSearchFragment, C0RG.A00);
    }

    public static final void A0D(GeneratedStickerSearchFragment generatedStickerSearchFragment, Integer num) {
        K07 k07;
        if (AbstractC36439HSu.A1b(generatedStickerSearchFragment)) {
            A0E(generatedStickerSearchFragment, num);
            return;
        }
        if (num != generatedStickerSearchFragment.A0I) {
            generatedStickerSearchFragment.A0I = num;
            BetterTextView betterTextView = generatedStickerSearchFragment.A0E;
            if (betterTextView != null) {
                Integer num2 = C0RG.A0C;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(generatedStickerSearchFragment.A0P);
                if (num == num2) {
                    betterTextView.setTextColor(migColorSchemeA0o.B7L());
                    k07 = new K07(generatedStickerSearchFragment, 57);
                } else {
                    ECG.A1B(betterTextView, migColorSchemeA0o);
                    k07 = null;
                }
                betterTextView.setOnClickListener(k07);
                betterTextView.setVisibility(generatedStickerSearchFragment.A0I == C0RG.A00 ? 8 : 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0E(GeneratedStickerSearchFragment generatedStickerSearchFragment, Integer num) {
        boolean z;
        int i;
        FbImageButton fbImageButton = generatedStickerSearchFragment.A06;
        if (fbImageButton != null) {
            String strA00 = Cg0.A00(generatedStickerSearchFragment.A1R());
            String str = generatedStickerSearchFragment.A0J;
            if (str == null || str.length() == 0) {
                z = false;
            } else {
                boolean zAreEqual = C24750yX.areEqual(strA00, str);
                z = true;
                if (!zAreEqual) {
                }
            }
            generatedStickerSearchFragment.A0I = num;
            String strA1R = generatedStickerSearchFragment.A1R();
            if (strA1R == null || strA1R.length() == 0) {
                fbImageButton.setVisibility(8);
                return;
            }
            fbImageButton.setVisibility(0);
            boolean z2 = generatedStickerSearchFragment.A0I == C0RG.A0C;
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(generatedStickerSearchFragment.A0V);
            EnumC34131dQ enumC34131dQ = z ? EnumC34131dQ.A6G : EnumC34131dQ.A0l;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(generatedStickerSearchFragment.A0P);
            AbstractC36436HSr.A1H(fbImageButton, enumC34131dQ, c45761zkA0D, z2 ? migColorSchemeA0o.B7L() : migColorSchemeA0o.Ak6());
            fbImageButton.setClickable(z2);
            if (z2) {
                fbImageButton.setOnClickListener(new A7n(2, generatedStickerSearchFragment, z));
            }
            boolean zA1b = AbstractC36439HSu.A1b(generatedStickerSearchFragment);
            Resources resourcesA05 = AbstractC93744aC.A05(generatedStickerSearchFragment);
            if (zA1b) {
                i = 2132023154;
                if (z) {
                    i = 2132023161;
                }
            } else {
                i = 2132023157;
            }
            AbstractC36436HSr.A13(resourcesA05, fbImageButton, i);
        }
    }

    public static final void A0F(GeneratedStickerSearchFragment generatedStickerSearchFragment, String str, boolean z) {
        generatedStickerSearchFragment.A09();
        String strA00 = Cg0.A00(str);
        if (strA00 != null) {
            if (!strA00.equals(generatedStickerSearchFragment.A0J) || z) {
                generatedStickerSearchFragment.A0A = new C37816Hxy(generatedStickerSearchFragment, strA00, z);
                ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(generatedStickerSearchFragment.A0X);
                RunnableC43077KWz runnableC43077KWz = new RunnableC43077KWz(generatedStickerSearchFragment, strA00, z);
                A06(generatedStickerSearchFragment);
                generatedStickerSearchFragment.A0N = scheduledExecutorServiceA0z.schedule(runnableC43077KWz, 200L, TimeUnit.MILLISECONDS);
                return;
            }
            return;
        }
        StickerGridView stickerGridView = generatedStickerSearchFragment.A0B;
        if (stickerGridView != null) {
            stickerGridView.A0Y();
        }
        AbstractC36438HSt.A1A(generatedStickerSearchFragment.A08);
        InterfaceC78153k7 interfaceC78153k7 = generatedStickerSearchFragment.A03;
        if (interfaceC78153k7 != null) {
            interfaceC78153k7.Bki(C0RG.A00);
        }
        StickerGridView stickerGridView2 = generatedStickerSearchFragment.A0B;
        if (stickerGridView2 != null) {
            stickerGridView2.setVisibility(8);
        }
    }

    private final void A0G(String str) {
        StickerGridView stickerGridView = this.A0B;
        if (stickerGridView != null) {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0P);
            C24750yX.A0G(migColorSchemeA0o, 1);
            C24156BbF c24156BbF = new C24156BbF();
            c24156BbF.A00 = migColorSchemeA0o;
            c24156BbF.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LithoView lithoView = new LithoView(requireContext());
            lithoView.A11(c24156BbF);
            FbLinearLayout fbLinearLayout = stickerGridView.A03;
            if (fbLinearLayout != null) {
                fbLinearLayout.removeAllViews();
            }
            FbLinearLayout fbLinearLayout2 = stickerGridView.A03;
            if (fbLinearLayout2 != null) {
                fbLinearLayout2.addView(lithoView);
            }
        }
    }

    public final String A1R() {
        EditText editText = this.A00;
        return String.valueOf(editText != null ? editText.getText() : null);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(838541171);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        A0q(2, R.style.Theme.NoTitleBar);
        C0DX.A08(469975293, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-891363807);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0268, viewGroup, false);
        C0DX.A08(-984560465, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1670914127);
        super.onDestroyView();
        this.A02 = null;
        this.A00 = null;
        this.A0C = null;
        this.A09 = null;
        this.A07 = null;
        this.A06 = null;
        this.A0B = null;
        this.A0E = null;
        FbLinearLayout fbLinearLayout = this.A08;
        if (fbLinearLayout != null) {
            fbLinearLayout.removeAllViews();
        }
        this.A08 = null;
        this.A05 = null;
        this.A0D = null;
        A09();
        ListenableFuture listenableFuture = this.A0G;
        if (listenableFuture != null && !listenableFuture.isCancelled() && !listenableFuture.isDone()) {
            listenableFuture.cancel(true);
        }
        C0DX.A08(721763985, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019e  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String string;
        int iBHB;
        Drawable drawableA06;
        EditText editText;
        List listA08;
        FbUserSession fbUserSession;
        String str;
        C24155BbE c24155BbE;
        CustomFrameLayout customFrameLayout;
        int iBHB2;
        int iAb7;
        List listA00;
        C1GB c1gbA2N;
        String string2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        this.A04 = bundle2 != null ? (ThreadKey) bundle2.getParcelable("thread_key") : null;
        Bundle bundle3 = this.mArguments;
        String str2 = "";
        if (bundle3 == null || (string = bundle3.getString(AbstractC22351AkC.A00(81))) == null) {
            string = "";
        }
        this.A0K = string;
        Bundle bundle4 = this.mArguments;
        if (bundle4 != null && (string2 = bundle4.getString("thread_session_id")) != null) {
            str2 = string2;
        }
        this.A0L = str2;
        Dialog dialog = this.mDialog;
        Window window = dialog != null ? dialog.getWindow() : null;
        C2O6 c2o6 = C18N.A1X(C146606sq.A00(A06(this)), 36325175532214462L) ? null : new C2O6(requireContext().getColor(C01872._name_removed__res_0x7f1802b9), requireContext().getColor(C01872._name_removed__res_0x7f1802b8));
        if (!A06(this).A03() || AbstractC36440HSv.A1Z(this, 36325175532214462L)) {
            iBHB = AbstractC165627oS.A0o(this.A0P).BHB();
        } else {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0P);
            if (c2o6 == null) {
                throw AnonymousClass001.A0O();
            }
            iBHB = migColorSchemeA0o.CsG(c2o6);
        }
        if (!A06(this).A03() || AbstractC36440HSv.A1Z(this, 36325175532214462L)) {
            drawableA06 = AbstractC22352AkD.A06(iBHB);
        } else {
            Context contextRequireContext = requireContext();
            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A0P);
            C33291be c33291be = new C33291be();
            c33291be.A01 = Integer.valueOf(C01914.msgr__meta_ai_branding_msgr_meta_ai_bg_seamless__light);
            drawableA06 = contextRequireContext.getDrawable(AbstractC22362AkN.A03(c33291be, migColorSchemeA0o2, C01914.msgr__meta_ai_branding_msgr_meta_ai_bg_seamless__dark));
        }
        if (window != null) {
            window.setBackgroundDrawable(drawableA06);
            AbstractC43401vU.A03(window, iBHB);
            C43411vV.A03(window, false);
            C43411vV.A02(window, iBHB);
        }
        LithoView lithoView = (LithoView) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0945);
        this.A02 = lithoView;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            str = "fbUserSession";
            if (A06(this).A04(this.A04)) {
                C33331bj c33331bj = C5NW.A01;
                MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(this.A0P);
                C24750yX.A0G(migColorSchemeA0o3, 0);
                C5NW c5nw = new C5NW(migColorSchemeA0o3);
                int iA04 = AbstractC165617oR.A0D(this.A0V).A04(EnumC34131dQ.A0h);
                C187868si c187868si = new C187868si(this, 32);
                C50202Iy c50202Iy = C50202Iy.A01;
                C24750yX.A0C(c50202Iy);
                Context contextA00 = C41681s6.A00(c41681s6);
                FbUserSession fbUserSession2 = this.A01;
                if (fbUserSession2 != null) {
                    Drawable drawableA04 = c50202Iy.A04(contextA00, fbUserSession2, C2J0.A0B);
                    A06(this);
                    C1BN.A0A();
                    String string3 = C18N.A1X(C1CO.A03(), 72343617385211985L) ? getString(2132023182) : null;
                    A06(this);
                    C1BN.A0A();
                    c1gbA2N = new C25073Bq2(drawableA04, null, c5nw, c2o6 != null ? Integer.valueOf(AbstractC165627oS.A0o(this.A0P).CsG(c2o6)) : null, string3, C18N.A1X(C1CO.A03(), 72343617385211985L) ? null : getString(2132023160), c187868si, iA04);
                    lithoView.A11(c1gbA2N);
                }
            } else {
                String strA0P = c41681s6.A0P(2132018330);
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2U();
                C22887AtJ c22887AtJ = new C22887AtJ(c41681s6, new C22886AtI());
                FbUserSession fbUserSession3 = this.A01;
                if (fbUserSession3 != null) {
                    c22887AtJ.A2P(fbUserSession3);
                    c22887AtJ.A2S(AbstractC165627oS.A0o(this.A0P));
                    c22887AtJ.A2T(strA0P);
                    c22887AtJ.A2R(this.A0Y);
                    c22887AtJ.A2Q(C29V.A09);
                    c22887AtJ.A2D(true);
                    AnonymousClass271 anonymousClass271A0S = AbstractC22352AkD.A0S(c22887AtJ.A2N(), anonymousClass273A01);
                    C93994ad c93994adA05 = C93974ab.A05(c41681s6);
                    FbUserSession fbUserSession4 = this.A01;
                    if (fbUserSession4 != null) {
                        c93994adA05.A2P(fbUserSession4);
                        c93994adA05.A2R(AbstractC165627oS.A0o(this.A0P));
                        c93994adA05.A2S(EnumC34121dP.A02);
                        int iB7P = AbstractC165627oS.A0o(this.A0P).B7P();
                        C93974ab c93974ab = c93994adA05.A01;
                        c93974ab.A01 = iB7P;
                        c93974ab.A0G = true;
                        c93994adA05.A2T(new KEF(this, 3));
                        c93994adA05.A2W(false);
                        c93994adA05.A2Q(anonymousClass271A0S);
                        c1gbA2N = c93994adA05.A2N();
                        C24750yX.A0F(c1gbA2N);
                        lithoView.A11(c1gbA2N);
                    }
                }
            }
            this.A05 = (FbFrameLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b053d);
            this.A09 = (FbLinearLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0115);
            this.A0C = (AnimatedHintsTextLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0113);
            editText = (EditText) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0944);
            this.A00 = editText;
            if (editText != null) {
                editText.setTypeface(C2I4.A04.A00(requireContext()));
                AbstractC22355AkG.A16(editText, AbstractC165627oS.A0o(this.A0P));
                editText.setHintTextColor(AbstractC165627oS.A0o(this.A0P).B5o());
                if (!C18N.A1X(C146606sq.A00(A06(this)), 36319566307540415L)) {
                    editText.setCompoundDrawablesWithIntrinsicBounds(C01892.msgr_ic_search, 0, 0, 0);
                    editText.setCompoundDrawablePadding(AbstractC165627oS.A02(requireContext()));
                }
                int iA02 = AbstractC165627oS.A02(requireContext());
                boolean zA1Z = AbstractC36440HSv.A1Z(this, 36319566307540415L);
                Resources resourcesA05 = AbstractC93744aC.A05(this);
                int i = C01882._name_removed__res_0x7f19001b;
                if (zA1Z) {
                    i = C01882._name_removed__res_0x7f19000e;
                }
                editText.setPadding(resourcesA05.getDimensionPixelSize(i), iA02, AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19001b), iA02);
                FbFrameLayout fbFrameLayout = this.A05;
                if (fbFrameLayout != null) {
                    if (!A06(this).A03() || AbstractC36440HSv.A1Z(this, 36325175532214462L)) {
                        iBHB2 = AbstractC165627oS.A0o(this.A0P).BHB();
                    } else {
                        MigColorScheme migColorSchemeA0o4 = AbstractC165627oS.A0o(this.A0P);
                        if (c2o6 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        iBHB2 = migColorSchemeA0o4.CsG(c2o6);
                    }
                    fbFrameLayout.setBackgroundColor(iBHB2);
                    FbLinearLayout fbLinearLayout = this.A09;
                    if (fbLinearLayout != null) {
                        float dimensionPixelSize = AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
                        if (!A06(this).A03() || AbstractC36440HSv.A1Z(this, 36325175532214462L)) {
                            iAb7 = AbstractC165627oS.A0o(this.A0P).Ab7();
                        } else {
                            boolean z = AbstractC165627oS.A0o(this.A0P) instanceof DarkColorScheme;
                            MigColorScheme migColorSchemeA0o5 = AbstractC165627oS.A0o(this.A0P);
                            iAb7 = z ? migColorSchemeA0o5.B7V() : migColorSchemeA0o5.BHB();
                        }
                        fbLinearLayout.setBackground(new C64X(dimensionPixelSize, iAb7));
                        if (C18N.A1X(C146606sq.A00(A06(this)), 36319566307868097L)) {
                            fbLinearLayout.getLayoutParams().width = ((C18O.A08(requireContext()).widthPixels - (AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2)) - AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19000b)) - AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
                        }
                        AnimatedHintsTextLayout animatedHintsTextLayout = this.A0C;
                        if (animatedHintsTextLayout != null) {
                            List listA082 = A08();
                            if (listA082 == null || listA082.isEmpty()) {
                                C273418w.A0G(this.A0U);
                                listA00 = C41113JcM.A00();
                            } else {
                                listA00 = C24750yX.A07(AbstractC93744aC.A05(this).getString(A06(this).A03() ? 2132023159 : 2132023158));
                            }
                            animatedHintsTextLayout.A06(listA00);
                            C42131JyC.A00(editText, this, 14);
                            editText.requestFocus();
                            if (AbstractC36440HSv.A1Z(this, 36319566307868097L)) {
                                FbImageButton fbImageButton = (FbImageButton) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b093e);
                                this.A07 = fbImageButton;
                                if (fbImageButton != null) {
                                    fbImageButton.setVisibility(0);
                                    AbstractC36436HSr.A1H(fbImageButton, EnumC34131dQ.A2a, AbstractC165617oR.A0D(this.A0V), AbstractC165627oS.A0o(this.A0P).B7L());
                                    K07.A01(fbImageButton, this, 56);
                                }
                            }
                            FbImageButton fbImageButton2 = (FbImageButton) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b093c);
                            this.A06 = fbImageButton2;
                            if (fbImageButton2 != null) {
                                if (AbstractC36440HSv.A1Z(this, 36319566307540415L)) {
                                    A0E(this, C0RG.A00);
                                } else {
                                    AbstractC36436HSr.A1H(fbImageButton2, EnumC34131dQ.A2K, AbstractC165617oR.A0D(this.A0V), AbstractC165627oS.A0o(this.A0P).BCP());
                                    K07.A01(fbImageButton2, editText, 55);
                                    AbstractC36436HSr.A13(AbstractC93744aC.A05(this), fbImageButton2, 2132023157);
                                }
                            }
                        }
                    }
                }
            }
            this.A0D = (CustomFrameLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b093d);
            this.A08 = (FbLinearLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0941);
            C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
            this.A03 = new C1071551n(this);
            listA08 = A08();
            if (listA08 != null || listA08.isEmpty()) {
                fbUserSession = this.A01;
                if (fbUserSession != null) {
                    str = "fbUserSession";
                } else {
                    MigColorScheme migColorSchemeA0o6 = AbstractC165627oS.A0o(this.A0P);
                    C24750yX.A0G(migColorSchemeA0o6, 2);
                    C24155BbE c24155BbE2 = new C24155BbE();
                    c24155BbE2.A00 = fbUserSession;
                    c24155BbE2.A01 = migColorSchemeA0o6;
                    c24155BbE = c24155BbE2;
                }
            } else {
                C33331bj c33331bj2 = C5NW.A01;
                MigColorScheme migColorSchemeA0o7 = AbstractC165627oS.A0o(this.A0P);
                C24750yX.A0G(migColorSchemeA0o7, 0);
                C5NW c5nw2 = new C5NW(migColorSchemeA0o7);
                List listA083 = A08();
                if (listA083 == null) {
                    throw AnonymousClass001.A0O();
                }
                C42703KHx c42703KHx = C18N.A1X(C146606sq.A00(A06(this)), 36319566307999171L) ? new C42703KHx(this) : null;
                boolean zA03 = A06(this).A03();
                Handler handlerA09 = AnonymousClass001.A09();
                C9OK c9ok = new C9OK();
                c9ok.A03 = c5nw2;
                c9ok.A05 = listA083;
                c9ok.A01 = handlerA09;
                c9ok.A04 = c42703KHx;
                c9ok.A07 = false;
                c9ok.A02 = null;
                c9ok.A06 = zA03;
                c9ok.A00 = 0;
                c24155BbE = c9ok;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LithoView lithoViewA02 = LithoView.A02(this, c24155BbE, c41681s6A0I, this.A03);
            FbLinearLayout fbLinearLayout2 = this.A08;
            if (fbLinearLayout2 != null) {
                fbLinearLayout2.addView(lithoViewA02);
            }
            StickerGridView stickerGridView = (StickerGridView) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0940);
            this.A0B = stickerGridView;
            if (stickerGridView != null) {
                stickerGridView.A0c(AbstractC165627oS.A0o(this.A0P));
                stickerGridView.A0g(C5VY.A0R);
                FbLinearLayout fbLinearLayout3 = stickerGridView.A04;
                if (fbLinearLayout3 != null) {
                    fbLinearLayout3.setGravity(48);
                }
                stickerGridView.A0d(this.A0Z);
                A06(this);
                stickerGridView.A00 = 2;
                StickerGridView.A02(stickerGridView);
                String string4 = getString(2132023152);
                C24750yX.A0C(string4);
                A0G(string4);
                boolean zA1b = AbstractC36439HSu.A1b(this);
                BetterTextView betterTextView = stickerGridView.A07;
                if (betterTextView == null) {
                    str = "_actionView";
                } else if (zA1b) {
                    betterTextView.setVisibility(8);
                } else {
                    this.A0E = betterTextView;
                    betterTextView.setText(getString(2132023163));
                }
            }
            boolean zA1b2 = AbstractC36439HSu.A1b(this);
            FbFrameLayout fbFrameLayout2 = this.A05;
            if (fbFrameLayout2 == null || (customFrameLayout = this.A0D) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = fbFrameLayout2.getLayoutParams();
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams3 = customFrameLayout.getLayoutParams();
            C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            int i2 = 3;
            if (zA1b2) {
                layoutParams2.addRule(12);
                layoutParams4.addRule(3, com.facebook.orca.R.id._name_removed__res_0x7f0b0945);
                i2 = 2;
            } else {
                layoutParams2.addRule(3, com.facebook.orca.R.id._name_removed__res_0x7f0b0945);
            }
            layoutParams4.addRule(i2, com.facebook.orca.R.id._name_removed__res_0x7f0b053d);
            FbLinearLayout fbLinearLayout4 = this.A08;
            if (fbLinearLayout4 != null) {
                fbLinearLayout4.bringToFront();
                return;
            }
            return;
        }
        this.A05 = (FbFrameLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b053d);
        this.A09 = (FbLinearLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0115);
        this.A0C = (AnimatedHintsTextLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0113);
        editText = (EditText) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0944);
        this.A00 = editText;
        if (editText != null) {
        }
        this.A0D = (CustomFrameLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b093d);
        this.A08 = (FbLinearLayout) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0941);
        C41681s6 c41681s6A0I2 = AbstractC22357AkI.A0I(this);
        this.A03 = new C1071551n(this);
        listA08 = A08();
        if (listA08 != null) {
            fbUserSession = this.A01;
            if (fbUserSession != null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
