package p000X;

import android.app.Activity;
import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwa */
/* loaded from: classes6.dex */
public final class C25436Bwa extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC26023CNx A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29V A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BOE A03;

    public C25436Bwa() {
        super("CoplayPrivacyContentTextComponent");
    }

    public static BXK A05(C41681s6 c41681s6) {
        C25436Bwa c25436Bwa = new C25436Bwa();
        BXK bxk = new BXK(c25436Bwa, c41681s6, 0, 0);
        bxk.A03 = new String[]{"appFragment", "fbUserSession", "surface", "textColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        bxk.A02 = bitSetA1D;
        bxk.A01 = c25436Bwa;
        bxk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bxk;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1210675927) {
            C25436Bwa c25436Bwa = (C25436Bwa) c89744Gn.A00.A01;
            FbUserSession fbUserSession = c25436Bwa.A01;
            EnumC26023CNx enumC26023CNx = c25436Bwa.A00;
            BOE boe = c25436Bwa.A03;
            C18P.A1J(fbUserSession, boe);
            C27792D4l c27792D4lA03 = AbstractC22358AkJ.A0c().A03(fbUserSession);
            c27792D4lA03.A01 = enumC26023CNx;
            c27792D4lA03.A00 = CO3.A0D;
            C27792D4l.A00(boe, c27792D4lA03);
            return null;
        }
        if (i == 1604457100) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            Object[] objArr = c89744Gn.A03;
            BOE boe2 = (BOE) objArr[0];
            MigColorScheme migColorScheme = (MigColorScheme) objArr[1];
            C22709Aq9 c22709Aq9 = (C22709Aq9) objArr[2];
            boolean zA1b = AbstractC165617oR.A1b(objArr, 3);
            List list = (List) objArr[4];
            String str = (String) objArr[5];
            C25436Bwa c25436Bwa2 = (C25436Bwa) c4aq;
            FbUserSession fbUserSession2 = c25436Bwa2.A01;
            EnumC26023CNx enumC26023CNx2 = c25436Bwa2.A00;
            boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession2);
            C24750yX.A0G(boe2, 3);
            C24750yX.A0G(c22709Aq9, 5);
            C27792D4l c27792D4lA02 = AbstractC22358AkJ.A0c().A02(CO6.A01, fbUserSession2);
            c27792D4lA02.A01 = enumC26023CNx2;
            c27792D4lA02.A00 = CO3.A0D;
            C27792D4l.A00(boe2, c27792D4lA02);
            Context contextA00 = C41681s6.A00(c41681s6);
            Activity activityA00 = C0A0.A00(contextA00);
            if (activityA00 != null) {
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(AbstractC41929Jru.A01(contextA00));
                JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
                jyrA00.A01 = activityA00;
                jyrA00.A0I = zA0Q;
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6A0L, null);
                anonymousClass273A01.A1t(AnonymousClass277.ALL, 8.0f);
                anonymousClass273A01.A0G();
                anonymousClass273A01.A2V();
                C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6A0L, migColorScheme, 0);
                c2heA0n.A2q(boe2.A0l());
                c2heA0n.A2T();
                c2heA0n.A2Y();
                c2heA0n.A2O(Layout.Alignment.ALIGN_NORMAL);
                AbstractC22355AkG.A1O(anonymousClass273A01, c2heA0n);
                jyrA00.A0F = anonymousClass273A01.A00;
                C25506Bxi c25506Bxi = new C25506Bxi();
                BXJ bxj = new BXJ(c25506Bxi, c41681s6A0L, 0, 0);
                String[] strArr = {"appFragment", "callback", "fbUserSession", "initialProfileSelected", "initialSelectedPrivacyOption", "initialSelectedToggles"};
                bxj.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                bxj.A02 = bitSetA1D;
                bxj.A01 = c25506Bxi;
                bxj.A00 = c41681s6A0L;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25506Bxi.A00 = fbUserSession2;
                bitSetA1D.set(2);
                c25506Bxi.A01 = boe2;
                bitSetA1D.set(0);
                c25506Bxi.A05 = zA1b;
                bitSetA1D.set(3);
                c25506Bxi.A03 = str;
                bitSetA1D.set(4);
                c25506Bxi.A04 = list;
                bitSetA1D.set(5);
                c25506Bxi.A02 = new C27516CwY(fbUserSession2, c41681s6, c22709Aq9);
                AbstractC93744aC.A1G(bxj, bitSetA1D, strArr, zA0Q ? 1 : 0, 6);
                jyrA00.A0E = bxj.A01;
                jyrA00.A06 = DIR.A00;
                jyrA00.A01(CallerContext.A0B("CoplayEditPermissionsComponent")).A02();
                return null;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass271 anonymousClass271;
        C2H9 c2h9A2N;
        BOD bodA0w;
        BOD bodA0w2;
        C25576Byq c25576Byq = (C25576Byq) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        BOE boe = this.A03;
        C29V c29v = this.A02;
        EnumC26023CNx enumC26023CNx = this.A00;
        SpannableString spannableString = c25576Byq.A00;
        boolean z = c25576Byq.A03;
        List list = c25576Byq.A02;
        String str = c25576Byq.A01;
        C18P.A1I(fbUserSession, boe);
        C24750yX.A0G(c29v, 3);
        if (!AbstractC26356Cc8.A00(boe) || list == null) {
            C27792D4l c27792D4lA02 = AbstractC22358AkJ.A0c().A02(CO6.A0E, fbUserSession);
            c27792D4lA02.A01 = enumC26023CNx;
            C27792D4l.A00(boe, c27792D4lA02);
            return null;
        }
        Context context = c41681s6.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66204);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        Object objA01 = C272118f.A01(3);
        Object objA02 = C1C7.A02(null, fbUserSession, 67894);
        Object objA022 = C1C7.A02(null, fbUserSession, 69040);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A0s(12.0f);
        C28u c28u = C28u.CENTER;
        c2heA05.A1o(c28u);
        c2heA05.A2q(spannableString);
        c2heA05.A2p(migColorSchemeA0Z);
        c2heA05.A2n(c29v);
        c2heA05.A2W();
        c2heA05.A2Q();
        AbstractC165607oQ.A1L(c26uA01, c2heA05);
        AbstractC22363AkO.A0u(3, objA02, c45761zkA0O, migColorSchemeA0Z, objA022);
        if (C18N.A1X(C1CO.A08(), 36313544763710778L)) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2R(c28u);
            anonymousClass273A01.A1o(c28u);
            anonymousClass273A01.A1l(c41681s6.A0E(C25436Bwa.class, "CoplayPrivacyContentTextComponent", 1210675927));
            anonymousClass273A01.A1a(c41681s6.A0G(C25436Bwa.class, "CoplayPrivacyContentTextComponent", new Object[]{boe, migColorSchemeA0Z, objA022, Boolean.valueOf(z), list, str}, 1604457100));
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A2B, c45761zkA0O);
            c2ggA05.A2P(migColorSchemeA0Z.Ac0());
            c2ggA05.A0p(16.0f);
            c2ggA05.A0a(16.0f);
            c2ggA05.A2U(ImageView.ScaleType.FIT_XY);
            anonymousClass273A01.A2O(c2ggA05);
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            AbstractC165607oQ.A1P(c41681s6, c2heA052, 2132021020);
            c2heA052.A2W();
            AbstractC22352AkD.A1N(c2heA052);
            c2heA052.A2p(migColorSchemeA0Z);
            AbstractC22355AkG.A1O(anonymousClass273A01, c2heA052);
            anonymousClass271 = anonymousClass273A01.A00;
        } else {
            anonymousClass271 = null;
        }
        c26uA01.A2P(anonymousClass271);
        if (boe.A0w() == null || (bodA0w = boe.A0w()) == null || !bodA0w.hasFieldValue(755439261) || (bodA0w2 = boe.A0w()) == null || !bodA0w2.getBooleanValue(755439261)) {
            c2h9A2N = null;
        } else {
            String strA0P = c41681s6.A0P(2132021007);
            String strA0P2 = c41681s6.A0P(2132021005);
            String strA0P3 = c41681s6.A0P(2132021006);
            C24750yX.A0G(objA01, 3);
            C23035Avo c23035Avo = new C23035Avo(c41681s6, objA01, migColorSchemeA0Z, "https://www.facebook.com/legal/Gaming_EEA_Disclosure", 1);
            C23035Avo c23035Avo2 = new C23035Avo(c41681s6, objA01, migColorSchemeA0Z, "https://www.facebook.com/legal/Gaming_EU_Resident_Disclosure", 1);
            C0DK c0dkA0D = AbstractC22361AkM.A0D(context, strA0P);
            c0dkA0D.A06(c23035Avo, "[[ndfc-eea-link]]", strA0P2, 33);
            c0dkA0D.A06(c23035Avo2, "[[ndfc-eu-resident-link]]", strA0P3, 33);
            C2HE c2heA053 = C2H9.A05(c41681s6, 0);
            c2heA053.A0s(12.0f);
            c2heA053.A1o(c28u);
            c2heA053.A2q(c0dkA0D.A00());
            c2heA053.A2p(migColorSchemeA0Z);
            c2heA053.A2n(c29v);
            c2heA053.A2W();
            c2heA053.A2Q();
            c2h9A2N = c2heA053.A2N();
        }
        return AbstractC165607oQ.A0X(c26uA01, c2h9A2N);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25576Byq();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C23863BOq c23863BOqA0w;
        C23863BOq c23863BOqA0w2;
        C25576Byq c25576Byq = (C25576Byq) abstractC64162vT;
        FbUserSession fbUserSession = this.A01;
        BOE boe = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0J(fbUserSession, boe);
        Context contextA00 = C41681s6.A00(c41681s6);
        BOD bodA0w = boe.A0w();
        SpannableString spannableStringA00 = AbstractC26355Cc7.A00(contextA00, boe, "FRIENDS_AND_MUTUAL_GAME_PLAYERS", (bodA0w == null || (c23863BOqA0w2 = bodA0w.A0w()) == null) ? C17700kr.A00 : AbstractC93764aE.A0R(c23863BOqA0w2, 109264468), true);
        BOD bodA0w2 = boe.A0w();
        ArrayList arrayListA0v = (bodA0w2 == null || (c23863BOqA0w = bodA0w2.A0w()) == null) ? null : AnonymousClass001.A0v(AbstractC93764aE.A0R(c23863BOqA0w, 109264468));
        c25576Byq.A00 = spannableStringA00;
        c25576Byq.A03 = true;
        c25576Byq.A02 = arrayListA0v;
        c25576Byq.A01 = "FRIENDS_AND_MUTUAL_GAME_PLAYERS";
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A00, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
