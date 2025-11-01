package com.facebook.widget.popover;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Scroller;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.draggable.widget.DismissibleFrameLayout;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC30289EGt;
import p000X.AbstractC33502Fqg;
import p000X.AbstractC35491g3;
import p000X.AbstractC36436HSr;
import p000X.AbstractC40276J7v;
import p000X.AbstractC41541rq;
import p000X.AbstractC43441vY;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30288EGs;
import p000X.C39200Ij3;
import p000X.C40696JOn;
import p000X.C43411vV;
import p000X.C476427v;
import p000X.C52W;
import p000X.C7YZ;
import p000X.DialogC39088Ifz;
import p000X.ECG;
import p000X.EnumC30325EIh;
import p000X.InterfaceC163477kW;
import p000X.InterfaceC90234Iy;
import p000X.JPK;
import p000X.K18;
import p000X.KR0;
import p000X.KTM;
import p000X.KTN;
import p000X.NE8;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes8.dex */
public abstract class SimplePopoverFragment extends AbstractC48312Ay implements InterfaceC163477kW {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C39200Ij3 A03;
    public Runnable A04;
    public Runnable A05;
    public DismissibleFrameLayout A07;
    public AbstractC40276J7v A08;
    public final C0M4 A0C = C271818c.A00(131190);
    public final C0M4 A0A = C271818c.A00(16618);
    public final C0M4 A0B = C271818c.A00(16658);
    public boolean A06 = true;
    public final C0M4 A09 = C271918d.A00(16396);

    @Override // p000X.C09Z
    public int A0w() {
        return this.A06 ? C01942._name_removed__res_0x7f1f02d4 : C01942._name_removed__res_0x7f1f02d8;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        return new DialogC39088Ifz(this);
    }

    public abstract AbstractC40276J7v A1R();

    @Override // p000X.InterfaceC163477kW
    public C7YZ AXp(NE8 ne8) {
        return new C7YZ(null, AbstractC93734aB.A1C(requireView().getRootView()), AnonymousClass001.A0w());
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        Window window;
        if (this.A06) {
            C39200Ij3 c39200Ij3 = this.A03;
            AnonymousClass066.A00(this.A02);
            c39200Ij3.A0U(C18N.A1X(C1CO.A08(), 36310813182658052L) ? C0RG.A0N : C0RG.A01, 0);
            return true;
        }
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.getAttributes().windowAnimations = this.A01;
        }
        A0z();
        return true;
    }

    @Override // p000X.InterfaceC163477kW
    public String getName() {
        return "chromeless:content:fragment:tag";
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        A0z();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(82750325);
        super.onCreate(bundle);
        this.A02 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        this.A08 = A1R();
        if (!this.A06) {
            this.A05 = new KTM(this);
            C0M4 c0m4 = this.A09;
            ((Handler) c0m4.get()).post(this.A05);
            this.A04 = new KTN(this);
            ((Handler) c0m4.get()).postDelayed(this.A04, 425L);
        }
        C0DX.A08(1972277104, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        C39200Ij3 c39200Ij3;
        int iA02 = C0DX.A02(-528415122);
        ((C52W) this.A0C.get()).A05.A03(this);
        C39200Ij3 c39200Ij32 = new C39200Ij3(getContext());
        c39200Ij32.A00 = 0.0f;
        Integer num = C0RG.A01;
        c39200Ij32.A09 = num;
        c39200Ij32.A06 = C271818c.A00(67668);
        c39200Ij32.A05 = AbstractC22352AkD.A0J(c39200Ij32.getContext(), 114849);
        c39200Ij32.A0T(C01932._name_removed__res_0x7f1e00e8);
        c39200Ij32.A01 = AbstractC36436HSr.A0O(c39200Ij32, R.id._name_removed__res_0x7f0b058b);
        c39200Ij32.A02 = (ViewGroup) c39200Ij32.findViewById(R.id._name_removed__res_0x7f0b08d8);
        c39200Ij32.A03 = AbstractC36436HSr.A0O(c39200Ij32, R.id._name_removed__res_0x7f0b11dd);
        c39200Ij32.A04 = AbstractC22358AkJ.A0N(FbInjector.A00());
        C1CO.A03();
        ((C30288EGs) ECG.A0t(c39200Ij32.A05)).A08 = c39200Ij32;
        C30288EGs c30288EGs = (C30288EGs) ECG.A0t(c39200Ij32.A05);
        Integer num2 = C0RG.A00;
        c30288EGs.A04 = AbstractC30289EGt.A00(num2) | AbstractC30289EGt.A00(num);
        ((C476427v) c39200Ij32.A06.get()).A01(c39200Ij32);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39200Ij32.A07 = this.A08;
        c39200Ij32.A08 = JPK.A01;
        this.A03 = c39200Ij32;
        AnonymousClass066.A00(this.A02);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36310813182658052L)) {
            if (mobileConfigUnsafeContext.Ac4(36310813182723589L)) {
                ((C30288EGs) ECG.A0t(this.A03.A05)).A04 = 0;
            }
            Context context = getContext();
            C24750yX.A0G(context, 1);
            DismissibleFrameLayout dismissibleFrameLayout = new DismissibleFrameLayout(context);
            Context contextA0B = AbstractC93734aB.A0B(dismissibleFrameLayout);
            dismissibleFrameLayout.A01 = (Scroller) C273418w.A0D(C273318u.A01(contextA0B, 114850));
            dismissibleFrameLayout.A03 = C273318u.A01(contextA0B, 114851);
            dismissibleFrameLayout.A06 = new KR0(dismissibleFrameLayout);
            dismissibleFrameLayout.A05 = num2;
            dismissibleFrameLayout.A07 = true;
            dismissibleFrameLayout.A02 = (C30288EGs) AbstractC272018e.A07(context, 114849);
            dismissibleFrameLayout.A00 = (Handler) AbstractC272018e.A05(16396);
            C30288EGs c30288EGs2 = dismissibleFrameLayout.A02;
            if (c30288EGs2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c30288EGs2.A07 = dismissibleFrameLayout;
            c30288EGs2.A08 = dismissibleFrameLayout;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC43441vY.A0Y, 0, 0);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            int i2 = typedArrayObtainStyledAttributes.getInt(0, AbstractC30289EGt.A00(C0RG.A0N));
            int i3 = typedArrayObtainStyledAttributes.getInt(1, 0);
            C30288EGs c30288EGs3 = dismissibleFrameLayout.A02;
            if (c30288EGs3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c30288EGs3.A09 = (EnumC30325EIh) AbstractC33502Fqg.A00.get(i3);
            typedArrayObtainStyledAttributes.recycle();
            C30288EGs c30288EGs4 = dismissibleFrameLayout.A02;
            if (c30288EGs4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c30288EGs4.A04 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A07 = dismissibleFrameLayout;
            dismissibleFrameLayout.addView(this.A03);
            DismissibleFrameLayout dismissibleFrameLayout2 = this.A07;
            dismissibleFrameLayout2.A07 = true;
            dismissibleFrameLayout2.A04 = new C40696JOn(this);
            i = -1688313139;
            c39200Ij3 = dismissibleFrameLayout2;
        } else {
            i = 440269285;
            c39200Ij3 = this.A03;
        }
        C0DX.A08(i, iA02);
        return c39200Ij3;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-79876858);
        super.onDestroy();
        ((C52W) this.A0C.get()).A05.A04(this);
        if (this.A05 != null) {
            ((Handler) this.A09.get()).removeCallbacks(this.A05);
        }
        if (this.A04 != null) {
            ((Handler) this.A09.get()).removeCallbacks(this.A04);
        }
        C0DX.A08(-156282667, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1204264727);
        super.onResume();
        Dialog dialog = this.mDialog;
        if (dialog != null && dialog.getWindow() != null) {
            this.mDialog.getWindow().getAttributes().windowAnimations = 0;
        }
        C0DX.A08(-621761368, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() throws Resources.NotFoundException {
        Window window;
        int iA02 = C0DX.A02(21963309);
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.clearFlags(67108864);
            window.clearFlags(67108864);
            FragmentActivity activity = getActivity();
            AnonymousClass066.A00(activity);
            C43411vV.A02(window, activity.getColor(C01872._name_removed__res_0x7f180225));
            if (this.A00 == 0) {
                window.addFlags(2);
                window.setDimAmount(0.7f);
            } else {
                window.setBackgroundDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1291845632, -16777216}));
            }
            this.A01 = window.getAttributes().windowAnimations;
        }
        if (this.A06) {
            C39200Ij3 c39200Ij3 = this.A03;
            AnonymousClass066.A00(this.A02);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36310813182658052L);
            if (!c39200Ij3.A0A) {
                c39200Ij3.A0A = true;
                Context context = c39200Ij3.getContext();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, AbstractC41541rq.A00(context, zA1X ? C0RG.A00 : C0RG.A0Y));
                animationLoadAnimation.setAnimationListener(new K18(c39200Ij3, 5));
                c39200Ij3.A03.startAnimation(animationLoadAnimation);
            }
        }
        C0DX.A08(-619545821, iA02);
    }
}
