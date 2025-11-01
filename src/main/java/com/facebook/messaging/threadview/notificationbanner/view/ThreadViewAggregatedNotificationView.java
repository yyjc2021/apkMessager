package com.facebook.messaging.threadview.notificationbanner.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.messaging.p070ui.facepile.UriCrescentPileView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.mapbox.mapboxsdk.style.layers.Property;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC57642SsJ;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C135306Wa;
import p000X.C24750yX;
import p000X.C273518x;
import p000X.C58953Tfc;
import p000X.C6T7;
import p000X.C6WX;
import p000X.C7SS;
import p000X.C84583wT;
import p000X.InterfaceC163757ky;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC77103i2;
import p000X.TXt;

/* loaded from: classes11.dex */
public final class ThreadViewAggregatedNotificationView extends CustomLinearLayout implements InterfaceC163757ky, CallerContextable {
    public ColorStateList A00;
    public View A01;
    public TextView A02;
    public TextView A03;
    public GlyphButton A04;
    public C6WX A05;
    public C7SS A06;
    public UriCrescentPileView A07;
    public final View.OnClickListener A08;
    public final View.OnClickListener A09;
    public final C0M4 A0A;
    public final C6T7 A0B;
    public final C84583wT A0C;
    public final C135306Wa A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadViewAggregatedNotificationView(Context context, AttributeSet attributeSet, int i) {
        String str;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A08 = new TXt(this, 11);
        this.A09 = new TXt(this, 12);
        this.A0C = (C84583wT) AbstractC272018e.A05(67372);
        this.A0D = (C135306Wa) AbstractC272018e.A05(68314);
        this.A0A = C273518x.A00(66287);
        this.A0B = new C6T7(new C58953Tfc(this, 1), null);
        A0E(C01932._name_removed__res_0x7f1e0532);
        this.A07 = (UriCrescentPileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05ef);
        this.A02 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b120c);
        this.A03 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b13f4);
        this.A04 = (GlyphButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b06df);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b00d6);
        TextView textView = this.A02;
        if (textView == null) {
            str = "primaryTextView";
        } else {
            textView.getCurrentTextColor();
            TextView textView2 = this.A03;
            if (textView2 == null) {
                str = "secondaryTextView";
            } else {
                textView2.getCurrentTextColor();
                GlyphButton glyphButton = this.A04;
                if (glyphButton != null) {
                    this.A00 = glyphButton.A00;
                    return;
                }
                str = "dismissButton";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC163757ky
    public void ABh(C6WX c6wx, C7SS c7ss) {
        String str;
        this.A06 = c7ss;
        this.A05 = c6wx;
        if (c7ss != null) {
            UriCrescentPileView uriCrescentPileView = this.A07;
            if (uriCrescentPileView != null) {
                uriCrescentPileView.A01(c7ss.A04);
                GlyphButton glyphButton = this.A04;
                String str2 = "dismissButton";
                if (glyphButton != null) {
                    glyphButton.setVisibility(8);
                    TextView textView = this.A02;
                    str = "primaryTextView";
                    if (textView != null) {
                        C0M4 c0m4 = this.A0A;
                        textView.setText(((InterfaceC77103i2) c0m4.get()).BjE(c7ss.A05, textView.getTextSize()));
                        TextView textView2 = this.A03;
                        str = "secondaryTextView";
                        if (textView2 != null) {
                            textView2.setText(((InterfaceC77103i2) c0m4.get()).BjE(c7ss.A06, textView2.getTextSize()));
                            glyphButton.setOnClickListener(this.A09);
                            setOnClickListener(this.A08);
                            View view = c7ss.A02;
                            View view2 = this.A01;
                            str2 = "secondaryViewFrame";
                            if (view2 != null) {
                                view2.setVisibility(view == null ? 8 : 0);
                                if (view != null) {
                                    ViewGroup viewGroup = (ViewGroup) view2;
                                    if (viewGroup == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    AbstractC57642SsJ.A00(view, viewGroup);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
            str = "crescentPileView";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC163757ky
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        this.A0B.A02(interfaceC187048r6);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(388859440);
        super.onAttachedToWindow();
        this.A0B.A00();
        C0DX.A0C(-162189914, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1866361698);
        super.onDetachedFromWindow();
        this.A0B.A01();
        C0DX.A0C(-1218157141, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onVisibilityChanged(View view, int i) {
        boolean z;
        C6WX c6wx;
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        boolean zA1O = AnonymousClass001.A1O(i);
        Object tag = getTag(R.id._name_removed__res_0x7f0b0f90);
        String str = Property.VISIBLE;
        if (tag != null) {
            z = C24750yX.areEqual(getTag(R.id._name_removed__res_0x7f0b0f90), Property.VISIBLE);
        }
        if (zA1O != z && (c6wx = this.A05) != null) {
            c6wx.A02(i == 0);
        }
        if (!zA1O) {
            str = "invisible";
        }
        setTag(R.id._name_removed__res_0x7f0b0f90, str);
    }

    public /* synthetic */ ThreadViewAggregatedNotificationView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewAggregatedNotificationView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewAggregatedNotificationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
