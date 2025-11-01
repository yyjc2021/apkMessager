package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.ActionMode;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25131Bqy extends C1H4 {
    public static final CallerContext A0D = CallerContext.A0B("StandaloneMediaPickerFooterComponent");
    public C0X0 A00;
    public FbUserSession A01;
    public InterfaceC30041E6e A02;
    public BWI A03;
    public MigColorScheme A04;
    public C137236bs A05;
    public C26089CRh A06;
    public CT3 A07;
    public C146356sR A08;
    public C147186tn A09;
    public C142506lZ A0A;
    public E99 A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0F;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        C24750yX.A0G(c479229a, 0);
        C2JI.A00(c479229a, new C21742AZd(this, 40), new Object[]{this.A03});
        C2JG c2jgA00 = C2JB.A00(c479229a, C29330Dqt.A00);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        int iA00 = C41601rw.A02.A00(context);
        C1510871g c1510871g = new C1510871g();
        c1510871g.A00("");
        c1510871g.A03 = false;
        c1510871g.A05 = false;
        AnonymousClass705 anonymousClass705 = new AnonymousClass705(c1510871g);
        C273418w c273418wA0M = AbstractC165607oQ.A0M();
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
        C147186tn c147186tn = this.A09;
        InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
        Integer num = C0RG.A0L;
        gradientDrawableA09.setColor(interfaceC22548AnS.CsH(num));
        GradientDrawable gradientDrawableA092 = AbstractC22355AkG.A09(1);
        Integer num2 = C0RG.A0C;
        gradientDrawableA092.setColor(interfaceC22548AnS.CsH(num2));
        GradientDrawable gradientDrawableA093 = AbstractC22355AkG.A09(1);
        MigColorScheme migColorScheme = this.A04;
        gradientDrawableA093.setColor(migColorScheme.B7K());
        GradientDrawable gradientDrawableA094 = AbstractC22355AkG.A09(1);
        gradientDrawableA094.setColor(interfaceC22548AnS.CsH(num));
        int iA002 = (int) AbstractC22360AkL.A00(context.getResources(), C01882._name_removed__res_0x7f190008);
        Integer num3 = C0RG.A0T;
        gradientDrawableA094.setStroke(iA002, interfaceC22548AnS.CsH(num3));
        C142506lZ c142506lZ = this.A0A;
        boolean zIsEmpty = c142506lZ.A03().isEmpty();
        boolean z14 = !zIsEmpty;
        C29Y c29y = C29X.A02;
        Integer num4 = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num4, AbstractC165607oQ.A0f(iA00), 2);
        ActionMode.Callback callback = null;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        boolean z21 = false;
        boolean z22 = false;
        boolean z23 = false;
        boolean z24 = false;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, c61692qyA0t);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0J = AbstractC22363AkO.A0J(C61692qy.A01(null, num4, C28u.STRETCH, 1), EnumC45451zD.A04, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA01 = C61692qy.A01(AbstractC22363AkO.A0M(c29xA0J, enumC45451zD, 0), C0RG.A04, E03.A00, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (!r1.A00.isEmpty()) {
            List list = this.A03.A01;
            if (list.size() == 1) {
                MediaResource mediaResource = (MediaResource) AbstractC12100Xa.A0U(list);
                C53G c53gA0P = AbstractC165627oS.A0P();
                C41681s6 c41681s63 = c2h4A0V2.A00;
                Resources resourcesA09 = AbstractC165607oQ.A09(c41681s63);
                AbstractC165607oQ.A1J(c53gA0P, resourcesA09.getDimension(2132344837));
                C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0P);
                C53E c53eA06 = C53C.A06(c41681s63);
                c53eA06.A2P(mediaResource.A0G);
                c53eA06.A2T(A0D);
                c53eA06.A2R(c53fA0G);
                AbstractC22364AkP.A0l(resourcesA09, c53eA06, C01882._name_removed__res_0x7f19001a);
                AbstractC165617oR.A1E(c53eA06, enumC45451zD);
                AbstractC165617oR.A1L(c53eA06, C22383Akj.A0B(c2jgA00, this, 35));
                C2GD c2gd = C2GD.RELATIVE;
                Integer num5 = C0RG.A0Y;
                C29X c29xA012 = C61692qy.A01(null, num5, c2gd, 1);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                AbstractC22356AkH.A1B(c53eA06, c2h4A0V3);
                C29X c29xA013 = C61692qy.A01(null, num5, C2GD.ABSOLUTE, 1);
                C41681s6 c41681s64 = c2h4A0V3.A00;
                Context context2 = c41681s64.A0C;
                Resources resources = context2.getResources();
                C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0O(c29xA013, num4, AbstractC22360AkL.A00(resources, C01882._name_removed__res_0x7f19001a), 0), num2, AbstractC22360AkL.A00(resources, C01882._name_removed__res_0x7f19001a), 0);
                GradientDrawable gradientDrawableA095 = AbstractC22355AkG.A09(0);
                gradientDrawableA095.setColor(-16777216);
                Resources resources2 = context2.getResources();
                gradientDrawableA095.setCornerRadius(resources2.getDimension(2132344837));
                gradientDrawableA095.setAlpha((int) (resources2.getFraction(R.fraction.overlay_alpha, 1, 1) * 255.0f));
                AbstractC22358AkJ.A1C(new IRE(SY2.AEn, EnumC40079Izt.SIZE_20, EnumC40081Izv.FILLED, EnumC41571rt.A07, null), c41681s64, AbstractC165627oS.A0V(c41681s64), c2h4A0V3, C61692qy.A01(c29xA0O, num4, gradientDrawableA095, 2));
                c1gbA0F = C2H5.A0F(c41681s63, c2h4A0V3, c29xA012);
            } else {
                C24879Bmu c24879Bmu = new C24879Bmu();
                c24879Bmu.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1gbA0F = c24879Bmu;
            }
            c2h4A0V2.A00(c1gbA0F);
        }
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s65 = c2h4A0V2.A00;
        C137236bs c137236bs = this.A05;
        C146356sR c146356sR = this.A08;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(E04.A00);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132033391);
        Resources resourcesA092 = AbstractC165607oQ.A09(c41681s65);
        c2h4A0V2.A00(new C168937v6(callback, z24 ? 1 : 0, fbUserSession, z23 ? 1 : 0, z22 ? 1 : 0, z21 ? 1 : 0, z20 ? 1 : 0, c41681s65, c49332FjA0b, AbstractC165637oT.A0O(null, num2, AbstractC22360AkL.A00(resourcesA092, C01882._name_removed__res_0x7f19001a), 0), z19 ? 1 : 0, c137236bs, anonymousClass705, c146356sR, c147186tn, z18 ? 1 : 0, z17 ? 1 : 0, strA08, z16 ? 1 : 0, z15 ? 1 : 0, i, z13 ? 1 : 0, z12 ? 1 : 0, z11 ? 1 : 0, z10 ? 1 : 0, z9 ? 1 : 0, z8 ? 1 : 0, z7 ? 1 : 0, z6 ? 1 : 0, z5 ? 1 : 0, z4 ? 1 : 0, 2147483136, 7, z3 ? 1 : 0, z2 ? 1 : 0, z ? 1 : 0));
        if (this.A0C) {
            C29X c29xA0O2 = AbstractC165637oT.A0O(AbstractC165637oT.A0O(AbstractC22362AkN.A0H(null, AbstractC22352AkD.A00(enumC45451zD), 0), num4, AbstractC22360AkL.A00(resourcesA092, C01882._name_removed__res_0x7f19001a), 0), num2, AbstractC22360AkL.A00(resourcesA092, C01882._name_removed__res_0x7f19001a), 0);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
            C41681s6 c41681s66 = c2h4A0V4.A00;
            C2GG c2ggA05 = C2GF.A05(c41681s66);
            AbstractC165607oQ.A1M(c2ggA05);
            c2ggA05.A2P(AbstractC165627oS.A1Y(c2jgA00) ? interfaceC22548AnS.CsH(num) : interfaceC22548AnS.CsH(C0RG.A0Q));
            c2ggA05.A1o(c28u);
            AbstractC165617oR.A1L(c2ggA05, new C22549AnT(20, c2h4A0V4, c2jgA00, this));
            c2ggA05.A17(2132023005);
            if (!AbstractC165627oS.A1Y(c2jgA00)) {
                gradientDrawableA093 = gradientDrawableA092;
            }
            c2ggA05.A1Q(gradientDrawableA093);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A7q, AbstractC165617oR.A0D(c273418wA0M));
            AbstractC22355AkG.A1F(c2ggA05, EnumC45451zD.A07);
            AbstractC22364AkP.A0l(AbstractC165607oQ.A09(c41681s66), c2ggA05, C01882._name_removed__res_0x7f19001a);
            AbstractC165627oS.A1I(AbstractC22352AkD.A0E(c2ggA05), c41681s65, c2h4A0V4, c2h4A0V2, c29xA0O2);
        }
        C29X c29xA0O3 = AbstractC165637oT.A0O(AbstractC165637oT.A0O(AbstractC22362AkN.A0H(null, AbstractC22352AkD.A00(enumC45451zD), 0), num4, AbstractC22360AkL.A00(resourcesA092, C01882._name_removed__res_0x7f19001a), 0), num2, AbstractC22360AkL.A00(resourcesA092, C01882._name_removed__res_0x7f19001a), 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        C41681s6 c41681s67 = c2h4A0V5.A00;
        C80W c80wA05 = C80V.A05(c41681s67);
        c80wA05.A2R(fbUserSession);
        int iCsH = interfaceC22548AnS.CsH(num3);
        C80V c80v = c80wA05.A01;
        c80v.A00 = iCsH;
        c80v.A0F = false;
        c80wA05.A1Q(gradientDrawableA09);
        c80v.A07 = AbstractC165607oQ.A0b(new C22554AnZ(this, 21));
        c80v.A0A = false;
        c80wA05.A2Q(AbstractC165617oR.A0D(c273418wA0M).A04(EnumC34131dQ.A6g));
        c80wA05.A2S(z14);
        AbstractC22355AkG.A1F(c80wA05, EnumC45451zD.A07);
        Resources resourcesA093 = AbstractC165607oQ.A09(c41681s67);
        AbstractC22364AkP.A0l(resourcesA093, c80wA05, C01882._name_removed__res_0x7f19001a);
        c2h4A0V5.A00(c80wA05.A2N());
        if (!zIsEmpty) {
            int size = c142506lZ.A03().size();
            C2HE c2heA05 = C2H9.A05(c41681s67, 0);
            c2heA05.A2q(String.valueOf(size));
            c2heA05.A2t(false);
            c2heA05.A2T();
            c2heA05.A2Z();
            c2heA05.A2p(migColorScheme);
            c2heA05.A1Q(gradientDrawableA094);
            c2heA05.A2S();
            c2heA05.A0R();
            c2heA05.A13(AbstractC22360AkL.A00(resourcesA093, C01882._name_removed__res_0x7f190066));
            c2heA05.A1v(AnonymousClass277.END, AbstractC22360AkL.A00(resourcesA093, C01882._name_removed__res_0x7f190066));
            AbstractC22364AkP.A0l(resourcesA093, c2heA05, C01882._name_removed__res_0x7f190014);
            AbstractC93744aC.A1H(c2h4A0V5, c2heA05);
        }
        AbstractC22359AkK.A1J(C2H5.A0F(c41681s65, c2h4A0V5, c29xA0O3), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0d);
    }
}
