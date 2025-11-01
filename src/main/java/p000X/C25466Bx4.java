package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bx4 */
/* loaded from: classes6.dex */
public final class C25466Bx4 extends AbstractC63432tz {
    public static final ImmutableList A0A = ImmutableList.m410of();

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44202Ksk A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25466Bx4() {
        super("SecondarySheetHeaderComponent");
        this.A08 = false;
        this.A04 = A0A;
    }

    public static BZC A05(C41681s6 c41681s6) {
        C25466Bx4 c25466Bx4 = new C25466Bx4();
        BZC bzc = new BZC(c25466Bx4, c41681s6, 0, 0);
        bzc.A03 = new String[]{"fbUserSession", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzc.A02 = bitSetA1D;
        bzc.A01 = c25466Bx4;
        bzc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzc;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 593942866:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                View view = ((C4b5) obj).A00;
                C25466Bx4 c25466Bx4 = (C25466Bx4) c4aq;
                ImmutableList immutableList = c25466Bx4.A04;
                InterfaceC44202Ksk interfaceC44202Ksk = c25466Bx4.A02;
                EOX eox = new EOX(c41681s6.A0C, view);
                K2O k2o = eox.A04;
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    CY9 cy9 = (CY9) it.next();
                    k2o.add(0, cy9.A00, 0, cy9.A01);
                }
                eox.A01 = interfaceC44202Ksk;
                eox.A01();
                break;
            case 857377513:
                ((View.OnClickListener) c89744Gn.A03[0]).onClick(((C4b5) obj).A00);
                break;
            case 1991993034:
                ((InterfaceC22289Aj9) c89744Gn.A03[0]).CSX();
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass271 anonymousClass271;
        FbUserSession fbUserSession = this.A03;
        String str = this.A07;
        String str2 = this.A06;
        Drawable drawable = this.A00;
        boolean z = this.A08;
        boolean z2 = this.A09;
        String str3 = this.A05;
        View.OnClickListener onClickListener = this.A01;
        Context context = c41681s6.A0C;
        C30389EKx c30389EKx = (C30389EKx) AbstractC272018e.A07(context, 82152);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66204);
        Object objA04 = C1C7.A04(fbUserSession, 68165);
        int dimension = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f19000b);
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str, false);
        c2heA0i.A2X();
        c2heA0i.A2U();
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A2D(true);
        c2heA0i.A2L(str);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c2heA0i.A1s(anonymousClass277, z ? dimension : 0.0f);
        C2H9 c2h9A2N = c2heA0i.A2N();
        if (str2 == null) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2U();
            anonymousClass273A01.A0g(48.0f);
            anonymousClass273A01.A2U();
            if (drawable != null) {
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A0Z(0.0f);
                anonymousClass273A012.A0g(48.0f);
                anonymousClass273A012.A0F();
                anonymousClass273A012.A2U();
                anonymousClass273A012.A2O(AbstractC165607oQ.A0g(drawable, c41681s6, 0));
                AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
            }
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0y(0.0f);
            c26uA01.A0x(0.0f);
            c26uA01.A1s(AnonymousClass277.RIGHT, 0.0f);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            AbstractC22358AkJ.A1P(c2heA0o, str2);
            c2heA0o.A2g(1);
            c2heA0o.A2R();
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2D(true);
            c2heA0o.A2L(str2);
            AbstractC165607oQ.A1L(c26uA01, c2heA0o);
            c26uA01.A0Y(1.0f);
            c26uA01.A0Z(1.0f);
            AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            C18O.A13(anonymousClass273A013, EnumC45451zD.A06, anonymousClass277);
            AbstractC165617oR.A1C(anonymousClass273A013, EnumC45451zD.A07);
            AbstractC22352AkD.A1K(anonymousClass273A01, anonymousClass273A013);
            anonymousClass271 = anonymousClass273A013.A00;
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2V();
        c26uA012.A2U();
        AbstractC165617oR.A1B(c26uA012, EnumC45451zD.A09);
        if (z) {
            Resources resources = context.getResources();
            int dimension2 = (int) resources.getDimension(C01882._name_removed__res_0x7f19000b);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(c30389EKx.A02(resources));
            c2ggA05.A19(dimension2);
            c2ggA05.A1J(dimension2);
            c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
            AbstractC22354AkF.A1C(c2ggA05, migColorScheme);
            c2ggA05.A2E(true);
            c2ggA05.A1a(c41681s6.A0G(C25466Bx4.class, "SecondarySheetHeaderComponent", new Object[]{objA04}, 1991993034));
            AbstractC165607oQ.A1M(c2ggA05);
            c2ggA05.A17(2132032711);
            c2ggA05.A0R();
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.START;
            AbstractC22355AkG.A1G(c2ggA05, EnumC45451zD.A07, anonymousClass2772);
            c2ggA05.A13(-r16.A00());
            c2ggA05.A1Q(AbstractC50172Iv.A03(dimension2, 0, migColorScheme.AbE()));
            AbstractC165617oR.A1J(c2ggA05, EnumC45451zD.A03, anonymousClass2772);
            c26uA012.A2P(AbstractC22352AkD.A0E(c2ggA05));
        }
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A2V();
        c26uA013.A2U();
        c26uA013.A2P(c2h9A2N);
        if (anonymousClass271 != null) {
            c26uA013.A2P(anonymousClass271);
        }
        AbstractC22352AkD.A1G(c26uA013, c26uA012);
        if (z2) {
            if (!TextUtils.isEmpty(str3)) {
                throw AnonymousClass001.A0L("Can't show menu and tertiary button at same time");
            }
            Resources resources2 = context.getResources();
            int dimension3 = (int) resources2.getDimension(C01882._name_removed__res_0x7f19000b);
            C2GG c2ggA052 = C2GF.A05(c41681s6);
            c2ggA052.A2T(C30389EKx.A00(c30389EKx).A0A(EnumC34131dQ.A2o, resources2.getColor(C01872._name_removed__res_0x7f180003, null)));
            c2ggA052.A19(dimension3);
            c2ggA052.A1J(dimension3);
            c2ggA052.A2U(ImageView.ScaleType.FIT_CENTER);
            AbstractC22354AkF.A1C(c2ggA052, migColorScheme);
            c2ggA052.A2E(true);
            AbstractC22354AkF.A1H(c2ggA052, c41681s6, C25466Bx4.class, "SecondarySheetHeaderComponent", 593942866);
            AbstractC165607oQ.A1M(c2ggA052);
            c2ggA052.A17(2132032712);
            c2ggA052.A0R();
            AnonymousClass277 anonymousClass2773 = AnonymousClass277.END;
            AbstractC22355AkG.A1G(c2ggA052, EnumC45451zD.A07, anonymousClass2773);
            c2ggA052.A13(-r16.A00());
            c2ggA052.A1Q(AbstractC50172Iv.A03(dimension3, 0, migColorScheme.AbE()));
            AbstractC165617oR.A1J(c2ggA052, EnumC45451zD.A03, anonymousClass2773);
            c26uA012.A2P(AbstractC22352AkD.A0E(c2ggA052));
        }
        if (!TextUtils.isEmpty(str3)) {
            BZM bzmA06 = C25491BxT.A06(c41681s6);
            bzmA06.A2R(str3);
            bzmA06.A2Q(migColorScheme);
            bzmA06.A0R();
            AbstractC22355AkG.A1G(bzmA06, EnumC45451zD.A07, AnonymousClass277.END);
            bzmA06.A13(-r16.A00());
            bzmA06.A2P(c41681s6.A0G(C25466Bx4.class, "SecondarySheetHeaderComponent", new Object[]{onClickListener}, 857377513));
            c26uA012.A2P(bzmA06.A2N());
        }
        return c26uA012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09), this.A01, this.A05, this.A04, this.A02, this.A06, this.A00, this.A07};
    }
}
