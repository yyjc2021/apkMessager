package com.facebook.messaging.rtc.incall.impl.expression;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.A85;
import p000X.A8B;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C175538Hh;
import p000X.C187138rF;
import p000X.C18N;
import p000X.C1CO;
import p000X.C21223ADe;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30389EKx;
import p000X.C8r3;
import p000X.C90W;
import p000X.EnumC34131dQ;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;

/* loaded from: classes5.dex */
public final class ExpressionListHeader extends LinearLayout implements InterfaceC21975AdY {
    public Drawable A00;
    public final View.OnClickListener A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final FbTextView A05;
    public final FbTextView A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final View A09;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionListHeader(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    private final void A00(int i) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        ViewGroup.LayoutParams layoutParams = this.A09.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = dimensionPixelSize;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = dimensionPixelSize;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0150  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        int i;
        boolean zEquals;
        C21223ADe c21223ADe = (C21223ADe) interfaceC21880Abz;
        C24750yX.A0G(c21223ADe, 0);
        boolean z = c21223ADe.A03;
        int i2 = 8;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A03);
        C0K4 c0k4 = this.A07;
        boolean zA02 = C175538Hh.A02(c0k4);
        if (!z) {
            if (zA02) {
                A00(C01882._name_removed__res_0x7f19000b);
            } else {
                A00(C01882._name_removed__res_0x7f190009);
                i2 = 4;
            }
            setVisibility(i2);
            return;
        }
        int i3 = C01882._name_removed__res_0x7f190027;
        if (zA02) {
            i3 = C01882._name_removed__res_0x7f19000b;
        }
        A00(i3);
        c0m4A0I.get();
        if (C175538Hh.A02(c0k4)) {
            FbTextView fbTextView = this.A05;
            ViewGroup.LayoutParams layoutParams = fbTextView.getLayoutParams();
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 1;
            fbTextView.setLayoutParams(layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = this.A06.getLayoutParams();
            C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.gravity = 1;
            fbTextView.setLayoutParams(layoutParams4);
        }
        setVisibility(0);
        Drawable drawable = this.A00;
        if (drawable != null) {
            String str = c21223ADe.A02;
            if (str != null) {
                int i4 = str.length() <= 0 ? 0 : 255;
                drawable.setAlpha(i4);
            }
        }
        setOnClickListener(A85.A00);
        FbTextView fbTextView2 = this.A05;
        boolean z2 = c21223ADe.A04;
        fbTextView2.setOnClickListener(z2 ? this.A01 : null);
        if (!z2) {
            fbTextView2.setVisibility(8);
            FbTextView fbTextView3 = this.A06;
            fbTextView3.setVisibility(0);
            c0m4A0I.get();
            if (C175538Hh.A02(c0k4)) {
                i = 2132029130;
            } else {
                String str2 = c21223ADe.A01;
                if (str2 == null) {
                    i = 2132032774;
                } else {
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -847101650) {
                        if (iHashCode == 1580470779) {
                            zEquals = str2.equals("MULTIPEER");
                            i = 2132032775;
                        }
                        i = 2132032774;
                    } else {
                        zEquals = str2.equals("BACKGROUND");
                        i = 2132032773;
                    }
                    if (!zEquals) {
                    }
                }
            }
            fbTextView3.setText(i);
            return;
        }
        fbTextView2.setVisibility(0);
        this.A06.setVisibility(8);
        c0k4.getValue();
        String str3 = "";
        if (!C18N.A1X(C1CO.A08(), 36325093927835743L)) {
            String str4 = c21223ADe.A02;
            if (str4 == null || str4.length() != 0) {
                String str5 = c21223ADe.A00;
                if (str5 == null || str5.length() != 0) {
                    String strA0l = AbstractC93744aC.A0l(getResources(), str5, 2132021968);
                    C24750yX.A0C(strA0l);
                    String strA0b = AbstractC10760Rg.A0b(str4, strA0l, ' ');
                    SpannableString spannableString = new SpannableString(strA0b);
                    StyleSpan styleSpan = new StyleSpan(1);
                    int length = str4 != null ? str4.length() : 0;
                    spannableString.setSpan(styleSpan, 0, length, 33);
                    spannableString.setSpan(new StyleSpan(0), length, strA0b != null ? strA0b.length() : 0, 33);
                    fbTextView2.setText(spannableString);
                    fbTextView2.setContentDescription(strA0b);
                } else if (str4 != null) {
                    fbTextView2.setText(str4);
                }
            }
            fbTextView2.setAlpha(1.0f);
            fbTextView2.setTranslationY(0.0f);
        }
        String str6 = c21223ADe.A02;
        if (str6 != null) {
            str3 = str6;
        }
        fbTextView2.setText(str3);
        fbTextView2.setAlpha(1.0f);
        fbTextView2.setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1266077374);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A08);
        C0DX.A0C(-1071401646, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1762408263);
        C8r3.A0R(this.A08);
        super.onDetachedFromWindow();
        C0DX.A0C(889373857, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressionListHeader(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A07 = C187138rF.A01(this, 27);
        this.A08 = AnonymousClass016.A01(new C90W(30, context, this));
        this.A03 = C273318u.A00(66851);
        this.A04 = C273318u.A01(context, 82152);
        this.A02 = C273318u.A01(context, 66204);
        this.A01 = A8B.A00(this, 47);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e01e3, (ViewGroup) this, false);
        this.A09 = viewInflate;
        A00(C01882._name_removed__res_0x7f190027);
        addView(viewInflate);
        FbTextView fbTextView = (FbTextView) requireViewById(R.id._name_removed__res_0x7f0b0765);
        this.A05 = fbTextView;
        FbTextView fbTextView2 = (FbTextView) requireViewById(R.id._name_removed__res_0x7f0b141b);
        this.A06 = fbTextView2;
        fbTextView.setTextColor(AbstractC165627oS.A0o(this.A02).BOd());
        C273418w.A0G(this.A03);
        if (C175538Hh.A02(this.A07)) {
            fbTextView2.setTextColor(AbstractC165627oS.A0o(this.A02).BOd());
        }
        C30389EKx c30389EKx = (C30389EKx) C273418w.A0D(this.A04);
        Drawable drawableA0A = C30389EKx.A00(c30389EKx).A0A(EnumC34131dQ.A4U, AbstractC165627oS.A0o(c30389EKx.A01).BOc());
        this.A00 = drawableA0A;
        Resources resources = getResources();
        drawableA0A.setBounds(0, 0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014));
        fbTextView.setCompoundDrawables(null, null, this.A00, null);
        fbTextView.setCompoundDrawablePadding(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionListHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ExpressionListHeader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
