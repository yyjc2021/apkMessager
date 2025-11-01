package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class HUc extends AbstractC63432tz {
    public static final C2GD A0F = C2GD.ABSOLUTE;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6I3 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C167227rv A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HUa A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass899 A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C188658uq A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2GD A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Long A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    public HUc() {
        super("VideoPluginsContainerComponent");
        this.A08 = A0F;
        this.A0C = "playback_default";
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 900907473652242L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1641004156) {
            C40739JQi c40739JQi = (C40739JQi) obj;
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            C6IX c6ix = c40739JQi.A00;
            String str = c40739JQi.A01;
            AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
            if (anonymousClass260A0I == null) {
                anonymousClass260A0I = c41681s6.A0I();
            }
            C6IX c6ix2 = ((C38731IWu) c41681s6.A0J(anonymousClass260A0I.A00())).A00;
            C18Q.A0W(c6ix, str, c6ix2);
            if (c6ix != c6ix2 && c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22360AkL.A0S(c6ix), "updateState:VideoPluginsContainerComponent.updatePlayerState");
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 1722588034) {
                C4AQ c4aq = c89744Gn.A00.A01;
                Object[] objArr = c89744Gn.A03;
                String str2 = (String) AbstractC36435HSq.A1I(objArr);
                String str3 = (String) objArr[1];
                String str4 = (String) objArr[2];
                C24750yX.A0G(((HUc) c4aq).A00, 1);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ad_validate_image");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "ad_validate_image");
                    c62112rgA0A.A7f("event_sub_type", "image_component_load");
                    c62112rgA0A.A7f("attached_link", str2);
                    c62112rgA0A.A7f("ad_id_str", str3);
                    c62112rgA0A.A7f("ad_client_token", str4);
                    c62112rgA0A.Beo();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0228  */
    /* JADX WARN: Type inference failed for: r13v2, types: [X.2cC] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r47v0, types: [X.1s6] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        int i2;
        boolean zA1V;
        ?? A00;
        boolean zA1V2;
        C4KA c4ka;
        C1GB c1gbAfL;
        boolean zA1V3;
        C6IX c6ixB6L;
        boolean z;
        boolean z2;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C38731IWu c38731IWu = (C38731IWu) anonymousClass260A0I.A00();
        String str = this.A0A;
        C167227rv c167227rv = this.A03;
        List<InterfaceC44469KxB> list = this.A0D;
        C6J9 c6j9 = this.A04;
        HUa hUa = this.A05;
        AnonymousClass899 anonymousClass899 = this.A06;
        PlayerOrigin playerOrigin = this.A02;
        String str2 = this.A0C;
        C6I3 c6i3 = this.A01;
        C2GD c2gd = this.A08;
        boolean z3 = this.A0E;
        C188658uq c188658uq = this.A07;
        String str3 = this.A0B;
        Long l = this.A09;
        String strA0O = c41681s6.A0O();
        C36462HUd c36462HUd = new C36462HUd(strA0O);
        JSA jsa = (JSA) c41681s6.A0N(c36462HUd, strA0O, 0);
        if (jsa == null) {
            jsa = (JSA) AbstractC272018e.A05(115026);
            c41681s6.A0U(c36462HUd, jsa, strA0O, 0);
        }
        AtomicInteger atomicInteger = c38731IWu.A02;
        JSA jsa2 = c38731IWu.A01;
        C6IX c6ix = c38731IWu.A00;
        C24750yX.A0G(str, 1);
        AbstractC22363AkO.A0u(3, list, c6j9, hUa, anonymousClass899);
        C18O.A1Q(playerOrigin, 7, c6i3);
        AbstractC36437HSs.A1V(c2gd, 11, jsa);
        AbstractC22357AkI.A1S(atomicInteger, 21, jsa2);
        C24750yX.A0G(c6ix, 23);
        C119055j4 c119055j4 = (C119055j4) C272118f.A01(66520);
        HVM hvm = (HVM) C272118f.A01(115027);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36312995023165695L);
        if (c167227rv != null) {
            C167327sI c167327sIA04 = c167227rv.A04();
            if (c167327sIA04 != null) {
                c6ixB6L = c167327sIA04.B6L();
                z = true;
                if (!c167327sIA04.A1S()) {
                }
                if (c6ixB6L != C6IX.A08 || c6ixB6L == C6IX.A03) {
                    z2 = true;
                    if ((mobileConfigUnsafeContext.Ac4(36320455364198791L) || !playerOrigin.equals(PlayerOrigin.A0W)) && !z && c6ix != c6ixB6L && !z2) {
                        c6ix = C6IX.A0C;
                        if (c41681s6.A02 != null) {
                            AbstractC22364AkP.A10(c41681s6, c6ix);
                        }
                    }
                } else {
                    z2 = false;
                    if (c6ix == C6IX.A06) {
                    }
                    if (mobileConfigUnsafeContext.Ac4(36320455364198791L)) {
                        c6ix = C6IX.A0C;
                        if (c41681s6.A02 != null) {
                        }
                    } else {
                        c6ix = C6IX.A0C;
                        if (c41681s6.A02 != null) {
                        }
                    }
                }
            } else {
                c6ixB6L = C6IX.A0C;
            }
            z = false;
            if (c6ixB6L != C6IX.A08) {
                z2 = true;
                if (mobileConfigUnsafeContext.Ac4(36320455364198791L)) {
                }
            }
        }
        C4KA c4kaA01 = AbstractC474926y.A01(c41681s6, null);
        C4KA c4kaA012 = AbstractC474926y.A01(c41681s6, null);
        C4KA c4kaA013 = AbstractC474926y.A01(c41681s6, null);
        C4KA c4kaA014 = C26D.A01(c41681s6, null, 0);
        C4KA c4kaA015 = AbstractC474926y.A01(c41681s6, null);
        C4KA c4kaA016 = AbstractC474926y.A01(c41681s6, null);
        C4KA c4kaA017 = C26D.A01(c41681s6, null, 0);
        boolean z4 = c6j9.A03.A2C;
        if (z4) {
            C6IC c6ic = hUa.A00;
            if (c6ic != null) {
                C36465HUg c36465HUg = new C36465HUg(c41681s6, new C36464HUf());
                C89744Gn c89744GnA0E = c41681s6.A0E(HUc.class, "VideoPluginsContainerComponent", -1641004156);
                C36464HUf c36464HUf = c36465HUg.A01;
                c36464HUf.A00 = c89744GnA0E;
                c36465HUg.A0N();
                c36464HUf.A01 = c6j9;
                BitSet bitSet = c36465HUg.A02;
                bitSet.set(0);
                if (c119055j4.A0D) {
                    zA1V3 = c119055j4.A0C;
                } else {
                    zA1V3 = C18N.A1V(C1DO.A09, c119055j4.A0I, 36312140318511592L);
                    c119055j4.A0C = zA1V3;
                    c119055j4.A0D = true;
                }
                if (zA1V3) {
                    jsa = jsa2;
                }
                c36464HUf.A03 = jsa;
                bitSet.set(2);
                c36464HUf.A04 = z3;
                c36464HUf.A02 = c6ic;
                bitSet.set(1);
                AbstractC165627oS.A1F(c36465HUg, bitSet, c36465HUg.A03, 3);
                if (zAc4) {
                    c4kaA017.A2P(c36464HUf);
                    i = 1;
                    i2 = 0;
                } else {
                    i2 = 1;
                    c4kaA012.A2P(c36464HUf);
                    i = 0;
                }
            } else {
                C18960nH.A0P("VideoPluginsContainerComponentSpec", "null event bus: pbc null[%s] type[%s] origin[%s]", true, c6i3.value, playerOrigin.toString());
                i = 0;
                i2 = 0;
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (c119055j4.A0H) {
            zA1V = c119055j4.A0G;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c119055j4.A0I, 36312140318446055L);
            c119055j4.A0G = zA1V;
            c119055j4.A0H = true;
        }
        if (zA1V) {
            A00 = AnonymousClass001.A0t();
            for (InterfaceC44469KxB interfaceC44469KxB : list) {
                if (interfaceC44469KxB.BZV()) {
                    for (InterfaceC44345Kv6 interfaceC44345Kv6 : interfaceC44469KxB.B6P()) {
                        if (interfaceC44345Kv6.BZZ(c6i3, playerOrigin, c6j9)) {
                            A00.add(interfaceC44345Kv6);
                        }
                    }
                }
            }
        } else {
            C54702cC c54702cCA00 = AbstractC53412Zr.A00(HVN.A02, list);
            Function function = HVN.A01;
            C24750yX.A0G(function, 1);
            A00 = AbstractC53412Zr.A00(new C8u1(new C22428AlS(19, c6j9, playerOrigin, c6i3, c167227rv), 3), AbstractC88604Ay.A00(AbstractC53412Zr.A01(function, c54702cCA00)));
        }
        String strA03 = c6j9.A03();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = A00.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((L6U) it.next()).Awp());
        }
        hvm.A00.put(strA03, arrayListA0t);
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (L6U l6u : A00) {
            switch (l6u.AYz().intValue()) {
                case 0:
                    i3++;
                    c4ka = c4kaA01;
                    break;
                case 1:
                    i2++;
                    c4ka = c4kaA012;
                    break;
                case 2:
                    i4++;
                    c4ka = c4kaA013;
                    break;
                case 3:
                default:
                    i7++;
                    c4ka = c4kaA014;
                    break;
                case 4:
                    i5++;
                    c4ka = c4kaA015;
                    break;
                case 5:
                    i6++;
                    c4ka = c4kaA016;
                    break;
                case 6:
                    i++;
                    c4ka = c4kaA017;
                    break;
            }
            if (c167227rv == null) {
                throw AnonymousClass001.A0O();
            }
            if (z4 && (l6u instanceof AbstractC36470HUl)) {
                AbstractC36470HUl abstractC36470HUl = (AbstractC36470HUl) l6u;
                C6IC c6ic2 = hUa.A00;
                if (c6ic2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C24750yX.A0G(c6ix, 6);
                abstractC36470HUl.A01(c188658uq, str3);
                abstractC36470HUl.A02(l);
                c1gbAfL = abstractC36470HUl.A00(c41681s6, c6i3, playerOrigin, c167227rv, c6ix, c6j9, c6ic2, null, anonymousClass899, str2);
            } else {
                c1gbAfL = l6u.AfL(c41681s6, c6i3, playerOrigin, c167227rv, c6ix, c6j9, hUa, null, anonymousClass899, str2);
            }
            if (c1gbAfL == null) {
                c1gbAfL = null;
            }
            c4ka.A2P(c1gbAfL);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0Z(0.0f);
        c26uA01.A2Q(C28u.FLEX_START);
        c26uA01.A25(c2gd);
        c26uA01.A0Q();
        C2GD c2gd2 = C2GD.ABSOLUTE;
        c4kaA01.A25(c2gd2);
        c4kaA01.A0Q();
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        c4kaA01.A2S(enumC49622Gn);
        c4kaA01.A0K();
        c4kaA01.A0Z(0.0f);
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_START;
        c4kaA012.A2S(enumC49622Gn2);
        c4kaA012.A25(c2gd2);
        c4kaA012.A13(0.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        c4kaA012.A1v(anonymousClass277, 0.0f);
        EnumC49622Gn enumC49622Gn3 = EnumC49622Gn.FLEX_END;
        c4kaA013.A2S(enumC49622Gn3);
        c4kaA013.A25(c2gd2);
        c4kaA013.A13(0.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
        c4kaA013.A22(anonymousClass2772, 0);
        c4kaA014.A25(c2gd2);
        c4kaA014.A0Q();
        c4kaA014.A2S(enumC49622Gn);
        c4kaA015.A2S(enumC49622Gn2);
        c4kaA015.A25(c2gd2);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.BOTTOM;
        c4kaA015.A22(anonymousClass2773, 0);
        c4kaA015.A1v(anonymousClass277, 0.0f);
        c4kaA016.A2S(enumC49622Gn3);
        c4kaA016.A25(c2gd2);
        c4kaA016.A22(anonymousClass2773, 0);
        c4kaA016.A1v(anonymousClass2772, 0.0f);
        c4kaA017.A25(c2gd2);
        c4kaA017.A0Q();
        c4kaA017.A2S(enumC49622Gn);
        if (c2gd != c2gd2) {
            c26uA01.A2O(c4kaA01);
            c26uA01.A2O(c4kaA012);
            c26uA01.A2O(c4kaA013);
            c26uA01.A2O(c4kaA014);
            c26uA01.A2O(c4kaA015);
            c26uA01.A2O(c4kaA016);
            c26uA01.A2O(c4kaA017);
        } else {
            if (c119055j4.A0F) {
                zA1V2 = c119055j4.A0E;
            } else {
                zA1V2 = C18N.A1V(C1DO.A09, c119055j4.A0I, 36312140317659617L);
                c119055j4.A0E = zA1V2;
                c119055j4.A0F = true;
            }
            if (zA1V2) {
                if (i3 <= 0) {
                    c4kaA01 = null;
                }
                c26uA01.A2O(c4kaA01);
                if (i2 <= 0) {
                    c4kaA012 = null;
                }
                c26uA01.A2O(c4kaA012);
                if (i4 <= 0) {
                    c4kaA013 = null;
                }
                c26uA01.A2O(c4kaA013);
                if (i7 <= 0) {
                    c4kaA014 = null;
                }
                c26uA01.A2O(c4kaA014);
                if (i5 <= 0) {
                    c4kaA015 = null;
                }
                c26uA01.A2O(c4kaA015);
                if (i6 <= 0) {
                    c4kaA016 = null;
                }
                c26uA01.A2O(c4kaA016);
                c26uA01.A2O(i > 0 ? c4kaA017 : null);
            }
        }
        C26T c26t = c26uA01.A00;
        C24750yX.A0C(c26t);
        return c26t;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38731IWu();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38731IWu c38731IWu = (C38731IWu) abstractC64162vT;
        C6IX c6ix = C6IX.A0C;
        AtomicInteger atomicIntegerA16 = AbstractC36437HSs.A16();
        Object objA05 = AbstractC272018e.A05(115026);
        c38731IWu.A00 = c6ix;
        c38731IWu.A02 = atomicIntegerA16;
        c38731IWu.A01 = (JSA) objA05;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A05, this.A08, null, C18N.A0g(), this.A00, this.A0A, this.A0B, null, null, null, this.A02, this.A01, this.A0D, this.A0C, this.A04, Boolean.valueOf(this.A0E), AbstractC93734aB.A10(), this.A07, this.A06, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
