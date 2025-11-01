package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.ComposerActionBar;
import com.facebook.messaging.composer.ComposerActionButton;
import com.facebook.messaging.composer.ComposerBarEditorActionBarContainerView;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.widget.text.BetterEditTextView;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.41d */
/* loaded from: classes3.dex */
public final class C865541d {
    public static final C865641e A0W = C865641e.A02(16.0d, 8.0d);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Animator A04;
    public FbUserSession A05;
    public C180058dK A06;
    public ThreadKey A07;
    public C113475Ty A08;
    public Integer A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public TextUtils.TruncateAt A0D;
    public InterfaceC187048r6 A0E;
    public final Context A0F;
    public final C84553wO A0G;
    public final C0M4 A0H;
    public final C0M4 A0J;
    public final ComposerActionBar A0L;
    public final ComposerActionButton A0M;
    public final ComposerBarEditorActionBarContainerView A0N;
    public final C865441c A0O;
    public final C866241k A0P;
    public final BetterEditTextView A0Q;
    public final C0M4 A0R;
    public final C0M4 A0S;
    public final LithoView A0U;
    public final C865841g A0V;
    public final C0M4 A0T = new C271818c(65727);
    public final C0M4 A0I = new C271818c(16710);
    public final C0M4 A0K = new C271918d(49282);

    public C865541d(Context context, ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView, C865441c c865441c) {
        C271918d c271918d = new C271918d(32913);
        this.A0J = C273518x.A00(131091);
        this.A0S = new C271918d(67370);
        this.A0H = new C271818c(68692);
        this.A0R = new C271918d(67371);
        C271918d c271918d2 = new C271918d(66821);
        this.A09 = C0RG.A00;
        final int i = 0;
        this.A0B = false;
        this.A00 = 0;
        this.A0D = null;
        this.A05 = null;
        this.A0V = (C865841g) AbstractC272018e.A05(66820);
        this.A0G = (C84553wO) C28231Dh.A01(context, 67679);
        this.A0F = context;
        this.A0N = composerBarEditorActionBarContainerView;
        this.A0O = c865441c;
        this.A0L = composerBarEditorActionBarContainerView.A08;
        ComposerActionButton composerActionButton = composerBarEditorActionBarContainerView.A0A;
        this.A0M = composerActionButton;
        BetterEditTextView betterEditTextView = composerBarEditorActionBarContainerView.A0D;
        this.A0Q = betterEditTextView;
        this.A0U = composerBarEditorActionBarContainerView.A07;
        View.OnTouchListener onTouchListener = new View.OnTouchListener(this, i) { // from class: X.4Mn

            /* renamed from: $t */
            public final int f356$t;
            public final Object A00;

            {
                this.f356$t = i;
                if (i != 0) {
                    this.A00 = this;
                } else {
                    this.A00 = this;
                }
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return OneLineComposerView.A0I(motionEvent, view, ((C865541d) this.A00).A0O.A00, this.f356$t != 0 ? C0RG.A0C : C0RG.A0N);
            }
        };
        this.A0P = new C866241k((ActionMode.Callback) c271918d2.get(), new View.OnClickListener() { // from class: X.41h
            public /* synthetic */ ViewOnClickListenerC865941h() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OneLineComposerView.A08(view, this.A00.A0O.A00, C0RG.A0N);
            }
        }, new View.OnFocusChangeListener() { // from class: X.41i
            public /* synthetic */ ViewOnFocusChangeListenerC866041i() {
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                C865541d c865541d = this.A00;
                if (z) {
                    OneLineComposerView oneLineComposerView = c865541d.A0O.A00;
                    Set set = OneLineComposerView.A1Z;
                    oneLineComposerView.A0S.A01();
                    OneLineComposerView.A0G(oneLineComposerView, "text");
                }
            }
        }, AbstractC31971Xk.A00(context) ? new View.OnLongClickListener() { // from class: X.K0L
            /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
            @Override // android.view.View.OnLongClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onLongClick(View view) {
                ClipboardManager clipboardManager;
                String str;
                C865541d c865541d = this.A00;
                Context context2 = c865541d.A0F;
                BetterEditTextView betterEditTextView2 = c865541d.A0Q;
                C18P.A1I(context2, betterEditTextView2);
                C38995IeE c38995IeE = new C38995IeE(context2, betterEditTextView2);
                c38995IeE.A00 = (ClipboardManager) C28231Dh.A01(context2, 132499);
                c38995IeE.A01 = (JMV) AbstractC272018e.A05(115409);
                c38995IeE.A02 = betterEditTextView2;
                C37365Hoo c37365HooA02 = c38995IeE.A02();
                K2O k2o = c38995IeE.A04;
                c37365HooA02.inflate(R.menu._name_removed__res_0x7f0f0004, k2o);
                BetterEditTextView betterEditTextView3 = c38995IeE.A02;
                if (betterEditTextView3 == null) {
                    str = "editText";
                } else {
                    Editable text = betterEditTextView3.getText();
                    C24750yX.A0C(text);
                    if (text.length() == 0) {
                        C24750yX.A0C(k2o);
                        k2o.removeItem(R.id._name_removed__res_0x7f0b11df);
                        k2o.removeItem(R.id._name_removed__res_0x7f0b11e0);
                        k2o.removeItem(R.id._name_removed__res_0x7f0b11e3);
                        JMV jmv = c38995IeE.A01;
                        if (jmv != null) {
                            C273418w.A0G(((C6TI) C273418w.A0D(jmv.A00)).A00);
                            clipboardManager = c38995IeE.A00;
                            if (clipboardManager != null) {
                                str = "clipboardManager";
                            } else {
                                CharSequence text2 = clipboardManager.getText();
                                if (text2 == null || text2.length() == 0) {
                                    k2o.removeItem(R.id._name_removed__res_0x7f0b11e2);
                                }
                                JMV jmv2 = c38995IeE.A01;
                                if (jmv2 != null) {
                                    C24750yX.A0C(k2o);
                                    C273418w.A0G(((C6TI) C273418w.A0D(jmv2.A00)).A00);
                                    ((JY9) c38995IeE).A01 = new K29(c38995IeE, 0);
                                    c38995IeE.A01();
                                    return true;
                                }
                            }
                        }
                        str = "richTextActionMenuHandler";
                    } else {
                        clipboardManager = c38995IeE.A00;
                        if (clipboardManager != null) {
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        } : null, onTouchListener, betterEditTextView);
        composerActionButton.setOnClickListener(new View.OnClickListener() { // from class: X.4Mz
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iA05 = C0DX.A05(-1929749062);
                OneLineComposerView.A08(view, this.A00.A0O.A00, C0RG.A0C);
                C0DX.A0B(-312156045, iA05);
            }
        });
        final int i2 = 1;
        composerActionButton.setOnTouchListener(new View.OnTouchListener(this, i2) { // from class: X.4Mn

            /* renamed from: $t */
            public final int f356$t;
            public final Object A00;

            {
                this.f356$t = i2;
                if (i2 != 0) {
                    this.A00 = this;
                } else {
                    this.A00 = this;
                }
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return OneLineComposerView.A0I(motionEvent, view, ((C865541d) this.A00).A0O.A00, this.f356$t != 0 ? C0RG.A0C : C0RG.A0N);
            }
        });
        A02(this);
        A08((InterfaceC187048r6) c271918d.get());
        composerBarEditorActionBarContainerView.A0E = this.A09;
        A01(this);
        ActionModeCallbackC866141j actionModeCallbackC866141j = (ActionModeCallbackC866141j) c271918d2.get();
        C0M4 c0m4 = this.A0J;
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36322976509021771L)) {
            final Context context2 = this.A0F;
            final C28922Dix c28922Dix = new C28922Dix(this, 0);
            BetterEditTextView betterEditTextView2 = this.A0Q;
            betterEditTextView2.getClass();
            final C28922Dix c28922Dix2 = new C28922Dix(betterEditTextView2, 1);
            final C28922Dix c28922Dix3 = new C28922Dix(betterEditTextView2, 2);
            final AW8 aw8 = new AW8(this, 1);
            final ThreadKey threadKey = this.A07;
            final FbUserSession fbUserSession = this.A05;
            actionModeCallbackC866141j.A00.add(new C4ZO(context2, fbUserSession, threadKey, c28922Dix, c28922Dix2, c28922Dix3, aw8) { // from class: X.6SP
                public final C273418w A00;
                public final C273418w A01;
                public final Context A02;
                public final FbUserSession A03;
                public final ThreadKey A04;
                public final C6SQ A05;
                public final String A06;
                public final Function0 A07;
                public final Function0 A08;
                public final Function0 A09;
                public final Function1 A0A;

                {
                    C24750yX.A0G(context2, 1);
                    this.A02 = context2;
                    this.A09 = c28922Dix;
                    this.A08 = c28922Dix2;
                    this.A07 = c28922Dix3;
                    this.A0A = aw8;
                    this.A04 = threadKey;
                    this.A03 = fbUserSession;
                    this.A00 = C273318u.A01(context2, 65552);
                    this.A01 = C273318u.A00(83266);
                    String string = context2.getString(2132035570);
                    C24750yX.A0C(string);
                    this.A06 = string;
                    this.A05 = (C6SQ) C272118f.A01(68533);
                }

                @Override // p000X.C4ZO
                public boolean BnX(MenuItem menuItem) {
                    FbUserSession fbUserSession2 = C19p.A07;
                    FbUserSession fbUserSessionA04 = C273418w.A04(this.A00);
                    if (menuItem.getItemId() != 1) {
                        return false;
                    }
                    String strA05 = C24750yX.A05((String) this.A09.invoke(), AnonymousClass001.A01(this.A08.invoke()), AnonymousClass001.A01(this.A07.invoke()));
                    ((AnonymousClass804) C273418w.A0D(this.A01)).A06(this.A02, fbUserSessionA04, this.A04, C70z.A0B, this.A05.A00.toString(), true);
                    this.A0A.invoke(strA05);
                    return true;
                }

                @Override // p000X.C4ZO
                public void ByZ(Menu menu) {
                    menu.add(0, 1, 1, this.A06);
                    FbUserSession fbUserSession2 = C19p.A07;
                    FbUserSession fbUserSessionA04 = C273418w.A04(this.A00);
                    ((AnonymousClass804) C273418w.A0D(this.A01)).A06(this.A02, fbUserSessionA04, this.A04, C70z.A0B, this.A05.A00.toString(), false);
                }

                @Override // p000X.C4ZO
                public boolean CLi(Menu menu) {
                    return false;
                }
            });
        }
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36322589961899148L)) {
            Context context3 = this.A0F;
            BetterEditTextView betterEditTextView3 = this.A0Q;
            betterEditTextView3.getClass();
            actionModeCallbackC866141j.A00.add(new C36745HcZ(context3, new C28922Dix(betterEditTextView3, 3), new C28922Dix(betterEditTextView3, 1), new C28922Dix(betterEditTextView3, 2), new C4O2(0)));
        }
    }

    public static ValueAnimator A00(View view, InterfaceC93354Yv interfaceC93354Yv, int i) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getWidth(), i);
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator(1.5f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.426
            public final /* synthetic */ View A00;

            public AnonymousClass426(View view2) {
                view = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Number) valueAnimator.getAnimatedValue()).intValue();
                View view2 = view;
                view2.getLayoutParams().width = iIntValue;
                view2.requestLayout();
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: X.427
            public final /* synthetic */ int A00;
            public final /* synthetic */ View A01;
            public final /* synthetic */ InterfaceC93354Yv A02;

            public AnonymousClass427(View view2, InterfaceC93354Yv interfaceC93354Yv2, int i2) {
                view = view2;
                i = i2;
                interfaceC93354Yv = interfaceC93354Yv2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                View view2 = view;
                view2.getLayoutParams().width = i;
                view2.requestLayout();
                InterfaceC93354Yv interfaceC93354Yv2 = interfaceC93354Yv;
                if (interfaceC93354Yv2 != null) {
                    interfaceC93354Yv2.Bp8();
                }
            }
        });
        C0ID.A00(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    public static void A01(C865541d c865541d) {
        ComposerActionButton composerActionButton;
        C53F c53f;
        C180058dK c180058dK = c865541d.A06;
        if (c180058dK != null) {
            if (c180058dK.A09) {
                Uri uri = c180058dK.A00;
                boolean z = c180058dK.A07;
                if (uri == null) {
                    return;
                }
                composerActionButton = c865541d.A0N.A09;
                if (z) {
                    C53G c53gA00 = C53T.A00(C53F.A0P);
                    c53gA00.A0J = true;
                    c53f = new C53F(c53gA00);
                } else {
                    c53f = C53F.A0P;
                }
                AbstractC1286864n.A01(uri, composerActionButton, c53f, CallerContext.A0B("ComposerBarEditorActionBarContainerViewController"));
                composerActionButton.clearColorFilter();
                composerActionButton.A00(0, 0);
            } else {
                boolean z2 = c180058dK.A08;
                ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = c865541d.A0N;
                if (!z2) {
                    ComposerActionButton composerActionButton2 = composerBarEditorActionBarContainerView.A09;
                    composerActionButton2.setImageDrawable(((C45761zk) c865541d.A0I.get()).A0B(c865541d.A06.A01, EnumC45771zl.SIZE_32, c865541d.A02));
                    composerActionButton2.setContentDescription(c865541d.A06.A05);
                    int i = c865541d.A03;
                    composerActionButton2.A00(i, i);
                    int dimensionPixelSize = c865541d.A0F.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
                    composerActionButton2.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                    return;
                }
                composerActionButton = composerBarEditorActionBarContainerView.A09;
                Drawable drawableA0B = ((C45761zk) c865541d.A0I.get()).A0B(c865541d.A06.A01, EnumC45771zl.SIZE_32, c865541d.A02);
                composerActionButton.setImageDrawable(new C37083HiG(drawableA0B, drawableA0B.getMinimumHeight() - EnumC45451zD.A06.A00(), EnumC45451zD.A07.A00(), c865541d.A03));
                composerActionButton.setContentDescription(c865541d.A06.A05);
                composerActionButton.A00(c865541d.A02, c865541d.A03);
            }
            Context context = c865541d.A0F;
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
            composerActionButton.setPadding(dimensionPixelSize2, dimensionPixelSize2, context.getResources().getDimensionPixelSize(2132344837), dimensionPixelSize2);
        }
    }

    public static void A02(C865541d c865541d) {
        Resources resources;
        int iA00;
        String string = c865541d.A0A;
        if (string == null) {
            Integer num = c865541d.A09;
            if (num == C0RG.A00) {
                resources = c865541d.A0F.getResources();
                iA00 = 2132029674;
            } else if (num == C0RG.A01) {
                if (c865541d.A0C) {
                    resources = c865541d.A0F.getResources();
                    iA00 = 2132029671;
                } else {
                    FbUserSession fbUserSessionA06 = c865541d.A05;
                    if (fbUserSessionA06 == null) {
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    }
                    resources = c865541d.A0F.getResources();
                    iA00 = ((C168927v5) c865541d.A0R.get()).A00(fbUserSessionA06, c865541d.A07, 2132029673, false);
                }
            }
            string = resources.getString(iA00);
        }
        try {
            c865541d.A0Q.setHint(string);
        } catch (IllegalArgumentException e) {
            ((C0NH) c865541d.A0T.get()).softReport("ComposerBarEditorActionBarContainerViewController", e);
        }
    }

    public static void A03(C865541d c865541d) {
        Integer num = c865541d.A09;
        Integer num2 = C0RG.A00;
        BetterEditTextView betterEditTextView = c865541d.A0Q;
        Context context = c865541d.A0F;
        if (num == num2) {
            context.getResources();
            betterEditTextView.setMaxLines(1);
            betterEditTextView.setHorizontallyScrolling(true);
            c865541d.A0D = betterEditTextView.getEllipsize();
            betterEditTextView.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            betterEditTextView.setMaxLines(context.getResources().getInteger(R.integer._name_removed__res_0x7f0c0026));
            TextUtils.TruncateAt truncateAt = c865541d.A0D;
            if (truncateAt != null) {
                betterEditTextView.setEllipsize(truncateAt);
            }
            try {
                betterEditTextView.setHorizontallyScrolling(false);
            } catch (NullPointerException unused) {
                ((C35261ff) C272118f.A01(16661)).A01("text_input_set_horizontally_scrolling_false_crash");
            }
        }
        A02(c865541d);
    }

    public void A04() {
        Integer num = this.A09;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            this.A0S.get();
            FbUserSession fbUserSession = this.A05;
            C06D.A02(fbUserSession);
            if (C18N.A1X(C1CO.A0A(fbUserSession), 36314889086444587L)) {
                return;
            }
        }
        this.A09 = num2;
        ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = this.A0N;
        composerBarEditorActionBarContainerView.A0E = num2;
        int width = (composerBarEditorActionBarContainerView.getWidth() - composerBarEditorActionBarContainerView.A02) - composerBarEditorActionBarContainerView.A01;
        if (width > 0) {
            this.A09 = num2;
            C06D.A02(this.A05);
            Animator animator = this.A04;
            if (animator != null && animator.isStarted()) {
                this.A04.end();
                this.A04 = null;
            }
            this.A04 = A00(composerBarEditorActionBarContainerView.A0B, new InterfaceC93354Yv() { // from class: X.4We
                @Override // p000X.InterfaceC93354Yv
                public void Bp8() {
                    C865541d c865541d = this.A00;
                    ComposerActionBar composerActionBar = c865541d.A0L;
                    Integer num3 = c865541d.A09;
                    Integer num4 = C0RG.A01;
                    composerActionBar.setVisibility(num3 == num4 ? 8 : 0);
                    C865541d.A03(c865541d);
                    if (c865541d.A09 == num4) {
                        C866241k c866241k = c865541d.A0P;
                        ((InputMethodManager) C273418w.A0D(c866241k.A00)).showSoftInput(c866241k.A02, 0);
                    }
                }
            }, width);
        } else {
            A03(this);
        }
        A05();
    }

    public void A05() {
        ComposerActionButton composerActionButton;
        int i;
        if (this.A0B || !((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0J.get())).Ac4(2342157163859878013L)) {
            composerActionButton = this.A0N.A09;
            i = 8;
        } else {
            composerActionButton = this.A0N.A09;
            i = 0;
        }
        composerActionButton.setVisibility(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06() {
        int dimensionPixelSize;
        Resources resources;
        int i;
        LithoView lithoView = this.A0U;
        boolean z = lithoView.getVisibility() == 8;
        if (lithoView.getVisibility() == 0) {
            resources = this.A0F.getResources();
            i = 2132344832;
        } else {
            if (this.A0M.getVisibility() != 8) {
                dimensionPixelSize = 0;
                int paddingRight = z ? this.A0Q.getPaddingRight() : 0;
                BetterEditTextView betterEditTextView = this.A0Q;
                betterEditTextView.setPadding(dimensionPixelSize, betterEditTextView.getPaddingTop(), paddingRight, betterEditTextView.getPaddingBottom());
            }
            resources = this.A0F.getResources();
            i = C01882._name_removed__res_0x7f19001b;
        }
        dimensionPixelSize = resources.getDimensionPixelSize(i);
        if (z) {
        }
        BetterEditTextView betterEditTextView2 = this.A0Q;
        betterEditTextView2.setPadding(dimensionPixelSize, betterEditTextView2.getPaddingTop(), paddingRight, betterEditTextView2.getPaddingBottom());
    }

    public void A07(int i) {
        this.A04 = A00(this.A0N.A04, null, i);
    }

    public void A08(InterfaceC187048r6 interfaceC187048r6) {
        this.A0E = interfaceC187048r6;
        FbLinearLayout fbLinearLayout = this.A0N.A0C;
        LayerDrawable layerDrawable = (LayerDrawable) this.A0F.getDrawable(C01903.orca_composer_bar_input_background_with_padding);
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b0531);
        ((GradientDrawable) drawableFindDrawableByLayerId.mutate()).setColor(interfaceC187048r6.AfW());
        C169397vs c169397vsAfX = interfaceC187048r6.AfX();
        GradientDrawable gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId.mutate();
        if (c169397vsAfX == null) {
            gradientDrawable.setStroke(0, 0);
        } else {
            gradientDrawable.setStroke(AbstractC81593qX.A02(c169397vsAfX.A01), c169397vsAfX.A00);
        }
        int paddingLeft = fbLinearLayout.getPaddingLeft();
        int paddingTop = fbLinearLayout.getPaddingTop();
        int paddingRight = fbLinearLayout.getPaddingRight();
        int paddingBottom = fbLinearLayout.getPaddingBottom();
        fbLinearLayout.setBackground(layerDrawable);
        fbLinearLayout.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        BetterEditTextView betterEditTextView = this.A0Q;
        betterEditTextView.setTextColor(this.A0E.B0P().B7S());
        betterEditTextView.setHintTextColor(this.A0E.AfY());
        betterEditTextView.setTypeface(this.A0E.BLa());
    }
}
