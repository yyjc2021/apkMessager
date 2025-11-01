package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUw */
/* loaded from: classes8.dex */
public final class C38681IUw extends AbstractC63432tz {
    public static final CallerContext A0F = CallerContext.A0B("FullScreenPhotoComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Fragment A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadKey A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44356KvJ A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44358KvL A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    public C38681IUw() {
        super("FullScreenPhotoComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C5WZ c5wzA09;
        C41681s6 c41681s6;
        switch (c89744Gn.A01) {
            case -1488058955:
                c41681s6 = c89744Gn.A00.A00;
                if (((C38734IWx) AbstractC165617oR.A0K(c41681s6)).A02) {
                }
                return null;
            case -1351902487:
                InterfaceC44358KvL interfaceC44358KvL = ((C38681IUw) c89744Gn.A00.A01).A05;
                if (interfaceC44358KvL != null) {
                    interfaceC44358KvL.onDismiss();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 127252204:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                C38681IUw c38681IUw = (C38681IUw) c4aq;
                String str = c38681IUw.A08;
                String str2 = c38681IUw.A07;
                String str3 = c38681IUw.A06;
                boolean z = c38681IUw.A0C;
                Fragment fragment = c38681IUw.A00;
                InterfaceC44356KvJ interfaceC44356KvJ = c38681IUw.A03;
                InterfaceC164647mX interfaceC164647mX = c38681IUw.A04;
                AbstractC165637oT.A11(0, c41681s62, str, str3);
                C24750yX.A0G(fragment, 6);
                C5WZ c5wz = (C5WZ) interfaceC164647mX;
                C5WZ c5wzA092 = c5wz != null ? c5wz.A09(str3) : null;
                C41996JtR c41996JtR = (C41996JtR) AbstractC272018e.A05(115537);
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC22359AkK.A0N(), "updateState:FullScreenPhotoComponent.onToggleShowMenu");
                }
                c41996JtR.A06(C41681s6.A00(c41681s62), fragment, new C23927BRe(str, 1, str2, str3, z), new C187128rE(32, c5wzA092, interfaceC44356KvJ));
                return null;
            case 1756537876:
                c41681s6 = c89744Gn.A00.A00;
                if (!((C38734IWx) AbstractC165617oR.A0K(c41681s6)).A02) {
                }
                return null;
            case 2036748691:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s63 = c1gf2.A00;
                EnumC39805IvC enumC39805IvC = (EnumC39805IvC) c89744Gn.A03[0];
                C38681IUw c38681IUw2 = (C38681IUw) c4aq2;
                InterfaceC44356KvJ interfaceC44356KvJ2 = c38681IUw2.A03;
                String str4 = c38681IUw2.A06;
                InterfaceC164647mX interfaceC164647mX2 = c38681IUw2.A04;
                ThreadKey threadKey = c38681IUw2.A02;
                AbstractC93764aE.A0j(0, c41681s63, interfaceC44356KvJ2, str4);
                C24750yX.A0G(enumC39805IvC, 6);
                if (c41681s63.A02 != null) {
                    c41681s63.A0S(AbstractC22359AkK.A0N(), "updateState:FullScreenPhotoComponent.onToggleShowMenu");
                }
                C5WZ c5wz2 = (C5WZ) interfaceC164647mX2;
                if (c5wz2 != null && (c5wzA09 = c5wz2.A09(str4)) != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("message", c5wzA09);
                    mapA0w.put("thread_key", threadKey);
                    mapA0w.put("entry_point", "THREAD");
                    interfaceC44356KvJ2.Bnd(enumC39805IvC, mapA0w);
                    return null;
                }
                return null;
            default:
                return null;
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:FullScreenPhotoComponent.onToggleShowMenu");
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Uri uriA04;
        C1GB c1gbA0E;
        AbstractC88894Cm abstractC88894CmA01;
        C1GB c1gb;
        C26u c26uA01;
        C38734IWx c38734IWx = (C38734IWx) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        InterfaceC44358KvL interfaceC44358KvL = this.A05;
        boolean z = this.A0B;
        boolean z2 = this.A0D;
        ThreadKey threadKey = this.A02;
        InterfaceC164647mX interfaceC164647mX = this.A04;
        String str = this.A09;
        boolean z3 = this.A0E;
        Map map = this.A0A;
        C26u c26uA00 = null;
        boolean z4 = c38734IWx.A02;
        Uri uri = c38734IWx.A01;
        Drawable drawable = c38734IWx.A00;
        String strA0O = c41681s6.A0O();
        J84 j84 = new J84();
        j84.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC60151UAv c193809Cx = (AbstractC36459HTy) c41681s6.A0N(j84, strA0O, 0);
        if (c193809Cx == null) {
            c193809Cx = new C193809Cx(1);
            c41681s6.A0U(j84, c193809Cx, strA0O, 0);
        }
        C24750yX.A0G(fbUserSession, 1);
        AbstractC165617oR.A1X(uri, 14, drawable);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (str == null) {
            uriA04 = null;
        } else {
            uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        Context context = c41681s6.A0C;
        EnumC41571rt enumC41571rt = EnumC41571rt.A0X;
        C41611rx c41611rx = C41601rw.A02;
        c26uA012.A15(c41611rx.A03(context, enumC41571rt));
        AbstractC22354AkF.A1H(c26uA012, c41681s6, C38681IUw.class, "FullScreenPhotoComponent", -1488058955);
        c26uA012.A0b(100.0f);
        c26uA012.A2V();
        c26uA012.A0q(100.0f);
        if (z2) {
            IV9 iv9 = new IV9();
            IJK ijk = new IJK(iv9, c41681s6, 0, 0);
            ijk.A03 = new String[]{"fbUserSession", "imageOptionsBuilder", "imageSource"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            ijk.A02 = bitSetA1D;
            ijk.A01 = iv9;
            ijk.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            iv9.A00 = fbUserSession;
            bitSetA1D.set(0);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0J = true;
            c53gA0E.A02(C01872._name_removed__res_0x7f1800de);
            HTF.A00(c53gA0E);
            c53gA0E.A07(drawable);
            ((HTF) c53gA0E).A0B = true;
            c53gA0E.A04 = C01903.full_photo_progress;
            ijk.A01.A03 = c53gA0E;
            ijk.A02.set(1);
            C1076953w c1076953wA04 = C5LL.A04(C5LL.A01(uriA04, null), C5LL.A01(uri, null), map);
            IV9 iv92 = ijk.A01;
            iv92.A04 = c1076953wA04;
            ijk.A02.set(2);
            iv92.A02 = c193809Cx;
            iv92.A01 = InterfaceC84623wX.A05;
            ijk.A1o(C28u.STRETCH);
            ijk.A0K();
            ijk.A01.A06 = z3;
            AbstractC88894Cm.A05(ijk.A02, ijk.A03, 3);
            ijk.A0D();
            c1gbA0E = ijk.A01;
            C24750yX.A0C(c1gbA0E);
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A1o(C28u.STRETCH);
            c53eA06.A2T(A0F);
            c53eA06.A0K();
            C53G c53gA0E2 = AbstractC165607oQ.A0E();
            c53gA0E2.A0J = true;
            c53gA0E2.A02(C01872._name_removed__res_0x7f1800de);
            HTF.A00(c53gA0E2);
            c53gA0E2.A07(drawable);
            ((HTF) c53gA0E2).A0B = true;
            c53gA0E2.A04 = C01903.full_photo_progress;
            c53gA0E2.A01(InterfaceC84623wX.A05);
            AbstractC165617oR.A18(c53eA06, c53gA0E2);
            c53eA06.A2S(C5LL.A01(uri, map));
            c53eA06.A2Q(c193809Cx);
            c53eA06.A00.A07 = Boolean.valueOf(z3);
            c1gbA0E = AbstractC165617oR.A0E(c53eA06);
        }
        c26uA012.A2P(c1gbA0E);
        if (z4) {
            abstractC88894CmA01 = C26D.A01(c41681s6, null, 0);
            abstractC88894CmA01.A0b(100.0f);
            abstractC88894CmA01.A0q(100.0f);
            abstractC88894CmA01.A15(c41611rx.A03(context, EnumC41571rt.A0k));
            abstractC88894CmA01.A0R();
        } else {
            abstractC88894CmA01 = null;
        }
        c26uA012.A2O(abstractC88894CmA01);
        if (interfaceC44358KvL != null) {
            C9P9 c9p9 = new C9P9();
            IJ6 ij6 = new IJ6(c9p9, c41681s6, 0, 0);
            ij6.A03 = new String[]{"glyph"};
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
            ij6.A02 = bitSetA1D2;
            ij6.A01 = c9p9;
            ij6.A00 = c41681s6;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ij6.A28("android.widget.Button");
            c9p9.A00 = 2130706432;
            AbstractC165607oQ.A1N(ij6, c41681s6, C38681IUw.class, "FullScreenPhotoComponent");
            ij6.A17(2132022981);
            C9P9 c9p92 = ij6.A01;
            c9p92.A02 = -1;
            C41731sB c41731sB = ((AbstractC88894Cm) ij6).A02;
            c9p92.A07 = c41731sB.A00.getDrawable(C01892.fb_ic_cross_outline_24);
            ij6.A02.set(0);
            ij6.A23(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19001b);
            ij6.A23(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19001b);
            ij6.A0R();
            ij6.A24(AnonymousClass277.ALL, c41731sB.A05(C01882._name_removed__res_0x7f19001b));
            AbstractC88894Cm.A05(ij6.A02, ij6.A03, 1);
            ij6.A0D();
            c1gb = ij6.A01;
        } else {
            c1gb = null;
        }
        c26uA012.A2P(c1gb);
        if (z4 || z) {
            c26uA01 = null;
        } else {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A28("android.widget.Button");
            AbstractC22354AkF.A1H(c26uA01, c41681s6, C38681IUw.class, "FullScreenPhotoComponent", 1756537876);
            c26uA01.A17(2132027023);
            c26uA01.A0R();
            c26uA01.A23(AnonymousClass277.START, C01882._name_removed__res_0x7f190047);
            c26uA01.A23(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f190014);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2P(c41611rx.A03(context, EnumC41571rt.A1W));
            c2ggA05.A1A(C01882._name_removed__res_0x7f19003c);
            c2ggA05.A2S(C01892.fb_ic_share_external_outline_24);
            c2ggA05.A2O();
            c2ggA05.A1K(C01882._name_removed__res_0x7f19003c);
            c26uA01.A2O(c2ggA05);
            C2IM c2imA05 = C2IK.A05(c41681s6, 0);
            c2imA05.A2W();
            c2imA05.A2o(c41611rx.A03(context, EnumC41571rt.A1Z));
            c2imA05.A2r(2132027023);
            c2imA05.A2t(C01882._name_removed__res_0x7f190030);
            c2imA05.A2u(1);
            C2IK c2ik = c2imA05.A01;
            c2ik.A0O = ((AbstractC88894Cm) c2imA05).A02.A03(C01872._name_removed__res_0x7f1802a9);
            c2ik.A06 = r11.A05(C01882._name_removed__res_0x7f190008);
            c2ik.A07 = r11.A05(C01882._name_removed__res_0x7f190008);
            c26uA01.A2O(c2imA05);
        }
        c26uA012.A2O(c26uA01);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A2U();
        c26uA013.A0R();
        c26uA013.A22(AnonymousClass277.BOTTOM, 0);
        c26uA013.A2O(AbstractC40479JFy.A00(c41681s6, c41681s6.A0E(C38681IUw.class, "FullScreenPhotoComponent", 127252204), 2132032555));
        c26uA013.A2O((threadKey == null || !C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36315739495606455L)) ? null : AbstractC40479JFy.A00(c41681s6, c41681s6.A0G(C38681IUw.class, "FullScreenPhotoComponent", new Object[]{EnumC39805IvC.A02}, 2036748691), 2132022834));
        c26uA013.A2O((threadKey != null && C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36315739503732993L) && ThreadKey.A0Z(threadKey)) ? AbstractC40479JFy.A00(c41681s6, c41681s6.A0G(C38681IUw.class, "FullScreenPhotoComponent", new Object[]{EnumC39805IvC.A05}, 2036748691), 2132032974) : null);
        if ((C6EI.A0E(interfaceC164647mX) || C118395hd.A03(interfaceC164647mX)) && C18N.A1X(interfaceC90164IoA08, 36321052378547366L)) {
            c26uA00 = AbstractC40479JFy.A00(c41681s6, c41681s6.A0G(C38681IUw.class, "FullScreenPhotoComponent", new Object[]{EnumC39805IvC.A03}, 2036748691), 2132025050);
        }
        c26uA013.A2O(c26uA00);
        c26uA013.A2O(AbstractC40479JFy.A00(c41681s6, c41681s6.A0E(C38681IUw.class, "FullScreenPhotoComponent", -1488058955), 2132019732));
        c26uA013.A0q(100.0f);
        C26T c26t = c26uA013.A00;
        C29Y c29y = C29X.A02;
        C18O.A1N(c26t, 2, c29y);
        IMH imh = new IMH();
        imh.A00 = fbUserSession;
        imh.A01 = c26t;
        imh.A03 = z4;
        imh.A02 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0X(c26uA012, imh);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38734IWx();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38734IWx c38734IWx = (C38734IWx) abstractC64162vT;
        String str = this.A08;
        C24750yX.A0G(str, 4);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(0);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c38734IWx.A00 = colorDrawableA06;
        c38734IWx.A01 = uriA04;
        c38734IWx.A02 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, 2130706432, AbstractC22354AkF.A0r(), this.A05, this.A01, this.A00, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D), this.A0A, this.A04, null, this.A06, this.A07, this.A08, Boolean.valueOf(this.A0E), this.A02, this.A09};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
