package com.facebook.messaging.composer;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.ComposerActionButton;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.combinedexpression.plugins.buttons.composertabbedextensions.CombinedExpressionTabbedExtensionSetConfig;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.facebook.widget.FbImageView;
import com.facebook.widget.text.BetterEditTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.edit.event.SendEditedMessageEvent;
import com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent;
import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import p000X.A25;
import p000X.AW8;
import p000X.AbstractC07540Bh;
import p000X.AbstractC180388e0;
import p000X.AbstractC180398e1;
import p000X.AbstractC187838sf;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC43441vY;
import p000X.AbstractC76803hP;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass001;
import p000X.AnonymousClass402;
import p000X.AnonymousClass422;
import p000X.AnonymousClass423;
import p000X.AnonymousClass486;
import p000X.C02M;
import p000X.C06D;
import p000X.C0CT;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C113475Ty;
import p000X.C114775aW;
import p000X.C135916Yw;
import p000X.C136646ar;
import p000X.C136916bJ;
import p000X.C137006bS;
import p000X.C137016bT;
import p000X.C137276c1;
import p000X.C137306c4;
import p000X.C137316c5;
import p000X.C137326c6;
import p000X.C137526cQ;
import p000X.C137556cT;
import p000X.C137596cX;
import p000X.C137606cY;
import p000X.C137916d8;
import p000X.C137946dB;
import p000X.C143036mS;
import p000X.C179938d4;
import p000X.C180058dK;
import p000X.C180208df;
import p000X.C180378dz;
import p000X.C181738gw;
import p000X.C181768gz;
import p000X.C181788h1;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CI;
import p000X.C1CO;
import p000X.C1YE;
import p000X.C200209db;
import p000X.C22453Alt;
import p000X.C22571Anq;
import p000X.C24157BbG;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27837D8x;
import p000X.C28231Dh;
import p000X.C28922Dix;
import p000X.C2AO;
import p000X.C2FW;
import p000X.C2ON;
import p000X.C2TH;
import p000X.C34331dm;
import p000X.C36721iF;
import p000X.C40691qE;
import p000X.C41719JmP;
import p000X.C41T;
import p000X.C41U;
import p000X.C41V;
import p000X.C41X;
import p000X.C41Y;
import p000X.C43961wV;
import p000X.C45761zk;
import p000X.C476427v;
import p000X.C48332Ba;
import p000X.C4H5;
import p000X.C4M7;
import p000X.C4MP;
import p000X.C4XA;
import p000X.C4ZP;
import p000X.C5TV;
import p000X.C6XG;
import p000X.C7n9;
import p000X.C84473wG;
import p000X.C84493wI;
import p000X.C84503wJ;
import p000X.C84523wL;
import p000X.C84533wM;
import p000X.C84543wN;
import p000X.C84553wO;
import p000X.C84573wQ;
import p000X.C865441c;
import p000X.C865541d;
import p000X.C866241k;
import p000X.C866941r;
import p000X.C867041s;
import p000X.C867141t;
import p000X.C867241u;
import p000X.C867341v;
import p000X.C867441w;
import p000X.C867641y;
import p000X.C91814Qj;
import p000X.ELN;
import p000X.EnumC34131dQ;
import p000X.EnumC45771zl;
import p000X.EnumC84483wH;
import p000X.EnumC84593wU;
import p000X.HU3;
import p000X.InterfaceC164957n2;
import p000X.InterfaceC88924Cq;
import p000X.L0J;
import p000X.RunnableC92944Xf;
import p000X.ViewOnClickListenerC92674Vk;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class OneLineComposerView extends ViewGroup implements InterfaceC164957n2 {
    public static final long A1Y = TimeUnit.SECONDS.toMillis(4);
    public static final Set A1Z = ImmutableSet.A07("suggested_expression", "gif", "emoji", "gallery", "stickers_ls", "avatar_stickers_ls", new String[0]);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Drawable A06;
    public View A07;
    public ViewGroup A08;
    public LinearLayout A09;
    public C0X0 A0A;
    public FbUserSession A0B;
    public AbstractC90674Kz A0C;
    public AbstractC90674Kz A0D;
    public C84553wO A0E;
    public C4M7 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public L0J A0Q;
    public LithoView A0R;
    public C137526cQ A0S;
    public ComposerActionButton A0T;
    public ComposerActionButton A0U;
    public ComposerActionButton A0V;
    public ComposerActionButton A0W;
    public C867441w A0X;
    public ComposerBarEditorActionBarContainerView A0Y;
    public C865541d A0Z;
    public ComposerBarLeftPrimaryButtonsView A0a;
    public C867341v A0b;
    public C137306c4 A0c;
    public C137596cX A0d;
    public C137276c1 A0e;
    public EnumC84483wH A0f;
    public C180208df A0g;
    public C41V A0h;
    public C41V A0i;
    public AnonymousClass423 A0j;
    public C137556cT A0k;
    public C137606cY A0l;
    public ThreadKey A0m;
    public C181768gz A0n;
    public BetterEditTextView A0o;
    public ImagineMetadata A0p;
    public Integer A0q;
    public Integer A0r;
    public Integer A0s;
    public String A0t;
    public String A0u;
    public String A0v;
    public List A0w;
    public Future A0x;
    public ScheduledExecutorService A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;
    public boolean A15;
    public boolean A16;
    public boolean A17;
    public boolean A18;
    public boolean A19;
    public boolean A1A;
    public boolean A1B;
    public View A1C;
    public FrameLayout A1D;
    public C0M4 A1E;
    public LithoView A1F;
    public C84543wN A1G;
    public boolean A1H;
    public final C0M4 A1I;
    public final C0M4 A1J;
    public final C0M4 A1K;
    public final C0M4 A1L;
    public final C0M4 A1M;
    public final C0M4 A1N;
    public final C0M4 A1O;
    public final L0J A1P;
    public final C84523wL A1Q;
    public final C84503wJ A1R;
    public final C0M4 A1S;
    public final C0M4 A1T;
    public final C0M4 A1U;
    public final C0M4 A1V;
    public final C0M4 A1W;
    public final C84473wG A1X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneLineComposerView(Context context) {
        super(context, null, 0);
        C24750yX.A0G(context, 1);
        this.A1L = C271818c.A00(67876);
        this.A1O = C271818c.A00(66068);
        this.A1V = C271818c.A00(99827);
        this.A1N = C271818c.A00(68692);
        this.A1I = C271818c.A00(67365);
        this.A1S = new C271918d(getContext(), 82658);
        this.A1J = C271818c.A00(67762);
        this.A1T = C271918d.A00(67873);
        this.A1U = C271818c.A00(66011);
        this.A1K = C271818c.A00(69541);
        this.A0z = false;
        this.A10 = true;
        this.A1W = C271818c.A00(68226);
        this.A1M = C271818c.A00(16691);
        this.A1X = (C84473wG) C272118f.A01(67790);
        this.A0u = "text";
        this.A0f = EnumC84483wH.A04;
        this.A15 = true;
        this.A04 = 0;
        this.A12 = true;
        this.A13 = false;
        this.A0w = AnonymousClass001.A0t();
        this.A1B = false;
        this.A0p = null;
        this.A16 = false;
        this.A1R = new C84503wJ(new C84493wI(this));
        this.A1P = new L0J() { // from class: X.3wK
            public static final String __redex_internal_original_name = "OneLineComposerView$2";

            public C84513wK() {
            }

            @Override // p000X.L0J
            public void Bt5() {
            }

            @Override // p000X.L0J
            public void BxF(Object obj) throws Resources.NotFoundException {
                OneLineComposerView oneLineComposerView = this.A00;
                Set set = OneLineComposerView.A1Z;
                C40691qE c40691qE = (C40691qE) oneLineComposerView.A1M.get();
                Preconditions.checkNotNull(oneLineComposerView.A0B);
                c40691qE.A01("upload_audio_interstitial");
                boolean z = oneLineComposerView.A0z;
                final C137306c4 c137306c4 = oneLineComposerView.A0c;
                if (!z) {
                    if (c137306c4 != null) {
                        Integer num = oneLineComposerView.A0q;
                        if (C137306c4.A00(c137306c4)) {
                            if (C137306c4.A01(c137306c4, new Runnable() { // from class: X.4Xb
                                public static final String __redex_internal_original_name = "MediaClipsComposerButtonsController$$ExternalSyntheticLambda1";

                                @Override // java.lang.Runnable
                                public final void run() throws Resources.NotFoundException {
                                    C137316c5.A01(c137306c4.A04, null, true);
                                }
                            }, C137306c4.A06)) {
                                return;
                            }
                            C137316c5.A01(c137306c4.A04, num, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (c137306c4 != null) {
                    C137316c5 c137316c5 = c137306c4.A04;
                    C137916d8 c137916d8A00 = C137316c5.A00(c137316c5);
                    if (c137916d8A00 == null || !c137916d8A00.A0J) {
                        if (C137306c4.A01(c137306c4, new Runnable() { // from class: X.4Xc
                            public static final String __redex_internal_original_name = "MediaClipsComposerButtonsController$$ExternalSyntheticLambda2";

                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                C137316c5.A01(c137306c4.A04, null, true);
                            }
                        }, C137306c4.A06)) {
                            return;
                        }
                        C137316c5.A01(c137316c5, null, false);
                    }
                }
            }
        };
        this.A1Q = new C84523wL(this);
        A03();
    }

    public static int A00(OneLineComposerView oneLineComposerView) {
        ThreadKey threadKey;
        if (oneLineComposerView.A0r == C0RG.A0u && ((threadKey = oneLineComposerView.A0m) == null || !threadKey.A16())) {
            oneLineComposerView.A1T.get();
            FbUserSession fbUserSession = oneLineComposerView.A0B;
            Preconditions.checkNotNull(fbUserSession);
            if (C181788h1.A00(fbUserSession)) {
                return oneLineComposerView.getContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900a0);
            }
        }
        if (oneLineComposerView.A0r != C0RG.A15) {
            return 0;
        }
        ThreadKey threadKey2 = oneLineComposerView.A0m;
        if (threadKey2 != null && threadKey2.A16()) {
            return 0;
        }
        C0M4 c0m4 = oneLineComposerView.A1T;
        c0m4.get();
        FbUserSession fbUserSession2 = oneLineComposerView.A0B;
        Preconditions.checkNotNull(fbUserSession2);
        if (!C181788h1.A00(fbUserSession2)) {
            return 0;
        }
        c0m4.get();
        FbUserSession fbUserSession3 = oneLineComposerView.A0B;
        Preconditions.checkNotNull(fbUserSession3);
        if (!C18N.A1X(C1CO.A0A(fbUserSession3), 36321645069747963L)) {
            return 0;
        }
        Context context = oneLineComposerView.getContext();
        return context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19005b) + context.getResources().getDimensionPixelSize(2132344837) + context.getResources().getDimensionPixelSize(2132344832);
    }

    public static int A01(OneLineComposerView oneLineComposerView) {
        if (oneLineComposerView.A0r == C0RG.A0u) {
            return 0;
        }
        return oneLineComposerView.A08.getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000b  */
    @NeverInline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean A02(OneLineComposerView oneLineComposerView) {
        boolean z;
        Integer num = oneLineComposerView.A0r;
        if (num != C0RG.A00) {
            z = num == C0RG.A01;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v135, types: [X.45U, X.4M7] */
    private void A03() {
        C41V c41v;
        C02M.A05("OneLineComposerView.injectMe", 1303544857);
        try {
            this.A0K = new C271918d(68160);
            this.A0N = new C271918d(98641);
            Context context = getContext();
            this.A0M = new C271918d(context, 66236);
            this.A0y = (ScheduledExecutorService) C272118f.A01(16426);
            C4M7 c4m7 = (C4M7) AbstractC272018e.A05(158);
            this.A0O = new C271918d(162);
            C84533wM c84533wM = (C84533wM) AbstractC272018e.A05(67882);
            this.A1E = new C271918d(115075);
            this.A0I = new C271918d(68503);
            this.A0F = (C4M7) AbstractC272018e.A05(161);
            this.A1G = (C84543wN) AbstractC272018e.A05(32889);
            this.A0H = new C271918d(67370);
            this.A0L = new C271818c(16710);
            this.A0P = new C271918d(67523);
            this.A0G = new C271818c(16424);
            this.A0E = (C84553wO) C28231Dh.A01(context, 67679);
            C02M.A00(1651320750);
            LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0573, this);
            this.A0Y = (ComposerBarEditorActionBarContainerView) requireViewById(R.id._name_removed__res_0x7f0b074c);
            this.A0a = (ComposerBarLeftPrimaryButtonsView) requireViewById(R.id._name_removed__res_0x7f0b0532);
            this.A07 = requireViewById(R.id._name_removed__res_0x7f0b074d);
            this.A0V = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b0542);
            this.A0T = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b0537);
            this.A0U = this.A0Y.A09;
            this.A0W = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b0548);
            this.A08 = (ViewGroup) requireViewById(R.id._name_removed__res_0x7f0b143c);
            this.A1C = requireViewById(R.id._name_removed__res_0x7f0b1699);
            ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = this.A0Y;
            BetterEditTextView betterEditTextView = composerBarEditorActionBarContainerView.A0D;
            this.A0o = betterEditTextView;
            this.A1F = composerBarEditorActionBarContainerView.A06;
            this.A1D = composerBarEditorActionBarContainerView.A05;
            this.A0R = composerBarEditorActionBarContainerView.A07;
            this.A09 = composerBarEditorActionBarContainerView.A0C;
            this.A03 = betterEditTextView.getInputType();
            FbFrameLayout fbFrameLayout = (FbFrameLayout) requireViewById(R.id._name_removed__res_0x7f0b01be);
            FbImageView fbImageView = (FbImageView) requireViewById(R.id._name_removed__res_0x7f0b01c0);
            FbImageView fbImageView2 = (FbImageView) requireViewById(R.id._name_removed__res_0x7f0b01bf);
            C43961wV c43961wVA00 = C43961wV.A00((ViewStub) requireViewById(R.id._name_removed__res_0x7f0b04af));
            C41T c41t = new Object() { // from class: X.41T
                public /* synthetic */ C41T() {
                }
            };
            C43961wV c43961wVA002 = C43961wV.A00((ViewStub) requireViewById(R.id._name_removed__res_0x7f0b00b7));
            C0M4 c0m4 = this.A0O;
            C0M4 c0m42 = c0m4;
            if (c0m4 != null) {
                C4MP c4mp = (C4MP) c0m4.get();
                C41U c41u = new C41U(c43961wVA00);
                AbstractC272018e.A0F(c4mp);
                try {
                    C41V c41v2 = new C41V(context, c41t, c41u, "EXPRESSION");
                    AbstractC272018e.A0D();
                    this.A0i = c41v2;
                    if (((C2AO) this.A1O.get()).A06()) {
                        C0M4 c0m43 = this.A0O;
                        Preconditions.checkNotNull(c0m43);
                        C4MP c4mp2 = (C4MP) c0m43.get();
                        C41U c41u2 = new C41U(c43961wVA002);
                        AbstractC272018e.A0F(c4mp2);
                        c41v = new C41V(context, c41t, c41u2, "BUSINESS_TOOLS");
                        AbstractC272018e.A0D();
                    } else {
                        c41v = null;
                    }
                    this.A0h = c41v;
                    Preconditions.checkNotNull(c4m7);
                    ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView2 = this.A0Y;
                    C865441c c865441c = new C865441c(this);
                    AbstractC272018e.A0F(c4m7);
                    C865541d c865541d = new C865541d(context, composerBarEditorActionBarContainerView2, c865441c);
                    AbstractC272018e.A0D();
                    this.A0Z = c865541d;
                    DJ6();
                    this.A0Z.A0P.A02.A02 = new C867041s(this);
                    this.A0Y.A08.A04 = new C867141t(this);
                    C4MP c4mp3 = (C4MP) AbstractC272018e.A05(159);
                    ComposerBarLeftPrimaryButtonsView composerBarLeftPrimaryButtonsView = this.A0a;
                    C867241u c867241u = new C867241u(this);
                    AbstractC272018e.A0F(c4mp3);
                    C867341v c867341v = new C867341v(composerBarLeftPrimaryButtonsView, c867241u);
                    AbstractC272018e.A0D();
                    this.A0b = c867341v;
                    C4MP c4mp4 = (C4MP) AbstractC272018e.A05(157);
                    C84523wL c84523wL = this.A1Q;
                    AbstractC272018e.A0F(c4mp4);
                    C867441w c867441w = new C867441w(c84523wL, fbFrameLayout, fbImageView, fbImageView2);
                    AbstractC272018e.A0D();
                    this.A0X = c867441w;
                    ComposerBarLeftPrimaryButtonsView composerBarLeftPrimaryButtonsView2 = this.A0a;
                    ViewGroup.LayoutParams layoutParams = composerBarLeftPrimaryButtonsView2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                        composerBarLeftPrimaryButtonsView2.setLayoutParams(layoutParams);
                        this.A04 = layoutParams.width;
                        C867641y c867641y = new C867641y(this);
                        A07(this.A0V, c867641y, C0RG.A03);
                        A07(this.A0T, c867641y, C0RG.A1G);
                        A07(this.A0W, c867641y, C0RG.A02);
                        A07(this.A0U, c867641y, C0RG.A15);
                        A07(fbFrameLayout, c867641y, C0RG.A07);
                        this.A0V.setOnKeyListener(new View.OnKeyListener() { // from class: X.420
                            public /* synthetic */ AnonymousClass420() {
                            }

                            @Override // android.view.View.OnKeyListener
                            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                                OneLineComposerView oneLineComposerView = (OneLineComposerView) c867641y.A00.get();
                                if (oneLineComposerView == null) {
                                    return false;
                                }
                                Set set = OneLineComposerView.A1Z;
                                C7n9 c7n9 = oneLineComposerView.A0S.A00.A0G;
                                if (c7n9 != null) {
                                    return c7n9.CAn(view, i, keyEvent);
                                }
                                return false;
                            }
                        });
                        C866241k c866241k = this.A0Z.A0P;
                        C866241k.A00(c866241k).A03.add(new C4ZP(this) { // from class: X.421
                            public final WeakReference A00;

                            public AnonymousClass421(OneLineComposerView this) {
                                this.A00 = new WeakReference(this);
                            }

                            @Override // p000X.C4ZP
                            public void A85(Editable editable, boolean z) {
                                Integer num;
                                OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A00.get();
                                if (oneLineComposerView != null) {
                                    Set set = OneLineComposerView.A1Z;
                                    if (oneLineComposerView.A10) {
                                        oneLineComposerView.DJ6();
                                        if (!TextUtils.isEmpty(editable.toString())) {
                                            Future future = oneLineComposerView.A0x;
                                            if (future != null) {
                                                future.cancel(false);
                                                oneLineComposerView.A0x = null;
                                            }
                                            if (oneLineComposerView.A0f == EnumC84483wH.A03) {
                                                oneLineComposerView.CxV(C0RG.A00);
                                            }
                                            Integer num2 = oneLineComposerView.A0r;
                                            if (num2 != C0RG.A0C && num2 != C0RG.A0N) {
                                                return;
                                            } else {
                                                num = C0RG.A0Y;
                                            }
                                        } else if (oneLineComposerView.A0r != C0RG.A0Y) {
                                            return;
                                        } else {
                                            num = C0RG.A0C;
                                        }
                                        oneLineComposerView.CxV(num);
                                    }
                                }
                            }

                            @Override // p000X.C4ZP
                            public void ABG(CharSequence charSequence, int i, int i2, int i3) {
                            }

                            @Override // p000X.C4ZP
                            public void CZI(CharSequence charSequence, int i, int i2, int i3) {
                            }
                        });
                        C43961wV c43961wVA003 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0534));
                        Preconditions.checkNotNull(c84533wM);
                        this.A0j = new AnonymousClass423(context, new AnonymousClass422(this), (FbFrameLayout) c43961wVA003.A01());
                        A0G(this, "text");
                        A05();
                        CxV(C0RG.A0C);
                        C865541d c865541d2 = this.A0Z;
                        c865541d2.A0M.setVisibility(8);
                        c865541d2.A06();
                        C0M4 c0m44 = this.A0K;
                        c0m42 = c0m44;
                        if (c0m44 != null) {
                            if (((C135916Yw) c0m44.get()).A00()) {
                                C43961wV c43961wVA004 = C43961wV.A00((ViewStub) requireViewById(R.id._name_removed__res_0x7f0b0e0b));
                                C0M4 c0m45 = this.A0K;
                                c0m42 = c0m45;
                                if (c0m45 != null) {
                                    if (((C135916Yw) c0m45.get()).A00()) {
                                        ?? r0 = this.A0F;
                                        c0m42 = r0;
                                        if (r0 != 0) {
                                            AbstractC272018e.A0F(r0);
                                            C137276c1 c137276c1 = new C137276c1(context, c43961wVA004);
                                            AbstractC272018e.A0D();
                                            this.A0e = c137276c1;
                                            c137276c1.A00 = this.A00;
                                        }
                                    }
                                }
                            }
                            this.A0Q = new L0J() { // from class: X.6c3
                                public static final String __redex_internal_original_name = "OneLineComposerView$6";

                                public C137296c3() {
                                }

                                @Override // p000X.L0J
                                public void Bt5() {
                                }

                                @Override // p000X.L0J
                                public void BxF(Object obj) {
                                    OneLineComposerView oneLineComposerView = this.A00;
                                    Set set = OneLineComposerView.A1Z;
                                    C40691qE c40691qEA0t = AbstractC93734aB.A0t(oneLineComposerView.A1M);
                                    Preconditions.checkNotNull(oneLineComposerView.A0B);
                                    c40691qEA0t.A01(C18M.A00(94));
                                }
                            };
                            ComposerActionButton composerActionButton = this.A0W;
                            C0M4 c0m46 = this.A0L;
                            Preconditions.checkNotNull(c0m46);
                            composerActionButton.setImageResource(((C45761zk) c0m46.get()).A05(EnumC34131dQ.A6g, EnumC45771zl.SIZE_32));
                            A06(null, this, null);
                            this.A0J = new C271918d(69432);
                            C84503wJ c84503wJ = this.A1R;
                            ((C476427v) c84503wJ.A00.A00.get()).A01(c84503wJ);
                            this.A1D.setVisibility(8);
                            return;
                        }
                        Preconditions.checkNotNull(c0m42);
                    } else {
                        Preconditions.checkNotNull(layoutParams, "layoutParams should not be null");
                    }
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            } else {
                Preconditions.checkNotNull(c0m42);
            }
            throw C0RU.createAndThrow();
        } catch (Throwable th2) {
            C02M.A00(642769177);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A04() {
        int i;
        C865541d c865541d = this.A0Z;
        boolean z = this.A1H;
        int i2 = this.A04;
        Integer num = this.A0r;
        if (z) {
            i = i2;
            if (num == C0RG.A1G) {
                i = 0;
            }
        }
        ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = c865541d.A0N;
        composerBarEditorActionBarContainerView.A01 = i;
        if (c865541d.A09 == C0RG.A01) {
            c865541d.A04();
        }
        composerBarEditorActionBarContainerView.A00 = z ? -i2 : 0;
    }

    private void A05() {
        C867341v c867341v = this.A0b;
        boolean z = this.A1H;
        if (z != c867341v.A04) {
            c867341v.A04 = z;
            C867341v.A00(c867341v, c867341v.A02);
        }
        if (this.A1H) {
            ComposerKeyboardManager composerKeyboardManager = this.A0S.A00.A0A;
            if (composerKeyboardManager.A02 != null) {
                composerKeyboardManager.A07("more_drawer");
            }
        }
        A04();
    }

    public static void A06(Drawable drawable, OneLineComposerView oneLineComposerView, String str) {
        ComposerActionButton composerActionButton;
        int i;
        oneLineComposerView.A06 = drawable;
        if (drawable == null) {
            ComposerActionButton composerActionButton2 = oneLineComposerView.A0V;
            C0M4 c0m4 = oneLineComposerView.A0L;
            if (c0m4 == null) {
                Preconditions.checkNotNull(c0m4);
                throw C0RU.createAndThrow();
            }
            composerActionButton2.setImageResource(((C45761zk) c0m4.get()).A05(EnumC34131dQ.A4h, EnumC45771zl.SIZE_32));
            composerActionButton = oneLineComposerView.A0V;
            i = oneLineComposerView.A00;
        } else {
            if (drawable instanceof C2FW) {
                A0D(oneLineComposerView);
            }
            oneLineComposerView.A0V.setImageDrawable(drawable);
            composerActionButton = oneLineComposerView.A0V;
            i = 0;
        }
        composerActionButton.A00(i, i);
        ComposerActionButton composerActionButton3 = oneLineComposerView.A0V;
        if (str == null) {
            str = oneLineComposerView.getResources().getString(2132020553);
        }
        composerActionButton3.setContentDescription(str);
    }

    public static void A07(View view, C867641y c867641y, Integer num) {
        view.setOnClickListener(new ViewOnClickListenerC92674Vk(num, c867641y, 2));
        view.setOnTouchListener(new View.OnTouchListener() { // from class: X.41z
            public final /* synthetic */ Integer A01;

            public /* synthetic */ ViewOnTouchListenerC867741z(Integer num2) {
                num = num2;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                C867641y c867641y2 = c867641y;
                Integer num2 = num;
                Set set = OneLineComposerView.A1Z;
                OneLineComposerView oneLineComposerView = (OneLineComposerView) c867641y2.A00.get();
                if (oneLineComposerView == null) {
                    return false;
                }
                OneLineComposerView.A0I(motionEvent, view2, oneLineComposerView, num2);
                return false;
            }
        });
    }

    public static void A08(View view, final OneLineComposerView oneLineComposerView, Integer num) {
        C137306c4 c137306c4;
        C137526cQ c137526cQ;
        Integer num2;
        C137606cY c137606cY;
        boolean z;
        if (num == C0RG.A02) {
            oneLineComposerView.A1X.A00(null);
            FbUserSession fbUserSessionA02 = C18O.A0C().A02();
            C272118f.A01(66086);
            C5TV c5tv = (C5TV) C1C7.A04(fbUserSessionA02, 49281);
            if (c5tv.A0P() && C18N.A1X(C1CO.A05(fbUserSessionA02), 72343308147763020L)) {
                c5tv.A0N(null);
            }
        }
        switch (num.intValue()) {
            case 1:
                C84553wO c84553wO = oneLineComposerView.A0E;
                Preconditions.checkNotNull(c84553wO);
                if (!c84553wO.A04) {
                    A0E(oneLineComposerView);
                    return;
                }
                oneLineComposerView.A0S.A00.A1d();
                C0M4 c0m4 = oneLineComposerView.A0G;
                Object objA01 = c0m4 != null ? c0m4.get() : C272118f.A01(16424);
                Runnable runnable = new Runnable() { // from class: X.4Xe
                    public static final String __redex_internal_original_name = "OneLineComposerView$$ExternalSyntheticLambda12";

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        OneLineComposerView.A0E(this.A00);
                    }
                };
                oneLineComposerView.A1N.get();
                FbUserSession fbUserSession = oneLineComposerView.A0B;
                Preconditions.checkNotNull(fbUserSession);
                ((C1CI) objA01).A08(runnable, C18N.A0B(C1CO.A0A(fbUserSession), 36601951814948845L));
                return;
            case 2:
            case 12:
            case 13:
            case 14:
            default:
                return;
            case 3:
                A0G(oneLineComposerView, "text");
                if (A02(oneLineComposerView).booleanValue() || oneLineComposerView.A0r == C0RG.A1G) {
                    return;
                }
                num2 = C0RG.A0Y;
                oneLineComposerView.CxV(num2);
                return;
            case 4:
                A0G(oneLineComposerView, "text");
                if (A02(oneLineComposerView).booleanValue()) {
                    return;
                }
                num2 = C0RG.A0N;
                oneLineComposerView.CxV(num2);
                return;
            case 5:
                if (oneLineComposerView.A0r == C0RG.A0Y || A02(oneLineComposerView).booleanValue()) {
                    num2 = C0RG.A0C;
                    oneLineComposerView.CxV(num2);
                    return;
                }
                return;
            case 6:
                oneLineComposerView.CxV(C0RG.A0C);
                oneLineComposerView.A17 = true;
                return;
            case 7:
                C114775aW c114775aW = (C114775aW) oneLineComposerView.A1W.get();
                Preconditions.checkNotNull(oneLineComposerView.A0B);
                C273418w.A0G(c114775aW.A05);
                c114775aW.A0C("composer_tab_selected");
                AbstractC90674Kz abstractC90674Kz = oneLineComposerView.A0D;
                if (abstractC90674Kz != null && oneLineComposerView.A0C != null) {
                    C24750yX.A0G(abstractC90674Kz, 1);
                    UUID uuid = ((C6XG) abstractC90674Kz.A00(68549)).A00;
                    AbstractC90674Kz abstractC90674Kz2 = oneLineComposerView.A0C;
                    C24750yX.A0G(abstractC90674Kz2, 1);
                    C6XG c6xg = (C6XG) abstractC90674Kz2.A00(68549);
                    if (uuid != null) {
                        c6xg.A00 = uuid;
                    }
                }
                C180058dK c180058dK = oneLineComposerView.A0Z.A06;
                String str = oneLineComposerView.A0u;
                if (!"expression".equals(str)) {
                    if (c180058dK == null) {
                        return;
                    }
                    if (!c180058dK.A06.equals(str)) {
                        AbstractC90674Kz abstractC90674Kz3 = oneLineComposerView.A0C;
                        if (abstractC90674Kz3 != null) {
                            C137016bT c137016bT = (C137016bT) abstractC90674Kz3.A00(67203);
                            String str2 = c180058dK.A06;
                            C179938d4 c179938d4 = c137016bT.A00;
                            if (c179938d4 != null) {
                                c179938d4.A00.A00.Buo(str2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                A0G(oneLineComposerView, "text");
                oneLineComposerView.A0S.A00.A0A.A06();
                A0C(oneLineComposerView);
                return;
            case 8:
                if (!A0J(oneLineComposerView) || (c137606cY = oneLineComposerView.A0l) == null) {
                    C0M4 c0m42 = oneLineComposerView.A0M;
                    Preconditions.checkNotNull(c0m42);
                    C136916bJ c136916bJ = (C136916bJ) c0m42.get();
                    FbUserSession fbUserSession2 = oneLineComposerView.A0B;
                    Preconditions.checkNotNull(fbUserSession2);
                    ThreadKey threadKey = oneLineComposerView.A0m;
                    oneLineComposerView.A0H(threadKey);
                    if (c136916bJ.A04(fbUserSession2, threadKey)) {
                        C136646ar.A0M(oneLineComposerView.A0S.A00);
                        return;
                    }
                    return;
                }
                synchronized (c137606cY) {
                    ThreadKey threadKey2 = c137606cY.A0G;
                    if (threadKey2 != null) {
                        c137606cY.A0G(C137606cY.A05(c137606cY, threadKey2));
                        if (!C137606cY.A0B(c137606cY)) {
                            z = false;
                            if (C137606cY.A01(c137606cY).A08.size() != 0) {
                            }
                            c137606cY.A0V = z;
                            C137606cY.A08(c137606cY);
                        }
                        z = true;
                        c137606cY.A0V = z;
                        C137606cY.A08(c137606cY);
                    }
                }
                return;
            case 9:
                C137306c4 c137306c42 = oneLineComposerView.A0c;
                if (c137306c42 != null) {
                    Preconditions.checkNotNull(oneLineComposerView.A0B);
                    C137326c6 c137326c6 = c137306c42.A05;
                    c137326c6.A00.A04(false);
                    C137916d8 c137916d8A00 = c137326c6.A00();
                    if (c137916d8A00 != null) {
                        c137916d8A00.A08(true);
                        c137916d8A00.A0A(false);
                    }
                    ((AbstractC187838sf) c137326c6).A01 = false;
                }
                oneLineComposerView.A0q = null;
                return;
            case 10:
                if (oneLineComposerView.A0s == C0RG.A0C) {
                    AbstractC90674Kz abstractC90674Kz4 = oneLineComposerView.A0C;
                    Preconditions.checkNotNull(abstractC90674Kz4);
                    C24750yX.A0G(abstractC90674Kz4, 1);
                    ((C4H5) abstractC90674Kz4.A00(67384)).ARf(new SendEditedMessageEvent());
                } else if (oneLineComposerView.A0r != C0RG.A0u || (c137306c4 = oneLineComposerView.A0c) == null) {
                    C136646ar c136646ar = oneLineComposerView.A0S.A00;
                    if (!c136646ar.A20() || c136646ar.A20()) {
                        C0M4 c0m43 = c136646ar.A05;
                        Preconditions.checkNotNull(c0m43);
                        C137946dB c137946dB = (C137946dB) c0m43.get();
                        C180208df c180208df = c136646ar.A0I;
                        c137946dB.A02(c136646ar.mFragmentManager, c136646ar.A1T, c180208df != null ? c180208df.A01 : null, null, C18M.A00(573));
                        c136646ar.A0X = C0RG.A0N;
                    }
                    c136646ar.A1g();
                } else {
                    C137916d8 c137916d8A002 = c137306c4.A01;
                    if (c137916d8A002 == null && (c137526cQ = c137306c4.A00) != null) {
                        c137916d8A002 = c137526cQ.A00();
                        c137306c4.A01 = c137916d8A002;
                    }
                    if (c137916d8A002 != null) {
                        c137916d8A002.A08(false);
                    }
                }
                ELN eln = (ELN) oneLineComposerView.A1V.get();
                FbUserSession fbUserSession3 = oneLineComposerView.A0B;
                Preconditions.checkNotNull(fbUserSession3);
                eln.A00(fbUserSession3);
                return;
            case 11:
                C7n9 c7n9 = oneLineComposerView.A0S.A00.A0G;
                if (c7n9 != null) {
                    c7n9.CBg(view);
                }
                ELN eln2 = (ELN) oneLineComposerView.A1V.get();
                FbUserSession fbUserSession32 = oneLineComposerView.A0B;
                Preconditions.checkNotNull(fbUserSession32);
                eln2.A00(fbUserSession32);
                return;
            case 15:
                C137916d8 c137916d8A003 = oneLineComposerView.A0S.A00();
                if (c137916d8A003 != null) {
                    FbUserSession fbUserSession4 = oneLineComposerView.A0B;
                    Preconditions.checkNotNull(fbUserSession4);
                    c137916d8A003.A07(fbUserSession4, false);
                    return;
                }
                return;
        }
    }

    public static void A09(C2ON c2on, final OneLineComposerView oneLineComposerView, final List list, final boolean z) {
        ((C143036mS) oneLineComposerView.A1S.get()).A0M(oneLineComposerView.getContext(), oneLineComposerView.A0A, c2on, oneLineComposerView.A0m, new Function0() { // from class: X.Dj9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                OneLineComposerView oneLineComposerView2 = this.A00;
                List<BTO> list2 = list;
                boolean z2 = z;
                for (BTO bto : list2) {
                    String str = bto.A01;
                    String str2 = bto.A02;
                    Integer num = (Integer) bto.A00;
                    int selectionStart = oneLineComposerView2.A0Z.A0P.A02.getSelectionStart();
                    int selectionStart2 = oneLineComposerView2.A0Z.A0P.A02.getSelectionStart();
                    C137606cY c137606cY = oneLineComposerView2.A0l;
                    if (c137606cY != null) {
                        if (z2) {
                            c137606cY.A0F(str, str2, selectionStart, selectionStart2, num);
                        } else {
                            c137606cY.A0H(num, str, str2, selectionStart, selectionStart2);
                        }
                    }
                }
                OneLineComposerView.A0C(oneLineComposerView2);
                return C0Es.A00;
            }
        }, new C28922Dix(oneLineComposerView, 5));
    }

    public static void A0A(L0J l0j, OneLineComposerView oneLineComposerView) {
        C0M4 c0m4 = oneLineComposerView.A1M;
        if (((C40691qE) c0m4.get()).A05(C18M.A00(49))) {
            if (!((C40691qE) c0m4.get()).A06("upload_audio_interstitial")) {
                l0j.BxF(null);
                return;
            }
            C0M4 c0m42 = oneLineComposerView.A1E;
            Preconditions.checkNotNull(c0m42);
            ((C41719JmP) c0m42.get()).A00(oneLineComposerView.getContext(), l0j, null, "upload_audio_interstitial");
            return;
        }
        FbUserSession fbUserSession = oneLineComposerView.A0B;
        if (fbUserSession != null) {
            ((C137946dB) C1C7.A04(fbUserSession, 49369)).A02(oneLineComposerView.A0A, l0j, oneLineComposerView.A0m, null, "upload_audio_interstitial");
        }
    }

    public static void A0B(OneLineComposerView oneLineComposerView) {
        if (oneLineComposerView.A17) {
            C84553wO c84553wO = oneLineComposerView.A0E;
            if (c84553wO == null) {
                Preconditions.checkNotNull(c84553wO);
                throw C0RU.createAndThrow();
            }
            if (c84553wO.A04) {
                if (oneLineComposerView.A0r != C0RG.A0j) {
                    A0C(oneLineComposerView);
                }
                oneLineComposerView.A17 = false;
            }
        }
    }

    public static void A0C(OneLineComposerView oneLineComposerView) {
        if (!oneLineComposerView.A0Z.A0P.A02.hasFocus()) {
            oneLineComposerView.A0Z.A0P.A02.requestFocus();
        } else if ("text".equals(oneLineComposerView.A0u)) {
            oneLineComposerView.A0S.A01();
        }
        if (oneLineComposerView.A18) {
            C866241k c866241k = oneLineComposerView.A0Z.A0P;
            c866241k.A02.postDelayed(new RunnableC92944Xf(c866241k), 100L);
            oneLineComposerView.A18 = false;
        } else {
            C84553wO c84553wO = oneLineComposerView.A0E;
            Preconditions.checkNotNull(c84553wO);
            if (c84553wO.A04) {
                return;
            }
            C866241k c866241k2 = oneLineComposerView.A0Z.A0P;
            ((InputMethodManager) C273418w.A0D(c866241k2.A00)).showSoftInput(c866241k2.A02, 0);
        }
    }

    public static void A0D(OneLineComposerView oneLineComposerView) {
        Drawable drawable = oneLineComposerView.A06;
        if (drawable instanceof C2FW) {
            AnonymousClass486 anonymousClass486 = (AnonymousClass486) drawable;
            if (anonymousClass486.A0A()) {
                return;
            }
            Resources resources = oneLineComposerView.getResources();
            C0M4 c0m4 = oneLineComposerView.A0L;
            if (c0m4 == null) {
                Preconditions.checkNotNull(c0m4);
                throw C0RU.createAndThrow();
            }
            Drawable drawable2 = resources.getDrawable(((C45761zk) c0m4.get()).A04(EnumC34131dQ.A4h));
            if (drawable2 != null) {
                drawable2.setColorFilter(new PorterDuffColorFilter(oneLineComposerView.A00, PorterDuff.Mode.SRC_IN));
                anonymousClass486.A07(drawable2);
            }
        }
    }

    public static void A0E(final OneLineComposerView oneLineComposerView) throws Resources.NotFoundException {
        ImmutableList immutableListM410of;
        Integer numValueOf;
        ComposerActionButton composerActionButton = oneLineComposerView.A0a.A03;
        C0M4 c0m4 = oneLineComposerView.A0I;
        Preconditions.checkNotNull(c0m4);
        MigColorScheme migColorScheme = ((C181738gw) c0m4.get()).A00;
        if (migColorScheme == null || (numValueOf = Integer.valueOf(migColorScheme.B7S())) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            AbstractC90674Kz abstractC90674Kz = oneLineComposerView.A0C;
            Preconditions.checkNotNull(abstractC90674Kz);
            C24750yX.A0G(abstractC90674Kz, 1);
            immutableListM410of = ImmutableList.copyOf((Collection) new C36721iF(new C4XA(oneLineComposerView, numValueOf, 0), ((C137006bS) abstractC90674Kz.A00(67875)).A00()));
        }
        if (immutableListM410of.size() > 0) {
            C0M4 c0m42 = oneLineComposerView.A0I;
            Preconditions.checkNotNull(c0m42);
            C181738gw c181738gw = (C181738gw) c0m42.get();
            FbUserSession fbUserSession = oneLineComposerView.A0B;
            Preconditions.checkNotNull(fbUserSession);
            Context context = oneLineComposerView.getContext();
            int dimensionPixelSize = oneLineComposerView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009d);
            PopupWindow.OnDismissListener onDismissListener = new PopupWindow.OnDismissListener() { // from class: X.4Vm
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    this.A00.A0b.A01(C18N.A0g());
                }
            };
            ThreadKey threadKey = oneLineComposerView.A0m;
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0H(context, 1, composerActionButton);
            c181738gw.A00(context, composerActionButton, onDismissListener, fbUserSession, threadKey, immutableListM410of, dimensionPixelSize, true);
            oneLineComposerView.A0b.A01(true);
            C0M4 c0m43 = oneLineComposerView.A0H;
            Preconditions.checkNotNull(c0m43);
            c0m43.get();
            FbUserSession fbUserSession2 = oneLineComposerView.A0B;
            Preconditions.checkNotNull(fbUserSession2);
            if (C18N.A1X(C1CO.A0A(fbUserSession2), 36314889087231022L)) {
                AbstractC90674Kz abstractC90674Kz2 = oneLineComposerView.A0C;
                Preconditions.checkNotNull(abstractC90674Kz2);
                C24750yX.A0G(abstractC90674Kz2, 1);
                ((C137006bS) abstractC90674Kz2.A00(67875)).A01();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0F(OneLineComposerView oneLineComposerView, int i, int i2) {
        Integer num = oneLineComposerView.A0r;
        boolean z = false;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0 || iIntValue == 3 || iIntValue == 2 || iIntValue == 4) {
                if (!oneLineComposerView.A0Z.A0P.A08() || !oneLineComposerView.A0w.isEmpty()) {
                    z = true;
                }
            } else if (iIntValue != 6 && iIntValue != 7) {
                if (iIntValue == 8) {
                    z = !oneLineComposerView.A0Z.A0P.A08();
                }
            }
        }
        ComposerActionButton composerActionButton = oneLineComposerView.A0W;
        if (z) {
            composerActionButton.A00(i, i);
        } else {
            composerActionButton.A00(i2, i2);
        }
    }

    public static void A0G(OneLineComposerView oneLineComposerView, String str) {
        oneLineComposerView.A0u = str;
        ComposerActionButton composerActionButton = oneLineComposerView.A0U;
        boolean zEquals = "expression".equals(str);
        composerActionButton.setSelected(zEquals);
        C84543wN c84543wN = oneLineComposerView.A1G;
        if (c84543wN == null) {
            Preconditions.checkNotNull(c84543wN);
            throw C0RU.createAndThrow();
        }
        int i = (zEquals || "expression_search".equals(str) || "text".equals(str)) ? oneLineComposerView.A00 : oneLineComposerView.A01;
        ComposerActionButton composerActionButton2 = oneLineComposerView.A0U;
        if (composerActionButton2.A00 != 0) {
            composerActionButton2.A00(i, oneLineComposerView.A00);
        }
        oneLineComposerView.A0b.A03(str);
        ComposerActionBar composerActionBar = oneLineComposerView.A0Y.A08;
        composerActionBar.A06 = str;
        ComposerActionBar.A01(composerActionBar);
    }

    private void A0H(ThreadKey threadKey) {
        UserKey userKeyA01 = threadKey == null ? null : UserKey.A01(String.valueOf(threadKey.A02));
        FbUserSession fbUserSessionA02 = ((C19p) this.A1U.get()).A02();
        C24750yX.A0G(fbUserSessionA02, 0);
        ((C48332Ba) C1C7.A02(null, fbUserSessionA02, 65744)).A00(userKeyA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0I(MotionEvent motionEvent, View view, OneLineComposerView oneLineComposerView, Integer num) {
        Integer num2;
        C114775aW c114775aW;
        String str;
        int iIntValue = num.intValue();
        if (iIntValue != 4) {
            if (iIntValue != 3) {
                if (iIntValue == 11) {
                    C136646ar c136646ar = oneLineComposerView.A0S.A00;
                    C7n9 c7n9 = c136646ar.A0G;
                    if (c7n9 != null && !c136646ar.A0c) {
                        c7n9.CBi(view, motionEvent);
                        return false;
                    }
                } else if (iIntValue == 2) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0) {
                        c114775aW = (C114775aW) oneLineComposerView.A1W.get();
                        str = "ephemeral_button_event_down";
                    } else if (actionMasked == 1) {
                        c114775aW = (C114775aW) oneLineComposerView.A1W.get();
                        str = "ephemeral_button_event_release";
                    }
                    c114775aW.A0C(str);
                }
                return false;
            }
            if (oneLineComposerView.A0r == C0RG.A0C) {
                num2 = oneLineComposerView.A0f != EnumC84483wH.A03 ? C0RG.A0Y : C0RG.A00;
                oneLineComposerView.CxV(num2);
                C114775aW c114775aW2 = (C114775aW) oneLineComposerView.A1W.get();
                Preconditions.checkNotNull(oneLineComposerView.A0B);
                c114775aW2.A0C("composer_tab_selected");
            }
        } else if (oneLineComposerView.A0r == C0RG.A0C) {
            if (oneLineComposerView.A0f != EnumC84483wH.A03) {
                num2 = C0RG.A0N;
            }
            oneLineComposerView.CxV(num2);
            C114775aW c114775aW22 = (C114775aW) oneLineComposerView.A1W.get();
            Preconditions.checkNotNull(oneLineComposerView.A0B);
            c114775aW22.A0C("composer_tab_selected");
        }
        C136646ar c136646ar2 = oneLineComposerView.A0S.A00;
        C136646ar.A0R(c136646ar2, new TextInputTouchedEvent(-1));
        c136646ar2.A0A.A06();
        return false;
    }

    public static boolean A0J(OneLineComposerView oneLineComposerView) {
        List list;
        C866941r c866941r = (C866941r) C1C7.A04(((C19p) oneLineComposerView.A1U.get()).A02(), 82269);
        ThreadKey threadKey = oneLineComposerView.A0m;
        c866941r.A02.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052367209558L) && threadKey != null && (list = (List) c866941r.A03.get(String.valueOf(threadKey.A0w()))) != null && (list.isEmpty() ^ true);
    }

    @Override // p000X.InterfaceC164957n2
    public void AOi() {
        C137916d8 c137916d8A00;
        C137306c4 c137306c4 = this.A0c;
        if (c137306c4 == null || (c137916d8A00 = C137316c5.A00(c137306c4.A04)) == null || !c137916d8A00.A0J) {
            return;
        }
        c137916d8A00.A08(true);
    }

    @Override // p000X.InterfaceC164957n2
    public ImmutableList Ayw() {
        int length;
        C137606cY c137606cY = this.A0l;
        if (c137606cY == null) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        String str = c137606cY.A06.A01().A00;
        Preconditions.checkNotNull(str);
        int i = 0;
        while (true) {
            length = str.length();
            if (i >= length) {
                i = length;
                break;
            }
            if (str.charAt(i) != ' ') {
                break;
            }
            i++;
        }
        for (C200209db c200209db : (C200209db[]) c137606cY.A06.A0A(0, length, C200209db.class)) {
            C866241k c866241k = c137606cY.A06;
            C24750yX.A0G(c200209db, 0);
            Editable text = c866241k.A02.getText();
            C24750yX.A0C(text);
            int spanStart = text.getSpanStart(c200209db);
            String str2 = c200209db.A01;
            int iMax = Math.max(0, spanStart - i);
            Editable text2 = c137606cY.A06.A02.getText();
            C24750yX.A0C(text2);
            builder.add((Object) new ProfileRange(c200209db.A00, str2, iMax, text2.getSpanEnd(c200209db) - spanStart));
        }
        return builder.build();
    }

    @Override // p000X.InterfaceC164957n2
    public void BSG() {
        C43961wV c43961wV = this.A0i.A0B.A00;
        if (c43961wV.A06()) {
            c43961wV.A03();
        }
        C41V c41v = this.A0h;
        if (c41v != null) {
            C43961wV c43961wV2 = c41v.A0B.A00;
            if (c43961wV2.A06()) {
                c43961wV2.A03();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x019a  */
    @Override // p000X.InterfaceC164957n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CxV(Integer num) {
        Integer num2;
        Integer num3 = this.A0r;
        this.A0r = num;
        if (num != num3) {
            A04();
            Integer num4 = this.A12 ? C0RG.A0C : C0RG.A00;
            this.A0X.A06.setVisibility(8);
            C865541d c865541d = this.A0Z;
            ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = this.A0Y;
            c865541d.A07(((composerBarEditorActionBarContainerView.getWidth() - composerBarEditorActionBarContainerView.A02) - composerBarEditorActionBarContainerView.A01) + A01(this));
            switch (this.A0r.intValue()) {
                case 0:
                case 1:
                    this.A0b.A02(num4);
                    C865541d c865541d2 = this.A0Z;
                    Integer num5 = C0RG.A01;
                    c865541d2.A09 = num5;
                    ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView2 = c865541d2.A0N;
                    composerBarEditorActionBarContainerView2.A0E = num5;
                    c865541d2.A0L.setVisibility(8);
                    composerBarEditorActionBarContainerView2.A0B.getLayoutParams().width = composerBarEditorActionBarContainerView2.getMeasuredWidth() - composerBarEditorActionBarContainerView2.A02;
                    composerBarEditorActionBarContainerView2.A0B.requestLayout();
                    C865541d.A03(c865541d2);
                    this.A0Y.A08.setImportantForAccessibility(4);
                    this.A11 = true;
                    this.A07.setVisibility(0);
                    break;
                case 2:
                case 3:
                    C867341v c867341v = this.A0b;
                    Integer num6 = C0RG.A00;
                    c867341v.A02(num6);
                    num2 = C0RG.A0j;
                    if (num3 != num2 && num3 != C0RG.A0u && num3 != C0RG.A15) {
                        if (num3 == C0RG.A0Y || num3 == num6) {
                            C865541d c865541d3 = this.A0Z;
                            c865541d3.A09 = num6;
                            ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView3 = c865541d3.A0N;
                            composerBarEditorActionBarContainerView3.A0E = num6;
                            c865541d3.A0L.setVisibility(0);
                            int width = composerBarEditorActionBarContainerView3.getWidth();
                            composerBarEditorActionBarContainerView3.A08.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                            int measuredWidth = ((width - composerBarEditorActionBarContainerView3.A08.getMeasuredWidth()) - composerBarEditorActionBarContainerView3.A02) - composerBarEditorActionBarContainerView3.A00;
                            if (measuredWidth > 0) {
                                c865541d3.A09 = num6;
                                C865541d.A03(c865541d3);
                                Animator animator = c865541d3.A04;
                                if (animator != null && animator.isStarted()) {
                                    c865541d3.A04.end();
                                    c865541d3.A04 = null;
                                }
                                c865541d3.A04 = C865541d.A00(composerBarEditorActionBarContainerView3.A0B, null, measuredWidth);
                            }
                            c865541d3.A05();
                            this.A1D.setVisibility(8);
                            this.A0R.setVisibility(this.A0w.isEmpty() ? 8 : 0);
                        }
                        this.A0Y.A08.setImportantForAccessibility(0);
                    }
                    if (num3 == num2) {
                        this.A07.setVisibility(0);
                        break;
                    }
                    break;
                case 4:
                    this.A0b.A02(num4);
                    this.A0Z.A04();
                    this.A0Y.A08.setImportantForAccessibility(4);
                    this.A0R.setVisibility(8);
                    if (!this.A0w.isEmpty()) {
                        this.A1D.setVisibility(0);
                    }
                    Future future = this.A0x;
                    if (future != null) {
                        future.cancel(false);
                        this.A0x = null;
                    }
                    if (this.A0r == C0RG.A0Y && this.A0Z.A0P.A09() && this.A0w.isEmpty()) {
                        ScheduledExecutorService scheduledExecutorService = this.A0y;
                        Preconditions.checkNotNull(scheduledExecutorService);
                        this.A0x = scheduledExecutorService.schedule(new Runnable() { // from class: X.4Xd
                            public static final String __redex_internal_original_name = "OneLineComposerView$$ExternalSyntheticLambda11";

                            @Override // java.lang.Runnable
                            public final void run() {
                                OneLineComposerView oneLineComposerView = this.A00;
                                if (oneLineComposerView.A0r == C0RG.A0Y && oneLineComposerView.A0Z.A0P.A09() && oneLineComposerView.A0w.isEmpty()) {
                                    oneLineComposerView.CxV(C0RG.A0C);
                                }
                            }
                        }, A1Y, TimeUnit.MILLISECONDS);
                    }
                    num2 = C0RG.A0j;
                    if (num3 == num2) {
                    }
                    break;
                case 5:
                    this.A0b.A02(C0RG.A01);
                    this.A07.setVisibility(8);
                    break;
                case 6:
                    C867441w c867441w = this.A0X;
                    FbUserSession fbUserSession = this.A0B;
                    Preconditions.checkNotNull(fbUserSession);
                    Context context = getContext();
                    C19p c19p = (C19p) this.A1U.get();
                    C137526cQ c137526cQ = this.A0S;
                    int i = this.A00;
                    c867441w.A04.get();
                    if (C181788h1.A00(fbUserSession)) {
                        C867441w.A00(context, fbUserSession, c19p, c137526cQ, c867441w, i, true);
                    }
                    this.A0b.A04(false);
                    this.A0b.A02(C0RG.A0N);
                    break;
                case 7:
                    C867441w c867441w2 = this.A0X;
                    FbUserSession fbUserSession2 = this.A0B;
                    Preconditions.checkNotNull(fbUserSession2);
                    Context context2 = getContext();
                    ThreadKey threadKey = this.A0m;
                    C19p c19p2 = (C19p) this.A1U.get();
                    C137526cQ c137526cQ2 = this.A0S;
                    int i2 = this.A00;
                    if (threadKey == null || !threadKey.A16()) {
                        C0M4 c0m4 = c867441w2.A04;
                        c0m4.get();
                        if (C181788h1.A00(fbUserSession2)) {
                            c0m4.get();
                            if (C18N.A1X(C1CO.A0B(fbUserSession2, 0), 36321645069747963L)) {
                                C867441w.A00(context2, fbUserSession2, c19p2, c137526cQ2, c867441w2, i2, false);
                            }
                        }
                    }
                    this.A0b.A04(false);
                    this.A0b.A02(C0RG.A0N);
                    break;
                case 8:
                    this.A0Z.A0B = true;
                    DJ6();
                    this.A0b.A02(C0RG.A0Y);
                    this.A0Y.A08.setVisibility(8);
                    this.A0Z.A04();
                    break;
            }
            DJ6();
            C865541d c865541d4 = this.A0Z;
            c865541d4.A0M.setVisibility(8);
            c865541d4.A06();
            this.A0Z.A06();
            this.A0j.A04.setVisibility(this.A0r == C0RG.A0C ? 0 : 8);
            invalidate();
        }
    }

    @Override // p000X.InterfaceC164957n2
    public void Czk(boolean z) {
        this.A1H = z;
        A05();
    }

    @Override // p000X.InterfaceC164957n2
    public void D1G(List list) {
        this.A0w = list;
        if (list.isEmpty()) {
            this.A1D.setVisibility(8);
            this.A0R.setVisibility(8);
            this.A0Z.A06();
            return;
        }
        this.A1F.A11(C27837D8x.A00.A01(list, new C22453Alt(this, 0), new AW8(this, 2)));
        this.A1D.setVisibility(0);
        LithoView lithoView = this.A0R;
        List list2 = this.A0w;
        C28922Dix c28922Dix = new C28922Dix(this, 4);
        C24750yX.A0G(list2, 0);
        C22571Anq c22571AnqA00 = C27837D8x.A00(list2);
        C24157BbG c24157BbG = new C24157BbG();
        c24157BbG.A00 = c22571AnqA00;
        c24157BbG.A01 = c28922Dix;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24157BbG);
        LinearLayout linearLayout = this.A09;
        if (linearLayout != null) {
            linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.4Vl
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    float f;
                    OneLineComposerView oneLineComposerView = this.A00;
                    Set set = OneLineComposerView.A1Z;
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) oneLineComposerView.A0R.getLayoutParams();
                    if (oneLineComposerView.A09.getMeasuredWidth() < oneLineComposerView.A0R.getMeasuredWidth() + oneLineComposerView.A0U.getMeasuredWidth()) {
                        ((ViewGroup.LayoutParams) layoutParams).width = 0;
                        f = 100.0f;
                    } else {
                        ((ViewGroup.LayoutParams) layoutParams).width = -2;
                        f = 0.0f;
                    }
                    layoutParams.weight = f;
                    oneLineComposerView.A0R.setLayoutParams(layoutParams);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005d A[Catch: Exception -> 0x00c4, all -> 0x00c6, TryCatch #1 {Exception -> 0x00c4, blocks: (B:56:0x003f, B:58:0x0051, B:60:0x005d, B:61:0x0066, B:69:0x0098), top: B:93:0x002f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00bd A[Catch: all -> 0x00ef, PHI: r1 r6
      0x00bd: PHI (r1v4 long) = (r1v3 long), (r1v6 long) binds: [B:75:0x00b4, B:77:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r6v5 java.lang.String) = (r6v2 java.lang.String), (r6v8 java.lang.String) binds: [B:75:0x00b4, B:77:0x00bb] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x00ef, blocks: (B:51:0x0029, B:53:0x0031, B:55:0x0037, B:76:0x00b5, B:78:0x00bd, B:82:0x00c7, B:83:0x00ca, B:64:0x0082, B:66:0x008a, B:68:0x0090, B:73:0x00ac, B:56:0x003f, B:58:0x0051, B:60:0x005d, B:61:0x0066, B:80:0x00c5, B:69:0x0098), top: B:94:0x0029, inners: #0 }] */
    @Override // p000X.InterfaceC164957n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D9W() {
        long j;
        boolean zA1W = C18O.A1W(this.A0r, C0RG.A0Y);
        C41V c41v = this.A0i;
        FbUserSession fbUserSession = this.A0B;
        Preconditions.checkNotNull(fbUserSession);
        C41V c41v2 = this.A0i;
        C41Y c41y = c41v2.A0A;
        String str = c41v2.A0C;
        String str2 = c41v2.A06;
        C41X c41x = c41y.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c41x.A03;
        c1ye.A05("messaging.composer.tabbedextensions.ComposerTabbedExtensionSetConfigInterfaceSpec", "getOptionForButtonPress");
        String strA00 = null;
        try {
            try {
                try {
                    if (str.equals("EXPRESSION") && C41X.A00(c41x)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.composer.combinedexpression.buttons.composertabbedextensions.CombinedExpressionTabbedExtensionSetConfig", "getOptionForButtonPress");
                        CombinedExpressionTabbedExtensionSetConfig combinedExpressionTabbedExtensionSetConfig = c41x.A00;
                        strA00 = str2;
                        C24750yX.A0G(str2, 0);
                        C273418w c273418wA02 = AbstractC29061Hl.A02(combinedExpressionTabbedExtensionSetConfig.A00, 69442);
                        if (zA1W) {
                            if (C18N.A1X(C273418w.A09(((C180378dz) C273418w.A0D(combinedExpressionTabbedExtensionSetConfig.A01)).A00), 36314889085920297L)) {
                                strA00 = "STICKERS";
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        } else {
                            if (((A25) C273418w.A0D(c273418wA02)).A01()) {
                                strA00 = AbstractC180398e1.A00(AbstractC180388e0.A00());
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (str.equals("BUSINESS_TOOLS") && C41X.A01(c41x)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.businesstools.composertabbedextensions.BusinessToolsTabbedExtensionSetConfig", "getOptionForButtonPress");
                        strA00 = ((C2AO) C272118f.A01(66068)).A0C() ? "SAVED_REPLIES" : "CATALOG";
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    c1ye.A00();
                    c41v.A04(fbUserSession, String.valueOf(strA00));
                    if (A02(this).booleanValue() || this.A0Z.A0P.A09()) {
                        CxV(C0RG.A0C);
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    @Override // p000X.InterfaceC164957n2
    public void D9j(C180058dK c180058dK) {
        C113475Ty c113475TyA0C;
        double d;
        final C865541d c865541d = this.A0Z;
        if (c865541d.A0B || !((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c865541d.A0J.get())).Ac4(2342157163859878013L)) {
            c865541d.A0N.A09.setVisibility(8);
            return;
        }
        if (c180058dK.equals(c865541d.A06)) {
            return;
        }
        boolean z = c865541d.A06 != null;
        c865541d.A06 = c180058dK;
        if (!z) {
            C865541d.A01(c865541d);
            return;
        }
        final FbUserSession fbUserSession = c865541d.A05;
        C06D.A02(fbUserSession);
        final ComposerActionButton composerActionButton = c865541d.A0N.A09;
        if (c865541d.A00 == 0) {
            c865541d.A00 = composerActionButton.getHeight();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) composerActionButton.getLayoutParams();
            c865541d.A01 = marginLayoutParams != null ? marginLayoutParams.rightMargin : 0;
        }
        C113475Ty c113475Ty = c865541d.A08;
        final int iMax = c113475Ty != null ? (int) Math.max(c113475Ty.A01, c113475Ty.A03) : composerActionButton.getHeight();
        C113475Ty c113475Ty2 = c865541d.A08;
        if (c113475Ty2 != null) {
            c113475Ty2.A01();
        }
        c865541d.A0H.get();
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36319317197143226L) && composerActionButton.getHeight() == 0) {
            c113475TyA0C = AbstractC76803hP.A0C(c865541d);
            c113475TyA0C.A0A(new C91814Qj((ViewGroup.MarginLayoutParams) composerActionButton.getLayoutParams(), composerActionButton, iMax, c865541d.A01));
            c865541d.A08 = c113475TyA0C;
            c113475TyA0C.A06(c865541d.A00);
            d = c865541d.A00;
        } else {
            c113475TyA0C = AbstractC76803hP.A0C(c865541d);
            final ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) composerActionButton.getLayoutParams();
            final int i = marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0;
            c113475TyA0C.A0A(new HU3() { // from class: X.4Qi
                @Override // p000X.HU3, p000X.InterfaceC164477mF
                public void CVX(C113475Ty c113475Ty3) {
                    C180058dK c180058dK2;
                    C865541d c865541d2 = c865541d;
                    if (C18N.A1X(C1CO.A09(c865541d2.A0H), 36319317197143226L) && (c180058dK2 = c865541d2.A06) != null && c180058dK2.A06.equalsIgnoreCase("expression_search")) {
                        return;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = marginLayoutParams2;
                    int i2 = i;
                    marginLayoutParams3.setMargins(i2, i2, i2, i2);
                    C865541d.A01(c865541d2);
                    ComposerActionButton composerActionButton2 = composerActionButton;
                    composerActionButton2.requestLayout();
                    C113475Ty c113475Ty4 = c865541d2.A08;
                    if (c113475Ty4 != null) {
                        c113475Ty4.A01();
                    }
                    C113475Ty c113475TyA0C2 = AbstractC76803hP.A0C(c865541d2);
                    int i3 = iMax;
                    c113475TyA0C2.A0A(new C91814Qj((ViewGroup.MarginLayoutParams) composerActionButton2.getLayoutParams(), composerActionButton2, i3, i2));
                    c865541d2.A08 = c113475TyA0C2;
                    c113475TyA0C2.A06(0.0d);
                    c113475TyA0C2.A07(i3);
                }

                @Override // p000X.HU3, p000X.InterfaceC164477mF
                public void CVa(C113475Ty c113475Ty3) {
                    int i2 = (int) c113475Ty3.A09.A00;
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = marginLayoutParams2;
                    ((ViewGroup.LayoutParams) marginLayoutParams3).height = i2;
                    ((ViewGroup.LayoutParams) marginLayoutParams3).width = i2;
                    int i3 = (iMax - i2) / 2;
                    marginLayoutParams3.setMargins(i3, i3, i3, i3);
                    composerActionButton.requestLayout();
                }
            });
            c865541d.A08 = c113475TyA0C;
            c113475TyA0C.A06(iMax);
            d = 0.0d;
        }
        c113475TyA0C.A07(d);
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0044 A[Catch: all -> 0x018a, TryCatch #0 {all -> 0x018a, blocks: (B:125:0x0008, B:127:0x0012, B:129:0x0016, B:130:0x0018, B:135:0x0024, B:137:0x0028, B:139:0x002c, B:141:0x003f, B:147:0x004c, B:149:0x0050, B:150:0x0052, B:155:0x005d, B:160:0x0068, B:162:0x006e, B:164:0x0076, B:166:0x007a, B:168:0x007e, B:170:0x0090, B:172:0x0094, B:175:0x009d, B:177:0x00a1, B:179:0x00ab, B:180:0x00ad, B:184:0x00c0, B:197:0x00e0, B:198:0x00e2, B:201:0x00f0, B:204:0x0100, B:207:0x0110, B:210:0x011f, B:212:0x0126, B:214:0x012a, B:221:0x0148, B:218:0x013a, B:220:0x0142, B:231:0x0168, B:233:0x0170, B:235:0x017a, B:236:0x017c, B:237:0x0180, B:223:0x0150, B:226:0x0156, B:228:0x0160, B:230:0x0164, B:217:0x0137, B:216:0x0134, B:193:0x00d5, B:195:0x00da, B:187:0x00c7, B:188:0x00ce, B:144:0x0044, B:196:0x00dd), top: B:243:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0050 A[Catch: all -> 0x018a, TryCatch #0 {all -> 0x018a, blocks: (B:125:0x0008, B:127:0x0012, B:129:0x0016, B:130:0x0018, B:135:0x0024, B:137:0x0028, B:139:0x002c, B:141:0x003f, B:147:0x004c, B:149:0x0050, B:150:0x0052, B:155:0x005d, B:160:0x0068, B:162:0x006e, B:164:0x0076, B:166:0x007a, B:168:0x007e, B:170:0x0090, B:172:0x0094, B:175:0x009d, B:177:0x00a1, B:179:0x00ab, B:180:0x00ad, B:184:0x00c0, B:197:0x00e0, B:198:0x00e2, B:201:0x00f0, B:204:0x0100, B:207:0x0110, B:210:0x011f, B:212:0x0126, B:214:0x012a, B:221:0x0148, B:218:0x013a, B:220:0x0142, B:231:0x0168, B:233:0x0170, B:235:0x017a, B:236:0x017c, B:237:0x0180, B:223:0x0150, B:226:0x0156, B:228:0x0160, B:230:0x0164, B:217:0x0137, B:216:0x0134, B:193:0x00d5, B:195:0x00da, B:187:0x00c7, B:188:0x00ce, B:144:0x0044, B:196:0x00dd), top: B:243:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00a1 A[Catch: all -> 0x018a, TryCatch #0 {all -> 0x018a, blocks: (B:125:0x0008, B:127:0x0012, B:129:0x0016, B:130:0x0018, B:135:0x0024, B:137:0x0028, B:139:0x002c, B:141:0x003f, B:147:0x004c, B:149:0x0050, B:150:0x0052, B:155:0x005d, B:160:0x0068, B:162:0x006e, B:164:0x0076, B:166:0x007a, B:168:0x007e, B:170:0x0090, B:172:0x0094, B:175:0x009d, B:177:0x00a1, B:179:0x00ab, B:180:0x00ad, B:184:0x00c0, B:197:0x00e0, B:198:0x00e2, B:201:0x00f0, B:204:0x0100, B:207:0x0110, B:210:0x011f, B:212:0x0126, B:214:0x012a, B:221:0x0148, B:218:0x013a, B:220:0x0142, B:231:0x0168, B:233:0x0170, B:235:0x017a, B:236:0x017c, B:237:0x0180, B:223:0x0150, B:226:0x0156, B:228:0x0160, B:230:0x0164, B:217:0x0137, B:216:0x0134, B:193:0x00d5, B:195:0x00da, B:187:0x00c7, B:188:0x00ce, B:144:0x0044, B:196:0x00dd), top: B:243:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00dd A[Catch: all -> 0x018a, TryCatch #0 {all -> 0x018a, blocks: (B:125:0x0008, B:127:0x0012, B:129:0x0016, B:130:0x0018, B:135:0x0024, B:137:0x0028, B:139:0x002c, B:141:0x003f, B:147:0x004c, B:149:0x0050, B:150:0x0052, B:155:0x005d, B:160:0x0068, B:162:0x006e, B:164:0x0076, B:166:0x007a, B:168:0x007e, B:170:0x0090, B:172:0x0094, B:175:0x009d, B:177:0x00a1, B:179:0x00ab, B:180:0x00ad, B:184:0x00c0, B:197:0x00e0, B:198:0x00e2, B:201:0x00f0, B:204:0x0100, B:207:0x0110, B:210:0x011f, B:212:0x0126, B:214:0x012a, B:221:0x0148, B:218:0x013a, B:220:0x0142, B:231:0x0168, B:233:0x0170, B:235:0x017a, B:236:0x017c, B:237:0x0180, B:223:0x0150, B:226:0x0156, B:228:0x0160, B:230:0x0164, B:217:0x0137, B:216:0x0134, B:193:0x00d5, B:195:0x00da, B:187:0x00c7, B:188:0x00ce, B:144:0x0044, B:196:0x00dd), top: B:243:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0142 A[Catch: all -> 0x018a, TryCatch #0 {all -> 0x018a, blocks: (B:125:0x0008, B:127:0x0012, B:129:0x0016, B:130:0x0018, B:135:0x0024, B:137:0x0028, B:139:0x002c, B:141:0x003f, B:147:0x004c, B:149:0x0050, B:150:0x0052, B:155:0x005d, B:160:0x0068, B:162:0x006e, B:164:0x0076, B:166:0x007a, B:168:0x007e, B:170:0x0090, B:172:0x0094, B:175:0x009d, B:177:0x00a1, B:179:0x00ab, B:180:0x00ad, B:184:0x00c0, B:197:0x00e0, B:198:0x00e2, B:201:0x00f0, B:204:0x0100, B:207:0x0110, B:210:0x011f, B:212:0x0126, B:214:0x012a, B:221:0x0148, B:218:0x013a, B:220:0x0142, B:231:0x0168, B:233:0x0170, B:235:0x017a, B:236:0x017c, B:237:0x0180, B:223:0x0150, B:226:0x0156, B:228:0x0160, B:230:0x0164, B:217:0x0137, B:216:0x0134, B:193:0x00d5, B:195:0x00da, B:187:0x00c7, B:188:0x00ce, B:144:0x0044, B:196:0x00dd), top: B:243:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0168 A[Catch: all -> 0x018a, TryCatch #0 {all -> 0x018a, blocks: (B:125:0x0008, B:127:0x0012, B:129:0x0016, B:130:0x0018, B:135:0x0024, B:137:0x0028, B:139:0x002c, B:141:0x003f, B:147:0x004c, B:149:0x0050, B:150:0x0052, B:155:0x005d, B:160:0x0068, B:162:0x006e, B:164:0x0076, B:166:0x007a, B:168:0x007e, B:170:0x0090, B:172:0x0094, B:175:0x009d, B:177:0x00a1, B:179:0x00ab, B:180:0x00ad, B:184:0x00c0, B:197:0x00e0, B:198:0x00e2, B:201:0x00f0, B:204:0x0100, B:207:0x0110, B:210:0x011f, B:212:0x0126, B:214:0x012a, B:221:0x0148, B:218:0x013a, B:220:0x0142, B:231:0x0168, B:233:0x0170, B:235:0x017a, B:236:0x017c, B:237:0x0180, B:223:0x0150, B:226:0x0156, B:228:0x0160, B:230:0x0164, B:217:0x0137, B:216:0x0134, B:193:0x00d5, B:195:0x00da, B:187:0x00c7, B:188:0x00ce, B:144:0x0044, B:196:0x00dd), top: B:243:0x0008 }] */
    @Override // p000X.InterfaceC164957n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJ6() {
        Integer num;
        ComposerActionButton composerActionButton;
        boolean z;
        Integer num2;
        Integer num3;
        C0M4 c0m4;
        C180208df c180208df;
        C02M.A05("OneLineComposerView.updateSendActionButton", 1257726781);
        try {
            if (this.A0Z.A0P.A08()) {
                C180208df c180208df2 = this.A0g;
                Capabilities capabilities = c180208df2 != null ? c180208df2.A04 : null;
                boolean z2 = true;
                boolean z3 = this.A0r == C0RG.A15;
                if (this.A0B != null) {
                    c0m4 = this.A0M;
                    if (c0m4 != null) {
                        C136916bJ c136916bJ = (C136916bJ) c0m4.get();
                        FbUserSession fbUserSession = this.A0B;
                        ThreadKey threadKey = this.A0m;
                        A0H(threadKey);
                        if (!c136916bJ.A04(fbUserSession, threadKey) || this.A11) {
                        }
                        C180208df c180208df3 = this.A0g;
                        if (C2TH.A07(c180208df3 == null ? c180208df3.A02 : null)) {
                            if (this.A0r != C0RG.A0u) {
                                c0m4 = this.A0N;
                                if (c0m4 != null) {
                                }
                            }
                            if (!z3) {
                            }
                        }
                    }
                    Preconditions.checkNotNull(c0m4);
                    throw C0RU.createAndThrow();
                }
                boolean z4 = A0J(this);
                C180208df c180208df32 = this.A0g;
                boolean z5 = C2TH.A07(c180208df32 == null ? c180208df32.A02 : null) || (capabilities != null && capabilities.A00(7));
                if (this.A0r != C0RG.A0u && this.A0w.isEmpty() && !this.A13 && ((this.A0B == null || ((C34331dm) this.A1I.get()).A03(this.A0B, 72)) && ((c180208df = this.A0g) == null || !c180208df.A01.A15()))) {
                    c0m4 = this.A0N;
                    if (c0m4 != null) {
                        AnonymousClass402 anonymousClass402 = (AnonymousClass402) c0m4.get();
                        if ((!anonymousClass402.A01(this.A0g != null ? r0.A02 : null).contains(EnumC84593wU.A0C)) && z5 && this.A0r != C0RG.A1G) {
                            z2 = false;
                        }
                    }
                    Preconditions.checkNotNull(c0m4);
                    throw C0RU.createAndThrow();
                }
                if (!z3) {
                    num = C0RG.A0N;
                } else if (z4) {
                    num = C0RG.A00;
                } else if (!z2) {
                    num = C0RG.A01;
                }
            } else {
                num = C0RG.A0C;
            }
            ComposerActionButton composerActionButton2 = this.A0W;
            Integer num4 = C0RG.A0C;
            composerActionButton2.setVisibility(num.equals(num4) ? 0 : 8);
            ComposerActionButton composerActionButton3 = this.A0T;
            Integer num5 = C0RG.A00;
            composerActionButton3.setVisibility(num.equals(num5) ? 0 : 8);
            ComposerActionButton composerActionButton4 = this.A0V;
            Integer num6 = C0RG.A01;
            composerActionButton4.setVisibility(num.equals(num6) ? 0 : 8);
            this.A08.setVisibility(num.equals(C0RG.A0N) ? 8 : 0);
            Integer num7 = this.A0r;
            if (num7 != num6 && (num7 != (num2 = C0RG.A1G) || !this.A0Z.A0P.A09())) {
                if (!this.A0W.isEnabled() && ((num3 = this.A0r) == num5 || ((num3 == num2 && !this.A0Z.A0P.A09()) || this.A0r == num4))) {
                    composerActionButton = this.A0W;
                    z = true;
                }
                if (this.A0W.isEnabled()) {
                    int i = this.A01;
                    A0F(this, i, i);
                } else if (this.A0W.getVisibility() == 0) {
                    A0F(this, this.A00, !this.A0w.isEmpty() ? this.A00 : this.A01);
                }
                C02M.A00(1949315535);
            }
            composerActionButton = this.A0W;
            z = false;
            composerActionButton.setEnabled(z);
            if (this.A0W.isEnabled()) {
            }
            C02M.A00(1949315535);
        } catch (Throwable th) {
            C02M.A00(745408151);
            throw th;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C84573wQ;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C84573wQ c84573wQ = new C84573wQ(-1, -2);
        c84573wQ.A00 = 1;
        return c84573wQ;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return generateDefaultLayoutParams();
        }
        Context context = getContext();
        C24750yX.A0C(context);
        C84573wQ c84573wQ = new C84573wQ(context, attributeSet);
        c84573wQ.A00 = 1;
        int[] iArr = AbstractC43441vY.A1y;
        C24750yX.A0D(iArr);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        c84573wQ.A00 = typedArrayObtainStyledAttributes.getInt(0, 1);
        typedArrayObtainStyledAttributes.recycle();
        return c84573wQ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams == null) {
                    C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.messaging.composer.layout.PrioritizedVerticalLayout.LayoutParams");
                    throw C0RU.createAndThrow();
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int i6 = marginLayoutParams.leftMargin + paddingLeft;
                int i7 = marginLayoutParams.topMargin + paddingTop;
                int measuredHeight = childAt.getMeasuredHeight();
                childAt.layout(i6, i7, childAt.getMeasuredWidth() + i6, i7 + measuredHeight);
                paddingTop += measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x006a, code lost:
    
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x006e, code lost:
    
        if (r4 < Integer.MAX_VALUE) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0070, code lost:
    
        r5 = 0;
        setMeasuredDimension(android.view.View.resolveSizeAndState(java.lang.Math.max((r3 + getPaddingLeft()) + getPaddingRight(), getSuggestedMinimumWidth()), r17, r2), android.view.View.resolveSizeAndState(java.lang.Math.max((r15 + getPaddingTop()) + getPaddingBottom(), getSuggestedMinimumHeight()), r18, 0));
        r0 = r16.A0E;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x00a2, code lost:
    
        if (r0 == null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x00a4, code lost:
    
        r3 = r0.A04;
        r4 = 0;
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x00aa, code lost:
    
        if (r16.A0t == null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x00ac, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x00af, code lost:
    
        if (r16.A15 != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x00b1, code lost:
    
        if (r2 != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x00b3, code lost:
    
        if (r3 != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x00b7, code lost:
    
        if (r16.A1A != false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x00bb, code lost:
    
        if (r16.A19 == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x00bd, code lost:
    
        r9 = r16.A0S.A00;
        r0 = r9.A04;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x00c3, code lost:
    
        if (r0 == 0) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x00c5, code lost:
    
        r0.get();
        r0 = r9.A0I;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x00ca, code lost:
    
        if (r0 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x00cc, code lost:
    
        r1 = r0.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x00ce, code lost:
    
        p000X.C95N.A00(p000X.C72M.A07, r1);
        p000X.C136646ar.A0I(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x00e9, code lost:
    
        if (((com.facebook.mobileconfig.factory.MobileConfigUnsafeContext) ((p000X.InterfaceC88924Cq) r9.A1G.get())).Ac4(36321816867850413L) == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x00eb, code lost:
    
        r0 = r9.A02;
        com.google.common.base.Preconditions.checkNotNull(r0);
        p000X.C136646ar.A0R(r9, new com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput(false, r0.A00));
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x00fa, code lost:
    
        r8 = (p000X.C137416cF) r9.A14.get();
        r7 = r9.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0104, code lost:
    
        if (r7 == null) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0106, code lost:
    
        r0 = r9.A06;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0108, code lost:
    
        if (r0 == 0) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x010a, code lost:
    
        r6 = (p000X.C96Q) r0.get();
        r1 = r9.A0P;
        r0 = r9.A0I;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0114, code lost:
    
        if (r0 == null) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0116, code lost:
    
        r0 = r0.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0118, code lost:
    
        r8.A03(r7, r1, r0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x011b, code lost:
    
        r0 = r16.A0H;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x011d, code lost:
    
        if (r0 == 0) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x011f, code lost:
    
        r0.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0126, code lost:
    
        if (p000X.C137896d5.A00() != false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0128, code lost:
    
        A0B(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x012b, code lost:
    
        r6 = r16.A05;
        r1 = r16.A0l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x012f, code lost:
    
        if (r1 == null) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0137, code lost:
    
        if (r1.A0K.A06() == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0139, code lost:
    
        r5 = r1.A0K.A01().getMeasuredHeight();
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0143, code lost:
    
        r0 = r16.A0e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0145, code lost:
    
        if (r0 == null) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0147, code lost:
    
        r1 = r0.A0B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x014d, code lost:
    
        if (r1.A06() == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x014f, code lost:
    
        r4 = r1.A01().getHeight();
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0157, code lost:
    
        r16.A0l.A00 = (android.view.View.MeasureSpec.getSize(r18) + r4) - (getMeasuredHeight() - r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0166, code lost:
    
        r16.A05 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0168, code lost:
    
        if (r6 == r5) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x016a, code lost:
    
        r0 = r16.A0S.A00.A0G;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0170, code lost:
    
        if (r0 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0172, code lost:
    
        r0.CIx();
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0175, code lost:
    
        r0 = r16.A1A;
        r16.A1A = r3;
        r16.A19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x017b, code lost:
    
        if (r0 != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x017d, code lost:
    
        if (r3 == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x017f, code lost:
    
        r3 = r16.A0S.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0196, code lost:
    
        if (((com.facebook.mobileconfig.factory.MobileConfigUnsafeContext) ((p000X.InterfaceC88924Cq) r3.A1G.get())).Ac4(36321816867850413L) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0198, code lost:
    
        r0 = r3.A02;
        com.google.common.base.Preconditions.checkNotNull(r0);
        p000X.C136646ar.A0R(r3, new com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput(true, r0.A00));
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x01a8, code lost:
    
        r1 = (p000X.C137416cF) r3.A14.get();
        r0 = r3.A06;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x01b2, code lost:
    
        if (r0 == 0) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x01b4, code lost:
    
        r1.A05((p000X.C96Q) r0.get());
        r3 = ((p000X.C138636eT) r16.A1L.get()).A01.A00;
        ((com.facebook.quicklog.QuickPerformanceLogger) r3.get()).markerEnd(5505234, 2);
        ((com.facebook.quicklog.QuickPerformanceLogger) r3.get()).markerEnd(5509037, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x01e2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x01e3, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01e6, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x01e9, code lost:
    
        r1 = r16.A0r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x01ed, code lost:
    
        if (r1 == p000X.C0RG.A0j) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x01f1, code lost:
    
        if (r1 == p000X.C0RG.A00) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x01f5, code lost:
    
        if (r1 == p000X.C0RG.A0u) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x01f9, code lost:
    
        if (r1 == p000X.C0RG.A15) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x01fd, code lost:
    
        if (r1 == p000X.C0RG.A1G) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x01ff, code lost:
    
        CxV(p000X.C0RG.A0C);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0206, code lost:
    
        com.google.common.base.Preconditions.checkNotNull(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x020b, code lost:
    
        com.google.common.base.Preconditions.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:?, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0M4] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0M4] */
    /* JADX WARN: Type inference failed for: r0v53, types: [X.0M4] */
    /* JADX WARN: Type inference failed for: r0v60, types: [X.0M4] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int iMax = 0;
        int measuredHeight = 0;
        int iCombineMeasuredStates = 0;
        int i3 = Integer.MIN_VALUE;
        loop0: while (true) {
            int childCount = getChildCount();
            int iMin = Integer.MAX_VALUE;
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams == null) {
                        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.messaging.composer.layout.PrioritizedVerticalLayout.LayoutParams");
                        break loop0;
                    }
                    C84573wQ c84573wQ = (C84573wQ) layoutParams;
                    if (c84573wQ.A00 == i3) {
                        measureChildWithMargins(childAt, i, 0, i2, measuredHeight);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                        iMax = Math.max(iMax, childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c84573wQ).leftMargin + ((ViewGroup.MarginLayoutParams) c84573wQ).rightMargin);
                        measuredHeight += childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c84573wQ).topMargin + ((ViewGroup.MarginLayoutParams) c84573wQ).bottomMargin;
                    } else if (c84573wQ.A00 > i3) {
                        iMin = Math.min(iMin, c84573wQ.A00);
                    }
                }
                i4++;
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneLineComposerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A1L = C271818c.A00(67876);
        this.A1O = C271818c.A00(66068);
        this.A1V = C271818c.A00(99827);
        this.A1N = C271818c.A00(68692);
        this.A1I = C271818c.A00(67365);
        this.A1S = new C271918d(getContext(), 82658);
        this.A1J = C271818c.A00(67762);
        this.A1T = C271918d.A00(67873);
        this.A1U = C271818c.A00(66011);
        this.A1K = C271818c.A00(69541);
        this.A0z = false;
        this.A10 = true;
        this.A1W = C271818c.A00(68226);
        this.A1M = C271818c.A00(16691);
        this.A1X = (C84473wG) C272118f.A01(67790);
        this.A0u = "text";
        this.A0f = EnumC84483wH.A04;
        this.A15 = true;
        this.A04 = 0;
        this.A12 = true;
        this.A13 = false;
        this.A0w = AnonymousClass001.A0t();
        this.A1B = false;
        this.A0p = null;
        this.A16 = false;
        this.A1R = new C84503wJ(new C84493wI(this));
        this.A1P = new L0J() { // from class: X.3wK
            public static final String __redex_internal_original_name = "OneLineComposerView$2";

            public C84513wK() {
            }

            @Override // p000X.L0J
            public void Bt5() {
            }

            @Override // p000X.L0J
            public void BxF(Object obj) throws Resources.NotFoundException {
                OneLineComposerView oneLineComposerView = this.A00;
                Set set = OneLineComposerView.A1Z;
                C40691qE c40691qE = (C40691qE) oneLineComposerView.A1M.get();
                Preconditions.checkNotNull(oneLineComposerView.A0B);
                c40691qE.A01("upload_audio_interstitial");
                boolean z = oneLineComposerView.A0z;
                final C137306c4 c137306c4 = oneLineComposerView.A0c;
                if (!z) {
                    if (c137306c4 != null) {
                        Integer num = oneLineComposerView.A0q;
                        if (C137306c4.A00(c137306c4)) {
                            if (C137306c4.A01(c137306c4, new Runnable() { // from class: X.4Xb
                                public static final String __redex_internal_original_name = "MediaClipsComposerButtonsController$$ExternalSyntheticLambda1";

                                @Override // java.lang.Runnable
                                public final void run() throws Resources.NotFoundException {
                                    C137316c5.A01(c137306c4.A04, null, true);
                                }
                            }, C137306c4.A06)) {
                                return;
                            }
                            C137316c5.A01(c137306c4.A04, num, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (c137306c4 != null) {
                    C137316c5 c137316c5 = c137306c4.A04;
                    C137916d8 c137916d8A00 = C137316c5.A00(c137316c5);
                    if (c137916d8A00 == null || !c137916d8A00.A0J) {
                        if (C137306c4.A01(c137306c4, new Runnable() { // from class: X.4Xc
                            public static final String __redex_internal_original_name = "MediaClipsComposerButtonsController$$ExternalSyntheticLambda2";

                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                C137316c5.A01(c137306c4.A04, null, true);
                            }
                        }, C137306c4.A06)) {
                            return;
                        }
                        C137316c5.A01(c137316c5, null, false);
                    }
                }
            }
        };
        this.A1Q = new C84523wL(this);
        A03();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            C84573wQ c84573wQ = new C84573wQ(layoutParams);
            c84573wQ.A00 = 1;
            return c84573wQ;
        }
        return generateDefaultLayoutParams();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneLineComposerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
        this.A1L = new C271818c(67876);
        this.A1O = new C271818c(66068);
        this.A1V = new C271818c(99827);
        this.A1N = new C271818c(68692);
        this.A1I = new C271818c(67365);
        this.A1S = new C271918d(getContext(), 82658);
        this.A1J = new C271818c(67762);
        this.A1T = new C271918d(67873);
        this.A1U = new C271818c(66011);
        this.A1K = new C271818c(69541);
        this.A0z = false;
        this.A10 = true;
        this.A1W = new C271818c(68226);
        this.A1M = new C271818c(16691);
        this.A1X = (C84473wG) C272118f.A01(67790);
        this.A0u = "text";
        this.A0f = EnumC84483wH.A04;
        this.A15 = true;
        this.A04 = 0;
        this.A12 = true;
        this.A13 = false;
        this.A0w = new ArrayList();
        this.A1B = false;
        this.A0p = null;
        this.A16 = false;
        this.A1R = new C84503wJ(new C84493wI(this));
        this.A1P = new L0J() { // from class: X.3wK
            public static final String __redex_internal_original_name = "OneLineComposerView$2";

            public C84513wK() {
            }

            @Override // p000X.L0J
            public void Bt5() {
            }

            @Override // p000X.L0J
            public void BxF(Object obj) throws Resources.NotFoundException {
                OneLineComposerView oneLineComposerView = this.A00;
                Set set = OneLineComposerView.A1Z;
                C40691qE c40691qE = (C40691qE) oneLineComposerView.A1M.get();
                Preconditions.checkNotNull(oneLineComposerView.A0B);
                c40691qE.A01("upload_audio_interstitial");
                boolean z = oneLineComposerView.A0z;
                final C137306c4 c137306c4 = oneLineComposerView.A0c;
                if (!z) {
                    if (c137306c4 != null) {
                        Integer num = oneLineComposerView.A0q;
                        if (C137306c4.A00(c137306c4)) {
                            if (C137306c4.A01(c137306c4, new Runnable() { // from class: X.4Xb
                                public static final String __redex_internal_original_name = "MediaClipsComposerButtonsController$$ExternalSyntheticLambda1";

                                @Override // java.lang.Runnable
                                public final void run() throws Resources.NotFoundException {
                                    C137316c5.A01(c137306c4.A04, null, true);
                                }
                            }, C137306c4.A06)) {
                                return;
                            }
                            C137316c5.A01(c137306c4.A04, num, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (c137306c4 != null) {
                    C137316c5 c137316c5 = c137306c4.A04;
                    C137916d8 c137916d8A00 = C137316c5.A00(c137316c5);
                    if (c137916d8A00 == null || !c137916d8A00.A0J) {
                        if (C137306c4.A01(c137306c4, new Runnable() { // from class: X.4Xc
                            public static final String __redex_internal_original_name = "MediaClipsComposerButtonsController$$ExternalSyntheticLambda2";

                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                C137316c5.A01(c137306c4.A04, null, true);
                            }
                        }, C137306c4.A06)) {
                            return;
                        }
                        C137316c5.A01(c137316c5, null, false);
                    }
                }
            }
        };
        this.A1Q = new C84523wL(this);
        A03();
    }
}
