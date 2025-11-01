package com.facebook.privacy.consent.bloks.messenger;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22737Aql;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36540HXt;
import p000X.AbstractC36863HeY;
import p000X.AbstractC41124JcZ;
import p000X.AbstractC47338MgR;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0BV;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C118825ig;
import p000X.C125605vf;
import p000X.C18O;
import p000X.C22464Am4;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C29X;
import p000X.C29Y;
import p000X.C36830Hdz;
import p000X.C40186J4a;
import p000X.C41681s6;
import p000X.C42747KJu;
import p000X.C47653Mly;
import p000X.C61682qx;
import p000X.C61692qy;
import p000X.D2U;
import p000X.DialogC37020HhF;
import p000X.HTZ;
import p000X.HYD;
import p000X.HYK;
import p000X.JF3;
import p000X.JOP;
import p000X.LD7;
import p000X.LGQ;

/* loaded from: classes8.dex */
public final class MsgConsentFlowDialogFragment extends AbstractC48312Ay {
    public MigColorScheme A00;
    public C118825ig A01;
    public C40186J4a A02;
    public String A03;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e6 A[PHI: r11
      0x01e6: PHI (r11v2 int) = (r11v1 int), (r11v5 int) binds: [B:60:0x01e2, B:33:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dialog A0y(Bundle bundle) {
        float fFloatValue;
        Drawable drawableA06;
        int iIntValue;
        int iIntValue2;
        View view;
        Window window;
        Integer numA00;
        Float fA01;
        this.A00 = AbstractC22362AkN.A0k(this);
        Context contextRequireContext = requireContext();
        C40186J4a c40186J4a = this.A02;
        String str = "promptDisplayParameter";
        if (c40186J4a != null) {
            HYD hyd = c40186J4a.A01;
            if (hyd == null) {
                return new Dialog(contextRequireContext);
            }
            HTZ htz = c40186J4a.A02;
            DisplayMetrics displayMetricsA08 = C18O.A08(contextRequireContext);
            C24750yX.A0C(displayMetricsA08);
            int i = displayMetricsA08.widthPixels;
            if (htz == null || (fA01 = AbstractC36540HXt.A01(htz, 38)) == null) {
                fFloatValue = displayMetricsA08.widthPixels * 0.1f;
            } else {
                String string = htz.getString(38);
                if (string != null && string.endsWith("%")) {
                    fA01 = Float.valueOf((fA01.floatValue() / 100.0f) * displayMetricsA08.widthPixels);
                }
                fFloatValue = fA01.floatValue();
            }
            int i2 = i - (((int) fFloatValue) * 2);
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
            C47653Mly c47653Mly = (C47653Mly) AbstractC272018e.A05(66311);
            MigColorScheme migColorScheme = this.A00;
            str = "migColorScheme";
            if (migColorScheme != null) {
                LD7 ld7A00 = LGQ.A00(this, c47653Mly, migColorScheme, null, null, 24);
                MigColorScheme migColorScheme2 = this.A00;
                if (migColorScheme2 != null) {
                    boolean zA01 = C0BV.A01(migColorScheme2.BHB());
                    MigColorScheme migColorScheme3 = this.A00;
                    if (migColorScheme3 != null) {
                        int iBHB = migColorScheme3.BHB();
                        if (C24750yX.areEqual(htz != null ? htz.getString(43) : null, "cds")) {
                            drawableA06 = AbstractC22352AkD.A06(0);
                        } else {
                            GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                            HTZ htzB0l = htz != null ? htz.B0l(140) : null;
                            if (htzB0l != null) {
                                iBHB = AbstractC22737Aql.A08(htzB0l.getString(zA01 ? 35 : 36), iBHB);
                            }
                            gradientDrawableA0c.setColor(iBHB);
                            gradientDrawableA0c.setCornerRadius(AbstractC41124JcZ.A00(contextRequireContext, htz != null ? htz.Ap7(35, 8.0f) : 8.0f));
                            drawableA06 = gradientDrawableA0c;
                        }
                        if (htz == null || (numA00 = JF3.A00(htz, 41)) == null) {
                            iIntValue = 0;
                            if (htz == null) {
                                iIntValue2 = Integer.MAX_VALUE;
                            }
                            ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
                            C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
                            c26uA01.A1J(i2);
                            c26uA01.A1Q(AbstractC22352AkD.A06(0));
                            C26u c26uA012 = C26D.A01(c41681s6A0L, null, 0);
                            c26uA012.A0G();
                            c26uA012.A1Q(drawableA06);
                            c26uA012.A2G(true);
                            c26uA012.A1T(viewOutlineProvider);
                            C29Y c29y = C29X.A02;
                            AbstractC22355AkG.A1C(c26uA012, c26uA01, new HYK(null, C61692qy.A01(AbstractC36439HSu.A0U(C61682qx.A00(C61682qx.A00(null, C0RG.A0u, 0, iIntValue | 9221401712017801216L), C0RG.A15, 0, iIntValue2 | 9221401712017801216L), C0RG.A00, drawableA06), C0RG.A05, viewOutlineProvider, 2), hyd, ld7A00, new C42747KJu(this, 3), null));
                            View viewA01 = LithoView.A01(contextRequireContext, c26uA01.A00);
                            AbstractC165617oR.A11(viewA01, 0);
                            if (C24750yX.areEqual(htz != null ? htz.getString(43) : null, "cds")) {
                                view = viewA01;
                            } else {
                                AbstractC272018e.A05(115549);
                                int iA00 = C36830Hdz.A00(zA01, true);
                                float fAp7 = htz != null ? htz.Ap7(35, 8.0f) : 8.0f;
                                View c36830Hdz = new C36830Hdz(contextRequireContext, AbstractC36863HeY.A00(AbstractC41124JcZ.A00(contextRequireContext, fAp7)), 0.08f, C36830Hdz.A00(zA01, true));
                                GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
                                gradientDrawableA0c2.setColor(iA00);
                                gradientDrawableA0c2.setCornerRadius(AbstractC41124JcZ.A00(contextRequireContext, fAp7));
                                ConstraintLayout constraintLayout = new ConstraintLayout(contextRequireContext);
                                if (iIntValue2 != constraintLayout.A01) {
                                    constraintLayout.A01 = iIntValue2;
                                    constraintLayout.requestLayout();
                                }
                                if (iIntValue != constraintLayout.A03) {
                                    constraintLayout.A03 = iIntValue;
                                    constraintLayout.requestLayout();
                                }
                                C125605vf c125605vf = new C125605vf(-1, 0);
                                c125605vf.A0k = constraintLayout.A01;
                                c125605vf.A0m = constraintLayout.A03;
                                constraintLayout.addView(c36830Hdz, c125605vf);
                                constraintLayout.addView(viewA01, c125605vf);
                                constraintLayout.setBackground(gradientDrawableA0c2);
                                view = constraintLayout;
                            }
                            DialogC37020HhF dialogC37020HhF = new DialogC37020HhF(contextRequireContext, new JOP(this), hyd, htz == null ? htz.A0A() : null, new C22464Am4(this, 31));
                            dialogC37020HhF.setCanceledOnTouchOutside(false);
                            dialogC37020HhF.setContentView(view);
                            window = dialogC37020HhF.getWindow();
                            if (window != null) {
                                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                                layoutParams.copyFrom(window.getAttributes());
                                ((ViewGroup.LayoutParams) layoutParams).width = i2;
                                ((ViewGroup.LayoutParams) layoutParams).height = -2;
                                window.setAttributes(layoutParams);
                                window.setBackgroundDrawableResource(R.color.transparent);
                            }
                            return dialogC37020HhF;
                        }
                        iIntValue = numA00.intValue();
                        Integer numA002 = JF3.A00(htz, 40);
                        if (numA002 != null) {
                            iIntValue2 = numA002.intValue();
                        }
                        ViewOutlineProvider viewOutlineProvider2 = ViewOutlineProvider.BACKGROUND;
                        C26u c26uA013 = C26D.A01(c41681s6A0L, null, 0);
                        c26uA013.A1J(i2);
                        c26uA013.A1Q(AbstractC22352AkD.A06(0));
                        C26u c26uA0122 = C26D.A01(c41681s6A0L, null, 0);
                        c26uA0122.A0G();
                        c26uA0122.A1Q(drawableA06);
                        c26uA0122.A2G(true);
                        c26uA0122.A1T(viewOutlineProvider2);
                        C29Y c29y2 = C29X.A02;
                        AbstractC22355AkG.A1C(c26uA0122, c26uA013, new HYK(null, C61692qy.A01(AbstractC36439HSu.A0U(C61682qx.A00(C61682qx.A00(null, C0RG.A0u, 0, iIntValue | 9221401712017801216L), C0RG.A15, 0, iIntValue2 | 9221401712017801216L), C0RG.A00, drawableA06), C0RG.A05, viewOutlineProvider2, 2), hyd, ld7A00, new C42747KJu(this, 3), null));
                        View viewA012 = LithoView.A01(contextRequireContext, c26uA013.A00);
                        AbstractC165617oR.A11(viewA012, 0);
                        if (C24750yX.areEqual(htz != null ? htz.getString(43) : null, "cds")) {
                        }
                        DialogC37020HhF dialogC37020HhF2 = new DialogC37020HhF(contextRequireContext, new JOP(this), hyd, htz == null ? htz.A0A() : null, new C22464Am4(this, 31));
                        dialogC37020HhF2.setCanceledOnTouchOutside(false);
                        dialogC37020HhF2.setContentView(view);
                        window = dialogC37020HhF2.getWindow();
                        if (window != null) {
                        }
                        return dialogC37020HhF2;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1082144555);
        super.onCreate(bundle);
        String string = requireArguments().getString("prompt_id");
        if (string == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(1227305965, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A03 = string;
        C40186J4a c40186J4a = (C40186J4a) D2U.A01.get(string);
        if (c40186J4a == null) {
            String str = this.A03;
            if (str == null) {
                C24750yX.A0O("promptId");
                throw C0RU.createAndThrow();
            }
            AbstractC47338MgR.A00(this, str);
        } else {
            this.A02 = c40186J4a;
        }
        C0DX.A08(1276065145, iA02);
    }
}
