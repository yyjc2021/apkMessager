package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.facebook.messaging.expandablecomponent.ExpandableBottomSheetContainer;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.p057ui.SwipeableSavedRepliesTrayKeyboardView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ii6 */
/* loaded from: classes8.dex */
public abstract class AbstractC39182Ii6 extends C39187IiC {
    public int A00;
    public VelocityTracker A01;
    public View.OnClickListener A02;
    public J4F A03;
    public ExpandableBottomSheetContainer A04;
    public InterfaceC44273Ktu A05;
    public C39187IiC A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC39182Ii6(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = K09.A00(this, 55);
        A06(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A02(AbstractC39182Ii6 abstractC39182Ii6) {
        View viewFindViewById;
        if (AbstractC31971Xk.A00(abstractC39182Ii6.getContext())) {
            View viewFindViewById2 = abstractC39182Ii6.getRootView().findViewById(R.id._name_removed__res_0x7f0b1344);
            viewFindViewById = viewFindViewById2 != null ? AbstractC36438HSt.A0S(viewFindViewById2) : abstractC39182Ii6.getRootView().findViewById(R.id._name_removed__res_0x7f0b058b);
            if (viewFindViewById == null) {
            }
        } else {
            viewFindViewById = abstractC39182Ii6.getRootView().findViewById(android.R.id.content);
            if (viewFindViewById == null) {
                return 0;
            }
        }
        return Build.VERSION.SDK_INT >= 35 ? AbstractC36439HSu.A05(viewFindViewById) : viewFindViewById.getHeight();
    }

    public static final void A03(View view, AbstractC39182Ii6 abstractC39182Ii6) {
        abstractC39182Ii6.A08(false);
        if (view.getParent() != abstractC39182Ii6) {
            abstractC39182Ii6.A0U(view, new FrameLayout.LayoutParams(view.getWidth(), abstractC39182Ii6.A0V(), 85));
            InterfaceC44273Ktu interfaceC44273Ktu = abstractC39182Ii6.A05;
            if (interfaceC44273Ktu != null) {
                interfaceC44273Ktu.D4n(16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(View view, AbstractC39182Ii6 abstractC39182Ii6) {
        View viewFindViewById;
        if (view != null) {
            if (abstractC39182Ii6.A06 == null) {
                Context context = abstractC39182Ii6.getContext();
                abstractC39182Ii6.A06 = new C39187IiC(context);
                if (AbstractC31971Xk.A00(context)) {
                    View viewFindViewById2 = abstractC39182Ii6.getRootView().findViewById(R.id._name_removed__res_0x7f0b1344);
                    viewFindViewById = viewFindViewById2 != null ? AbstractC36438HSt.A0S(viewFindViewById2) : abstractC39182Ii6.getRootView().findViewById(R.id._name_removed__res_0x7f0b058b);
                    if (viewFindViewById == null) {
                    }
                    ((ViewGroup) viewFindViewById).addView(abstractC39182Ii6.A06);
                } else {
                    viewFindViewById = abstractC39182Ii6.getRootView().findViewById(android.R.id.content);
                    if (viewFindViewById == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ((ViewGroup) viewFindViewById).addView(abstractC39182Ii6.A06);
                }
            }
            if (view.getParent() != abstractC39182Ii6.A06) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight(), 85);
                C39187IiC c39187IiC = abstractC39182Ii6.A06;
                if (c39187IiC != null) {
                    c39187IiC.A0U(view, layoutParams);
                }
            }
        }
    }

    private final void A05(InterfaceC44272Ktt interfaceC44272Ktt, int i) {
        ExpandableBottomSheetContainer expandableBottomSheetContainer;
        ViewGroup.LayoutParams layoutParams;
        if (this.A04 == null || i < A0V() || i > A02(this) || (expandableBottomSheetContainer = this.A04) == null || (layoutParams = expandableBottomSheetContainer.getLayoutParams()) == null) {
            return;
        }
        int i2 = layoutParams.height;
        boolean z = false;
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(i2, i);
        valueAnimatorA0R.setDuration(250L);
        valueAnimatorA0R.addUpdateListener(new C42061Jum(layoutParams, this, 0));
        if (i < i2 || i == A0V()) {
            z = true;
            AbstractC1072652a.A01(this.A04);
        }
        valueAnimatorA0R.addListener(new C42047JuY(0, interfaceC44272Ktt, this, z));
        C0ID.A00(valueAnimatorA0R);
    }

    public static final void A06(AbstractC39182Ii6 abstractC39182Ii6) {
        abstractC39182Ii6.A0T(C01932._name_removed__res_0x7f1e01e0);
        abstractC39182Ii6.A04 = (ExpandableBottomSheetContainer) AbstractC07540Bh.A02(abstractC39182Ii6, R.id._name_removed__res_0x7f0b07e3);
    }

    public static final void A07(AbstractC39182Ii6 abstractC39182Ii6, float f) {
        ViewGroup.LayoutParams layoutParams;
        J4F j4f = abstractC39182Ii6.A03;
        if (j4f != null) {
            int i = (int) (f * j4f.A00);
            View view = j4f.A02;
            if (view == null || view.getLayoutParams() == null || (layoutParams = view.getLayoutParams()) == null) {
                return;
            }
            layoutParams.height = i;
            view.setLayoutParams(layoutParams);
            view.requestLayout();
        }
    }

    private final void A08(boolean z) {
        J4F j4f = this.A03;
        if (j4f != null) {
            View view = j4f.A02;
            ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R((view == null || view.getLayoutParams() == null) ? j4f.A01 != null ? j4f.A00 : 0 : view.getLayoutParams().height, z ? j4f.A00 : 0);
            valueAnimatorA0R.setDuration(250L);
            C36458HTw.A03(valueAnimatorA0R, j4f, 13);
            C0ID.A00(valueAnimatorA0R);
        }
    }

    public final int A0V() {
        if (getParent() == null) {
            return 0;
        }
        return AbstractC36438HSt.A0S(this).getHeight();
    }

    public void A0W() {
        ExpandableBottomSheetContainer expandableBottomSheetContainer = this.A04;
        if (expandableBottomSheetContainer != null) {
            A03(expandableBottomSheetContainer, this);
        }
        C39187IiC c39187IiC = this.A06;
        if (c39187IiC != null) {
            post(new KRR(c39187IiC));
            this.A06 = null;
        }
    }

    public void A0X() {
        if (this instanceof IYR) {
            IYR iyr = (IYR) this;
            AbstractC36439HSu.A19(iyr);
            SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = iyr.A01;
            J6S j6s = swipeableMediaTrayContainerView.A05;
            if (j6s == null) {
                C24750yX.A0O("folderController");
                throw C0RU.createAndThrow();
            }
            j6s.A05.Bws();
            C39195Iiq c39195IiqA0U = swipeableMediaTrayContainerView.A0U();
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c39195IiqA0U.A0a.A02;
            if (dialogInterfaceC37358Hog != null) {
                dialogInterfaceC37358Hog.dismiss();
            }
            DialogC37024HhJ dialogC37024HhJ = c39195IiqA0U.A04;
            if (dialogC37024HhJ != null) {
                dialogC37024HhJ.dismiss();
            }
        }
    }

    public void A0Y() {
        if (AbstractC31971Xk.A00(getContext())) {
            ExpandableBottomSheetContainer expandableBottomSheetContainer = this.A04;
            if (expandableBottomSheetContainer != null) {
                A03(expandableBottomSheetContainer, this);
            }
            C39187IiC c39187IiC = this.A06;
            if (c39187IiC != null) {
                post(new KRR(c39187IiC));
                this.A06 = null;
            }
        }
    }

    public final void A0Z(View view, View view2) {
        String str;
        ViewGroup viewGroup;
        ExpandableBottomSheetContainer expandableBottomSheetContainer = this.A04;
        if (expandableBottomSheetContainer != null && view != null) {
            CustomFrameLayout customFrameLayout = expandableBottomSheetContainer.A02;
            if (customFrameLayout != null) {
                customFrameLayout.addView(view);
                if (view2 != null) {
                    ViewParent parent = view2.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        viewGroup.removeView(view2);
                    }
                    CustomFrameLayout customFrameLayout2 = expandableBottomSheetContainer.A03;
                    if (customFrameLayout2 == null) {
                        str = "headerContainer";
                    } else {
                        customFrameLayout2.addView(view2);
                    }
                }
                expandableBottomSheetContainer.setOnTouchListener(new K0Z(AbstractC36439HSu.A0H(this), this));
            } else {
                str = "contentContainer";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        Context context = getContext();
        J4F j4f = new J4F();
        j4f.A01 = context;
        j4f.A02 = view2;
        if (context != null) {
            j4f.A00 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = j4f;
        A07(this, 0.0f);
    }

    public final void A0a(EditText editText, InterfaceC44271Kts interfaceC44271Kts, InterfaceC44273Ktu interfaceC44273Ktu) {
        this.A05 = interfaceC44273Ktu;
        if (editText != null) {
            editText.setFocusable(false);
            editText.setOnClickListener(this.A02);
            K0B k0b = new K0B();
            k0b.A00 = interfaceC44271Kts;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            editText.setOnFocusChangeListener(k0b);
        }
    }

    public void A0b(InterfaceC44272Ktt interfaceC44272Ktt, boolean z) {
        boolean z2;
        if (z) {
            A05(interfaceC44272Ktt, A0V());
            z2 = false;
        } else {
            A05(interfaceC44272Ktt, A02(this));
            z2 = true;
        }
        A08(z2);
    }

    public void A0c(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        ExpandableBottomSheetContainer expandableBottomSheetContainer = this.A04;
        if (expandableBottomSheetContainer != null) {
            int iBHB = migColorScheme.BHB();
            int iAsk = migColorScheme.Ask();
            View view = expandableBottomSheetContainer.A00;
            String str = "handleContainer";
            if (view != null) {
                AbstractC165617oR.A11(view, iBHB);
                CustomFrameLayout customFrameLayout = expandableBottomSheetContainer.A03;
                if (customFrameLayout == null) {
                    str = "headerContainer";
                } else {
                    AbstractC165617oR.A11(customFrameLayout, iBHB);
                    CustomFrameLayout customFrameLayout2 = expandableBottomSheetContainer.A02;
                    if (customFrameLayout2 != null) {
                        AbstractC165617oR.A11(customFrameLayout2, iBHB);
                        View view2 = expandableBottomSheetContainer.A00;
                        if (view2 != null) {
                            AbstractC165617oR.A11(AbstractC07540Bh.A02(view2, R.id._name_removed__res_0x7f0b09b7), iAsk);
                            return;
                        }
                    } else {
                        str = "contentContainer";
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public void A0d(boolean z) {
        if (this instanceof IYR) {
            SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = ((IYR) this).A01;
            if (z) {
                swipeableMediaTrayContainerView.A0U().A0V(C0RG.A00);
            }
        }
    }

    public void A0e(boolean z) {
        if (z) {
            AbstractC1072652a.A01(this.A04);
        }
    }

    public boolean A0f() {
        if (this instanceof SwipeableSavedRepliesTrayKeyboardView) {
            return ((SwipeableSavedRepliesTrayKeyboardView) this).A02.A0W();
        }
        if (!(this instanceof IYR)) {
            return A0h();
        }
        IYR iyr = (IYR) this;
        return iyr.A01.A0Z(AbstractC36439HSu.A0H(iyr));
    }

    public final boolean A0g() {
        ExpandableBottomSheetContainer expandableBottomSheetContainer = this.A04;
        return expandableBottomSheetContainer != null && expandableBottomSheetContainer.getParent() == this;
    }

    public final boolean A0h() {
        if (A0g()) {
            return false;
        }
        A0e(false);
        A0b(null, true);
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        int iA06 = C0DX.A06(-447977464);
        super.onSizeChanged(i, i2, i3, i4);
        ExpandableBottomSheetContainer expandableBottomSheetContainer = this.A04;
        if (expandableBottomSheetContainer != null && (layoutParams = expandableBottomSheetContainer.getLayoutParams()) != null) {
            if (i != i3) {
                layoutParams.width = i;
            }
            layoutParams.height = A0V();
            expandableBottomSheetContainer.requestLayout();
        }
        C0DX.A0C(-1229570507, iA06);
    }
}
