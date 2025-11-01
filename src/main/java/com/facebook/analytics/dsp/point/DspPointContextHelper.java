package com.facebook.analytics.dsp.point;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import java.util.List;
import p000X.C03T;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C3H4;
import p000X.C3KV;
import p000X.C3NV;
import p000X.C3NW;
import p000X.C51062Nr;
import p000X.C51072Ns;
import p000X.C52713Ps5;
import p000X.C53566QOi;
import p000X.C56162f3;
import p000X.InterfaceC75273cm;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public abstract class DspPointContextHelper {
    /* JADX WARN: Removed duplicated region for block: B:132:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(View view, C53566QOi c53566QOi, C56162f3 c56162f3, C52713Ps5 c52713Ps5, C3H4 c3h4, float f, float f2) throws Resources.NotFoundException {
        boolean z;
        int visibility;
        boolean zIsEnabled;
        String string;
        CharSequence text;
        InterfaceC75273cm interfaceC75273cm;
        InterfaceC75273cm interfaceC75273cm2;
        CharSequence contentDescription;
        List listA04;
        String strA00;
        C24750yX.A0G(view, 2);
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b08ba);
        if (tag instanceof Boolean) {
            z = C18O.A1Y(tag, true);
        }
        if (!z && (visibility = view.getVisibility()) != 4 && visibility != 8) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            if (f >= i && f <= i + view.getWidth() && f2 >= i2 && f2 <= i2 + view.getHeight()) {
                C56162f3 c56162f32 = c3h4.A00;
                if (!c56162f32.A01 || (strA00 = C3KV.A00(view)) == null || !c56162f32.A00.contains(strA00)) {
                    boolean z2 = view instanceof LithoView;
                    if (z2 && c3h4.A00.A02) {
                        C51072Ns c51072Ns = C51062Nr.A08;
                        BaseMountingView baseMountingView = (BaseMountingView) view;
                        C24750yX.A0G(baseMountingView, 0);
                        C51062Nr c51062NrA00 = C51072Ns.A00(c51072Ns, baseMountingView.A0e());
                        if (c51062NrA00 != null && (listA04 = c51062NrA00.A04()) != null) {
                            listA04.size();
                        }
                    } else if (view instanceof ViewGroup) {
                        ((ViewGroup) view).getChildCount();
                    }
                    boolean z3 = c56162f3.A04;
                    boolean z4 = c56162f3.A05;
                    boolean z5 = c56162f3.A06;
                    int[] iArr2 = new int[2];
                    view.getLocationOnScreen(iArr2);
                    try {
                        zIsEnabled = view.isEnabled();
                    } catch (NullPointerException unused) {
                        zIsEnabled = false;
                    }
                    String strA002 = C03T.A00(view.getClass());
                    C24750yX.A0F(strA002);
                    float alpha = view.getAlpha();
                    if (z3) {
                        ViewParent parent = view.getParent();
                        C24750yX.A0C(parent);
                        do {
                            if (parent instanceof View) {
                                alpha *= ((View) parent).getAlpha();
                            }
                            parent = parent.getParent();
                        } while (parent != null);
                    }
                    int i3 = iArr2[0];
                    int i4 = iArr2[1];
                    int width = view.getWidth();
                    int height = view.getHeight();
                    String strA003 = C3KV.A00(view);
                    if (strA003 == null) {
                        Object tag2 = view.getTag();
                        strA003 = tag2 != null ? tag2.toString() : null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zIsEnabled);
                    Boolean boolValueOf2 = Boolean.valueOf(view.isSelected());
                    int iHashCode = view.hashCode();
                    if (!z4 || (contentDescription = view.getContentDescription()) == null || contentDescription.length() == 0) {
                        if (!(view instanceof TextView)) {
                            string = null;
                            C24750yX.A0G(strA002, 0);
                            C53566QOi c53566QOi2 = new C53566QOi(c53566QOi, boolValueOf, boolValueOf2, strA002, strA003, string, alpha, i3, i4, width, height, iHashCode, z5);
                            c52713Ps5.A06.add(c53566QOi2);
                            if (!z2) {
                                C56162f3 c56162f33 = c3h4.A00;
                                if (c56162f33.A02) {
                                    C51072Ns c51072Ns2 = C51062Nr.A08;
                                    BaseMountingView baseMountingView2 = (BaseMountingView) view;
                                    C24750yX.A0G(baseMountingView2, 0);
                                    C51062Nr c51062NrA002 = C51072Ns.A00(c51072Ns2, baseMountingView2.A0e());
                                    boolean zA00 = c51062NrA002 != null ? C3H4.A01.A00(c53566QOi2, c56162f33, c52713Ps5, c3h4, c51062NrA002, (LithoView) view, f, f2) : false;
                                    C3NV c3nv = new C3NV();
                                    c3nv.A00 = zA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC75273cm = c3nv;
                                } else {
                                    interfaceC75273cm = C3NW.A00;
                                }
                            }
                            interfaceC75273cm2 = interfaceC75273cm;
                            if (!(interfaceC75273cm2 instanceof C3NV)) {
                                return ((C3NV) interfaceC75273cm2).A00;
                            }
                            if (!(interfaceC75273cm2 instanceof C3NW)) {
                                throw C18N.A16();
                            }
                            if (view instanceof ViewGroup) {
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                                    View childAt = viewGroup.getChildAt(childCount);
                                    C24750yX.A0F(childAt);
                                    if (A00(childAt, c53566QOi2, c56162f3, c52713Ps5, c3h4, f, f2)) {
                                        return true;
                                    }
                                }
                            }
                            return view.isClickable();
                        }
                        text = ((TextView) view).getText();
                    } else {
                        text = view.getContentDescription();
                    }
                    string = text.toString();
                    C24750yX.A0G(strA002, 0);
                    C53566QOi c53566QOi22 = new C53566QOi(c53566QOi, boolValueOf, boolValueOf2, strA002, strA003, string, alpha, i3, i4, width, height, iHashCode, z5);
                    c52713Ps5.A06.add(c53566QOi22);
                    if (!z2) {
                    }
                    interfaceC75273cm2 = interfaceC75273cm;
                    if (!(interfaceC75273cm2 instanceof C3NV)) {
                    }
                }
            }
        }
        return false;
    }
}
