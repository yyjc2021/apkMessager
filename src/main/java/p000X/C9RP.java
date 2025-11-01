package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.rtc.views.self.SelfOverlayContentView;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.9RP */
/* loaded from: classes5.dex */
public final class C9RP extends AbstractC197919Vn implements InterfaceC22313Aja {
    public SelfOverlayContentView A00;
    public final FbUserSession A01;
    public final C201209gf A02;
    public final C0K4 A03;
    public final Context A04;

    public C9RP(Context context) {
        super(context);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "SelfVideoParticipantView");
        this.A01 = fbUserSessionA01;
        this.A03 = C187098rB.A00(C0RG.A0C, this, 10);
        C271918d.A00(148118).get();
        Context contextA0B = AbstractC93734aB.A0B(this);
        C24750yX.A0G(fbUserSessionA01, 0);
        C273418w.A0G(((C174138Be) C1C7.A02(null, fbUserSessionA01, 68443)).A01);
        ScaledTextureView scaledTextureView = new ScaledTextureView(contextA0B, null, C123995sc.A00() ? C9Y3.FILL_DYNAMIC : C9Y3.CROP_DYNAMIC);
        C201209gf c201209gf = new C201209gf();
        TextureViewSurfaceTextureListenerC54161QxQ textureViewSurfaceTextureListenerC54161QxQ = new TextureViewSurfaceTextureListenerC54161QxQ(c201209gf, 3);
        c201209gf.A01 = textureViewSurfaceTextureListenerC54161QxQ;
        c201209gf.A00 = new SurfaceHolderCallbackC54153QxF(c201209gf, 1);
        c201209gf.A03 = new C271918d(scaledTextureView.getContext(), 66397);
        c201209gf.A04 = AbstractC93744aC.A0G();
        c201209gf.A07 = scaledTextureView;
        if (scaledTextureView.getSurfaceTextureListener() != null) {
            C18N.A0I(c201209gf.A04).DBR("rtc_self_view_wrapper", "textureview listener is not null");
        }
        if (!((C177158Rg) c201209gf.A03.get()).A08()) {
            scaledTextureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC54161QxQ);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c201209gf;
        this.A04 = contextA0B;
        A0T(C01932._name_removed__res_0x7f1e0709);
        SelfOverlayContentView selfOverlayContentView = (SelfOverlayContentView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1057);
        this.A00 = selfOverlayContentView;
        C201209gf c201209gf2 = this.A02;
        c201209gf2.A06 = new QFA(this);
        if (selfOverlayContentView == null) {
            throw AnonymousClass001.A0O();
        }
        ScaledTextureView scaledTextureView2 = c201209gf2.A07;
        Preconditions.checkNotNull(scaledTextureView2);
        C24750yX.A0G(scaledTextureView2, 0);
        View view = selfOverlayContentView.A01;
        if (view != null) {
            selfOverlayContentView.A06.removeView(view);
            selfOverlayContentView.A01 = null;
        }
        selfOverlayContentView.A01 = scaledTextureView2;
        selfOverlayContentView.A06.addView(scaledTextureView2, 0);
        SelfOverlayContentView.A01(selfOverlayContentView);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0174 A[Catch: all -> 0x019f, TryCatch #1 {all -> 0x019f, blocks: (B:83:0x000e, B:85:0x0012, B:87:0x0018, B:89:0x0022, B:91:0x002c, B:94:0x0033, B:105:0x007b, B:106:0x007d, B:101:0x0043, B:103:0x005b, B:108:0x0082, B:109:0x0093, B:110:0x0096, B:112:0x009c, B:114:0x00ca, B:115:0x00e3, B:117:0x00e9, B:128:0x011d, B:129:0x0120, B:134:0x013c, B:137:0x016a, B:141:0x0177, B:142:0x0179, B:146:0x0182, B:147:0x0184, B:145:0x017f, B:140:0x0174, B:125:0x0111, B:127:0x0117, B:150:0x0195, B:152:0x019e, B:118:0x00f6, B:120:0x00fe, B:121:0x0101, B:123:0x0105, B:151:0x019a), top: B:158:0x000e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x017f A[Catch: all -> 0x019f, TryCatch #1 {all -> 0x019f, blocks: (B:83:0x000e, B:85:0x0012, B:87:0x0018, B:89:0x0022, B:91:0x002c, B:94:0x0033, B:105:0x007b, B:106:0x007d, B:101:0x0043, B:103:0x005b, B:108:0x0082, B:109:0x0093, B:110:0x0096, B:112:0x009c, B:114:0x00ca, B:115:0x00e3, B:117:0x00e9, B:128:0x011d, B:129:0x0120, B:134:0x013c, B:137:0x016a, B:141:0x0177, B:142:0x0179, B:146:0x0182, B:147:0x0184, B:145:0x017f, B:140:0x0174, B:125:0x0111, B:127:0x0117, B:150:0x0195, B:152:0x019e, B:118:0x00f6, B:120:0x00fe, B:121:0x0101, B:123:0x0105, B:151:0x019a), top: B:158:0x000e, inners: #0 }] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        int i;
        boolean z;
        int i2;
        View viewA01;
        int i3;
        C21230ADl c21230ADl = (C21230ADl) interfaceC21880Abz;
        C24750yX.A0G(c21230ADl, 0);
        C02M.A05("SelfVideoParticipantView.render", -1546191352);
        try {
            SelfOverlayContentView selfOverlayContentView = this.A00;
            if (selfOverlayContentView == null) {
                throw AnonymousClass001.A0O();
            }
            int i4 = c21230ADl.A00;
            if (selfOverlayContentView.A00 != i4) {
                selfOverlayContentView.A00 = i4;
                C43961wV c43961wV = selfOverlayContentView.A09;
                if (c43961wV.A05()) {
                    View viewA09 = AbstractC93744aC.A09(c43961wV);
                    if (viewA09.getParent() != null && viewA09.getLayoutParams() != null) {
                        try {
                            FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(viewA09);
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    i3 = i4 == 3 ? 8388659 : 8388661;
                                } else {
                                    layoutParamsA0J.gravity = 8388693;
                                    if (((C49W) AbstractC29061Hl.A06(selfOverlayContentView.A03, 65713)).B7d().A02) {
                                        Resources resources = selfOverlayContentView.getResources();
                                        ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = resources.getDimensionPixelOffset(2132344837);
                                        ((ViewGroup.MarginLayoutParams) layoutParamsA0J).rightMargin = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e);
                                        ((ViewGroup.MarginLayoutParams) layoutParamsA0J).bottomMargin = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e);
                                    }
                                    viewA09.requestLayout();
                                }
                            }
                            layoutParamsA0J.gravity = i3;
                            viewA09.requestLayout();
                        } catch (Exception e) {
                            C78343kV.A03.A02("SelfOverlayContentView", "Error updating mute icon layout parameters for location: %d", e, Integer.valueOf(i4));
                        }
                    }
                }
                SelfOverlayContentView.A01(selfOverlayContentView);
            }
            if (c21230ADl.A04) {
                MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(selfOverlayContentView.getContext(), 66205);
                C43961wV c43961wV2 = selfOverlayContentView.A0A;
                c43961wV2.A01();
                AbstractC165617oR.A11(c43961wV2.A01(), migColorSchemeA0Z.AbG());
                Drawable indeterminateDrawable = ((ProgressBar) AbstractC165617oR.A0B(c43961wV2.A01(), R.id._name_removed__res_0x7f0b1853)).getIndeterminateDrawable();
                if (indeterminateDrawable == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, indeterminateDrawable, migColorSchemeA0Z.BOc());
                c43961wV2.A01().setVisibility(0);
                selfOverlayContentView.A08.A01().setVisibility(8);
            } else {
                View viewA012 = selfOverlayContentView.A0A.A01();
                if (viewA012 != null) {
                    viewA012.setVisibility(8);
                }
                if (selfOverlayContentView.A02) {
                    selfOverlayContentView.A08.A01().setVisibility(0);
                }
            }
            String str = c21230ADl.A02;
            C43961wV c43961wV3 = selfOverlayContentView.A07;
            if (str == null) {
                if (c43961wV3.A05()) {
                    i = 8;
                    viewA01 = c43961wV3.A01();
                }
                z = c21230ADl.A05;
                boolean z2 = c21230ADl.A03;
                FbUserSession fbUserSession = selfOverlayContentView.A03;
                boolean zA05 = ((C40601pw) AbstractC29061Hl.A06(fbUserSession, 68132)).A05();
                LithoView lithoView = selfOverlayContentView.A05;
                if (!z) {
                    i2 = zA05 ? 8 : 0;
                }
                lithoView.setVisibility(i2);
                Context context = selfOverlayContentView.getContext();
                MigColorScheme migColorSchemeA0Z2 = AbstractC93754aD.A0Z(context, 66204);
                C79063lu c79063luA05 = C79053lt.A05(lithoView.A0A);
                c79063luA05.A2R(fbUserSession);
                c79063luA05.A2S(EnumC34141dR.A1T);
                c79063luA05.A2Q();
                c79063luA05.A2Y(migColorSchemeA0Z2);
                c79063luA05.A2L(context.getResources().getString(z2 ? 2132032122 : 2132032123));
                c79063luA05.A2V(!z2 ? C29V.A04 : EnumC45781zm.A0J);
                c79063luA05.A2W(!z2 ? EnumC45781zm.A04 : EnumC65142xE.A04);
                lithoView.A10(c79063luA05.A2O());
                C02M.A00(-610109008);
            }
            c43961wV3.A01();
            TextView textView = (TextView) AbstractC93744aC.A09(c43961wV3);
            textView.setText(str);
            i = 0;
            viewA01 = textView;
            viewA01.setVisibility(i);
            z = c21230ADl.A05;
            boolean z22 = c21230ADl.A03;
            FbUserSession fbUserSession2 = selfOverlayContentView.A03;
            boolean zA052 = ((C40601pw) AbstractC29061Hl.A06(fbUserSession2, 68132)).A05();
            LithoView lithoView2 = selfOverlayContentView.A05;
            if (!z) {
            }
            lithoView2.setVisibility(i2);
            Context context2 = selfOverlayContentView.getContext();
            MigColorScheme migColorSchemeA0Z22 = AbstractC93754aD.A0Z(context2, 66204);
            C79063lu c79063luA052 = C79053lt.A05(lithoView2.A0A);
            c79063luA052.A2R(fbUserSession2);
            c79063luA052.A2S(EnumC34141dR.A1T);
            c79063luA052.A2Q();
            c79063luA052.A2Y(migColorSchemeA0Z22);
            c79063luA052.A2L(context2.getResources().getString(z22 ? 2132032122 : 2132032123));
            c79063luA052.A2V(!z22 ? C29V.A04 : EnumC45781zm.A0J);
            c79063luA052.A2W(!z22 ? EnumC45781zm.A04 : EnumC65142xE.A04);
            lithoView2.A10(c79063luA052.A2O());
            C02M.A00(-610109008);
        } catch (Throwable th) {
            C02M.A00(-604780631);
            throw th;
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1217660673);
        C02M.A05("SelfVideoParticipantView.onAttachedToWindow", -2047730241);
        try {
            super.onAttachedToWindow();
            ((C8KY) this.A03.getValue()).A0Z(this);
            C02M.A00(1296853697);
            C0DX.A0C(1981309340, iA06);
        } catch (Throwable th) {
            C02M.A00(1159404048);
            C0DX.A0C(1765693814, iA06);
            throw th;
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-314425178);
        C02M.A05("SelfVideoParticipantView.onDetachedFromWindow", -258968139);
        try {
            ((C8KY) this.A03.getValue()).A0X();
            super.onDetachedFromWindow();
            C02M.A00(-952335661);
            C0DX.A0C(-1627032644, iA06);
        } catch (Throwable th) {
            C02M.A00(1589932331);
            C0DX.A0C(-548064411, iA06);
            throw th;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(2044299660);
        super.onSizeChanged(i, i2, i3, i4);
        C8KY c8ky = (C8KY) this.A03.getValue();
        Rect rect = new Rect(0, 0, i, i2);
        if (c8ky.A00 == 1 && !AbstractC165637oT.A1X(c8ky.A0H)) {
            C8J7 c8j7A0N = AbstractC165617oR.A0N(c8ky.A05);
            if (!C24750yX.areEqual(c8j7A0N.A05, rect)) {
                c8j7A0N.A05 = rect;
                Iterator it = c8j7A0N.A0S.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
        C0DX.A0C(-41993411, iA06);
    }

    @Override // android.view.View
    public void setVisibility(int i) throws Resources.NotFoundException, NumberFormatException {
        super.setVisibility(i);
        C8r3 c8r3 = (C8r3) this.A03.getValue();
        if (i == 0) {
            c8r3.A0Z(this);
        } else {
            c8r3.A0X();
        }
    }
}
