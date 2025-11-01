package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.resources.p103ui.FbFrameLayout;

/* renamed from: X.Az8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC23216Az8 extends C44C implements View.OnClickListener {
    public Drawable A00;
    public View A01;
    public C0X0 A02;
    public C2ON A03;
    public C23341B4m A04;
    public CUR A05;
    public C81093pf A06;
    public BRU A07;
    public CZL A08;
    public FbFrameLayout A09;
    public boolean A0A;

    public static final GradientDrawable A00(ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8) {
        int i = 0;
        int iA03 = AbstractC43351vP.A03(0.5f);
        int iA032 = AbstractC43351vP.A03(0.9f);
        int iA033 = AbstractC43351vP.A03(0.7f);
        int iA034 = AbstractC43351vP.A03(1.0f);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        if (viewOnClickListenerC23216Az8.A0A) {
            iA033 = 0;
            iA032 = 0;
        } else {
            i = iA034;
        }
        return new GradientDrawable(orientation, new int[]{iA03, 0, 0, 0, 0, iA033, iA032, i});
    }

    public static final void A01(GradientDrawable gradientDrawable, ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8) {
        Drawable drawable = viewOnClickListenerC23216Az8.A00;
        if (drawable != null) {
            FbFrameLayout fbFrameLayout = viewOnClickListenerC23216Az8.A09;
            if (fbFrameLayout == null) {
                C24750yX.A0O("aiBotBackgroundContainer");
                throw C0RU.createAndThrow();
            }
            fbFrameLayout.setBackground(AbstractC22358AkJ.A0F(drawable, gradientDrawable));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0A(Context context, FbUserSession fbUserSession, BRU bru, C34781ei c34781ei) {
        AbstractC93764aE.A0j(0, bru, fbUserSession, c34781ei);
        String str = bru.A09;
        if (str == null && bru.A0C == null) {
            return;
        }
        boolean zA1X = C18N.A1X(C1CO.A08(), this.A05.A02.A0E ? 36325789712669445L : 36325789712734982L);
        C81093pf c81093pf = this.A06;
        if (c81093pf != null) {
            c81093pf.A0C("image_load_start");
        }
        String str2 = zA1X ? bru.A0C : null;
        Drawable drawableAK9 = C1075053c.A01().AK9(null);
        C1076953w c1076953wA03 = C5LL.A03(C5LL.A02(str2, null), C5LL.A02(str, null));
        C81093pf c81093pf2 = this.A06;
        if (c81093pf2 != null) {
            c81093pf2.A0E("low_res_image_available", String.valueOf(AnonymousClass001.A1S(str2)));
        }
        C1075753k c1075753kA05 = C1075053c.A03().A05(C18N.A0F(context), c1076953wA03);
        InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
        C24750yX.A0K(drawableAK9, "null cannot be cast to non-null type com.facebook.fresco.vito.core.FrescoDrawableInterface");
        interfaceC164557mNA01.ATM(null, null, null, (C7n7) drawableAK9, c1075753kA05, null, new C22713AqE(this, 1), CallerContext.A0B("AiBotImmersivePreviewViewHolder"));
        this.A00 = drawableAK9;
        A01(A00(this), this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1560816348);
        if (A03() != -1) {
            C23341B4m.A04(this.A04).A0D.getValue();
        }
        C0DX.A0B(-49433694, iA05);
    }
}
