package p000X;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;

/* renamed from: X.HxB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37771HxB extends C62082rd {
    public static final Interpolator A07 = new PathInterpolator(0.17f, 0.17f, 0.0f, 1.0f);
    public static final String __redex_internal_original_name = "MsgConsentFlowScreenFragment";
    public ViewGroup A00;
    public ViewGroup A01;
    public C40186J4a A02;
    public C118825ig A03;
    public Dialog A04;
    public String A05;
    public String A06;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String string = requireArguments().getString("prompt_id");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        this.A05 = string;
        C40186J4a c40186J4a = (C40186J4a) D2U.A01.get(string);
        if (c40186J4a != null) {
            this.A02 = c40186J4a;
            return;
        }
        String str = this.A05;
        if (str == null) {
            C24750yX.A0O("promptId");
            throw C0RU.createAndThrow();
        }
        AbstractC47338MgR.A00(this, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0111  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        View viewOnCreateView;
        int i2;
        int iA02 = C0DX.A02(418830917);
        C24750yX.A0G(layoutInflater, 0);
        C40186J4a c40186J4a = this.A02;
        String str = "promptDisplayParameter";
        if (c40186J4a != null) {
            HYD hyd = c40186J4a.A01;
            if (hyd == null) {
                viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
                i2 = -831490279;
            } else {
                Context contextRequireContext = requireContext();
                C40186J4a c40186J4a2 = this.A02;
                if (c40186J4a2 != null) {
                    HTZ htz = c40186J4a2.A02;
                    if (htz != null) {
                        int iA00 = JF2.A00(contextRequireContext, htz.B0l(140));
                        boolean zA01 = C0BV.A01(iA00);
                        String strA0G = htz.A0G();
                        if (strA0G != null) {
                            this.A06 = strA0G;
                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
                            LD7 ld7A00 = LGQ.A00(this, (C47653Mly) AbstractC272018e.A05(66311), AbstractC165627oS.A0o(AbstractC22354AkF.A0U(contextRequireContext)), null, null, 24);
                            C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
                            C29Y c29y = C29X.A02;
                            this.A01 = LithoView.A01(contextRequireContext, AbstractC165607oQ.A0X(c26uA01, new HYK(null, AbstractC165637oT.A0P(null, C0RG.A01, 0), hyd, ld7A00, new C42747KJu(this, 4), null)));
                            ConstraintLayout constraintLayout = new ConstraintLayout(contextRequireContext);
                            this.A00 = constraintLayout;
                            AbstractC22355AkG.A15(constraintLayout, -1);
                            str = "containerView";
                            if (C24750yX.areEqual(htz.A0F(), "cds")) {
                                AbstractC272018e.A05(115549);
                                int iA002 = C36830Hdz.A00(zA01, true);
                                C36830Hdz c36830Hdz = new C36830Hdz(contextRequireContext, AbstractC36863HeY.A00(0.0f), 0.08f, C36830Hdz.A00(zA01, true));
                                ViewGroup viewGroup4 = this.A00;
                                if (viewGroup4 != null) {
                                    AbstractC165617oR.A11(viewGroup4, iA002);
                                    ViewGroup viewGroup5 = this.A00;
                                    if (viewGroup5 != null) {
                                        viewGroup5.addView(c36830Hdz);
                                        viewGroup2 = this.A00;
                                        if (viewGroup2 != null) {
                                            ViewGroup viewGroup6 = this.A01;
                                            if (viewGroup6 != null) {
                                                viewGroup2.addView(viewGroup6, new ViewGroup.LayoutParams(-1, -1));
                                                if (Build.VERSION.SDK_INT < 35 || requireContext().getApplicationInfo().targetSdkVersion < 35) {
                                                    C22464Am4 c22464Am4 = new C22464Am4(this, 32);
                                                    viewGroup3 = this.A00;
                                                    if (viewGroup3 != null) {
                                                        DialogC37019HhE dialogC37019HhE = new DialogC37019HhE(contextRequireContext, hyd, htz.AnO(35), c22464Am4);
                                                        dialogC37019HhE.setCancelable(false);
                                                        dialogC37019HhE.setContentView(viewGroup3, new ViewGroup.LayoutParams(-1, -1));
                                                        this.A04 = dialogC37019HhE;
                                                        Window window = dialogC37019HhE.getWindow();
                                                        if (window != null) {
                                                            View decorView = window.getDecorView();
                                                            AbstractC22355AkG.A15(decorView, -1);
                                                            decorView.setPadding(0, 0, 0, 0);
                                                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                                                            layoutParams.copyFrom(window.getAttributes());
                                                            ((ViewGroup.LayoutParams) layoutParams).width = -1;
                                                            ((ViewGroup.LayoutParams) layoutParams).height = -1;
                                                            window.setAttributes(layoutParams);
                                                            window.setDimAmount(0.0f);
                                                            if (C24750yX.areEqual(htz.A0F(), "cds")) {
                                                                ViewGroup viewGroup7 = this.A01;
                                                                if (viewGroup7 != null) {
                                                                    if (Build.VERSION.SDK_INT >= 30) {
                                                                        window.setDecorFitsSystemWindows(false);
                                                                    } else {
                                                                        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1280);
                                                                    }
                                                                    C0B9.A00(viewGroup7, new C48873NcU(1));
                                                                    C43411vV.A02(window, 0);
                                                                }
                                                                str = "contentView";
                                                            } else {
                                                                C43411vV.A02(window, iA00);
                                                            }
                                                            AbstractC43401vU.A03(window, iA00);
                                                            C11670Vf c11670Vf = new C11670Vf(window.getDecorView(), window);
                                                            boolean z = !zA01;
                                                            c11670Vf.A01(z);
                                                            c11670Vf.A02(z);
                                                        }
                                                        viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
                                                        i2 = -1563872198;
                                                    }
                                                } else {
                                                    ViewGroup viewGroup8 = this.A00;
                                                    if (viewGroup8 != null) {
                                                        viewGroup8.setOnApplyWindowInsetsListener(ViewOnApplyWindowInsetsListenerC42189Jz8.A00);
                                                        C22464Am4 c22464Am42 = new C22464Am4(this, 32);
                                                        viewGroup3 = this.A00;
                                                        if (viewGroup3 != null) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                str = "contentView";
                                            }
                                        }
                                    }
                                }
                            } else {
                                ViewGroup viewGroup9 = this.A00;
                                if (viewGroup9 != null) {
                                    AbstractC165617oR.A11(viewGroup9, iA00);
                                    viewGroup2 = this.A00;
                                    if (viewGroup2 != null) {
                                    }
                                }
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = 261637143;
                        }
                    } else {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = -1831608768;
                    }
                    C0DX.A08(i, iA02);
                    throw illegalStateExceptionA0P;
                }
            }
            C0DX.A08(i2, iA02);
            return viewOnCreateView;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        float[] fArrA1Y;
        String str;
        String str2;
        int iA02 = C0DX.A02(-1836120255);
        super.onStart();
        if (this.A04 != null) {
            Context contextRequireContext = requireContext();
            Dialog dialog = this.A04;
            if (dialog == null) {
                str2 = "fullScreenDialog";
            } else {
                ViewGroup viewGroup = this.A01;
                if (viewGroup == null) {
                    str2 = "contentView";
                } else {
                    String str3 = this.A06;
                    if (str3 == null) {
                        str2 = "screenType";
                    } else {
                        Interpolator interpolator = A07;
                        C24750yX.A0G(interpolator, 5);
                        if (!dialog.isShowing()) {
                            dialog.show();
                            if (str3.equals("screen")) {
                                fArrA1Y = AbstractC36435HSq.A1Y();
                                fArrA1Y[0] = C18O.A08(contextRequireContext).widthPixels;
                                fArrA1Y[1] = 0.0f;
                                str = "translationX";
                            } else if (str3.equals("modal")) {
                                fArrA1Y = AbstractC36435HSq.A1Y();
                                fArrA1Y[0] = C18O.A08(contextRequireContext).heightPixels;
                                fArrA1Y[1] = 0.0f;
                                str = "translationY";
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, str, fArrA1Y);
                            objectAnimatorOfFloat.setDuration(280L);
                            objectAnimatorOfFloat.setInterpolator(interpolator);
                            C0ID.A00(objectAnimatorOfFloat);
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        C0DX.A08(859883900, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        FragmentActivity activity;
        float[] fArrA1Y;
        String str;
        String str2;
        int iA02 = C0DX.A02(538175089);
        if (this.A04 != null && this.mRemoving && (activity = getActivity()) != null && !activity.isDestroyed()) {
            Context contextRequireContext = requireContext();
            FragmentActivity activity2 = getActivity();
            Dialog dialog = this.A04;
            if (dialog == null) {
                str2 = "fullScreenDialog";
            } else {
                ViewGroup viewGroup = this.A01;
                if (viewGroup == null) {
                    str2 = "contentView";
                } else {
                    String str3 = this.A06;
                    if (str3 == null) {
                        str2 = "screenType";
                    } else {
                        Interpolator interpolator = A07;
                        C24750yX.A0G(interpolator, 6);
                        C42044JuV c42044JuV = new C42044JuV(activity2, dialog, 1);
                        if (str3.equals("screen")) {
                            fArrA1Y = AbstractC36435HSq.A1Y();
                            fArrA1Y[0] = 0.0f;
                            fArrA1Y[1] = C18O.A08(contextRequireContext).widthPixels;
                            str = "translationX";
                        } else if (str3.equals("modal")) {
                            fArrA1Y = AbstractC36435HSq.A1Y();
                            fArrA1Y[0] = 0.0f;
                            fArrA1Y[1] = C18O.A08(contextRequireContext).heightPixels;
                            str = "translationY";
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, str, fArrA1Y);
                        objectAnimatorOfFloat.setDuration(200L);
                        objectAnimatorOfFloat.setInterpolator(interpolator);
                        objectAnimatorOfFloat.addListener(c42044JuV);
                        C0ID.A00(objectAnimatorOfFloat);
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        super.onStop();
        C0DX.A08(1048510602, iA02);
    }
}
