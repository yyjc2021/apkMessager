package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* renamed from: X.JmQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41720JmQ {
    public ColorStateList A00;
    public final Context A01;
    public final SparseArray A02 = AbstractC36435HSq.A0f();
    public final Resources A03;
    public static final PorterDuff.Mode A04 = PorterDuff.Mode.SRC_IN;
    public static final C37835HyU A05 = new C37835HyU(6);
    public static final int[] A09 = {C01892.abc_ic_commit_search_api_mtrl_alpha, C01903.abc_ic_menu_share_mtrl_alpha, C01903.abc_ic_menu_copy_mtrl_am_alpha, C01903.abc_ic_menu_cut_mtrl_alpha, C01903.abc_ic_menu_selectall_mtrl_alpha, C01903.abc_ic_menu_paste_mtrl_am_alpha, C01892.abc_textfield_search_default_mtrl_alpha, C01892.abc_textfield_default_mtrl_alpha, C01892.abc_ab_share_pack_mtrl_alpha};
    public static final int[] A08 = {C01892.abc_textfield_activated_mtrl_alpha, C01892.abc_textfield_search_activated_mtrl_alpha, C01892.abc_cab_background_top_mtrl_alpha};
    public static final int[] A07 = {C01892.abc_popup_background_mtrl_mult, C01903.abc_cab_background_internal_bg, C01892.abc_menu_hardkey_panel_mtrl_mult};
    public static final int[] A0A = {C01903.abc_edit_text_material, C01903.abc_tab_indicator_material, C01903.abc_textfield_search_material, R.drawable.abc_spinner_mtrl_am_alpha, C01903.abc_btn_check_material, C01903.abc_btn_radio_material, C01903.abc_spinner_textfield_background_material, C01892.abc_switch_track_mtrl_alpha, C01903.abc_switch_thumb_material, C01903.abc_btn_default_mtrl_shape, C01903.abc_btn_borderless_material};
    public static final int[] A06 = {C01903.abc_cab_background_top_material};

    public C41720JmQ(Context context) {
        this.A01 = context;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        Resources resources = context.getResources();
        C39248IkQ c39248IkQ = new C39248IkQ(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        ((AbstractC37033HhS) c39248IkQ).A00 = resources;
        C1GQ.A00(c39248IkQ, AbstractC37033HhS.class);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39248IkQ.A00 = fbUserSessionA0N;
        c39248IkQ.A01 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c39248IkQ;
    }

    public Drawable A00(int i) {
        char c;
        int iA01;
        Context context = this.A01;
        Drawable drawable = context.getDrawable(i);
        if (drawable == null) {
            return drawable;
        }
        Drawable drawableMutate = drawable.mutate();
        int[] iArr = A0A;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= 11) {
                break;
            }
            if (iArr[i2] == i) {
                z = true;
                break;
            }
            i2++;
        }
        if (!z) {
            int[] iArr2 = A06;
            boolean z2 = false;
            char c2 = 0;
            while (true) {
                if (c2 >= 1) {
                    break;
                }
                if (iArr2[c2] == i) {
                    z2 = true;
                    break;
                }
                c2 = 1;
            }
            if (z2) {
                return this.A03.getDrawable(i);
            }
            A01(drawableMutate, i);
            return drawableMutate;
        }
        SparseArray sparseArray = this.A02;
        ColorStateList colorStateList = (ColorStateList) sparseArray.get(i);
        if (colorStateList == null) {
            if (i == 2132475925) {
                int[] iArrA1a = AbstractC36435HSq.A1a(-16842910);
                int iA00 = AbstractC41838JqJ.A00(context, R.attr._name_removed__res_0x7f04023f);
                int[] iArrA1Z = AbstractC36435HSq.A1Z();
                // fill-array-data instruction
                iArrA1Z[0] = -16842919;
                iArrA1Z[1] = -16842908;
                colorStateList = new ColorStateList(new int[][]{iArrA1a, iArrA1Z, new int[0]}, new int[]{iA00, AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023f), AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023d)});
            } else if (i == 2132410407) {
                int[] iArrA1a2 = AbstractC36435HSq.A1a(-16842910);
                int iA002 = AbstractC36441HSw.A00(context, 0.1f, android.R.attr.colorForeground);
                colorStateList = new ColorStateList(new int[][]{iArrA1a2, AbstractC36435HSq.A1a(android.R.attr.state_checked), new int[0]}, new int[]{iA002, AbstractC36441HSw.A00(context, 0.3f, R.attr._name_removed__res_0x7f04023d), AbstractC36441HSw.A00(context, 0.3f, android.R.attr.colorForeground)});
            } else if (i == 2132475951) {
                int[][] iArr3 = new int[3][];
                int[] iArr4 = new int[3];
                int[] iArr5 = AbstractC41838JqJ.A01;
                iArr5[0] = R.attr._name_removed__res_0x7f040250;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr5);
                try {
                    ColorStateList colorStateListA00 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 0);
                    typedArrayObtainStyledAttributes.recycle();
                    if (colorStateListA00 == null || !colorStateListA00.isStateful()) {
                        iArr3[0] = new int[]{-16842910};
                        iArr4[0] = AbstractC41838JqJ.A00(context, R.attr._name_removed__res_0x7f040250);
                        iArr3[1] = new int[]{android.R.attr.state_checked};
                        iArr4[1] = AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023d);
                        c = 2;
                        iArr3[2] = new int[0];
                        iA01 = AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f040250);
                    } else {
                        int[] iArr6 = {-16842910};
                        iArr3[0] = iArr6;
                        iArr4[0] = colorStateListA00.getColorForState(iArr6, 0);
                        iArr3[1] = new int[]{android.R.attr.state_checked};
                        iArr4[1] = AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023d);
                        c = 2;
                        iArr3[2] = new int[0];
                        iA01 = colorStateListA00.getDefaultColor();
                    }
                    iArr4[c] = iA01;
                    colorStateList = new ColorStateList(iArr3, iArr4);
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } else if (i == 2132475919 || i == 2132475915) {
                int[] iArrA1a3 = AbstractC36435HSq.A1a(-16842910);
                int iA003 = AbstractC41838JqJ.A00(context, R.attr._name_removed__res_0x7f04023c);
                int[] iArrA1a4 = AbstractC36435HSq.A1a(android.R.attr.state_pressed);
                int iA012 = AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023e);
                colorStateList = new ColorStateList(new int[][]{iArrA1a3, iArrA1a4, AbstractC36435HSq.A1a(android.R.attr.state_focused), new int[0]}, new int[]{iA003, iA012, AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023e), AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023c)});
            } else if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == 2132475948) {
                int[] iArrA1a5 = AbstractC36435HSq.A1a(-16842910);
                int iA004 = AbstractC41838JqJ.A00(context, R.attr._name_removed__res_0x7f04023f);
                int[] iArrA1Z2 = AbstractC36435HSq.A1Z();
                // fill-array-data instruction
                iArrA1Z2[0] = -16842919;
                iArrA1Z2[1] = -16842908;
                colorStateList = new ColorStateList(new int[][]{iArrA1a5, iArrA1Z2, new int[0]}, new int[]{iA004, AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023f), AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023d)});
            } else {
                colorStateList = this.A00;
                if (colorStateList == null) {
                    int iA013 = AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023f);
                    int iA014 = AbstractC41838JqJ.A01(context, R.attr._name_removed__res_0x7f04023d);
                    colorStateList = new ColorStateList(new int[][]{AbstractC36435HSq.A1a(-16842910), AbstractC36435HSq.A1a(android.R.attr.state_focused), AbstractC36435HSq.A1a(android.R.attr.state_activated), AbstractC36435HSq.A1a(android.R.attr.state_pressed), AbstractC36435HSq.A1a(android.R.attr.state_checked), AbstractC36435HSq.A1a(android.R.attr.state_selected), new int[0]}, new int[]{AbstractC41838JqJ.A00(context, R.attr._name_removed__res_0x7f04023f), iA014, iA014, iA014, iA014, iA014, iA013});
                    this.A00 = colorStateList;
                }
            }
            sparseArray.append(i, colorStateList);
        }
        PorterDuff.Mode mode = A04;
        if (i == 2132475951) {
            mode = PorterDuff.Mode.MULTIPLY;
        }
        drawableMutate.setTintList(colorStateList);
        drawableMutate.setTintMode(mode);
        return drawableMutate;
    }

    public void A01(Drawable drawable, int i) {
        int i2;
        int iRound;
        int[] iArr = A09;
        boolean z = false;
        int i3 = 0;
        while (true) {
            if (iArr[i3] != i) {
                i3++;
                if (i3 >= 9) {
                    break;
                }
            } else {
                z = true;
                break;
            }
        }
        PorterDuff.Mode mode = null;
        if (z) {
            i2 = R.attr._name_removed__res_0x7f04023f;
        } else {
            int[] iArr2 = A08;
            int i4 = 0;
            while (true) {
                if (iArr2[i4] == i) {
                    i2 = R.attr._name_removed__res_0x7f04023d;
                    break;
                }
                i4++;
                if (i4 >= 3) {
                    int[] iArr3 = A07;
                    int i5 = 0;
                    while (iArr3[i5] != i) {
                        i5++;
                        if (i5 >= 3) {
                            if (i != 2132410393) {
                                return;
                            }
                            iRound = Math.round(40.8f);
                            i2 = android.R.attr.colorForeground;
                        }
                    }
                    mode = PorterDuff.Mode.MULTIPLY;
                    i2 = android.R.attr.colorBackground;
                }
            }
        }
        iRound = -1;
        if (mode == null) {
            mode = A04;
        }
        int iA01 = AbstractC41838JqJ.A01(this.A01, i2);
        C37835HyU c37835HyU = A05;
        int i6 = (iA01 + 31) * 31;
        ColorFilter porterDuffColorFilter = (ColorFilter) c37835HyU.A03(Integer.valueOf(C18N.A07(mode, i6)));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(iA01, mode);
            c37835HyU.A05(Integer.valueOf(C18N.A07(mode, i6)), porterDuffColorFilter);
        }
        drawable.setColorFilter(porterDuffColorFilter);
        if (iRound != -1) {
            drawable.setAlpha(iRound);
        }
    }
}
