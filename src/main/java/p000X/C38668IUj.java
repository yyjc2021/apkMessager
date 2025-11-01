package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38668IUj extends AbstractC63432tz {
    public static final CallerContext A09 = CallerContext.A0B("MarketplaceBannerLabelChatBottomSheetComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JTM A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39941IxO A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    public C38668IUj() {
        super("MarketplaceBannerLabelChatBottomSheetComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C135256Vv c135256Vv;
        String strA00;
        HT4 ht4A0J;
        C58462jc c58462jcA0y;
        switch (c89744Gn.A01) {
            case -1786875001:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C58462jc c58462jc = ((C38668IUj) c4aq).A03;
                C135256Vv c135256Vv2 = (C135256Vv) AbstractC272018e.A05(69316);
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(null), "updateState:MarketplaceBannerLabelChatBottomSheetComponent.onUpdateSelectedStatusLabel");
                }
                c135256Vv2.A03(C0RG.A0O, c58462jc != null ? c58462jc.A0m() : null);
                return null;
            case -1264488601:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                Object obj2 = c89744Gn.A03[0];
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC165627oS.A0W(obj2, 0), "updateState:MarketplaceBannerLabelChatBottomSheetComponent.onUpdateSelectedStatusLabel");
                    return null;
                }
                return null;
            case -1232159686:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s63 = c1gf2.A00;
                C38668IUj c38668IUj = (C38668IUj) c4aq2;
                C38722IWl c38722IWl = (C38722IWl) AbstractC165617oR.A0K(c41681s63);
                FbUserSession fbUserSession = c38668IUj.A02;
                View.OnClickListener onClickListener = c38668IUj.A00;
                JTM jtm = c38668IUj.A05;
                C58462jc c58462jc2 = c38668IUj.A03;
                C58462jc c58462jc3 = c38668IUj.A04;
                ThreadSummary threadSummary = c38668IUj.A07;
                C0X0 c0x0 = c38668IUj.A01;
                String str = c38668IUj.A08;
                JRY jry = c38722IWl.A00;
                JRZ jrz = c38722IWl.A01;
                EnumC39941IxO enumC39941IxO = c38722IWl.A02;
                C135256Vv c135256Vv3 = (C135256Vv) AbstractC272018e.A05(69316);
                onClickListener.onClick(null);
                C6WN c6wn = jtm.A02;
                FbUserSession fbUserSession2 = jtm.A00;
                C41681s6 c41681s64 = jtm.A01;
                String str2 = jtm.A03;
                String str3 = jtm.A04;
                String strA05 = AbstractC42030JuA.A05(c6wn.A02);
                if (strA05 != null && str2 != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (enumC39941IxO != null) {
                        String string = c41681s64.A0C.getString(enumC39941IxO.mStatusLabelId);
                        C58472je c58472jeA0H = AbstractC22352AkD.A0H(51);
                        String strA002 = AbstractC93724aA.A00(1270);
                        c58472jeA0H.A0A(strA002, string);
                        c58472jeA0H.A0A("label_type", enumC39941IxO.mLabelType);
                        arrayListA0t.add(c58472jeA0H);
                        Object obj3 = HTY.A01;
                        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("MarketplaceThreadLabel", C64Z.class, -624998696);
                        c64z.setString(strA002, string);
                        c64z.A09(GraphQLStringDefUtil.A00().AVe("GraphQLMarketplaceThreadLabelTypeStringDef", enumC39941IxO.mLabelType), "label_type");
                        builder.add((Object) c64z.getResult(C58462jc.class, -624998696));
                    }
                    EZI ezi = new EZI(32);
                    ezi.A0B("labels", arrayListA0t);
                    ezi.A0A(AbstractC93724aA.A00(172), strA05);
                    ezi.A0A("surface", AbstractC93724aA.A00(116));
                    ezi.A0A(AbstractC93724aA.A00(198), AbstractC93724aA.A00(263));
                    I2J i2j = new I2J();
                    i2j.A02(ezi, "input");
                    Object obj4 = HTY.A01;
                    TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(C18M.A00(142), C64Z.class, 1016017862);
                    TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MarketplaceThreadAddLabelsResponsePayload", C64Z.class, -1707090895);
                    TreeBuilderJNI treeBuilderJNI3 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(AbstractC93724aA.A00(60), C64Z.class, 277029264);
                    treeBuilderJNI3.setString("id", str2);
                    TreeBuilderJNI treeBuilderJNI4 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MarketplaceThreadData", C64Z.class, -1954663034);
                    treeBuilderJNI4.setTreeList(AbstractC93724aA.A00(1573), (Iterable) builder.build());
                    treeBuilderJNI3.setTree("marketplace_thread_data", treeBuilderJNI4.getResult(C58462jc.class, -1954663034));
                    treeBuilderJNI2.setTree("message_thread", treeBuilderJNI3.getResult(C58462jc.class, 277029264));
                    treeBuilderJNI.setTree("marketplace_thread_add_labels", treeBuilderJNI2.getResult(C58462jc.class, -1707090895));
                    HT4 ht4 = (HT4) treeBuilderJNI.getResult(C58462jc.class, 1016017862);
                    C1OB c1obA02 = C1O9.A02(fbUserSession2);
                    C99824lL c99824lL = new C99824lL(i2j);
                    c99824lL.A0A(ht4);
                    C1E6.A0C(c6wn.A08, new C35961H8z(c6wn, c41681s64, fbUserSession2, str3, 3), c1obA02.A04(c99824lL));
                }
                String strA0m = c58462jc2.A0m();
                c135256Vv3.A03(C0RG.A0P, strA0m);
                if (enumC39941IxO != null) {
                    String strA0m2 = c58462jc3.A0m();
                    String strA052 = AbstractC42030JuA.A05(threadSummary);
                    String strA04 = AbstractC42030JuA.A04(threadSummary);
                    if (strA0m != null && strA0m2 != null && strA052 != null && strA04 != null) {
                        if (enumC39941IxO == EnumC39941IxO.A0E && (c58462jcA0y = c58462jc3.A0y()) != null && c58462jcA0y.A0L(-1416854638, C58462jc.class, 739436124) == null) {
                            IUZ iuz = new IUZ();
                            IHL ihl = new IHL(iuz, c41681s63, 0, 0);
                            String[] strArr = {"buyerFirstName", "dismissListener", "fbUserSession", "messageThreadGraphQLId", "messageThreadId", "productItemId"};
                            ihl.A03 = strArr;
                            BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                            ihl.A02 = bitSetA1D;
                            ihl.A01 = iuz;
                            ihl.A00 = c41681s63;
                            bitSetA1D.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            iuz.A01 = fbUserSession;
                            bitSetA1D.set(2);
                            iuz.A03 = strA0m2;
                            bitSetA1D.set(3);
                            iuz.A04 = strA052;
                            bitSetA1D.set(4);
                            iuz.A05 = strA0m;
                            bitSetA1D.set(5);
                            iuz.A02 = strA04;
                            bitSetA1D.set(0);
                            iuz.A00 = jry.A01;
                            AbstractC93744aC.A1G(ihl, bitSetA1D, strArr, 1, 6);
                            IUZ iuz2 = ihl.A01;
                            Context context = c41681s63.A0C;
                            JWQ jwq = new JWQ();
                            jwq.A00 = context;
                            jry.A00 = jwq;
                            jwq.A00(iuz2, 2132025179);
                            c135256Vv = (C135256Vv) jry.A02.get();
                            strA00 = AbstractC93724aA.A00(1373);
                        } else if (enumC39941IxO == EnumC39941IxO.A0F && AbstractC42030JuA.A06(c58462jc3) && C18N.A1X(C1CO.A08(), 36311100928494317L)) {
                            String strA02 = AbstractC42030JuA.A02(c58462jc3);
                            String strA03 = AbstractC42030JuA.A03(c58462jc3);
                            C58462jc c58462jcA0y2 = c58462jc3.A0y();
                            String strA0m3 = (c58462jcA0y2 == null || (ht4A0J = C18N.A0J(c58462jcA0y2, C58462jc.class, -1416854638, 739436124)) == null) ? null : ht4A0J.A0m();
                            if (strA02 != null && strA03 != null && c0x0 != null && str != null) {
                                IUE iue = new IUE();
                                IHM ihm = new IHM(iue, c41681s63, 0, 0);
                                String[] strArr2 = {"attachedInvoiceId", "buyerFirstName", "buyerId", "dismissListener", "fbUserSession", "fragmentManager", "listingInventoryType", "messageThreadGraphQL", "messageThreadId", "productItemId", "sessionId"};
                                ihm.A03 = strArr2;
                                BitSet bitSetA1D2 = AbstractC93734aB.A1D(11);
                                ihm.A02 = bitSetA1D2;
                                ihm.A01 = iue;
                                ihm.A00 = c41681s63;
                                bitSetA1D2.clear();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                iue.A02 = fbUserSession;
                                bitSetA1D2.set(4);
                                iue.A03 = c58462jc3;
                                bitSetA1D2.set(7);
                                iue.A08 = strA052;
                                bitSetA1D2.set(8);
                                iue.A09 = strA0m;
                                bitSetA1D2.set(9);
                                iue.A06 = strA02;
                                bitSetA1D2.set(2);
                                iue.A05 = strA04;
                                bitSetA1D2.set(1);
                                iue.A07 = strA03;
                                bitSetA1D2.set(6);
                                iue.A04 = strA0m3;
                                bitSetA1D2.set(0);
                                iue.A01 = c0x0;
                                bitSetA1D2.set(5);
                                iue.A00 = jrz.A01;
                                bitSetA1D2.set(3);
                                iue.A0A = str;
                                AbstractC93744aC.A1G(ihm, bitSetA1D2, strArr2, 10, 11);
                                IUE iue2 = ihm.A01;
                                Context context2 = c41681s63.A0C;
                                JWQ jwq2 = new JWQ();
                                jwq2.A00 = context2;
                                jrz.A00 = jwq2;
                                jwq2.A00(iue2, 2132025188);
                                c135256Vv = (C135256Vv) jrz.A02.get();
                                strA00 = AbstractC93724aA.A00(1375);
                            }
                        }
                        c135256Vv.A05(strA00, strA0m);
                        return null;
                    }
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        ArrayList arrayListA0t;
        String strA0t;
        C38722IWl c38722IWl = (C38722IWl) AbstractC165617oR.A0K(c41681s6);
        C58462jc c58462jc = this.A03;
        EnumC39941IxO enumC39941IxO = c38722IWl.A02;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (c58462jc == null || (strA0t = c58462jc.A0t(1296072073)) == null) {
            arrayListA0t = AnonymousClass001.A0t();
            for (EnumC39941IxO enumC39941IxO2 : EnumC39941IxO.values()) {
                if (enumC39941IxO2.mLabelCategory.equals(ServerW3CShippingAddressConstants.DEFAULT)) {
                    arrayListA0t.add(enumC39941IxO2);
                }
            }
        } else {
            String str = "Vehicles";
            if (!strA0t.equals("Vehicles")) {
                str = "Rentals";
                if (strA0t.equals("Rentals")) {
                }
            }
            arrayListA0t = AnonymousClass001.A0t();
            for (EnumC39941IxO enumC39941IxO3 : EnumC39941IxO.values()) {
                if (enumC39941IxO3.mLabelCategory.equals(str)) {
                    arrayListA0t.add(enumC39941IxO3);
                }
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EnumC39941IxO enumC39941IxO4 = (EnumC39941IxO) it.next();
            int i = enumC39941IxO4.mStatusLabelId;
            String string = c41681s6.A0C.getString(i);
            I1D i1d = new I1D(c41681s6);
            i1d.A04 = true;
            if (enumC39941IxO == null || enumC39941IxO != enumC39941IxO4) {
                z = false;
            }
            i1d.A03 = z;
            i1d.A01 = EnumC39874IwJ.A03;
            i1d.A0k(string);
            I1F i1f = new I1F(c41681s6);
            i1f.A0r(i);
            i1d.A00 = i1f;
            i1d.A02 = c41681s6.A0G(C38668IUj.class, "MarketplaceBannerLabelChatBottomSheetComponent", new Object[]{enumC39941IxO4}, -1264488601);
            AbstractC42040JuP.A0B(A09, i1d, c26uA01);
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C17340kF c17340kF = AbstractC41831JpM.A00;
        I1T i1t = new I1T(c41681s6);
        i1t.A0s(SY2.AFv);
        i1t.A0r();
        i1t.A0t(EnumC40079Izt.SIZE_16);
        ((I13) i1t).A00 = AbstractC22353AkE.A03(c41681s6.A0C, EnumC41571rt.A1x);
        CallerContext callerContext = A09;
        AbstractC42040JuP.A0D(callerContext, i1t, anonymousClass273A01);
        I14 i14A0q = new I14(c41681s6).A0q(2132025172);
        AbstractC42040JuP.A0K(EnumC41571rt.A2H, i14A0q, AbstractC42040JuP.A09(i14A0q, EnumC40022Iym.A0O));
        i14A0q.A0s(AnonymousClass277.LEFT, AbstractC165607oQ.A02(EnumC45451zD.A07));
        AbstractC42040JuP.A0D(callerContext, i14A0q, anonymousClass273A01);
        anonymousClass273A01.A2U();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1J(anonymousClass273A01, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        AbstractC165617oR.A1J(anonymousClass273A01, enumC45451zD2, anonymousClass2772);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        I12 i12 = new I12(c41681s6);
        I0R i0r = new I0R(c41681s6);
        AbstractC42040JuP.A0G(i0r, c41681s6, C38668IUj.class, "MarketplaceBannerLabelChatBottomSheetComponent", -1232159686);
        i0r.A0q(2132025171);
        ((I1C) i0r).A03 = EnumC39945IxS.A02;
        i12.A0q(i0r);
        I0R i0r2 = new I0R(c41681s6);
        AbstractC42040JuP.A0G(i0r2, c41681s6, C38668IUj.class, "MarketplaceBannerLabelChatBottomSheetComponent", -1786875001);
        i0r2.A0q(2132025170);
        i0r2.A0A = enumC39941IxO != null;
        ((I1C) i0r2).A03 = EnumC39945IxS.A06;
        i12.A0r(i0r2);
        AbstractC42040JuP.A0I(i12, enumC45451zD2, anonymousClass277);
        AbstractC42040JuP.A0I(i12, enumC45451zD, anonymousClass2772);
        AbstractC42040JuP.A0I(i12, EnumC45451zD.A06, AnonymousClass277.BOTTOM);
        AbstractC42040JuP.A0B(callerContext, i12, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38722IWl();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38722IWl c38722IWl = (C38722IWl) abstractC64162vT;
        EnumC39941IxO enumC39941IxO = this.A06;
        Object objA05 = AbstractC272018e.A05(115104);
        Object objA052 = AbstractC272018e.A05(115105);
        c38722IWl.A02 = enumC39941IxO;
        c38722IWl.A00 = (JRY) objA05;
        c38722IWl.A01 = (JRZ) objA052;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A00, this.A02, this.A03, this.A01, this.A06, this.A04, this.A08, this.A07};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
