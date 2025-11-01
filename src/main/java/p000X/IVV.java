package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.AlignmentSpan;
import android.text.style.ForegroundColorSpan;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVV extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C58462jc A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C58462jc A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC164787ml A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 2)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC164787ml[] A08;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC164787ml[] A09;

    public IVV() {
        super("MarketplaceBannerComponent");
        this.A06 = true;
    }

    public static String A05(C58462jc c58462jc, String str) {
        String strA0m;
        HT4 ht4A0J;
        if (c58462jc != null && str != null) {
            C58462jc c58462jcA0y = c58462jc.A0y();
            if (c58462jcA0y == null || (ht4A0J = C18N.A0J(c58462jcA0y, C58462jc.class, -906014849, 1913970260)) == null || (strA0m = ht4A0J.A0m()) == null) {
                strA0m = null;
            }
            String strA02 = AbstractC42030JuA.A02(c58462jc);
            if (str.equals(strA0m)) {
                return strA0m;
            }
            if (str.equals(strA02)) {
                return strA02;
            }
        }
        return null;
    }

    public static void A06(FbUserSession fbUserSession, C58462jc c58462jc, C58462jc c58462jc2, HTL htl, C41681s6 c41681s6, MigColorScheme migColorScheme, C135256Vv c135256Vv, String str, InterfaceC164787ml[] interfaceC164787mlArr) {
        String strA0m;
        String strA00;
        int length = interfaceC164787mlArr.length;
        if (length != 0) {
            Context context = c41681s6.A0C;
            C37905Hzv c37905HzvA0B = htl.A0B(context);
            int i = 0;
            do {
                InterfaceC164787ml interfaceC164787ml = interfaceC164787mlArr[i];
                String strBK2 = interfaceC164787ml.BK2(context);
                int iBKA = interfaceC164787ml.BKA(c58462jc, migColorScheme);
                int i2 = EnumC22631Aot.PRIMARY.colorInt;
                if (iBKA == 0) {
                    iBKA = i2;
                }
                String strA0m2 = c58462jc != null ? c58462jc.A0m() : null;
                SpannableString spannableStringA0d = AbstractC36435HSq.A0d(strBK2);
                spannableStringA0d.setSpan(new ForegroundColorSpan(iBKA), 0, spannableStringA0d.length(), 0);
                spannableStringA0d.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER), 0, spannableStringA0d.length(), 0);
                MenuItemC42184Jz3 menuItemC42184Jz3A0M = c37905HzvA0B.A0M(c37905HzvA0B, spannableStringA0d, 0, 0);
                c37905HzvA0B.A0O(menuItemC42184Jz3A0M);
                menuItemC42184Jz3A0M.A05(spannableStringA0d);
                menuItemC42184Jz3A0M.A04 = new MenuItemOnMenuItemClickListenerC42180Jyz(context, fbUserSession, interfaceC164787ml, c135256Vv, strA0m2);
                i++;
            } while (i < length);
            DialogC37892Hzi dialogC37892Hzi = new DialogC37892Hzi(context, c37905HzvA0B);
            int iAlR = migColorScheme.AlR();
            RecyclerView recyclerView = dialogC37892Hzi.A00;
            if (recyclerView == null) {
                C24750yX.A0O("recyclerView");
                throw C0RU.createAndThrow();
            }
            recyclerView.setBackgroundColor(iAlR);
            dialogC37892Hzi.show();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i3 = 0;
            do {
                arrayListA0t.add(((AbstractC1518678r) interfaceC164787mlArr[i3]).A03);
                i3++;
            } while (i3 < length);
            if (c58462jc == null || (strA0m = c58462jc.A0m()) == null) {
                strA0m = null;
            }
            String strA05 = A05(c58462jc2, str);
            InterfaceC12540aG interfaceC12540aGA00 = C135256Vv.A00(c135256Vv);
            String strA002 = AbstractC93724aA.A00(42);
            C1OD c1od = C1OD.A02;
            C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA00, c1od, strA002);
            if (c62112rgA00.isSampled()) {
                String strA003 = AbstractC93724aA.A00(1376);
                String strA004 = AbstractC93724aA.A00(10);
                c62112rgA00.A7f(strA004, strA003);
                String strA005 = AbstractC93724aA.A00(181);
                c62112rgA00.A7f("surface", strA005);
                c62112rgA00.A6X("productItemID", strA0m != null ? C18O.A0c(strA0m) : null);
                Long lA0c = strA05 != null ? C18O.A0c(strA05) : null;
                String strA006 = ECE.A00(17);
                c62112rgA00.A6X(strA006, lA0c);
                String strA007 = AbstractC22351AkC.A00(2);
                c62112rgA00.A7f(strA007, AbstractC55752eO.A00);
                c62112rgA00.Beo();
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C62112rg c62112rgA002 = C1NF.A00((C1NF) C135256Vv.A00(c135256Vv), c1od, strA002);
                    c62112rgA002.isSampled();
                    try {
                        strA00 = AbstractC155967Ti.A00(strA0h);
                    } catch (IllegalArgumentException e) {
                        C18960nH.A0K(AbstractC93724aA.A00(778), AbstractC93724aA.A00(745), e, strA0h);
                        strA00 = XplatRemoteAsset.UNKNOWN;
                    }
                    c62112rgA002.A7f(strA004, strA00);
                    c62112rgA002.A7f("referralUIComponent", "messenger_banner_overflow_button");
                    c62112rgA002.A7f("surface", strA005);
                    c62112rgA002.A6X("productItemID", strA0m != null ? C18O.A0c(strA0m) : null);
                    c62112rgA002.A6X(strA006, strA05 != null ? C18O.A0c(strA05) : null);
                    c62112rgA002.A7f(strA007, AbstractC55752eO.A00);
                    c62112rgA002.Beo();
                }
            }
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC165627oS.A0W(c37905HzvA0B, 0), "updateState:MarketplaceBannerComponent.storeMenuRef");
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        InterfaceC164787ml[] interfaceC164787mlArr;
        FbUserSession fbUserSession;
        String str;
        C58462jc c58462jc;
        C58462jc c58462jc2;
        HTL htlA0H;
        C135256Vv c135256Vv;
        MigColorScheme migColorSchemeB0P;
        InterfaceC164787ml interfaceC164787ml;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -40421984:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c41681s6 = c1gf.A00;
                interfaceC164787ml = (InterfaceC164787ml) c89744Gn.A03[0];
                fbUserSession = ((IVV) c4aq).A00;
                interfaceC164787ml.Cgy(fbUserSession, c41681s6.A0C);
                break;
            case 193257300:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                interfaceC164787mlArr = (InterfaceC164787ml[]) c89744Gn.A03[0];
                IVV ivv = (IVV) c4aq2;
                fbUserSession = ivv.A00;
                InterfaceC187048r6 interfaceC187048r6 = ivv.A03;
                str = ivv.A05;
                c58462jc = ivv.A01;
                c58462jc2 = ivv.A02;
                htlA0H = AbstractC22355AkG.A0H(424);
                c135256Vv = (C135256Vv) AbstractC272018e.A05(69316);
                c135256Vv.A06("messenger_banner_overflow_button", "messenger_banner_overflow_button", c58462jc != null ? c58462jc.A0m() : null);
                migColorSchemeB0P = interfaceC187048r6.B0P();
                A06(fbUserSession, c58462jc, c58462jc2, htlA0H, c41681s6, migColorSchemeB0P, c135256Vv, str, interfaceC164787mlArr);
                break;
            case 1407332025:
                C40727JPw c40727JPw = (C40727JPw) obj;
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                c41681s6 = c1gf3.A00;
                interfaceC164787ml = c40727JPw.A00;
                String str2 = c40727JPw.A01;
                IVV ivv2 = (IVV) c4aq3;
                fbUserSession = ivv2.A00;
                InterfaceC187048r6 interfaceC187048r62 = ivv2.A03;
                str = ivv2.A05;
                c58462jc = ivv2.A01;
                c58462jc2 = ivv2.A02;
                interfaceC164787mlArr = ivv2.A09;
                htlA0H = AbstractC22355AkG.A0H(424);
                c135256Vv = (C135256Vv) AbstractC272018e.A05(69316);
                String strA0m = c58462jc != null ? c58462jc.A0m() : null;
                c135256Vv.A06(((AbstractC1518678r) interfaceC164787ml).A03, str2, strA0m);
                if (interfaceC164787ml instanceof C7LB) {
                    c135256Vv.A03(C0RG.A0C, strA0m);
                    migColorSchemeB0P = interfaceC187048r62.B0P();
                    A06(fbUserSession, c58462jc, c58462jc2, htlA0H, c41681s6, migColorSchemeB0P, c135256Vv, str, interfaceC164787mlArr);
                    break;
                }
                interfaceC164787ml.Cgy(fbUserSession, c41681s6.A0C);
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC34131dQ enumC34131dQ;
        int i;
        C2H9 c2h9A2N;
        C2H9 c2h9A2N2;
        int iAb7;
        c41681s6.A0I();
        FbUserSession fbUserSession = this.A00;
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        InterfaceC164787ml[] interfaceC164787mlArr = this.A08;
        boolean z = this.A07;
        String str = this.A05;
        C58462jc c58462jc = this.A01;
        InterfaceC164787ml interfaceC164787ml = this.A04;
        InterfaceC164787ml[] interfaceC164787mlArr2 = this.A09;
        C58462jc c58462jc2 = this.A02;
        boolean z2 = this.A06;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        Object objA05 = AbstractC272018e.A05(67372);
        C135256Vv c135256Vv = (C135256Vv) AbstractC272018e.A05(69316);
        if (c58462jc == null) {
            return null;
        }
        String strA0m = c58462jc.A0m();
        String strA05 = A05(c58462jc2, str);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A1M(C01882._name_removed__res_0x7f190004);
        C0CX c0cx = C0CW.A01;
        EnumC39971Ixs enumC39971Ixs = (EnumC39971Ixs) AbstractC42030JuA.A00(AbstractC42030JuA.A00(AbstractC42030JuA.A00(AbstractC42030JuA.A00(c0cx.A00(c58462jc2), 0), 5), 9), 10).A00;
        String str2 = (String) AbstractC42030JuA.A00(AbstractC42030JuA.A00(AbstractC42030JuA.A00(c0cx.A00(c58462jc2), 2), 3), 4).A00;
        String str3 = (String) AbstractC42030JuA.A00(AbstractC42030JuA.A00(AbstractC42030JuA.A00(c0cx.A00(c58462jc2), 6), 7), 8).A00;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        if (enumC39971Ixs == EnumC39971Ixs.BSG) {
            enumC34131dQ = EnumC34131dQ.A3e;
            i = C01872._name_removed__res_0x7f180095;
        } else {
            enumC34131dQ = EnumC34131dQ.A4v;
            i = C01872._name_removed__res_0x7f18028d;
        }
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A0Z(0.0f);
        c2ggA05.A1A(C01882._name_removed__res_0x7f19001a);
        c2ggA05.A1K(C01882._name_removed__res_0x7f19001a);
        AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zkA0O);
        c2ggA05.A0k(0.8f);
        c2ggA05.A2O();
        c2ggA05.A2P(-1);
        c2ggA05.A1Q(AbstractC50172Iv.A05(resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190014), resourcesA09.getColor(i)));
        AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1J(c2ggA05, enumC45451zD, anonymousClass277);
        anonymousClass273A01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C28u c28u2 = C28u.STRETCH;
        c26uA01.A2R(c28u2);
        c26uA01.A0Y(1.0f);
        if (str3 == null) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str3, false);
            c2heA0i.A2b();
            c2heA0i.A2U();
            c2heA0i.A2p(migColorSchemeB0P);
            c2heA0i.A2g(1);
            c2heA0i.A2R();
            c2heA0i.A0Z(1.0f);
            c2h9A2N = c2heA0i.A2N();
        }
        c26uA01.A2P(c2h9A2N);
        if (str2 == null) {
            c2h9A2N2 = null;
        } else {
            C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, str2, false);
            c2heA0i2.A2o(C29T.A05);
            c2heA0i2.A2V();
            c2heA0i2.A2p(migColorSchemeB0P);
            c2heA0i2.A2g(1);
            c2heA0i2.A2R();
            c2heA0i2.A0F();
            c2h9A2N2 = c2heA0i2.A2N();
        }
        c26uA01.A2P(c2h9A2N2);
        anonymousClass273A01.A2O(c26uA01);
        if (interfaceC164787ml != null) {
            anonymousClass273A01.A1a(c41681s6.A0G(IVV.class, "MarketplaceBannerComponent", new Object[]{interfaceC164787ml}, -40421984));
        }
        if (z2 && interfaceC164787mlArr2 != null && interfaceC164787mlArr2.length > 0) {
            C62112rg c62112rgA0A = C18O.A0A(C135256Vv.A00(c135256Vv), AbstractC93724aA.A00(42));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f(AbstractC93724aA.A00(10), "messenger_banner_overflow_button");
                c62112rgA0A.A7f("referralUIComponent", "messenger_banner_overflow_button");
                c62112rgA0A.A7f("surface", AbstractC93724aA.A00(181));
                c62112rgA0A.A6X("productItemID", strA0m != null ? C18O.A0c(strA0m) : null);
                c62112rgA0A.A6X(ECE.A00(17), strA05 != null ? C18O.A0c(strA05) : null);
                c62112rgA0A.A7f(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
                c62112rgA0A.Beo();
            }
            MigColorScheme migColorSchemeB0P2 = interfaceC187048r6.B0P();
            C2GG c2ggA052 = C2GF.A05(c41681s6);
            c2ggA052.A0Z(0.0f);
            c2ggA052.A16(R.color.transparent);
            c2ggA052.A1o(c28u);
            c2ggA052.A1a(c41681s6.A0G(IVV.class, "MarketplaceBannerComponent", new Object[]{interfaceC164787mlArr2}, 193257300));
            c2ggA052.A17(2132025194);
            c2ggA052.A00.A03 = resourcesA09.getString(2132025194);
            AbstractC165617oR.A16(c2ggA052, EnumC34131dQ.A2l, c45761zkA0O);
            c2ggA052.A2P(migColorSchemeB0P2.BIN());
            AbstractC165617oR.A1J(c2ggA052, enumC45451zD, AnonymousClass277.LEFT);
            anonymousClass273A01.A2P(AbstractC22352AkD.A0E(c2ggA052));
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2R(c28u2);
        c26uA012.A2O(anonymousClass273A01);
        c26uA012.A1L(C01882._name_removed__res_0x7f19002c);
        c26uA012.A1z(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f19000d);
        if (!z) {
            IVU ivu = new IVU();
            IHK ihk = new IHK(ivu, c41681s6, 0, 0);
            ihk.A03 = new String[]{"actions", "fbUserSession", "forSaleItemFragment"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            ihk.A02 = bitSetA1D;
            ihk.A01 = ivu;
            ihk.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ivu.A00 = fbUserSession;
            bitSetA1D.set(1);
            C89744Gn c89744GnA0E = c41681s6.A0E(IVV.class, "MarketplaceBannerComponent", 1407332025);
            IVU ivu2 = ihk.A01;
            ivu2.A02 = c89744GnA0E;
            ivu2.A04 = interfaceC164787mlArr;
            BitSet bitSet = ihk.A02;
            bitSet.set(0);
            ivu2.A01 = c58462jc;
            bitSet.set(2);
            ihk.A01.A03 = interfaceC187048r6.B0P();
            AbstractC88894Cm.A05(ihk.A02, ihk.A03, 3);
            ihk.A0D();
            c26uA012.A2P(ihk.A01);
        }
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A2O(c26uA012);
        ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
        MigColorScheme migColorSchemeB0P3 = interfaceC187048r6.B0P();
        C24750yX.A0H(objA05, 0, migColorSchemeB0P3);
        if (threadThemeInfoBIk == null || (iAb7 = threadThemeInfoBIk.A0O) == 0) {
            iAb7 = migColorSchemeB0P3.Ab7();
        }
        c26uA013.A1Q(AbstractC50172Iv.A03(0.0f, iAb7, migColorSchemeB0P3.BCk()));
        AbstractC1283062i.A00(c26uA013);
        AbstractC1283062i.A01(c26uA013, 2132344832);
        return c26uA013.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38709IVy();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A04, Boolean.valueOf(this.A06), this.A00, this.A01, Boolean.valueOf(this.A07), this.A02, this.A09, this.A03, this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
