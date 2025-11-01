package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IR7 extends C1H4 {
    public static final C29X A0F;
    public final C2ON A00;
    public final C1GB A01;
    public final C29X A02;
    public final AnonymousClass473 A03;
    public final C41803Jns A04;
    public final D5S A05;
    public final EnumC39949IxW A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function0 A09;
    public final Function2 A0A;
    public final C08Q A0B;
    public final boolean A0C;
    public final AbstractC89334Eq A0D;
    public final C120855mo A0E;

    static {
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(84.0d);
        A0F = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A1O, 0, jDoubleToRawLongBits), 0, Double.doubleToRawLongBits(42.0d));
    }

    public IR7(AbstractC89334Eq abstractC89334Eq, C2ON c2on, C1GB c1gb, C29X c29x, C120855mo c120855mo, AnonymousClass473 anonymousClass473, C41803Jns c41803Jns, D5S d5s, EnumC39949IxW enumC39949IxW, Function0 function0, Function0 function02, Function0 function03, Function2 function2, C08Q c08q, boolean z) {
        AbstractC93764aE.A14(function0, c08q, function2);
        AbstractC93744aC.A1L(function02, 8, c41803Jns);
        C24750yX.A0G(c29x, 15);
        this.A03 = anonymousClass473;
        this.A06 = enumC39949IxW;
        this.A01 = c1gb;
        this.A05 = d5s;
        this.A08 = function0;
        this.A0B = c08q;
        this.A0A = function2;
        this.A09 = function02;
        this.A07 = function03;
        this.A04 = c41803Jns;
        this.A0C = z;
        this.A0E = c120855mo;
        this.A0D = abstractC89334Eq;
        this.A00 = c2on;
        this.A02 = c29x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [X.1GB, X.1H4, X.IQK] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v14, types: [X.26T] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C23198Ayq c23198AyqA00;
        String str;
        InterfaceC44195Ksd interfaceC44195Ksd;
        InterfaceC44222Kt4 interfaceC44222Kt4A02 = AbstractC41986JtH.A02(c479229a);
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(interfaceC44222Kt4A02);
        C24750yX.A0G(this.A03, 0);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C272118f.A01(67782);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(C18N.A1X(C1CO.A0B(fbUserSessionA02, 0), 36323964355499065L) ? 50.0d : 0.0d);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C43982KoZ.A00(this, 17));
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        C120855mo c120855mo = this.A0E;
        C120855mo c120855mo2 = c120855mo;
        if (c120855mo == null) {
            c120855mo2 = c120855moA00;
        }
        boolean zBWM = interfaceC44222Kt4A02.BWM();
        Boolean boolValueOf = Boolean.valueOf(zBWM);
        int iA00 = AbstractC22359AkK.A00(c479229a, C43763Kkl.A00(interfaceC44222Kt4A02, interfaceC44803L6iA00, 40), new Object[]{boolValueOf});
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C43367KeF(iA00, 4, c479229a), new Object[]{boolValueOf});
        EnumC39949IxW enumC39949IxW = this.A06;
        Drawable drawable2 = (Drawable) C2J4.A00(c479229a, new C29113DnM(0, this, interfaceC44222Kt4A02, interfaceC44803L6iA00, c479229a), new Object[]{boolValueOf, enumC39949IxW.itemConfig.A03, enumC39949IxW.iconBackgroundColor});
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C36488HVg(this, 15));
        Function2 function2A022 = AbstractC76923hg.A02(c479229a, new C36488HVg(this, 14));
        int iAGo = interfaceC44803L6iA00.AGo(EnumC40033Iyx.A1c, zBWM);
        int iOrdinal = enumC39949IxW.betweenItemDecoration.ordinal();
        if (iOrdinal == 0) {
            c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0B()), null, AbstractC22352AkD.A0f(jDoubleToRawLongBits));
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            c23198AyqA00 = null;
        }
        AbstractC89334Eq abstractC89334Eq = this.A0D;
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        C1GB c1gb = this.A01;
        if (c1gb != null) {
            C29Y c29y = C29X.A02;
            c120905mt.A02(C2H5.A0B(c41681s6, AbstractC22360AkL.A0O(c1gb, c41681s6), AbstractC22360AkL.A0W(AbstractC22362AkN.A0T(null, AbstractC22355AkG.A0d(C0RG.A01), 1), function1A01, 2).A00(this.A02)), "RingAnimationView");
        }
        D5S d5s = this.A05;
        if (d5s != null) {
            for (C40326J9v c40326J9v : d5s.A01) {
                String str2 = c40326J9v.A00;
                if (str2 != null && str2.length() != 0) {
                    C29Y c29y2 = C29X.A02;
                    long jA05 = AbstractC22352AkD.A05(enumC39949IxW.categoryTitleTopPaddingDp);
                    Integer num = C0RG.A1O;
                    C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
                    C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                    String str3 = c40326J9v.A01;
                    if (str3 != null && str3.length() != 0) {
                        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
                        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
                        long jA03 = AbstractC165617oR.A03();
                        c2h4A0V.A00(new IQY(null, AbstractC22361AkM.A0P(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(num, 0, jA03), 0, jA03), function1A01), EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, str3, null, null, null, 0, 0, false));
                    }
                    C272118f.A01(67762);
                    if (C18N.A1X(C1CO.A08(), 36321052386870490L)) {
                        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1n;
                        int iA03 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A2w, null);
                        Function0 function0 = this.A09;
                        long jA08 = AbstractC22358AkJ.A08();
                        Integer num2 = C0RG.A00;
                        c2h4A0V.A00(new IQN(C61692qy.A01(AbstractC165647oU.A0P(null, num2, 0, jA08), num2, C28u.CENTER, 1), enumC40032Iyw, null, null, Integer.valueOf(iA03), "test", function0, 12, true));
                    }
                    c120905mt.A02(C2H5.A0b(c41681s6, c2h4A0V, c29xA00), str2);
                }
                List<C40352JAv> list = c40326J9v.A02;
                if (!list.isEmpty()) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (C40352JAv c40352JAv : list) {
                        if (arrayListA0t.isEmpty() || ((C40352JAv) AbstractC12100Xa.A0W((List) AbstractC12100Xa.A0W(arrayListA0t))).A06 != c40352JAv.A06) {
                            arrayListA0t.add(AbstractC16250gj.A1E(c40352JAv));
                        } else {
                            ((List) AbstractC12100Xa.A0W(arrayListA0t)).add(c40352JAv);
                        }
                    }
                    Iterator it = arrayListA0t.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i >= 0) {
                            List<C40352JAv> list2 = (List) next;
                            int iIntValue = ((C40352JAv) AbstractC12100Xa.A0U(list2)).A06.intValue();
                            if (iIntValue == 1) {
                                str = c40326J9v.A00;
                                Drawable drawable3 = enumC39949IxW.bubbleRenderStrategy == EnumC39754IuN.A02 ? drawable : null;
                                ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                                for (C40352JAv c40352JAv2 : list2) {
                                    boolean zAreEqual = C24750yX.areEqual(c40352JAv2, AbstractC12100Xa.A0X(list2));
                                    int iOrdinal2 = enumC39949IxW.ordinal();
                                    if (iOrdinal2 == 0) {
                                        interfaceC44195Ksd = c40352JAv2.A04;
                                    } else {
                                        if (iOrdinal2 != 1) {
                                            throw C18N.A16();
                                        }
                                        interfaceC44195Ksd = c40352JAv2.A03;
                                    }
                                    String str4 = c40352JAv2.A07;
                                    String str5 = c40352JAv2.A0A;
                                    JAO jao = enumC39949IxW.itemConfig;
                                    String str6 = c40352JAv2.A09;
                                    boolean z2 = this.A0C;
                                    C29Y c29y3 = C29X.A02;
                                    C29X c29xA0V = AbstractC22360AkL.A0V(C61692qy.A01(null, C0RG.A1G, new HK8(c40352JAv2, function2A022, str, 34), 2), new HK8(c40352JAv2, function2A02, str, 35));
                                    C24750yX.A0G(str4, 1);
                                    C24750yX.A0G(str5, 2);
                                    C18O.A1P(jao, 3, drawable2);
                                    ?? iqk = new IQK();
                                    iqk.A05 = str4;
                                    iqk.A07 = str5;
                                    iqk.A04 = jao;
                                    iqk.A03 = interfaceC44195Ksd;
                                    iqk.A06 = str6;
                                    iqk.A00 = drawable3;
                                    iqk.A01 = drawable2;
                                    iqk.A08 = z2;
                                    iqk.A02 = c29xA0V;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (enumC39949IxW.betweenItemDecoration != EnumC39753IuM.A03) {
                                        C2H4 c2h4A0O = AbstractC22360AkL.A0O(iqk, c41681s6);
                                        if (!zAreEqual) {
                                            Integer numValueOf = Integer.valueOf(iAGo);
                                            C2H6 c2h6A0f = AbstractC22352AkD.A0f(AbstractC22356AkH.A07());
                                            C41681s6 c41681s62 = c2h4A0O.A00;
                                            C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, 0);
                                            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                                            AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c2h4A0O, anonymousClass277, numValueOf, iAGo), anonymousClass277, c2h6A0f.A00);
                                            AbstractC22355AkG.A1K(c41681s62, c2h4A0O, AbstractC22362AkN.A0Q(C61692qy.A01(null, C0RG.A01, c1287564uA0K.A01(), 1), enumC39949IxW.itemConfig.A00, 0));
                                        }
                                        iqk = C2H5.A03(c41681s6, c2h4A0O);
                                    }
                                    arrayListA1R.add(iqk);
                                }
                                int iOrdinal3 = enumC39949IxW.bubbleRenderStrategy.ordinal();
                                int i3 = 0;
                                if (iOrdinal3 == 0) {
                                    for (Object obj : arrayListA1R) {
                                        int i4 = i3 + 1;
                                        if (i3 >= 0) {
                                            c120905mt.A02((C1GB) obj, ((C40352JAv) list2.get(i3)).A07);
                                            i3 = i4;
                                        }
                                    }
                                } else {
                                    if (iOrdinal3 != 1) {
                                        throw C18N.A16();
                                    }
                                    String strA0Z = AbstractC10760Rg.A0Z(str, " section list items");
                                    long jA06 = AbstractC165617oR.A06();
                                    long jA0H = AbstractC165627oS.A0H();
                                    C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, true);
                                    c6g4A0O.A2W(iA00);
                                    C24750yX.A0C(c41681s6.A0E);
                                    c6g4A0O.A2T(C2H6.A00(r11, jA06));
                                    c6g4A0O.A2V(C2H6.A00(r11, jA0H));
                                    c6g4A0O.A2X(0);
                                    c6g4A0O.A2c(0);
                                    c6g4A0O.A2b(0);
                                    AbstractC22361AkM.A1N(c6g4A0O, false);
                                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                                    Iterator it2 = arrayListA1R.iterator();
                                    while (it2.hasNext()) {
                                        AbstractC22357AkI.A1J(c2h4A0V2, it2);
                                    }
                                    c6g4A0O.A2d(C2H5.A03(c41681s6, c2h4A0V2));
                                    c120905mt.A02(c6g4A0O.A2N(), strA0Z);
                                }
                            } else {
                                if (iIntValue != 0) {
                                    throw C18N.A16();
                                }
                                str = c40326J9v.A00;
                                String strA0Z2 = AbstractC10760Rg.A0Z(str, " section grid items");
                                C43773Kkv c43773Kkv = new C43773Kkv(str, function2A022, 3);
                                C43773Kkv c43773Kkv2 = new C43773Kkv(str, function2A02, 4);
                                C24750yX.A0G(list2, 1);
                                C24313Bdm c24313Bdm = new C24313Bdm();
                                c24313Bdm.A00 = list2;
                                c24313Bdm.A01 = c43773Kkv;
                                c24313Bdm.A02 = c43773Kkv2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c120905mt.A02(c24313Bdm, strA0Z2);
                            }
                            int i5 = i;
                            if (i5 < ECF.A06(arrayListA0t)) {
                                String strA0e = AbstractC10760Rg.A0e(str, " grouped section spacing", ' ', i5);
                                C29Y c29y4 = C29X.A02;
                                c120905mt.A02(C2H5.A0q(c41681s6, AbstractC22361AkM.A0Q(C0RG.A0C, 0, AbstractC165627oS.A0G())), strA0e);
                            }
                            i = i2;
                        }
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                }
            }
        }
        return new C120995n2(c4fk, c23198AyqA00, null, abstractC89334Eq, null, null, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, c120855mo2, null, null, null, null, null, null, null, null, null, 2, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
