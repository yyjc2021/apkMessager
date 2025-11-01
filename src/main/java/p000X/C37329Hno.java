package p000X;

import android.content.Context;
import android.text.Html;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.iorg.common.upsell.p017ui.UpsellDialogButton;
import com.facebook.iorg.common.upsell.p017ui.UpsellDialogContentView;
import com.facebook.iorg.common.upsell.p017ui.UpsellDialogExtraTitleBarView;
import com.facebook.iorg.common.upsell.p017ui.UpsellDontShowAgainCheckbox;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;

/* renamed from: X.Hno */
/* loaded from: classes8.dex */
public final class C37329Hno extends LinearLayout {
    public ViewGroup A00;
    public LinearLayout A01;
    public ProgressBar A02;
    public TextView A03;
    public TextView A04;
    public TextView A05;
    public UpsellDialogButton A06;
    public UpsellDialogButton A07;
    public UpsellDialogButton A08;
    public UpsellDialogContentView A09;
    public UpsellDialogExtraTitleBarView A0A;

    public C37329Hno(Context context) {
        super(context);
        ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e07da, this);
        this.A02 = (ProgressBar) findViewById(R.id._name_removed__res_0x7f0b17f1);
        this.A05 = ECF.A0D(this, R.id._name_removed__res_0x7f0b17ec);
        this.A00 = (ViewGroup) findViewById(R.id._name_removed__res_0x7f0b058b);
        this.A04 = ECF.A0D(this, R.id._name_removed__res_0x7f0b17eb);
        this.A03 = ECF.A0D(this, R.id._name_removed__res_0x7f0b17ea);
        this.A09 = (UpsellDialogContentView) findViewById(R.id._name_removed__res_0x7f0b17e8);
        this.A0A = (UpsellDialogExtraTitleBarView) findViewById(R.id._name_removed__res_0x7f0b17e9);
        AbstractC36437HSs.A1J(this, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Spannable spannable, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, C37329Hno c37329Hno, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, int i2, boolean z, boolean z2, boolean z3) {
        UpsellDialogExtraTitleBarView upsellDialogExtraTitleBarView;
        UpsellDialogContentView upsellDialogContentView;
        boolean z4;
        boolean z5;
        boolean z6;
        c37329Hno.A02.setVisibility(8);
        if (i2 == 0) {
            if (!AbstractC29281Ij.A09(str11)) {
                upsellDialogExtraTitleBarView = c37329Hno.A0A;
                upsellDialogExtraTitleBarView.A00.getLayoutParams().height = AbstractC36435HSq.A0J(upsellDialogExtraTitleBarView.getResources(), C01882._name_removed__res_0x7f19000b);
                Preconditions.checkNotNull(upsellDialogExtraTitleBarView.A01);
                View view = upsellDialogExtraTitleBarView.A00;
                C18P.A1I(view, str11);
                AbstractC1286864n.A01(C0C4.A04(str11), view, HTG.A01(InterfaceC84623wX.A07, AbstractC165607oQ.A0E()), K4U.A00);
            }
            if (!AbstractC29281Ij.A09(str10)) {
                TextView textView = c37329Hno.A05;
                textView.setText(str10);
                textView.setContentDescription(str10);
                if (z3) {
                    AbstractC36439HSu.A0z(c37329Hno.getContext(), textView, C01872._name_removed__res_0x7f1803cf);
                }
                textView.setVisibility(0);
            }
            if (!AbstractC29281Ij.A09(str6)) {
                TextView textView2 = c37329Hno.A04;
                if (spannable != null) {
                    textView2.setText(spannable);
                    AbstractC36439HSu.A1E(textView2);
                } else {
                    textView2.setText(str6);
                }
                textView2.setContentDescription(str6);
                textView2.setVisibility(0);
                if (AbstractC29281Ij.A09(str10)) {
                    AbstractC36438HSt.A1C(textView2, textView2.getPaddingLeft(), c37329Hno.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014));
                }
            }
            upsellDialogContentView = c37329Hno.A09;
            if (AbstractC29281Ij.A09(str) || !AbstractC29281Ij.A09(str2)) {
                if (!AbstractC29281Ij.A09(str2)) {
                    upsellDialogContentView.A01.setText(str2);
                    upsellDialogContentView.A01.setContentDescription(str2);
                    upsellDialogContentView.A01.setVisibility(0);
                }
                if (!AbstractC29281Ij.A09(str3)) {
                    upsellDialogContentView.A02.setText(str3);
                    upsellDialogContentView.A02.setContentDescription(str3);
                }
                upsellDialogContentView.A03.setText(str);
                upsellDialogContentView.A03.setContentDescription(str);
                upsellDialogContentView.setVisibility(0);
            }
            if (!AbstractC29281Ij.A09(str4)) {
                TextView textView3 = upsellDialogContentView.A00;
                String str12 = str4;
                if (str4 == null) {
                    str12 = "";
                }
                textView3.setText(Html.fromHtml(str12));
                upsellDialogContentView.A00.setContentDescription(str4);
                upsellDialogContentView.A00.setVisibility(0);
            }
            if (onCheckedChangeListener != null) {
                UpsellDontShowAgainCheckbox upsellDontShowAgainCheckbox = (UpsellDontShowAgainCheckbox) c37329Hno.requireViewById(R.id._name_removed__res_0x7f0b17e3);
                upsellDontShowAgainCheckbox.setVisibility(0);
                upsellDontShowAgainCheckbox.A00.setOnCheckedChangeListener(onCheckedChangeListener);
                upsellDontShowAgainCheckbox.A00.setChecked(z);
            }
            if (!AbstractC29281Ij.A0A(str5)) {
                TextView textView4 = c37329Hno.A03;
                textView4.setText(str5);
                textView4.setVisibility(0);
            }
            if (AbstractC29281Ij.A09(str7)) {
                z4 = onClickListener != null;
            }
            if (AbstractC29281Ij.A09(str8)) {
                z5 = onClickListener2 != null;
            }
            z6 = AbstractC29281Ij.A09(str9) && onClickListener3 != null;
            if (!z4 || z5 || z6) {
                LinearLayout linearLayout = (LinearLayout) c37329Hno.requireViewById(R.id._name_removed__res_0x7f0b17e0);
                c37329Hno.A01 = linearLayout;
                linearLayout.setVisibility(0);
                if (z2) {
                    c37329Hno.A01.setOrientation(0);
                    UpsellDialogButton upsellDialogButton = (UpsellDialogButton) c37329Hno.findViewById(R.id._name_removed__res_0x7f0b17f3);
                    c37329Hno.A07 = upsellDialogButton;
                    c37329Hno.A01.removeView(upsellDialogButton);
                    c37329Hno.A01.addView(c37329Hno.A07, 0);
                }
                if (z4) {
                    UpsellDialogButton upsellDialogButton2 = (UpsellDialogButton) c37329Hno.requireViewById(R.id._name_removed__res_0x7f0b17f0);
                    c37329Hno.A06 = upsellDialogButton2;
                    upsellDialogButton2.A01.setText(str7);
                    c37329Hno.A06.setContentDescription(str7);
                    c37329Hno.A06.setOnClickListener(onClickListener);
                    c37329Hno.A06.setVisibility(0);
                }
                if (z5) {
                    UpsellDialogButton upsellDialogButton3 = (UpsellDialogButton) c37329Hno.requireViewById(R.id._name_removed__res_0x7f0b17f3);
                    c37329Hno.A07 = upsellDialogButton3;
                    upsellDialogButton3.A01.setText(str8);
                    c37329Hno.A07.setContentDescription(str8);
                    c37329Hno.A07.setOnClickListener(onClickListener2);
                    c37329Hno.A07.setVisibility(0);
                    if (z2) {
                        c37329Hno.A07.setTextColor(c37329Hno.getContext().getColor(C01872._name_removed__res_0x7f180278));
                    }
                    if (i != 0) {
                        c37329Hno.A07.setTextColor(c37329Hno.getContext().getColor(i));
                    }
                }
                if (z6) {
                    return;
                }
                if (z2) {
                    throw AnonymousClass001.A0P("Should not have 3 horizontal buttons");
                }
                UpsellDialogButton upsellDialogButton4 = (UpsellDialogButton) c37329Hno.requireViewById(R.id._name_removed__res_0x7f0b17f4);
                c37329Hno.A08 = upsellDialogButton4;
                upsellDialogButton4.A01.setText(str9);
                c37329Hno.A08.setContentDescription(str9);
                c37329Hno.A08.setOnClickListener(onClickListener3);
                c37329Hno.A08.setVisibility(0);
                return;
            }
            return;
        }
        upsellDialogExtraTitleBarView = c37329Hno.A0A;
        Preconditions.checkNotNull(upsellDialogExtraTitleBarView.A01);
        View view2 = upsellDialogExtraTitleBarView.A00;
        C24750yX.A0G(view2, 1);
        AnonymousClass540 anonymousClass540 = C5LL.A02;
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A04(i2);
        c53gA0E.A02(i2);
        AbstractC1286864n.A05(view2, AbstractC22352AkD.A0G(c53gA0E), anonymousClass540, K4U.A00);
        upsellDialogExtraTitleBarView.setVisibility(0);
        if (!AbstractC29281Ij.A09(str10)) {
        }
        if (!AbstractC29281Ij.A09(str6)) {
        }
        upsellDialogContentView = c37329Hno.A09;
        if (AbstractC29281Ij.A09(str)) {
            if (!AbstractC29281Ij.A09(str2)) {
            }
            if (!AbstractC29281Ij.A09(str3)) {
            }
            upsellDialogContentView.A03.setText(str);
            upsellDialogContentView.A03.setContentDescription(str);
            upsellDialogContentView.setVisibility(0);
        }
        if (!AbstractC29281Ij.A09(str4)) {
        }
        if (onCheckedChangeListener != null) {
        }
        if (!AbstractC29281Ij.A0A(str5)) {
        }
        if (AbstractC29281Ij.A09(str7)) {
        }
        if (AbstractC29281Ij.A09(str8)) {
        }
        if (AbstractC29281Ij.A09(str9)) {
        }
        if (z4) {
        }
        LinearLayout linearLayout2 = (LinearLayout) c37329Hno.requireViewById(R.id._name_removed__res_0x7f0b17e0);
        c37329Hno.A01 = linearLayout2;
        linearLayout2.setVisibility(0);
        if (z2) {
        }
        if (z4) {
        }
        if (z5) {
        }
        if (z6) {
        }
    }

    public static void A01(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, C37329Hno c37329Hno, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        A00(null, onClickListener, onClickListener2, onClickListener3, null, c37329Hno, null, null, null, null, str, str2, str3, str4, str5, str6, str7, 0, 0, false, z, false);
    }

    public static void A02(View.OnClickListener onClickListener, C37329Hno c37329Hno, String str, String str2, String str3, String str4) {
        A00(null, onClickListener, null, null, null, c37329Hno, null, null, null, null, null, str, str2, null, null, str3, str4, 0, 0, false, false, false);
    }
}
