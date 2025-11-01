package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.stickers.model.Sticker;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hrk */
/* loaded from: classes8.dex */
public final class C37489Hrk extends AbstractC56454S8e {
    public static final C37484Hrc A0L = new C37484Hrc(3);
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public MigColorScheme A0A;
    public InterfaceC44608KzS A0B;
    public InterfaceC30094E8g A0C;
    public JOX A0D;
    public C146426sY A0E;
    public C5VY A0F;
    public InterfaceC22548AnS A0G;
    public CKJ A0H;
    public String A0I;
    public String A0J;
    public boolean A0K;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C40884JWn c40884JWn;
        InterfaceC162197iL c53z;
        InterfaceC44608KzS interfaceC44608KzS;
        AbstractC39260Iki abstractC39260Iki = (AbstractC39260Iki) c44c;
        C24750yX.A0G(abstractC39260Iki, 0);
        if (i < 0 || i >= getItemCount() || (c40884JWn = (C40884JWn) AbstractC36437HSs.A10(this, i)) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A02;
        int itemCount = getItemCount();
        JOX jox = this.A0D;
        boolean z = this.A0K;
        MigColorScheme migColorScheme = this.A0A;
        InterfaceC30094E8g interfaceC30094E8g = this.A0C;
        String str = this.A0I;
        boolean z2 = false;
        if (str != null && str.length() > 0) {
            z2 = true;
        }
        if (abstractC39260Iki instanceof C39065Ifb) {
            C39065Ifb c39065Ifb = (C39065Ifb) abstractC39260Iki;
            C18O.A1M(fbUserSession, 0, jox);
            C24750yX.A0G(migColorScheme, 6);
            Sticker stickerA00 = c40884JWn.A00();
            if (stickerA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Uri uriA06 = ((C139276fd) C273418w.A0D(c39065Ifb.A05)).A06(stickerA00);
            if (uriA06 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            LottieAnimationView lottieAnimationView = c39065Ifb.A01;
            lottieAnimationView.A09(uriA06.toString());
            c39065Ifb.A06 = ((HTL) C273418w.A0D(c39065Ifb.A04)).A1L(c39065Ifb.A00, fbUserSession, jox, stickerA00, i, z2);
            lottieAnimationView.setContentDescription(((C125385vH) c39065Ifb.A03.get()).A00(Integer.valueOf(i + 1), Integer.valueOf(itemCount), stickerA00.A0E));
            lottieAnimationView.A01 = new DH5(stickerA00, 1);
        } else if (abstractC39260Iki instanceof C39066Ifc) {
            C39066Ifc c39066Ifc = (C39066Ifc) abstractC39260Iki;
            C24750yX.A0G(fbUserSession, 0);
            C18O.A1O(jox, 4, migColorScheme);
            Sticker stickerA002 = c40884JWn.A00();
            if (stickerA002 == null) {
                throw AnonymousClass001.A0O();
            }
            c39066Ifc.A06 = ((HTL) C273418w.A0D(c39066Ifc.A04)).A1L(c39066Ifc.A00, fbUserSession, jox, stickerA002, i, z2);
            C41714JmK c41714JmKA04 = ((C143076mW) C273418w.A0D(c39066Ifc.A05)).A04(fbUserSession, stickerA002, null);
            ImageViewWithAspectRatio imageViewWithAspectRatio = c39066Ifc.A02;
            Resources.Theme theme = imageViewWithAspectRatio.getContext().getTheme();
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            theme.resolveAttribute(R.attr._name_removed__res_0x7f040ca0, typedValueA0g, true);
            C53G c53gA0Q = AbstractC165627oS.A0Q();
            c53gA0Q.A04(typedValueA0g.data);
            C273418w.A0G(c39066Ifc.A05);
            if (C143076mW.A03(stickerA002) && C5x9.A01(stickerA002)) {
                C37865HzC c37865HzC = new C37865HzC(z);
                InterfaceC163537kc interfaceC163537kc = c41714JmKA04.A00;
                C139276fd c139276fd = ((C143076mW) C273418w.A0D(c39066Ifc.A05)).A00;
                C2CD c2cdA00 = C2CD.A00(c139276fd.A07(stickerA002) != null ? c139276fd.A07(stickerA002) : c139276fd.A09(stickerA002) != null ? c139276fd.A09(stickerA002) : c139276fd.A08(stickerA002) != null ? c139276fd.A08(stickerA002) : stickerA002.A08);
                C2CD c2cd = c41714JmKA04.A01;
                EnumC49242Fa enumC49242Fa = EnumC49242Fa.FULL_FETCH;
                if (c2cdA00 == null) {
                    c53z = c2cd != null ? new C53Z(enumC49242Fa, c2cd, null) : C5LL.A02;
                } else {
                    c53z = new C53Z(enumC49242Fa, c2cdA00, null);
                    if (c2cd != null) {
                        c53z = C5LL.A03(c53z, new C53Z(enumC49242Fa, c2cd, null));
                    }
                }
                if (interfaceC163537kc != null) {
                    c53gA0Q.A0G = C54K.A00(interfaceC163537kc);
                }
                AbstractC1286864n.A04(imageViewWithAspectRatio, new AnonymousClass547(c37865HzC), AbstractC22352AkD.A0G(c53gA0Q), c53z, C39066Ifc.A07);
            } else {
                C2CD[] c2cdArrA08 = ((C143076mW) C273418w.A0D(c39066Ifc.A05)).A08(stickerA002);
                C24750yX.A0C(c2cdArrA08);
                AnonymousClass541 anonymousClass541A00 = C53Y.A00(c2cdArrA08);
                c53gA0Q.A0J = true;
                AbstractC1286864n.A05(imageViewWithAspectRatio, AbstractC22352AkD.A0G(c53gA0Q), anonymousClass541A00, C39066Ifc.A07);
            }
            imageViewWithAspectRatio.setContentDescription(((C125385vH) c39066Ifc.A03.get()).A00(Integer.valueOf(i + 1), Integer.valueOf(itemCount), stickerA002.A0E));
        } else if (abstractC39260Iki instanceof C39064Ifa) {
            C39064Ifa c39064Ifa = (C39064Ifa) abstractC39260Iki;
            C24750yX.A0G(migColorScheme, 6);
            int iB7V = migColorScheme.B7V();
            int iB7P = migColorScheme.B7P();
            c39064Ifa.A01.setBackground(new C64X(AbstractC165627oS.A02(c39064Ifa.A00), iB7V));
            FbProgressBar fbProgressBar = c39064Ifa.A02;
            if (fbProgressBar.getIndeterminateDrawable() != null) {
                fbProgressBar.getIndeterminateDrawable().mutate().setColorFilter(iB7P, PorterDuff.Mode.MULTIPLY);
            }
        } else {
            C39063IfZ c39063IfZ = (C39063IfZ) abstractC39260Iki;
            C18O.A1M(fbUserSession, 0, jox);
            C24750yX.A0G(migColorScheme, 6);
            LithoView lithoView = c39063IfZ.A01;
            C5NW c5nw = new C5NW(migColorScheme);
            InterfaceC90164Io interfaceC90164IoA00 = C146606sq.A00((C146606sq) C273418w.A0D(c39063IfZ.A00));
            C28471Ev c28471Ev = JJ7.A00;
            int iA00 = C1Vd.A00(c28471Ev, interfaceC90164IoA00, 0);
            lithoView.A11(new C25187Brs(iA00 != 1 ? iA00 != 2 ? EnumC34141dR.A3P : EnumC34141dR.A1i : EnumC34141dR.A2n, null, c5nw, C28u.CENTER, C1Vd.A00(c28471Ev, C146606sq.A00((C146606sq) C273418w.A0D(c39063IfZ.A00)), 0) == 0 ? 2132023151 : null, null, new C22461Am1(interfaceC30094E8g, 21), 100.0f, 2132018330));
        }
        Sticker stickerA003 = c40884JWn.A00();
        if (stickerA003 == null || (interfaceC44608KzS = jox.A00.A0B) == null) {
            return;
        }
        interfaceC44608KzS.CWW(stickerA003, i);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C39065Ifb c39065Ifb;
        C39063IfZ c39063IfZ;
        C24750yX.A0G(viewGroup, 0);
        LayoutInflater layoutInflaterA06 = ECH.A06(viewGroup);
        try {
            if (i != 1) {
                if (i == 2) {
                    View viewInflate = layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e0266, viewGroup, false);
                    List list = C44C.A0J;
                    C24750yX.A0F(viewInflate);
                    C24750yX.A0G(viewInflate, 1);
                    C39063IfZ c39063IfZ2 = new C39063IfZ(viewInflate);
                    c39063IfZ2.A01 = (LithoView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b093f);
                    c39063IfZ2.A00 = C273518x.A00(68452);
                    c39063IfZ = c39063IfZ2;
                } else if (i != 3) {
                    View viewInflate2 = layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e0755, viewGroup, false);
                    C4MP c4mp = (C4MP) C273418w.A0D(this.A06);
                    FbUserSession fbUserSession = this.A02;
                    AbstractC272018e.A0F(c4mp);
                    String str = C39066Ifc.__redex_internal_original_name;
                    C24750yX.A0H(fbUserSession, 1, viewInflate2);
                    C39066Ifc c39066Ifc = new C39066Ifc(viewInflate2);
                    c39066Ifc.A01 = fbUserSession;
                    c39066Ifc.A05 = C273318u.A00(49501);
                    c39066Ifc.A04 = C273318u.A00(473);
                    ImageViewWithAspectRatio imageViewWithAspectRatio = (ImageViewWithAspectRatio) AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b155a);
                    c39066Ifc.A02 = imageViewWithAspectRatio;
                    Context contextA0B = AbstractC93734aB.A0B(viewInflate2);
                    c39066Ifc.A00 = contextA0B;
                    imageViewWithAspectRatio.A00(1.0f);
                    imageViewWithAspectRatio.setOnLongClickListener(new K0Q(c39066Ifc));
                    K07.A01(imageViewWithAspectRatio, c39066Ifc, 58);
                    ViewOnTouchListenerC42255K0m.A00(imageViewWithAspectRatio, c39066Ifc, 12);
                    c39066Ifc.A03 = C27791Ba.A00(contextA0B, 69183);
                    c39065Ifb = c39066Ifc;
                } else {
                    View viewInflate3 = layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e0267, viewGroup, false);
                    List list2 = C44C.A0J;
                    C24750yX.A0F(viewInflate3);
                    C24750yX.A0G(viewInflate3, 1);
                    C39064Ifa c39064Ifa = new C39064Ifa(viewInflate3);
                    c39064Ifa.A01 = (FbLinearLayout) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b0943);
                    c39064Ifa.A02 = (FbProgressBar) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b0942);
                    c39064Ifa.A00 = AbstractC93734aB.A0B(viewInflate3);
                    c39063IfZ = c39064Ifa;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c39063IfZ;
            }
            View viewInflate4 = layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e075b, viewGroup, false);
            C4MP c4mp2 = (C4MP) C273418w.A0D(this.A07);
            FbUserSession fbUserSession2 = this.A02;
            AbstractC272018e.A0F(c4mp2);
            List list3 = C44C.A0J;
            C24750yX.A0H(fbUserSession2, 1, viewInflate4);
            C39065Ifb c39065Ifb2 = new C39065Ifb(viewInflate4);
            c39065Ifb2.A02 = fbUserSession2;
            c39065Ifb2.A04 = C273318u.A00(473);
            c39065Ifb2.A05 = C273318u.A00(69266);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) AbstractC07540Bh.A02(viewInflate4, R.id._name_removed__res_0x7f0b156d);
            c39065Ifb2.A01 = lottieAnimationView;
            Context contextA0B2 = AbstractC93734aB.A0B(viewInflate4);
            c39065Ifb2.A00 = contextA0B2;
            lottieAnimationView.setOnLongClickListener(new K0Q(c39065Ifb2));
            K07.A01(lottieAnimationView, c39065Ifb2, 59);
            ViewOnTouchListenerC42255K0m.A00(lottieAnimationView, c39065Ifb2, 13);
            c39065Ifb2.A03 = C27791Ba.A00(contextA0B2, 69183);
            c39065Ifb = c39065Ifb2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            return c39065Ifb;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        String str;
        C40884JWn c40884JWn = (i < 0 || i >= getItemCount()) ? null : (C40884JWn) AbstractC36437HSs.A10(this, i);
        if (c40884JWn == null) {
            return 0;
        }
        Integer num = c40884JWn.A01;
        if (num == C0RG.A01) {
            return 2;
        }
        if (num == C0RG.A0C) {
            return 3;
        }
        Sticker stickerA00 = c40884JWn.A00();
        if (stickerA00 == null || ((C139276fd) C273418w.A0D(this.A08)).A06(stickerA00) == null) {
            return 0;
        }
        FbUserSession fbUserSession = this.A02;
        String str2 = this.A0I;
        if (str2 == null || str2.length() <= 0) {
            return 1;
        }
        AbstractC165617oR.A19(this.A09, fbUserSession, 0);
        return (!C18N.A1X(C1CO.A08(), 36320725946614520L) || (str = this.A0I) == null || str.length() <= 0) ? 0 : 1;
    }
}
