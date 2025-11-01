package com.facebook.messaging.rtc.incall.impl.active.video;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.ImageView;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.SwitchCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36501HVv;
import p000X.AbstractC36561HYo;
import p000X.AbstractC36567HYw;
import p000X.AbstractC43441vY;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass701;
import p000X.BTN;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2JK;
import p000X.C30389EKx;
import p000X.C34175GAv;
import p000X.C36562HYp;
import p000X.C39076Ifn;
import p000X.C43961wV;
import p000X.C45761zk;
import p000X.ECK;
import p000X.EnumC34141dR;
import p000X.K1O;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes8.dex */
public final class VideoControls extends CustomFrameLayout {
    public View A00;
    public GlyphButton A01;
    public GlyphButton A02;
    public BTN A03;
    public C34175GAv A04;
    public SwitchCompat A05;
    public C43961wV A06;
    public boolean A07;
    public int A08;
    public CompoundButton.OnCheckedChangeListener A09;
    public boolean A0A;
    public boolean A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final AbstractC36501HVv A0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoControls(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0D = C273318u.A00(67452);
        this.A0C = C273318u.A01(context, 82152);
        this.A03 = new BTN(16, (Object) null, false);
        this.A08 = -1;
        this.A0E = new C39076Ifn(this, 4);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A2d, i, 0);
        boolean z = typedArrayA0I.getBoolean(0, true);
        typedArrayA0I.recycle();
        A0T(C01932._name_removed__res_0x7f1e03b6);
        SwitchCompat switchCompat = (SwitchCompat) requireViewById(R.id._name_removed__res_0x7f0b07ab);
        this.A05 = switchCompat;
        C30389EKx c30389EKx = (C30389EKx) C273418w.A0D(this.A0C);
        C45761zk c45761zkA00 = C30389EKx.A00(c30389EKx);
        EnumC34141dR enumC34141dR = EnumC34141dR.A0i;
        C2JK c2jk = C2JK.SIZE_40;
        Drawable drawable = context.getDrawable(c45761zkA00.A03(enumC34141dR, c2jk));
        String strA00 = AbstractC165597oP.A00(651);
        C24750yX.A0K(drawable, strA00);
        Drawable drawable2 = context.getDrawable(C30389EKx.A00(c30389EKx).A03(EnumC34141dR.A0j, c2jk));
        C24750yX.A0K(drawable2, strA00);
        Drawable drawable3 = context.getDrawable(C01903.action_bar_button_disabled);
        if (drawable3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        LayerDrawable layerDrawableA01 = AbstractC36567HYw.A01(drawable2, drawable3);
        Drawable drawable4 = context.getDrawable(C01903.action_bar_button_selected);
        if (drawable4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        LayerDrawable layerDrawableA012 = AbstractC36567HYw.A01(drawable, drawable4);
        Drawable drawable5 = context.getDrawable(C01903.action_bar_button_selected);
        if (drawable5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        LayerDrawable layerDrawableA013 = AbstractC36567HYw.A01(drawable2, drawable5);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, layerDrawableA01);
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, layerDrawableA012);
        stateListDrawable.addState(new int[0], layerDrawableA013);
        switchCompat.A0A = stateListDrawable;
        AbstractC36436HSr.A16(stateListDrawable, switchCompat);
        switchCompat.requestLayout();
        this.A00 = requireViewById(R.id._name_removed__res_0x7f0b05af);
        GlyphButton glyphButton = (GlyphButton) requireViewById(R.id._name_removed__res_0x7f0b1628);
        this.A02 = glyphButton;
        C30389EKx c30389EKx2 = (C30389EKx) C273418w.A0D(this.A0C);
        Resources resourcesA08 = AbstractC165607oQ.A08(this);
        C36562HYp c36562HYp = new C36562HYp(C01903.action_bar_button_default_gradient, 0);
        C36562HYp c36562HYp2 = new C36562HYp(C01903.action_bar_button_pressed, 0);
        C36562HYp c36562HYp3 = new C36562HYp(C30389EKx.A00(c30389EKx2).A03(EnumC34141dR.A0m, c2jk), 0);
        glyphButton.setImageDrawable(AbstractC36561HYo.A05(resourcesA08, c36562HYp, c36562HYp2, c36562HYp, c36562HYp2, c36562HYp3, c36562HYp3, c36562HYp3, c36562HYp3));
        this.A01 = (GlyphButton) requireViewById(R.id._name_removed__res_0x7f0b01ce);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        GlyphButton glyphButton2 = this.A01;
        C30389EKx c30389EKx3 = (C30389EKx) C273418w.A0D(this.A0C);
        C24750yX.A0G(fbUserSessionA02, 0);
        C36562HYp c36562HYp4 = new C36562HYp(C01903.action_bar_button_default_gradient, 0);
        C36562HYp c36562HYp5 = new C36562HYp(C01903.action_bar_button_selected, 0);
        C36562HYp c36562HYp6 = new C36562HYp(C01903.action_bar_button_pressed, 0);
        C36562HYp c36562HYp7 = new C36562HYp(C30389EKx.A00(c30389EKx3).A04(AnonymousClass701.A00().migIconName), 0);
        glyphButton2.setImageDrawable(AbstractC36561HYo.A05(resourcesA08, c36562HYp4, c36562HYp6, c36562HYp5, c36562HYp6, c36562HYp7, c36562HYp7, c36562HYp7, c36562HYp7));
        this.A06 = AbstractC36439HSu.A0d(this, R.id._name_removed__res_0x7f0b06d4);
        ViewOnClickListenerC34510Gai viewOnClickListenerC34510Gai = new ViewOnClickListenerC34510Gai(this, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
        this.A02.setOnClickListener(viewOnClickListenerC34510Gai);
        this.A01.setOnClickListener(viewOnClickListenerC34510Gai);
        if (z) {
            ImageView imageView = (ImageView) AbstractC93744aC.A09(this.A06);
            C30389EKx c30389EKx4 = (C30389EKx) C273418w.A0D(this.A0C);
            C36562HYp c36562HYp8 = new C36562HYp(C01903.action_bar_button_default_gradient, 0);
            C36562HYp c36562HYp9 = new C36562HYp(C01903.action_bar_button_pressed, 0);
            C36562HYp c36562HYp10 = new C36562HYp(C30389EKx.A00(c30389EKx4).A03(enumC34141dR, c2jk), 0);
            imageView.setImageDrawable(AbstractC36561HYo.A05(resourcesA08, c36562HYp8, c36562HYp9, c36562HYp8, c36562HYp9, c36562HYp10, c36562HYp10, c36562HYp10, c36562HYp10));
            imageView.setOnClickListener(viewOnClickListenerC34510Gai);
        } else {
            this.A05.setVisibility(0);
        }
        K1O k1o = new K1O(this, 0);
        this.A09 = k1o;
        this.A05.setOnCheckedChangeListener(k1o);
        A0U(true, true, false);
        AbstractC36437HSs.A1I(this.A05, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(VideoControls videoControls) {
        GlyphButton glyphButton;
        int i = 0;
        if (videoControls.A0A) {
            BTN btn = videoControls.A03;
            if (btn.A01) {
                boolean zA1Y = AbstractC22359AkK.A1Y(btn.A00);
                GlyphButton glyphButton2 = videoControls.A01;
                glyphButton2.setSelected(zA1Y);
                AbstractC165607oQ.A1E(videoControls.getContext(), glyphButton2, zA1Y ? 2132031988 : 2132031989);
                glyphButton2.setSelected(zA1Y);
                glyphButton2.setVisibility(AbstractC165627oS.A01(videoControls.A0B ? 1 : 0));
                glyphButton = videoControls.A02;
                if (zA1Y) {
                    i = 8;
                }
            } else {
                videoControls.A01.setVisibility(8);
                glyphButton = videoControls.A02;
            }
        }
        glyphButton.setVisibility(i);
    }

    public final void A0U(boolean z, boolean z2, boolean z3) {
        ViewPropertyAnimator listener;
        if (z != this.A0B) {
            SwitchCompat switchCompat = this.A05;
            switchCompat.setOnCheckedChangeListener(null);
            if (this.A06.A05()) {
                if (z3) {
                    switchCompat.setChecked(z);
                    switchCompat.setVisibility(AbstractC36437HSs.A04(z ? 1 : 0));
                    AbstractC36436HSr.A18(switchCompat);
                    if (z) {
                        AbstractC165627oS.A0I(switchCompat).setDuration(75L).setStartDelay(175L).start();
                    } else {
                        switchCompat.setAlpha(1.0f);
                    }
                } else {
                    AbstractC36436HSr.A18(switchCompat);
                    switchCompat.setAlpha(1.0f);
                    switchCompat.A02(z);
                    switchCompat.setVisibility(AbstractC36437HSs.A04(z ? 1 : 0));
                }
            } else if (z3) {
                switchCompat.setChecked(z);
            } else {
                AbstractC36436HSr.A18(switchCompat);
                switchCompat.A02(z);
            }
            switchCompat.setOnCheckedChangeListener(this.A09);
            this.A0B = z;
        }
        if (this.A07 != z2) {
            this.A07 = z2;
            View view = this.A00;
            if (z3) {
                if (view != null) {
                    AbstractC36436HSr.A18(view);
                    if (z2) {
                        view.setVisibility(0);
                        listener = view.animate().alpha(1.0f).setDuration(150L).setStartDelay(100L).setInterpolator((AccelerateDecelerateInterpolator) C273418w.A0D(this.A0D)).setListener(null);
                    } else {
                        listener = AbstractC165627oS.A0I(view).setDuration(100L).setInterpolator((AccelerateDecelerateInterpolator) C273418w.A0D(this.A0D)).setListener(this.A0E);
                    }
                    listener.start();
                    return;
                }
            } else if (view != null) {
                AbstractC36436HSr.A18(view);
                view.setAlpha(1.0f);
                view.setVisibility(z2 ? 0 : 4);
                if (z2) {
                    return;
                }
                this.A01.setVisibility(8);
                return;
            }
            C24750yX.A0O("controlButtonsLayout");
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.A08 != i5) {
            this.A08 = i5;
            this.A0A = C18O.A1S((i5 > getResources().getDimension(C01882._name_removed__res_0x7f1900a5) ? 1 : (i5 == getResources().getDimension(C01882._name_removed__res_0x7f1900a5) ? 0 : -1)));
            A00(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoControls(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ VideoControls(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoControls(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
