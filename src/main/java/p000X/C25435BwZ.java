package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.model.CommunityRule;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwZ */
/* loaded from: classes6.dex */
public final class C25435BwZ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26779CjQ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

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
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HashMap A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0F;

    public C25435BwZ() {
        super("MuteMemberOptionsLayout");
    }

    public static final void A05(C41681s6 c41681s6, C26779CjQ c26779CjQ, DBB dbb, String str) {
        C27808D5i c27808D5i = new C27808D5i();
        c27808D5i.A03(new DQH(c41681s6, c26779CjQ, 1));
        c27808D5i.A01 = str;
        c27808D5i.A06(c41681s6.A0P(2132033774), "radio_button_tag_12_hr");
        c27808D5i.A06(c41681s6.A0P(2132033776), "radio_button_tag_24_hr");
        c27808D5i.A06(c41681s6.A0P(2132033778), "radio_button_tag_3_day");
        c27808D5i.A06(c41681s6.A0P(2132033779), "radio_button_tag_7_day");
        c27808D5i.A06(c41681s6.A0P(2132033775), "radio_button_tag_14_day");
        c27808D5i.A06(c41681s6.A0P(2132033777), "radio_button_tag_28_day");
        DBB.A04(c27808D5i, dbb);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C26u c26uA00;
        C1GB c1gbA0A;
        C25585Byz c25585Byz = (C25585Byz) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A0E;
        MigColorScheme migColorScheme = this.A02;
        User user = this.A04;
        C26779CjQ c26779CjQ = this.A01;
        boolean z2 = this.A0F;
        String str = this.A06;
        String str2 = this.A05;
        String str3 = this.A0A;
        String str4 = c25585Byz.A02;
        String str5 = c25585Byz.A00;
        HashMap map = c25585Byz.A03;
        boolean z3 = c25585Byz.A05;
        boolean z4 = c25585Byz.A04;
        String str6 = c25585Byz.A01;
        C18P.A1J(fbUserSession, migColorScheme);
        AbstractC93754aD.A1M(user, c26779CjQ);
        AbstractC165637oT.A1O(str, str2);
        AbstractC93764aE.A15(str3, str4, str5);
        C24750yX.A0G(map, 13);
        DBB dbb = new DBB(c41681s6, AbstractC22361AkM.A0T(str6, 16), migColorScheme);
        if (str6.equals("primary_bottom_sheet")) {
            Context context = c41681s6.A0C;
            Resources resources = context.getResources();
            Name name = user.A0a;
            String strA11 = AbstractC22359AkK.A11(resources, name.firstName, 2132033781);
            String strA0k = AbstractC93744aC.A0k(resources, z ? 2132033768 : 2132033780);
            LightColorScheme.A00();
            MigColorScheme migColorScheme2 = dbb.A02;
            C1087258t c1087258tA0U = AbstractC22364AkP.A0U(migColorScheme2, strA11, strA0k);
            ImmutableList.Builder builder = dbb.A03;
            builder.add((Object) c1087258tA0U);
            A05(c41681s6, c26779CjQ, dbb, str4);
            Resources resources2 = context.getResources();
            String strA0k2 = AbstractC93744aC.A0k(resources2, 2132033766);
            String strA0k3 = AbstractC93744aC.A0k(resources2, 2132033765);
            LightColorScheme.A00();
            builder.add((Object) AbstractC22364AkP.A0U(migColorScheme2, strA0k2, strA0k3));
            List listA07 = C24750yX.A07(new C48776Nao(c26779CjQ, c41681s6, 2));
            float fA01 = AbstractC22353AkE.A01();
            String strA0k4 = AbstractC93744aC.A0k(resources2, 2132018105);
            List listA072 = C24750yX.A07(new InputFilter.LengthFilter(250));
            C1087658x c1087658x = new C1087658x();
            c1087658x.A05 = migColorScheme;
            c1087658x.A07 = strA0k4;
            c1087658x.A06 = str5;
            c1087658x.A0A = true;
            c1087658x.A04 = 3;
            c1087658x.A03 = 5;
            c1087658x.A0B = true;
            c1087658x.A02 = 250;
            c1087658x.A01 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            c1087658x.A00 = fA01;
            c1087658x.A08 = listA072;
            c1087658x.A09 = listA07;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c1087658x);
            if (!map.isEmpty()) {
                dbb.A0M(AbstractC93744aC.A0k(context.getResources(), 2132033773));
                Iterator itA10 = AnonymousClass001.A10(map);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    CommunityRule communityRule = (CommunityRule) entryA13.getKey();
                    boolean zA1U = AnonymousClass001.A1U(entryA13.getValue());
                    String str7 = communityRule.A02;
                    C24750yX.A0G(str7, 0);
                    String strValueOf = String.valueOf(communityRule.A01);
                    C24750yX.A0G(strValueOf, 0);
                    DBB.A03(null, dbb, new C22959AuW(10, c41681s6, c26779CjQ, communityRule), strValueOf, str7, 0L, true, zA1U);
                }
            }
            dbb.A0M(AbstractC93744aC.A0k(context.getResources(), 2132033764));
            boolean z5 = true;
            if (AbstractC18130li.A0Q(str5)) {
                if (map.isEmpty()) {
                    z5 = false;
                } else {
                    Iterator itA102 = AnonymousClass001.A10(map);
                    while (itA102.hasNext()) {
                        if (AnonymousClass001.A1U(C18P.A0g(itA102))) {
                            break;
                        }
                    }
                    z5 = false;
                }
            }
            Resources resources3 = context.getResources();
            DBB.A03(null, dbb, new DRR(c41681s6, c26779CjQ, 6), AbstractC93744aC.A0k(resources3, 2132033784), AbstractC22359AkK.A11(resources3, name.firstName, 2132033783), 0L, z5, z5 && z3);
            if (z2) {
                Resources resources4 = context.getResources();
                DBB.A03(null, dbb, new DRR(c41681s6, c26779CjQ, 5), AbstractC22359AkK.A11(resources4, name.firstName, z ? 2132019497 : 2132019499), AbstractC93744aC.A0k(resources4, z ? 2132019498 : 2132019500), 0L, true, z4);
            }
            c26uA00 = C26D.A01(c41681s6, null, 0);
            c26uA00.A1l(z2 ? AbstractC165607oQ.A0b(new C29720DxD(fbUserSession, c41681s6, str2, str, str3)) : null);
            C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s6);
            c53402ZqA0g.A2Q(AbstractC53282Ze.A0A);
            c53402ZqA0g.A2R(migColorScheme);
            c53402ZqA0g.A0G();
            c53402ZqA0g.A2S(C18N.A0a(user.A17));
            AbstractC93744aC.A1E(c53402ZqA0g, EnumC45451zD.A06);
            c26uA00.A2P(c53402ZqA0g.A2N());
            c26uA00.A2P(dbb.A0A());
            c1gbA0A = new C25098BqR(null, C29V.A0B, DSI.A01(c26779CjQ, 29), EnumC94054aj.A02, migColorScheme, AbstractC93744aC.A0k(context.getResources(), 2132033782), null, null, null, true);
        } else {
            if (!str6.equals("duration_bottom_sheet")) {
                throw AnonymousClass001.A0L("Unsupported suspend screen index");
            }
            A05(c41681s6, c26779CjQ, dbb, str4);
            C2SW c2sw = new C2SW();
            c2sw.A01 = 1;
            C2SX c2sx = new C2SX();
            C44261x0 c44261x0A00 = AbstractC1287864x.A00();
            c44261x0A00.A08 = true;
            c2sx.A00 = c44261x0A00.A00();
            c2sw.A07 = c2sx.A00();
            dbb.A00 = c2sw.ACS();
            c26uA00 = C26D.A00(c41681s6);
            String strA0k5 = AbstractC93744aC.A0k(AbstractC165607oQ.A09(c41681s6), 2132033767);
            C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
            c93934aXA0l.A2X(strA0k5);
            c93934aXA0l.A2P();
            C28261DSh.A03(c93934aXA0l, c41681s6, 44);
            c93934aXA0l.A2a(false);
            c93934aXA0l.A2Z(false);
            AbstractC22355AkG.A1E(c26uA00, c93934aXA0l);
            c1gbA0A = dbb.A0A();
        }
        c26uA00.A2P(c1gbA0A);
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25585Byz();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25585Byz c25585Byz = (C25585Byz) abstractC64162vT;
        String str = this.A08;
        String str2 = this.A07;
        HashMap map = this.A0B;
        boolean z = this.A0D;
        String str3 = this.A09;
        boolean z2 = this.A0C;
        C24750yX.A0G(map, 8);
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        c25585Byz.A02 = str;
        c25585Byz.A00 = str2;
        c25585Byz.A03 = map;
        c25585Byz.A05 = boolValueOf.booleanValue();
        c25585Byz.A04 = boolValueOf2.booleanValue();
        c25585Byz.A01 = str3;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A00, this.A06, this.A07, this.A08, this.A0B, this.A09, Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0E), this.A01, Boolean.valueOf(this.A0F), this.A0A, this.A03, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
