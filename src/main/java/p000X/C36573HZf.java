package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R$color.C01872;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.HZf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36573HZf implements InterfaceC11400Ue {

    /* renamed from: $t */
    public final int f2161$t;
    public final Object A00;

    public C36573HZf(Object obj, int i) {
        this.f2161$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        int i;
        int i2;
        boolean z2;
        C0A1 c0a1A0G = c0a1;
        switch (this.f2161$t) {
            case 0:
                C08290Eo c08290Eo = c0a1A0G.A00;
                int i3 = c08290Eo.A0B().A03;
                HZ0 hz0 = (HZ0) this.A00;
                int i4 = c08290Eo.A0B().A03;
                ActionBarContextView actionBarContextView = hz0.A0M;
                if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    z = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(hz0.A0M);
                    z = true;
                    if (hz0.A0M.isShown()) {
                        if (hz0.A05 == null) {
                            hz0.A05 = AbstractC36435HSq.A0Y();
                            hz0.A06 = AbstractC36435HSq.A0Y();
                        }
                        Rect rect = hz0.A05;
                        Rect rect2 = hz0.A06;
                        rect.set(c08290Eo.A0B().A01, c08290Eo.A0B().A03, c08290Eo.A0B().A02, c08290Eo.A0B().A00);
                        JJV.A00(rect, rect2, hz0.A09);
                        int i5 = rect.top;
                        int i6 = rect.left;
                        int i7 = rect.right;
                        C0A1 c0a1A00 = AbstractC09630Lu.A00(hz0.A09);
                        if (c0a1A00 == null) {
                            i = 0;
                            i2 = 0;
                        } else {
                            C08290Eo c08290Eo2 = c0a1A00.A00;
                            i = c08290Eo2.A0B().A01;
                            i2 = c08290Eo2.A0B().A02;
                        }
                        if (marginLayoutParamsA0i.topMargin == i5 && marginLayoutParamsA0i.leftMargin == i6 && marginLayoutParamsA0i.rightMargin == i7) {
                            z2 = false;
                        } else {
                            marginLayoutParamsA0i.topMargin = i5;
                            marginLayoutParamsA0i.leftMargin = i6;
                            marginLayoutParamsA0i.rightMargin = i7;
                            z2 = true;
                        }
                        if (i5 <= 0 || hz0.A08 != null) {
                            View view2 = hz0.A08;
                            if (view2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(view2);
                                int i8 = ((ViewGroup.LayoutParams) marginLayoutParamsA0i2).height;
                                int i9 = marginLayoutParamsA0i.topMargin;
                                if (i8 != i9 || marginLayoutParamsA0i2.leftMargin != i || marginLayoutParamsA0i2.rightMargin != i2) {
                                    ((ViewGroup.LayoutParams) marginLayoutParamsA0i2).height = i9;
                                    marginLayoutParamsA0i2.leftMargin = i;
                                    marginLayoutParamsA0i2.rightMargin = i2;
                                    hz0.A08.setLayoutParams(marginLayoutParamsA0i2);
                                }
                            }
                        } else {
                            View view3 = new View(hz0.A0j);
                            hz0.A08 = view3;
                            view3.setVisibility(8);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParamsA0i.topMargin, 51);
                            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
                            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i2;
                            hz0.A09.addView(hz0.A08, -1, layoutParams);
                        }
                        View view4 = hz0.A08;
                        if (view4 == null) {
                            z = false;
                        } else if (view4.getVisibility() != 0) {
                            View view5 = hz0.A08;
                            int windowSystemUiVisibility = view5.getWindowSystemUiVisibility() & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                            Context context = hz0.A0j;
                            int i10 = C01872._name_removed__res_0x7f18000c;
                            if (windowSystemUiVisibility != 0) {
                                i10 = C01872._name_removed__res_0x7f180003;
                            }
                            view5.setBackgroundColor(context.getColor(i10));
                        }
                        if (!hz0.A0c && z) {
                            i4 = 0;
                        }
                        if (z2) {
                        }
                    } else {
                        if (marginLayoutParamsA0i.topMargin != 0) {
                            marginLayoutParamsA0i.topMargin = 0;
                            z = false;
                        }
                        z = false;
                    }
                    hz0.A0M.setLayoutParams(marginLayoutParamsA0i);
                }
                View view6 = hz0.A08;
                if (view6 != null) {
                    view6.setVisibility(z ? 0 : 8);
                }
                if (i3 != i4) {
                    c0a1A0G = AbstractC36439HSu.A0G(c08290Eo, c0a1A0G, i4);
                }
                return C0AH.A05(view, c0a1A0G);
            case 1:
                DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) this.A00;
                AbstractC40277J7w abstractC40277J7w = dialogC36869Hee.A02;
                if (abstractC40277J7w != null) {
                    dialogC36869Hee.A03.A0l.remove(abstractC40277J7w);
                }
                if (c0a1 != null) {
                    C36947Hfx c36947Hfx = new C36947Hfx(dialogC36869Hee.A00, c0a1A0G);
                    dialogC36869Hee.A02 = c36947Hfx;
                    dialogC36869Hee.A03.A0G(c36947Hfx);
                    return c0a1;
                }
                return c0a1;
            case 2:
                AbstractC41920Jrl abstractC41920Jrl = (AbstractC41920Jrl) this.A00;
                C08290Eo c08290Eo3 = c0a1A0G.A00;
                int i11 = c08290Eo3.A0B().A00;
                Handler handler = AbstractC41920Jrl.A0H;
                abstractC41920Jrl.A03 = i11;
                abstractC41920Jrl.A04 = c08290Eo3.A0B().A01;
                abstractC41920Jrl.A05 = c08290Eo3.A0B().A02;
                AbstractC41920Jrl.A03(abstractC41920Jrl);
                return c0a1;
            default:
                C24750yX.A0G(c0a1A0G, 1);
                AbstractC22355AkG.A1P((C2JG) this.A00, c0a1A0G.A00.A0J(8));
                return c0a1;
        }
    }
}
