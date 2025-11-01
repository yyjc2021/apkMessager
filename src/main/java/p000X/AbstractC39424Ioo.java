package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ioo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39424Ioo extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "MetaAiBaseLauncherFragment";
    public Drawable A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public AbstractC39424Ioo() {
        C43657Kj1 c43657Kj1 = C43657Kj1.A00;
        Integer num = C0RG.A0C;
        this.A03 = AnonymousClass016.A00(num, C43762Kkk.A01(c43657Kj1, 19));
        this.A02 = C43762Kkk.A00(num, this, 17);
        this.A01 = C43762Kkk.A00(num, this, 15);
    }

    public static C0K4 A01(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43744KkS(obj, i));
    }

    @Override // p000X.AbstractC37438Hqe
    public boolean A0C() {
        AbstractC37436Hqc abstractC37436Hqc;
        Fragment fragmentA0X = getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0e4b);
        if (!(fragmentA0X instanceof AbstractC37436Hqc) || (abstractC37436Hqc = (AbstractC37436Hqc) fragmentA0X) == null) {
            return false;
        }
        return abstractC37436Hqc.A05();
    }

    public final KKK A0D() {
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if (interfaceC44164Ks8A08 instanceof KKK) {
            return (KKK) interfaceC44164Ks8A08;
        }
        return null;
    }

    public EnumC39955Ixc A0E() {
        if (!(this instanceof C39639IsT)) {
            return (EnumC39955Ixc) (this instanceof C39643IsX ? ((C39643IsX) this).A04 : this instanceof C39647Isb ? ((C39647Isb) this).A09 : this instanceof C39567IrH ? ((C39567IrH) this).A01 : this instanceof C39568IrI ? ((C39568IrI) this).A02 : this instanceof C39571IrL ? ((C39571IrL) this).A0B : this instanceof C39644IsY ? ((C39644IsY) this).A06 : this instanceof C39640IsU ? ((C39640IsU) this).A01 : this.A03).getValue();
        }
        EnumC39955Ixc enumC39955Ixc = ((C39639IsT) this).A00;
        if (enumC39955Ixc != null) {
            return enumC39955Ixc;
        }
        C24750yX.A0O("darkModeConfig");
        throw C0RU.createAndThrow();
    }

    public Integer A0F() {
        return ((this instanceof C39652Isg) || (this instanceof C39636IsQ) || (this instanceof C39641IsV) || (this instanceof C39650Ise) || (this instanceof C39635IsP) || (this instanceof C39651Isf) || (this instanceof AbstractC39633IsN) || (this instanceof C39642IsW) || (this instanceof C39637IsR) || (this instanceof C39649Isd) || (this instanceof C39648Isc)) ? C0RG.A0C : C0RG.A01;
    }

    public final void A0G(C42023Ju0 c42023Ju0) {
        KKK kkk;
        C24750yX.A0G(c42023Ju0, 0);
        while (!AbstractC22355AkG.A1a(c42023Ju0, (C0WC) this.A01.getValue())) {
        }
        EnumC40033Iyx enumC40033Iyx = c42023Ju0.A07;
        Integer numValueOf = enumC40033Iyx != null ? Integer.valueOf(JHQ.A00(requireContext(), A0E(), enumC40033Iyx)) : null;
        Drawable drawableA06 = c42023Ju0.A01;
        if (drawableA06 == null) {
            drawableA06 = numValueOf != null ? AbstractC22352AkD.A06(numValueOf.intValue()) : null;
        }
        if (C24750yX.areEqual(this.A00, drawableA06)) {
            return;
        }
        this.A00 = drawableA06;
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if ((interfaceC44164Ks8A08 instanceof KKK) && (kkk = (KKK) interfaceC44164Ks8A08) != null) {
            kkk.A02(drawableA06);
            return;
        }
        View view = this.mView;
        if (view != null) {
            view.setBackground(drawableA06);
        }
    }

    public void A0H(Function0 function0) {
        KKK kkk;
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if (!(interfaceC44164Ks8A08 instanceof KKK) || (kkk = (KKK) interfaceC44164Ks8A08) == null) {
            return;
        }
        kkk.A04(C43762Kkk.A01(function0, 16));
    }

    public void A0I(Function1 function1) {
        KKK kkk;
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if (!(interfaceC44164Ks8A08 instanceof KKK) || (kkk = (KKK) interfaceC44164Ks8A08) == null) {
            return;
        }
        kkk.A05(function1);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(217303657);
        C24750yX.A0G(layoutInflater, 0);
        int iIntValue = A0F().intValue();
        if (iIntValue == 0) {
            i = C01932._name_removed__res_0x7f1e043d;
        } else if (iIntValue == 1) {
            i = C01932._name_removed__res_0x7f1e043b;
        } else {
            if (iIntValue != 2) {
                C0zg c0zgA16 = C18N.A16();
                C0DX.A08(-1664159261, iA02);
                throw c0zgA16;
            }
            i = C01932._name_removed__res_0x7f1e043c;
        }
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, i, false);
        C0DX.A08(636327958, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        ViewGroup viewGroup = (ViewGroup) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0e4d);
        EnumC39955Ixc enumC39955IxcA0E = A0E();
        C43762Kkk c43762KkkA01 = C43762Kkk.A01(this, 18);
        C24750yX.A0G(enumC39955IxcA0E, 1);
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A09.getValue();
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        LithoView lithoViewA01 = AbstractC41938Js5.A01(contextRequireContext, this, AbstractC41938Js5.A02(contextRequireContext2, interfaceC44164Ks8A08 instanceof KKK ? interfaceC44164Ks8A08 : null, anonymousClass473, c43762KkkA01), enumC39955IxcA0E);
        viewGroup.removeAllViews();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        if (((C42023Ju0) ((C0WC) this.A01.getValue()).getValue()).A0F) {
            viewGroup.addView(lithoViewA01, layoutParams);
        }
    }
}
