package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.transition.TransitionManager;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import com.facebook.smartcapture.p109ui.ResourcesProgressBar;
import com.facebook.smartcapture.p109ui.view.ArrowHintView;
import com.facebook.smartcapture.p109ui.view.FaceCaptureProgressView;
import com.facebook.smartcapture.view.BaseSelfieCaptureActivity;
import com.facebook.smartcapture.view.HelpButton;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iew */
/* loaded from: classes8.dex */
public final class C39024Iew extends AbstractC39018Ieq {
    public static final Interpolator A0N = new AccelerateInterpolator();
    public static final String __redex_internal_original_name = "DefaultSelfieCaptureOverlayFragment";
    public View A00;
    public FrameLayout A01;
    public ImageView A02;
    public LinearLayout A03;
    public TextView A04;
    public TextView A05;
    public TextView A06;
    public EnumC39886IwV A07;
    public ResourcesProgressBar A08;
    public ArrowHintView A09;
    public FaceCaptureProgressView A0A;
    public C37236Hl2 A0B;
    public HelpButton A0C;
    public Integer A0D;
    public boolean A0E;
    public View A0F;
    public boolean A0G;
    public final C52767Pt3 A0J;
    public final C42669KGn A0K;
    public final Handler A0I = AnonymousClass001.A09();
    public final RectF A0H = AbstractC36435HSq.A0a();
    public final float[] A0L = new float[4];
    public final float[] A0M = new float[4];

    public C39024Iew() {
        C52767Pt3 c52767Pt3 = new C52767Pt3();
        c52767Pt3.A00 = this;
        c52767Pt3.A01 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0J = c52767Pt3;
        JOV jov = new JOV(this);
        C42669KGn c42669KGn = new C42669KGn();
        c42669KGn.A00 = jov;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0K = c42669KGn;
    }

    public static final void A01(EnumC39886IwV enumC39886IwV, C39024Iew c39024Iew) {
        RectF rectF;
        float f;
        float f2;
        float fCenterY;
        ArrowHintView arrowHintView = c39024Iew.A09;
        if (arrowHintView == null) {
            C24750yX.A0O("arrowHintView");
            throw C0RU.createAndThrow();
        }
        Resources resourcesA0S = AbstractC36437HSs.A0S(arrowHintView);
        int iA0J = AbstractC36435HSq.A0J(resourcesA0S, C01882._name_removed__res_0x7f190043) / 2;
        int iA0J2 = AbstractC36435HSq.A0J(resourcesA0S, C01882._name_removed__res_0x7f190004);
        FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(arrowHintView);
        layoutParamsA0J.gravity = 3;
        int iOrdinal = enumC39886IwV.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                RectF rectF2 = c39024Iew.A0H;
                float f3 = iA0J;
                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = (int) (rectF2.centerX() - f3);
                fCenterY = (rectF2.top - f3) - iA0J2;
            } else if (iOrdinal == 2) {
                rectF = c39024Iew.A0H;
                f = iA0J;
                f2 = (rectF.right - f) + iA0J2;
            } else {
                if (iOrdinal != 3) {
                    throw C18N.A16();
                }
                RectF rectF3 = c39024Iew.A0H;
                float f4 = iA0J;
                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = (int) (rectF3.centerX() - f4);
                fCenterY = (rectF3.bottom - f4) + iA0J2;
            }
            ((ViewGroup.MarginLayoutParams) layoutParamsA0J).topMargin = (int) fCenterY;
            arrowHintView.requestLayout();
        }
        rectF = c39024Iew.A0H;
        f = iA0J;
        f2 = (rectF.left - f) - iA0J2;
        ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = (int) f2;
        fCenterY = rectF.centerY() - f;
        ((ViewGroup.MarginLayoutParams) layoutParamsA0J).topMargin = (int) fCenterY;
        arrowHintView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(EnumC39886IwV enumC39886IwV, C39024Iew c39024Iew, Integer num) {
        TextView textView;
        int i;
        LinearLayout linearLayout;
        if (c39024Iew.A0J.A02) {
            return;
        }
        if (!c39024Iew.A0K.A01) {
            A03(enumC39886IwV, c39024Iew, num);
            return;
        }
        String str = "titleView";
        if (num != C0RG.A0Y) {
            TextView textView2 = c39024Iew.A06;
            if (textView2 != null) {
                textView2.setText(R.string._name_removed__res_0x7f14015f);
                return;
            }
        } else if (enumC39886IwV == null) {
            textView = c39024Iew.A06;
            if (textView != null) {
                i = R.string._name_removed__res_0x7f140178;
                textView.setText(i);
                linearLayout = c39024Iew.A03;
                if (linearLayout != null) {
                    TransitionManager.beginDelayedTransition(linearLayout);
                    return;
                }
                str = "messageContainer";
            }
        } else {
            int iOrdinal = enumC39886IwV.ordinal();
            if (iOrdinal == 0) {
                textView = c39024Iew.A06;
                if (textView != null) {
                    i = R.string._name_removed__res_0x7f14017f;
                    textView.setText(i);
                    linearLayout = c39024Iew.A03;
                    if (linearLayout != null) {
                    }
                }
            } else if (iOrdinal == 1) {
                textView = c39024Iew.A06;
                if (textView != null) {
                    i = R.string._name_removed__res_0x7f140183;
                    textView.setText(i);
                    linearLayout = c39024Iew.A03;
                    if (linearLayout != null) {
                    }
                }
            } else if (iOrdinal == 2) {
                textView = c39024Iew.A06;
                if (textView != null) {
                    i = R.string._name_removed__res_0x7f140181;
                    textView.setText(i);
                    linearLayout = c39024Iew.A03;
                    if (linearLayout != null) {
                    }
                }
            } else {
                if (iOrdinal != 3) {
                    throw C18N.A16();
                }
                textView = c39024Iew.A06;
                if (textView != null) {
                    i = R.string._name_removed__res_0x7f14017d;
                    textView.setText(i);
                    linearLayout = c39024Iew.A03;
                    if (linearLayout != null) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(EnumC39886IwV enumC39886IwV, C39024Iew c39024Iew, Integer num) {
        TextView textView;
        int i;
        LinearLayout linearLayout;
        TextView textView2;
        int i2;
        ImageView imageView;
        c39024Iew.A0E = false;
        String str = "captureProgressView";
        if (num == C0RG.A0Y) {
            FaceCaptureProgressView faceCaptureProgressView = c39024Iew.A0A;
            if (faceCaptureProgressView != null) {
                faceCaptureProgressView.A03 = false;
                faceCaptureProgressView.invalidate();
                TextView textView3 = c39024Iew.A05;
                if (textView3 != null) {
                    textView3.setText(R.string._name_removed__res_0x7f14013e);
                    ImageView imageView2 = c39024Iew.A02;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                        if (!c39024Iew.A0G) {
                            c39024Iew.A0G = true;
                            TextView textView4 = c39024Iew.A06;
                            if (textView4 != null) {
                                textView4.setText(R.string._name_removed__res_0x7f140178);
                                c39024Iew.A0E = true;
                                TextView textView5 = c39024Iew.A06;
                                if (textView5 != null) {
                                    textView5.postDelayed(new RunnableC43076KWy(enumC39886IwV, c39024Iew, num), 1000L);
                                    linearLayout = c39024Iew.A03;
                                    if (linearLayout == null) {
                                        TransitionManager.beginDelayedTransition(linearLayout);
                                        return;
                                    }
                                    str = "messageContainer";
                                }
                            }
                            C24750yX.A0O("titleView");
                        } else if (enumC39886IwV == null) {
                            textView = c39024Iew.A06;
                            if (textView != null) {
                                i = R.string._name_removed__res_0x7f140178;
                                textView.setText(i);
                                linearLayout = c39024Iew.A03;
                                if (linearLayout == null) {
                                }
                            }
                            C24750yX.A0O("titleView");
                        } else {
                            int iOrdinal = enumC39886IwV.ordinal();
                            if (iOrdinal == 0) {
                                textView = c39024Iew.A06;
                                if (textView != null) {
                                    i = R.string._name_removed__res_0x7f14017f;
                                    textView.setText(i);
                                    linearLayout = c39024Iew.A03;
                                    if (linearLayout == null) {
                                    }
                                }
                                C24750yX.A0O("titleView");
                            } else if (iOrdinal == 1) {
                                textView = c39024Iew.A06;
                                if (textView != null) {
                                    i = R.string._name_removed__res_0x7f140183;
                                    textView.setText(i);
                                    linearLayout = c39024Iew.A03;
                                    if (linearLayout == null) {
                                    }
                                }
                                C24750yX.A0O("titleView");
                            } else if (iOrdinal == 2) {
                                textView = c39024Iew.A06;
                                if (textView != null) {
                                    i = R.string._name_removed__res_0x7f140181;
                                    textView.setText(i);
                                    linearLayout = c39024Iew.A03;
                                    if (linearLayout == null) {
                                    }
                                }
                                C24750yX.A0O("titleView");
                            } else {
                                if (iOrdinal != 3) {
                                    throw C18N.A16();
                                }
                                textView = c39024Iew.A06;
                                if (textView != null) {
                                    i = R.string._name_removed__res_0x7f14017d;
                                    textView.setText(i);
                                    linearLayout = c39024Iew.A03;
                                    if (linearLayout == null) {
                                    }
                                }
                                C24750yX.A0O("titleView");
                            }
                        }
                    }
                    C24750yX.A0O("selfieFaceWarning");
                }
                C24750yX.A0O("subtitleView");
            }
            C24750yX.A0O(str);
        } else if (num == null) {
            TextView textView6 = c39024Iew.A06;
            if (textView6 != null) {
                textView6.setText(R.string._name_removed__res_0x7f14015f);
                TextView textView7 = c39024Iew.A05;
                if (textView7 != null) {
                    textView7.setText(R.string._name_removed__res_0x7f14013e);
                    FaceCaptureProgressView faceCaptureProgressView2 = c39024Iew.A0A;
                    if (faceCaptureProgressView2 != null) {
                        faceCaptureProgressView2.A03 = false;
                        faceCaptureProgressView2.invalidate();
                        ImageView imageView3 = c39024Iew.A02;
                        if (imageView3 != null) {
                            imageView3.setVisibility(8);
                            c39024Iew.A0G = false;
                            return;
                        }
                        C24750yX.A0O("selfieFaceWarning");
                    }
                    C24750yX.A0O(str);
                }
                C24750yX.A0O("subtitleView");
            }
            C24750yX.A0O("titleView");
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                TextView textView8 = c39024Iew.A06;
                if (textView8 != null) {
                    textView8.setText(R.string._name_removed__res_0x7f14014f);
                    textView2 = c39024Iew.A05;
                    if (textView2 != null) {
                        i2 = R.string._name_removed__res_0x7f14013f;
                        textView2.setText(i2);
                        imageView = c39024Iew.A02;
                        if (imageView != null) {
                        }
                        C24750yX.A0O("selfieFaceWarning");
                    }
                    C24750yX.A0O("subtitleView");
                }
                C24750yX.A0O("titleView");
            } else if (iIntValue == 3) {
                TextView textView9 = c39024Iew.A06;
                if (textView9 != null) {
                    textView9.setText(R.string._name_removed__res_0x7f14015d);
                    textView2 = c39024Iew.A05;
                    if (textView2 != null) {
                        i2 = R.string._name_removed__res_0x7f140140;
                        textView2.setText(i2);
                        imageView = c39024Iew.A02;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                            FaceCaptureProgressView faceCaptureProgressView3 = c39024Iew.A0A;
                            if (faceCaptureProgressView3 != null) {
                                faceCaptureProgressView3.A03 = true;
                                faceCaptureProgressView3.invalidate();
                                ImageView imageView4 = c39024Iew.A02;
                                if (imageView4 != null) {
                                    imageView4.post(new RunnableC42967KSt(c39024Iew));
                                    c39024Iew.A0G = false;
                                    return;
                                }
                            }
                            C24750yX.A0O(str);
                        }
                        C24750yX.A0O("selfieFaceWarning");
                    }
                    C24750yX.A0O("subtitleView");
                }
                C24750yX.A0O("titleView");
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1860421809);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e018f, viewGroup, false);
        C0DX.A08(868207351, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1983779464);
        super.onDestroyView();
        ArrowHintView arrowHintView = this.A09;
        if (arrowHintView == null) {
            C24750yX.A0O("arrowHintView");
            throw C0RU.createAndThrow();
        }
        C40780JRz c40780JRz = arrowHintView.A03;
        if (c40780JRz != null) {
            c40780JRz.A00 = true;
            c40780JRz.A01.cancel();
            arrowHintView.A03 = null;
        }
        this.A04 = null;
        this.A0B = null;
        C0DX.A08(-909288777, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-687530861);
        HelpButton helpButton = this.A0C;
        if (helpButton == null) {
            C24750yX.A0O("helpButton");
            throw C0RU.createAndThrow();
        }
        helpButton.A04.removeCallbacks(helpButton.A05);
        super.onPause();
        C0DX.A08(1368212883, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1400895987);
        super.onResume();
        A00(null);
        FaceCaptureProgressView faceCaptureProgressView = this.A0A;
        String str = "captureProgressView";
        if (faceCaptureProgressView != null) {
            faceCaptureProgressView.A03();
            FaceCaptureProgressView faceCaptureProgressView2 = this.A0A;
            if (faceCaptureProgressView2 != null) {
                faceCaptureProgressView2.setDrawingAlpha(0.0f);
                ArrowHintView arrowHintView = this.A09;
                if (arrowHintView == null) {
                    str = "arrowHintView";
                } else {
                    arrowHintView.setAlpha(0.0f);
                    View view = this.A00;
                    if (view != null) {
                        View viewA0M = AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b1195);
                        viewA0M.setAlpha(1.0f);
                        AbstractC165617oR.A11(viewA0M, AbstractC41984JtF.A01(AbstractC93734aB.A0B(viewA0M), R.attr._name_removed__res_0x7f040bdf));
                        C0DX.A08(-139467836, iA02);
                        return;
                    }
                    str = "rootView";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x010a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        HelpButton helpButton;
        String str;
        TextView textView;
        ViewGroup viewGroup;
        DefaultSelfieCaptureUi defaultSelfieCaptureUi;
        C24750yX.A0G(view, 0);
        this.A00 = view;
        this.A08 = (ResourcesProgressBar) view.requireViewById(R.id._name_removed__res_0x7f0b10fa);
        this.A02 = AbstractC36436HSr.A0Q(view, R.id._name_removed__res_0x7f0b142f);
        this.A0A = (FaceCaptureProgressView) view.requireViewById(R.id._name_removed__res_0x7f0b07fe);
        this.A09 = (ArrowHintView) view.requireViewById(R.id._name_removed__res_0x7f0b014c);
        this.A03 = (LinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b0cae);
        this.A06 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b17be);
        this.A05 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b17b8);
        this.A0C = (HelpButton) view.requireViewById(R.id._name_removed__res_0x7f0b09d1);
        this.A01 = (FrameLayout) view.requireViewById(R.id._name_removed__res_0x7f0b08a8);
        this.A0F = view.requireViewById(R.id._name_removed__res_0x7f0b17a5);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            bundle2.getBoolean("should_hide_privacy_disclaimer");
        }
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0bf4);
        C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
        if (c41788JnZ != null) {
            imageView.setImageDrawable(c41788JnZ.A02(requireContext()));
        }
        if (((AbstractC39022Ieu) this).A00 == null) {
            K07.A01(imageView, this, 48);
            ViewOnClickListenerC34509Gah viewOnClickListenerC34509Gah = new ViewOnClickListenerC34509Gah(this, 37);
            helpButton = this.A0C;
            String str2 = "helpButton";
            if (helpButton != null) {
                helpButton.setOnClickListener(viewOnClickListenerC34509Gah);
                View view2 = this.A0F;
                str = "helpTextView";
                if (view2 != null) {
                    view2.setOnClickListener(viewOnClickListenerC34509Gah);
                    LayoutInflater.Factory activity = getActivity();
                    HMC hmc = activity instanceof HMC ? (HMC) activity : null;
                    if (hmc == null || (defaultSelfieCaptureUi = ((BaseSelfieCaptureActivity) hmc).A06) == null || !defaultSelfieCaptureUi.A03()) {
                        HelpButton helpButton2 = this.A0C;
                        if (helpButton2 != null) {
                            helpButton2.setVisibility(0);
                            View view3 = this.A0F;
                            if (view3 != null) {
                                view3.setVisibility(8);
                                textView = this.A06;
                                if (textView != null) {
                                    str = "titleView";
                                } else {
                                    TextView textView2 = this.A05;
                                    if (textView2 == null) {
                                        str = "subtitleView";
                                    } else {
                                        JFI.A00(textView, textView2);
                                        C52767Pt3 c52767Pt3 = this.A0J;
                                        if (!c52767Pt3.A02) {
                                            return;
                                        }
                                        FaceCaptureProgressView faceCaptureProgressView = this.A0A;
                                        str2 = "captureProgressView";
                                        if (faceCaptureProgressView != null) {
                                            faceCaptureProgressView.A02 = true;
                                            faceCaptureProgressView.invalidate();
                                            ArrowHintView arrowHintView = this.A09;
                                            if (arrowHintView == null) {
                                                str2 = "arrowHintView";
                                            } else {
                                                arrowHintView.setVisibility(8);
                                                ResourcesProgressBar resourcesProgressBar = this.A08;
                                                if (resourcesProgressBar == null) {
                                                    str2 = "loadingView";
                                                } else {
                                                    resourcesProgressBar.setVisibility(8);
                                                    HelpButton helpButton3 = this.A0C;
                                                    if (helpButton3 == null) {
                                                        str2 = "helpButton";
                                                    } else {
                                                        helpButton3.setVisibility(8);
                                                        FaceCaptureProgressView faceCaptureProgressView2 = this.A0A;
                                                        if (faceCaptureProgressView2 != null) {
                                                            faceCaptureProgressView2.A08.setColor(AbstractC41984JtF.A01(AbstractC93734aB.A0B(faceCaptureProgressView2), R.attr._name_removed__res_0x7f040be7));
                                                            FaceCaptureProgressView faceCaptureProgressView3 = this.A0A;
                                                            if (faceCaptureProgressView3 != null) {
                                                                TextView textView3 = new TextView(faceCaptureProgressView3.getContext());
                                                                textView3.setTextSize(72.0f);
                                                                textView3.setGravity(17);
                                                                textView3.setSingleLine(true);
                                                                textView3.setTextColor(AbstractC41984JtF.A02(AbstractC93734aB.A0B(textView3), R.attr._name_removed__res_0x7f040b73, C01872._name_removed__res_0x7f180003));
                                                                this.A04 = textView3;
                                                                View view4 = this.A00;
                                                                if (view4 == null) {
                                                                    str2 = "rootView";
                                                                } else {
                                                                    if ((view4 instanceof FrameLayout) && (viewGroup = (ViewGroup) view4) != null) {
                                                                        viewGroup.addView(textView3);
                                                                    }
                                                                    Property property = C37236Hl2.A0E;
                                                                    FaceCaptureProgressView faceCaptureProgressView4 = this.A0A;
                                                                    if (faceCaptureProgressView4 != null) {
                                                                        Context contextA0B = AbstractC93734aB.A0B(faceCaptureProgressView4);
                                                                        C37236Hl2 c37236Hl2 = new C37236Hl2(contextA0B);
                                                                        c37236Hl2.A07 = AbstractC36435HSq.A0V(1);
                                                                        c37236Hl2.A08 = AbstractC36435HSq.A0V(1);
                                                                        c37236Hl2.A09 = AbstractC36435HSq.A0a();
                                                                        c37236Hl2.A0C = AnonymousClass001.A0t();
                                                                        c37236Hl2.A05 = 12.0f;
                                                                        c37236Hl2.A01 = 12.0f;
                                                                        c37236Hl2.A02 = 2.0f;
                                                                        c37236Hl2.A00 = 6.0f;
                                                                        int iA01 = AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b72);
                                                                        int iA02 = AbstractC41984JtF.A02(contextA0B, R.attr._name_removed__res_0x7f040b6f, C01872._name_removed__res_0x7f180095);
                                                                        c37236Hl2.A05 = AbstractC36436HSr.A01(contextA0B.getResources());
                                                                        c37236Hl2.A01 = contextA0B.getResources().getDimension(C01882._name_removed__res_0x7f19001b);
                                                                        c37236Hl2.A00 = contextA0B.getResources().getDimension(C01882._name_removed__res_0x7f190009);
                                                                        c37236Hl2.A02 = AbstractC36436HSr.A01(contextA0B.getResources());
                                                                        Resources resources = c37236Hl2.getResources();
                                                                        AnonymousClass522 anonymousClass522A05 = AbstractC37094HiR.A05(contextA0B.getTheme(), resources, C01903.sc_arrow_bold);
                                                                        c37236Hl2.A0B = anonymousClass522A05;
                                                                        Drawable drawableMutate = anonymousClass522A05.mutate();
                                                                        c37236Hl2.A0B = drawableMutate;
                                                                        C24750yX.A0F(drawableMutate);
                                                                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                                                                        drawableMutate.setColorFilter(iA01, mode);
                                                                        AnonymousClass522 anonymousClass522A052 = AbstractC37094HiR.A05(contextA0B.getTheme(), resources, C01903.sc_arrow_bold);
                                                                        anonymousClass522A052.mutate();
                                                                        c37236Hl2.A0A = new ClipDrawable(anonymousClass522A052, 5, 1);
                                                                        anonymousClass522A052.setColorFilter(iA02, mode);
                                                                        Paint paint = c37236Hl2.A07;
                                                                        paint.setColor(AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040be0));
                                                                        Paint.Style style = Paint.Style.STROKE;
                                                                        paint.setStyle(style);
                                                                        paint.setStrokeWidth(c37236Hl2.A05);
                                                                        Paint paint2 = c37236Hl2.A08;
                                                                        paint2.setColor(iA02);
                                                                        paint2.setStyle(style);
                                                                        paint2.setStrokeWidth(c37236Hl2.A05 + 1.0f);
                                                                        paint2.setStrokeCap(Paint.Cap.ROUND);
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        List list = c52767Pt3.A01;
                                                                        List list2 = c37236Hl2.A0C;
                                                                        list2.clear();
                                                                        C24750yX.A0F(list);
                                                                        list2.addAll(list);
                                                                        c37236Hl2.A06 = 0;
                                                                        c37236Hl2.invalidate();
                                                                        FaceCaptureProgressView faceCaptureProgressView5 = this.A0A;
                                                                        if (faceCaptureProgressView5 != null) {
                                                                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, AbstractC36435HSq.A0J(AbstractC36437HSs.A0S(faceCaptureProgressView5), C01882._name_removed__res_0x7f190043));
                                                                            FaceCaptureProgressView faceCaptureProgressView6 = this.A0A;
                                                                            if (faceCaptureProgressView6 != null) {
                                                                                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = AbstractC36435HSq.A0J(AbstractC36437HSs.A0S(faceCaptureProgressView6), C01882._name_removed__res_0x7f19001b);
                                                                                LinearLayout linearLayout = this.A03;
                                                                                if (linearLayout != null) {
                                                                                    linearLayout.addView(c37236Hl2, 0, layoutParams);
                                                                                    c37236Hl2.setVisibility(8);
                                                                                    this.A0B = c37236Hl2;
                                                                                    c52767Pt3.A00();
                                                                                    return;
                                                                                }
                                                                                str2 = "messageContainer";
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        HelpButton helpButton4 = this.A0C;
                        if (helpButton4 != null) {
                            helpButton4.setVisibility(8);
                            View view5 = this.A0F;
                            if (view5 != null) {
                                view5.setVisibility(0);
                                textView = this.A06;
                                if (textView != null) {
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
            }
            C24750yX.A0O(str2);
        } else {
            ImageView imageView2 = this.A02;
            if (imageView2 == null) {
                str = "selfieFaceWarning";
                C24750yX.A0O(str);
            } else {
                AbstractC36436HSr.A0y(requireContext(), imageView2, C01892.fb_ic_selfie_eclipse_warning);
                K07.A01(imageView, this, 48);
                ViewOnClickListenerC34509Gah viewOnClickListenerC34509Gah2 = new ViewOnClickListenerC34509Gah(this, 37);
                helpButton = this.A0C;
                String str22 = "helpButton";
                if (helpButton != null) {
                }
                C24750yX.A0O(str22);
            }
        }
        throw C0RU.createAndThrow();
    }
}
