package com.facebook.messaging.rtc.incall.impl.widgets;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.p070ui.name.ThreadNameView;
import com.facebook.messaging.rtc.incall.shared.widgets.OutlinedBetterTextView;
import com.facebook.messaging.rtc.incall.shared.widgets.OutlinedChronometer;
import com.facebook.messaging.rtc.incall.shared.widgets.OutlinedFbTextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC186978qw;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC53282Ze;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass334;
import p000X.AnonymousClass473;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C176138Kc;
import p000X.C186548qD;
import p000X.C189768wk;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1GB;
import p000X.C208249ue;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2KA;
import p000X.C41681s6;
import p000X.C43961wV;
import p000X.C479929i;
import p000X.C53292Zf;
import p000X.C53322Zi;
import p000X.C53332Zj;
import p000X.C56842ge;
import p000X.C8J0;
import p000X.C8r3;
import p000X.C8r4;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22111Aft;
import p000X.InterfaceC22311AjY;
import p000X.InterfaceC78183kB;
import p000X.InterfaceC90234Iy;

/* loaded from: classes5.dex */
public final class CallStatusView extends FbFrameLayout implements InterfaceC22311AjY, CallerContextable {
    public int A00;
    public ImageView A01;
    public LinearLayout A02;
    public LinearLayout A03;
    public TextView A04;
    public TextView A05;
    public TextView A06;
    public ViewSwitcher A07;
    public C41681s6 A08;
    public LithoView A09;
    public OutlinedChronometer A0A;
    public ThreadNameView A0B;
    public FbTextView A0C;
    public FbImageView A0D;
    public C43961wV A0E;
    public C43961wV A0F;
    public boolean A0G;
    public LinearLayout A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C0K4 A0L;
    public final C0K4 A0M;
    public final C0K4 A0N;
    public final C0K4 A0O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallStatusView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        Integer num = C0RG.A0C;
        this.A0N = C186548qD.A00(num, this, 38);
        this.A0I = C273318u.A01(AbstractC93734aB.A0B(this), 66204);
        this.A0O = C186548qD.A00(num, this, 39);
        this.A0K = AbstractC29061Hl.A02((AnonymousClass473) this.A0N.getValue(), 66850);
        this.A0J = AbstractC165607oQ.A0M();
        this.A0M = AnonymousClass016.A01(new C186548qD(this, 37));
        this.A0L = AnonymousClass016.A01(new C186548qD(this, 36));
        A00();
    }

    private final void A00() {
        Context context;
        LayoutInflater layoutInflaterFrom;
        int i;
        int i2;
        removeAllViewsInLayout();
        int i3 = getResources().getConfiguration().orientation;
        this.A00 = i3;
        if (i3 != 2 || this.A0G) {
            context = getContext();
            layoutInflaterFrom = LayoutInflater.from(context);
            i = C01932._name_removed__res_0x7f1e00f4;
        } else {
            context = getContext();
            layoutInflaterFrom = LayoutInflater.from(context);
            i = C01932._name_removed__res_0x7f1e00f5;
        }
        layoutInflaterFrom.inflate(i, this);
        this.A08 = new C41681s6(context);
        LinearLayout linearLayout = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b1543);
        this.A0H = linearLayout;
        if (linearLayout == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = (LinearLayout) linearLayout.findViewById(R.id._name_removed__res_0x7f0b0a02);
        this.A0D = (FbImageView) requireViewById(R.id._name_removed__res_0x7f0b184b);
        this.A0B = (ThreadNameView) requireViewById(R.id._name_removed__res_0x7f0b16d6);
        if (((C8J0) this.A0K.A00.get()).A05()) {
            this.A0C = (FbTextView) requireViewById(R.id._name_removed__res_0x7f0b16da);
            i2 = R.id._name_removed__res_0x7f0b039c;
        } else {
            this.A0C = (FbTextView) requireViewById(R.id._name_removed__res_0x7f0b16d9);
            i2 = R.id._name_removed__res_0x7f0b039b;
        }
        TextView textView = (TextView) requireViewById(i2);
        this.A04 = textView;
        if (textView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        textView.setVisibility(0);
        this.A0A = (OutlinedChronometer) requireViewById(R.id._name_removed__res_0x7f0b039a);
        this.A05 = (TextView) requireViewById(R.id._name_removed__res_0x7f0b03a0);
        this.A07 = (ViewSwitcher) requireViewById(R.id._name_removed__res_0x7f0b03a3);
        this.A09 = (LithoView) requireViewById(R.id._name_removed__res_0x7f0b16dc);
        View viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b18db);
        if (viewRequireViewById != null) {
            this.A0F = C43961wV.A00((ViewStub) viewRequireViewById);
            viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b03da);
            if (viewRequireViewById != null) {
                this.A0E = C43961wV.A00((ViewStub) viewRequireViewById);
                return;
            }
        }
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type android.view.ViewStub");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x023d  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        LithoView lithoView;
        C1GB c479929i;
        LinearLayout linearLayout;
        ImageView imageView;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout2;
        Resources resources;
        int i;
        boolean z;
        Resources resources2;
        int i2;
        C56842ge c56842geA00;
        int i3;
        C189768wk c189768wk = (C189768wk) interfaceC21880Abz;
        C24750yX.A0G(c189768wk, 0);
        int i4 = c189768wk.A00;
        if (i4 != this.A00 || c189768wk.A0B != this.A0G) {
            this.A00 = i4;
            this.A0G = c189768wk.A0B;
            A00();
        }
        boolean z2 = c189768wk.A0A;
        int i5 = 8;
        setVisibility(z2 ? 8 : 0);
        if (z2) {
            return;
        }
        TextView textView3 = this.A04;
        if (textView3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        textView3.clearAnimation();
        InterfaceC78183kB interfaceC78183kB = c189768wk.A06;
        Context context = getContext();
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (interfaceC78183kB == null) {
            lithoView = this.A09;
            if (lithoView == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c479929i = new C479929i();
        } else if (interfaceC78183kB.Bbr() || ((z = c189768wk.A0J) && interfaceC78183kB.BMX().size() == 1)) {
            ThreadKey threadKey = c189768wk.A04;
            boolean z3 = c189768wk.A0J;
            boolean z4 = c189768wk.A0D;
            if (z3) {
                C53292Zf c53292Zf = z4 ? AbstractC53282Ze.A06 : this.A0G ? AbstractC53282Ze.A0A : AbstractC53282Ze.A00;
                lithoView = this.A09;
                if (lithoView == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C53332Zj c53332ZjA05 = C53322Zi.A05(this.A08);
                c53332ZjA05.A2P(fbUserSessionA06);
                c53332ZjA05.A2R((MigColorScheme) this.A0I.A00.get());
                c53332ZjA05.A2Q(c53292Zf);
                c53332ZjA05.A2S(interfaceC78183kB);
                c479929i = c53332ZjA05.A2N();
            } else {
                boolean zA0W = ThreadKey.A0W(threadKey);
                if (z4) {
                    resources = getResources();
                    i = C01882._name_removed__res_0x7f19000a;
                    if (zA0W) {
                        i = C01882._name_removed__res_0x7f190009;
                    }
                } else {
                    boolean zA1P = AnonymousClass001.A1P(this.A00, 2);
                    resources = getResources();
                    if (zA0W) {
                        i = C01882._name_removed__res_0x7f19000f;
                        if (zA1P) {
                            i = C01882._name_removed__res_0x7f190039;
                        }
                    } else {
                        i = C01882._name_removed__res_0x7f19001a;
                        if (zA1P) {
                            i = C01882._name_removed__res_0x7f190020;
                        }
                    }
                }
                int dimensionPixelSize = resources.getDimensionPixelSize(i);
                lithoView = this.A09;
                if (lithoView == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ViewGroup.LayoutParams layoutParams = lithoView.getLayoutParams();
                if (layoutParams == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize;
                lithoView.requestLayout();
                AnonymousClass334 anonymousClass334A05 = C2KA.A05(this.A08);
                anonymousClass334A05.A2O(fbUserSessionA06);
                anonymousClass334A05.A2P(interfaceC78183kB);
                AbstractC88894Cm.A00(anonymousClass334A05.A02, anonymousClass334A05.A03);
                anonymousClass334A05.A0D();
                c479929i = anonymousClass334A05.A01;
            }
        } else {
            boolean z5 = c189768wk.A0D;
            int iB2h = interfaceC78183kB.B2h();
            if (z) {
                boolean z6 = iB2h > 1;
                Resources resources3 = getResources();
                if (z5) {
                    i3 = C01882._name_removed__res_0x7f190009;
                    if (z6) {
                        i3 = C01882._name_removed__res_0x7f19000a;
                    }
                } else {
                    i3 = C01882._name_removed__res_0x7f190039;
                }
                int dimensionPixelSize2 = resources3.getDimensionPixelSize(i3);
                lithoView = this.A09;
                if (lithoView == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c56842geA00 = AbstractC186978qw.A00(fbUserSessionA06, this.A08, interfaceC78183kB, dimensionPixelSize2);
            } else {
                boolean zA1W = AbstractC165627oS.A1W(iB2h, 1);
                if (z5) {
                    resources2 = getResources();
                    i2 = C01882._name_removed__res_0x7f190009;
                    if (zA1W) {
                        i2 = C01882._name_removed__res_0x7f19000a;
                    }
                } else {
                    boolean zA1P2 = AnonymousClass001.A1P(this.A00, 2);
                    resources2 = getResources();
                    if (zA1W) {
                        i2 = C01882._name_removed__res_0x7f19001a;
                        if (zA1P2) {
                            i2 = C01882._name_removed__res_0x7f190020;
                        }
                    } else {
                        i2 = C01882._name_removed__res_0x7f19000f;
                        if (zA1P2) {
                            i2 = C01882._name_removed__res_0x7f190039;
                        }
                    }
                }
                int dimensionPixelSize3 = resources2.getDimensionPixelSize(i2);
                lithoView = this.A09;
                if (lithoView == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c56842geA00 = AbstractC186978qw.A00(fbUserSessionA06, this.A08, interfaceC78183kB, dimensionPixelSize3);
                c56842geA00.A2P(0.0f);
                c56842geA00.A2Q(8.0f);
                c56842geA00.A2W(true);
            }
            c56842geA00.A2U(AbstractC165627oS.A0o(this.A0I));
            c479929i = c56842geA00.A2N();
        }
        lithoView.A10(c479929i);
        FbTextView fbTextView = this.A0C;
        if (fbTextView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadNameView threadNameView = this.A0B;
        if (threadNameView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c189768wk.A0J || interfaceC78183kB == null) {
            fbTextView.setVisibility(this.A0G ? 8 : 0);
            threadNameView.setVisibility(8);
            fbTextView.setText(c189768wk.A07);
        } else {
            fbTextView.setVisibility(8);
            threadNameView.setVisibility(0);
            threadNameView.A09(c189768wk.A05);
        }
        LinearLayout linearLayout3 = this.A03;
        if (linearLayout3 != null) {
            if (this.A0G) {
                int i6 = c189768wk.A0H ? 0 : 8;
                linearLayout3.setVisibility(i6);
            }
        }
        FbImageView fbImageView = this.A0D;
        if (fbImageView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean z7 = c189768wk.A0H;
        fbImageView.setVisibility(z7 ? 0 : 8);
        if (z7) {
            fbImageView.setImageDrawable(c189768wk.A03);
        }
        if (c189768wk.A0G) {
            C43961wV c43961wV = this.A0E;
            if (c43961wV == null) {
                this.A02 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b1854);
                this.A01 = (ImageView) requireViewById(R.id._name_removed__res_0x7f0b1855);
                this.A06 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b1856);
                linearLayout = this.A02;
                if (linearLayout != null) {
                    linearLayout.setOnClickListener(C8r4.A00(this, 31));
                }
                imageView = this.A01;
                if (imageView != null) {
                    imageView.setImageDrawable((Drawable) (c189768wk.A0C ? this.A0L : this.A0M).getValue());
                }
                CharSequence text = context.getResources().getText(c189768wk.A0C ? 2132030637 : 2132030638);
                C24750yX.A0F(text);
                textView = this.A06;
                if (textView != null) {
                    textView.setText(text);
                }
                textView2 = this.A06;
                if (textView2 != null) {
                    textView2.setTextColor(AbstractC165627oS.A0o(this.A0I).BOd());
                }
                linearLayout2 = this.A02;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
            } else {
                if (!c43961wV.A05()) {
                    c43961wV.A01();
                    this.A02 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b1854);
                    this.A01 = (ImageView) requireViewById(R.id._name_removed__res_0x7f0b1855);
                    this.A06 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b1856);
                    linearLayout = this.A02;
                    if (linearLayout != null) {
                    }
                }
                imageView = this.A01;
                if (imageView != null) {
                }
                CharSequence text2 = context.getResources().getText(c189768wk.A0C ? 2132030637 : 2132030638);
                C24750yX.A0F(text2);
                textView = this.A06;
                if (textView != null) {
                }
                textView2 = this.A06;
                if (textView2 != null) {
                }
                linearLayout2 = this.A02;
                if (linearLayout2 != null) {
                }
            }
        } else {
            LinearLayout linearLayout4 = this.A02;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
        }
        OutlinedChronometer outlinedChronometer = this.A0A;
        if (outlinedChronometer == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ViewSwitcher viewSwitcher = this.A07;
        if (viewSwitcher == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c189768wk.A0F) {
            long j = c189768wk.A02;
            if (j > 0) {
                outlinedChronometer.setBase(j);
                outlinedChronometer.start();
                viewSwitcher.setDisplayedChild(0);
            } else {
                TextView textView4 = this.A04;
                if (textView4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str = c189768wk.A08;
                textView4.setText(str);
                textView4.setCompoundDrawablesWithIntrinsicBounds(c189768wk.A01, 0, 0, 0);
                if (c189768wk.A0E && str != null) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setInterpolator(new DecelerateInterpolator());
                    alphaAnimation.setDuration(1000L);
                    textView4.startAnimation(alphaAnimation);
                    textView4.announceForAccessibility(str);
                }
                TextView textView5 = this.A05;
                if (textView5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str2 = c189768wk.A09;
                textView5.setText(str2);
                if (str2 != null && str2.length() != 0) {
                    i5 = 0;
                }
                textView5.setVisibility(i5);
                outlinedChronometer.stop();
                viewSwitcher.setDisplayedChild(1);
            }
        }
        boolean z8 = c189768wk.A0D;
        ThreadNameView threadNameView2 = this.A0B;
        if (threadNameView2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbTextView fbTextView2 = this.A0C;
        if (fbTextView2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        TextView textView6 = this.A04;
        if (textView6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        OutlinedChronometer outlinedChronometer2 = this.A0A;
        if (outlinedChronometer2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (z8) {
            threadNameView2.A07(14, 14);
            threadNameView2.A08(null, 0);
            fbTextView2.setTextSize(14.0f);
            fbTextView2.setTypeface(null, 0);
            textView6.setTextSize(12.0f);
        } else {
            Resources resources4 = getResources();
            threadNameView2.A07(22, 28);
            threadNameView2.A08(null, 1);
            fbTextView2.setTextSize(0, resources4.getDimension(C01882._name_removed__res_0x7f19014a));
            fbTextView2.setTypeface(null, 1);
            textView6.setTextSize(0, resources4.getDimension(C01882._name_removed__res_0x7f1900b0));
            C0M4 c0m4 = this.A0K.A00;
            if (((C8J0) c0m4.get()).A05()) {
                float fA02 = ((C8J0) c0m4.get()).A02();
                int iA04 = ((C8J0) c0m4.get()).A04();
                float fA01 = ((C8J0) c0m4.get()).A01();
                int iA03 = ((C8J0) c0m4.get()).A03();
                for (Object obj : AbstractC16250gj.A1H(fbTextView2, textView6, outlinedChronometer2)) {
                    if ((obj instanceof OutlinedFbTextView) || (obj instanceof OutlinedBetterTextView) || (obj instanceof OutlinedChronometer)) {
                        InterfaceC22111Aft interfaceC22111Aft = (InterfaceC22111Aft) obj;
                        interfaceC22111Aft.D2N(fA02);
                        interfaceC22111Aft.D2M(iA04);
                        AbstractC165627oS.A1C((TextView) obj, fA01, AbstractC165617oR.A01(iA03));
                    }
                }
            }
        }
        C43961wV c43961wV2 = this.A0F;
        if (c43961wV2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c189768wk.A0I) {
            c43961wV2.A04();
        } else {
            c43961wV2.A03();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1439481850);
        super.onAttachedToWindow();
        Object value = this.A0O.getValue();
        C24750yX.A0C(value);
        ((C8r3) value).A0Z(this);
        C0DX.A0C(376930666, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        if (this.A00 != configuration.orientation) {
            C176138Kc c176138Kc = (C176138Kc) C18N.A0q(this.A0O);
            int i = configuration.orientation;
            C208249ue c208249ueA00 = C176138Kc.A00(c176138Kc);
            c208249ueA00.A00 = i;
            c176138Kc.A0a(new C189768wk(c208249ueA00));
            C176138Kc.A04(c176138Kc);
            C176138Kc.A03(c176138Kc);
            C176138Kc.A05(c176138Kc);
            C176138Kc.A06(c176138Kc);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1201835579);
        Object value = this.A0O.getValue();
        C24750yX.A0C(value);
        ((C8r3) value).A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(1025164247, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        Integer num = C0RG.A0C;
        this.A0N = AnonymousClass016.A00(num, new C186548qD(this, 38));
        Context context2 = getContext();
        C24750yX.A0C(context2);
        this.A0I = C273318u.A01(context2, 66204);
        this.A0O = AnonymousClass016.A00(num, new C186548qD(this, 39));
        this.A0K = AbstractC29061Hl.A02((AnonymousClass473) this.A0N.getValue(), 66850);
        this.A0J = C273518x.A00(16710);
        this.A0M = AnonymousClass016.A01(new C186548qD(this, 37));
        this.A0L = AnonymousClass016.A01(new C186548qD(this, 36));
        A00();
    }
}
