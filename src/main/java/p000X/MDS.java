package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebookpay.widget.navibar.NavigationBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes9.dex */
public final class MDS extends AbstractC37359Hoh {
    public static final /* synthetic */ C0K8[] A0W = {new C0R7(MDS.class, "headerTitle", "getHeaderTitle()Ljava/lang/String;", 0), new C0R7(MDS.class, "headerIcon", "getHeaderIcon()Lcom/facebookpay/widget/style/Icon;", 0), new C0R7(MDS.class, "headerLeftIconButtonIcon", "getHeaderLeftIconButtonIcon()Lcom/facebookpay/widget/style/Icon;", 0), new C0R7(MDS.class, "isLeftProfileIcon", "isLeftProfileIcon()Z", 0), new C0R7(MDS.class, "headerLeftTextButtonText", "getHeaderLeftTextButtonText()Ljava/lang/String;", 0), new C0R7(MDS.class, "headerRightIconButtonIcon", "getHeaderRightIconButtonIcon()Lcom/facebookpay/widget/style/Icon;", 0), new C0R7(MDS.class, "headerRightTextButtonText", "getHeaderRightTextButtonText()Ljava/lang/String;", 0), new C0R7(MDS.class, "isRightProfileIcon", "isRightProfileIcon()Z", 0), new C0R7(MDS.class, "headerRightTextButtonEnable", "getHeaderRightTextButtonEnable()Z", 0), new C0R7(MDS.class, "headerClickableActionsEnable", "getHeaderClickableActionsEnable()Z", 0), new C0R7(MDS.class, "progressIconShow", "getProgressIconShow()Z", 0), new C0R7(MDS.class, "headerLeftIconButtonOnClickListener", "getHeaderLeftIconButtonOnClickListener()Landroid/view/View$OnClickListener;", 0), new C0R7(MDS.class, "headerLeftTextButtonOnClickListener", "getHeaderLeftTextButtonOnClickListener()Landroid/view/View$OnClickListener;", 0), new C0R7(MDS.class, "headerRightIconButtonOnClickListener", "getHeaderRightIconButtonOnClickListener()Landroid/view/View$OnClickListener;", 0), new C0R7(MDS.class, "headerRightTextButtonOnClickListener", "getHeaderRightTextButtonOnClickListener()Landroid/view/View$OnClickListener;", 0), new C0R7(MDS.class, "headerLeftTextButtonHint", "getHeaderLeftTextButtonHint()Ljava/lang/String;", 0), new C0R7(MDS.class, "headerLeftIconButtonHint", "getHeaderLeftIconButtonHint()Ljava/lang/String;", 0), new C0R7(MDS.class, "headerRightIconButtonHint", "getHeaderRightIconButtonHint()Ljava/lang/String;", 0), new C0R7(MDS.class, "headerRightTextButtonHint", "getHeaderRightTextButtonHint()Ljava/lang/String;", 0), new C0R7(MDS.class, "headerDividerVisible", "getHeaderDividerVisible()Z", 0), new C0R7(MDS.class, "isLandscape", "isLandscape()Z", 0)};
    public static final String __redex_internal_original_name = "FBPayBottomSheetDialogFragment";
    public FrameLayout A00;
    public ImageView A01;
    public ProgressBar A02;
    public ConstraintLayout A03;
    public ConstraintLayout A04;
    public NavigationBar A05;
    public boolean A06;
    public Bundle A07;
    public ContextThemeWrapper A08;
    public Fragment A09;
    public final InterfaceC23460v8 A0B;
    public final InterfaceC23460v8 A0D;
    public final InterfaceC23460v8 A0F;
    public final InterfaceC23460v8 A0G;
    public final InterfaceC23460v8 A0H;
    public final InterfaceC23460v8 A0I;
    public final InterfaceC23460v8 A0J;
    public final InterfaceC23460v8 A0K;
    public final InterfaceC23460v8 A0L;
    public final InterfaceC23460v8 A0M;
    public final InterfaceC23460v8 A0O;
    public final InterfaceC23460v8 A0P;
    public final InterfaceC23460v8 A0Q;
    public final InterfaceC23460v8 A0R;
    public final InterfaceC23460v8 A0S;
    public final InterfaceC23460v8 A0T;
    public final InterfaceC23460v8 A0U;
    public final InterfaceC23460v8 A0V;
    public String A0A = "";
    public final InterfaceC23460v8 A0N = new U5B(this, 11);
    public final InterfaceC23460v8 A0C = new U5B(this, 14);
    public final InterfaceC23460v8 A0E = new U5B(this, 15);

    public MDS() {
        Boolean boolA0g = C18N.A0g();
        this.A0P = new U5B(this, boolA0g, 16);
        this.A0H = new U5B(this, 17);
        this.A0J = new U5B(this, 18);
        this.A0M = new U5B(this, 19);
        this.A0Q = new U5B(this, boolA0g, 20);
        this.A0U = new U5B(this, boolA0g, 21);
        this.A0R = new U5B(this, boolA0g, 1);
        this.A0V = new U5B(this, boolA0g, 2);
        this.A0F = new U5B(this, 3);
        this.A0S = new U5B(this, 4);
        this.A0T = new U5B(this, 5);
        this.A0L = new U5B(this, 6);
        this.A0G = new U5B(this, 7);
        this.A0D = new U5B(this, 8);
        this.A0I = new U5B(this, 9);
        this.A0K = new U5B(this, 10);
        this.A0B = new U5B(this, boolA0g, 12);
        this.A0O = new U5B(this, boolA0g, 13);
    }

    @Override // p000X.C09Z
    public int A0w() {
        if (requireArguments().containsKey("STYLE_RES")) {
            return requireArguments().getInt("STYLE_RES");
        }
        C95914eP.A04().A02(14);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC37359Hoh, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC39307Imf dialogC39307Imf = new DialogC39307Imf(requireContext(), this, requireArguments().getInt("STYLE_RES"));
        dialogC39307Imf.setOnShowListener(new DialogInterfaceOnShowListenerC36994Hgi(this, 5));
        return dialogC39307Imf;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1301915478);
        C24750yX.A0G(layoutInflater, 0);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(requireContext(), A0w());
        this.A08 = contextThemeWrapper;
        View viewInflate = layoutInflater.cloneInContext(contextThemeWrapper).inflate(R.layout._name_removed__res_0x7f0e0005, viewGroup, false);
        C0DX.A08(1967154109, iA02);
        return viewInflate;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        String str = this.A0A;
        if (str.length() > 0) {
            bundle.putString("SAVED_INSTANCE_FRAGMENT_ID_KEY", str);
        }
        Bundle bundle2 = this.A07;
        if (bundle2 != null) {
            bundle.putBundle("SAVED_INSTANCE_FRAGMENT_BUNDLE_KEY", bundle2);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String string;
        Bundle bundleA0G;
        boolean z;
        C24750yX.A0G(view, 0);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.requireViewById(R.id._name_removed__res_0x7f0b02cd);
        C24750yX.A0G(constraintLayout, 0);
        this.A04 = constraintLayout;
        this.A05 = (NavigationBar) view.requireViewById(R.id._name_removed__res_0x7f0b02d2);
        this.A01 = AbstractC36436HSr.A0Q(view, R.id._name_removed__res_0x7f0b02cf);
        this.A00 = (FrameLayout) view.requireViewById(R.id._name_removed__res_0x7f0b058c);
        this.A02 = (ProgressBar) view.requireViewById(R.id._name_removed__res_0x7f0b1506);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.requireViewById(R.id._name_removed__res_0x7f0b178c);
        C24750yX.A0G(constraintLayout2, 0);
        this.A03 = constraintLayout2;
        if (this.A06) {
            NavigationBar navigationBar = this.A05;
            if (navigationBar != null) {
                navigationBar.setVisibility(8);
                z = false;
            } else {
                z = true;
            }
            this.A06 = z;
        }
        ConstraintLayout constraintLayout3 = this.A04;
        if (constraintLayout3 != null) {
            C40984JaE c40984JaEA04 = C95914eP.A04();
            Context contextRequireContext = requireContext();
            Drawable drawable = requireContext().getDrawable(C01903.fbpay_widget_bottom_sheet_background);
            if (drawable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C40984JaE c40984JaEA042 = C95914eP.A04();
            requireContext();
            constraintLayout3.setBackground(c40984JaEA04.A05(contextRequireContext, drawable, C40984JaE.A00(c40984JaEA042).BHB()));
            ImageView imageView = this.A01;
            if (imageView != null) {
                C40984JaE c40984JaEA043 = C95914eP.A04();
                Context contextRequireContext2 = requireContext();
                Drawable drawable2 = requireContext().getDrawable(C01903.widget_bottom_sheet_drag_handle_shape);
                if (drawable2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C40984JaE c40984JaEA044 = C95914eP.A04();
                requireContext();
                imageView.setBackground(c40984JaEA043.A05(contextRequireContext2, drawable2, C40984JaE.A00(c40984JaEA044).BIN()));
                Dialog dialog = this.mDialog;
                if (dialog instanceof DialogC36869Hee) {
                    BottomSheetBehavior bottomSheetBehaviorA06 = ((DialogC36869Hee) dialog).A06();
                    C24750yX.A0C(bottomSheetBehaviorA06);
                    bottomSheetBehaviorA06.A0B(3);
                }
                Fragment fragmentA00 = this.A09;
                if (fragmentA00 == null) {
                    if (bundle == null || (string = bundle.getString("SAVED_INSTANCE_FRAGMENT_ID_KEY")) == null) {
                        string = "";
                    }
                    this.A0A = string;
                    if (bundle == null || (bundleA0G = bundle.getBundle("SAVED_INSTANCE_FRAGMENT_BUNDLE_KEY")) == null) {
                        bundleA0G = C18N.A0G();
                    }
                    this.A07 = bundleA0G;
                    C155867Sk c155867SkA08 = C95914eP.A08();
                    String str2 = this.A0A;
                    Bundle bundle2 = this.A07;
                    if (bundle2 == null) {
                        str = "fragmentBundle";
                    } else {
                        C24750yX.A0G(str2, 0);
                        fragmentA00 = ((AbstractC46915MWd) c155867SkA08.A07.get()).A00(bundle2, str2);
                        this.A09 = fragmentA00;
                    }
                }
                C0X0 childFragmentManager = getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                C09V.A04(this);
                fragmentA00.setTargetFragment(null, this.mTargetRequestCode);
                C0A7 c0a7A0F = ECF.A0F(childFragmentManager);
                c0a7A0F.A0T(fragmentA00, "BOTTOM_SHEET_CONTENT_FRAGMENT_TAG", R.id._name_removed__res_0x7f0b058c);
                c0a7A0F.A0X(null);
                c0a7A0F.A06();
                return;
            }
            str = "viewDragHandle";
        } else {
            str = "viewContainer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
