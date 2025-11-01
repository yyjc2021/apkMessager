package p000X;

import com.facebook.common.util.TriState;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.graphql.ContactPhone;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.AlohaUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.NeoUserStatusSetting;
import com.facebook.user.model.NeoUserStatusTag;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Mc */
/* loaded from: classes5.dex */
public final class C176518Mc {
    public final InterfaceC17960lN A00;
    public final Boolean A01;

    public C176518Mc() {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        Boolean bool = (Boolean) C272118f.A01(131142);
        this.A00 = interfaceC17960lN;
        this.A01 = bool;
    }

    public static Name A00(C58462jc c58462jc) {
        String str = null;
        if (c58462jc == null) {
            return new Name(null, null, null);
        }
        String strA0k = c58462jc.A0k();
        ImmutableList immutableListA1K = c58462jc.A1K(106437344, 1301043185);
        if (strA0k == null || immutableListA1K == null) {
            return new Name(null, null, strA0k);
        }
        C4GG it = immutableListA1K.iterator();
        String str2 = null;
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            int intValue = ht4A0V.getIntValue(-1019779949);
            int intValue2 = ht4A0V.getIntValue(-1106363674);
            Enum enumA0h = ht4A0V.A0h(ELF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3433459);
            int iOffsetByCodePoints = strA0k.offsetByCodePoints(0, intValue);
            String strSubstring = strA0k.substring(iOffsetByCodePoints, strA0k.offsetByCodePoints(iOffsetByCodePoints, intValue2));
            if (Objects.equal(enumA0h, ELF.FIRST)) {
                str = strSubstring;
            } else if (Objects.equal(enumA0h, ELF.LAST)) {
                str2 = strSubstring;
            }
        }
        return new Name(str, str2, strA0k);
    }

    public static C1CS A01(ELK elk) {
        if (elk != null) {
            int iOrdinal = elk.ordinal();
            if (iOrdinal == 2) {
                return C1CS.A04;
            }
            if (iOrdinal == 1) {
                return C1CS.A02;
            }
        }
        return C1CS.A05;
    }

    public static void A02(C9ED c9ed, C176518Mc c176518Mc, ImmutableList.Builder builder) {
        builder.add((Object) new Contact(c176518Mc.A03(c9ed)));
    }

    /* JADX WARN: Removed duplicated region for block: B:299:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x05cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C176728My A03(C9ED c9ed) {
        boolean z;
        String strA0n;
        NeoUserStatusSetting neoUserStatusSetting;
        C26W c26w;
        String strA0k;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        TreeJNI treeJNIA0L;
        HT4 ht4A0J4;
        Tree result;
        TreeBuilderJNI treeBuilderJNI;
        Preconditions.checkNotNull(c9ed);
        HT4 ht4A0J5 = C18N.A0J(c9ed, C9EC.class, 1254546617, 831723316);
        HSL hsl = null;
        Name nameA00 = A00(ht4A0J5 == null ? null : (C58462jc) AbstractC165607oQ.A0H(ht4A0J5, C58462jc.class, 1708567211, 732392669));
        HT4 ht4A0J6 = C18N.A0J(c9ed, C193979Dp.class, -234190070, 1068722785);
        Name nameA002 = A00(ht4A0J6 == null ? null : (C58462jc) AbstractC165607oQ.A0H(ht4A0J6, C58462jc.class, 1708567211, 732392669));
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = AbstractC165607oQ.A0x(c9ed, C193969Do.class, 1760815836, 1433799409).iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("ContactEntry", C64Z.class, 783275292);
            TreeJNI treeJNIA0L2 = AbstractC165647oU.A0K(ht4A0V, C9EE.class, 1828334437, 783275292).A0L(-193853315, C58462jc.class, -1067737532);
            if (treeJNIA0L2 == null) {
                result = null;
            } else if (treeJNIA0L2.isValidGraphServicesJNIModel()) {
                result = treeJNIA0L2.reinterpret(C58462jc.class, -1067737532);
            } else {
                String typeName = treeJNIA0L2.getTypeName();
                if (typeName != null && (treeJNIA0L2 instanceof Tree) && treeJNIA0L2.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(typeName, C64Z.class, -1067737532, treeJNIA0L2)) != null) {
                    result = treeBuilderJNI.getResult(C58462jc.class, -1067737532);
                }
            }
            treeBuilderJNI2.setTree("primary_field", result);
            builder.add((Object) treeBuilderJNI2.getResult(C9EE.class, 783275292));
        }
        EnumC198399Yu enumC198399Yu = (EnumC198399Yu) c9ed.A0h(EnumC198399Yu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 808803098);
        C176728My c176728My = new C176728My();
        c176728My.A0a = c9ed.A0m();
        c176728My.A0d = c9ed.A0t(-416856751);
        c176728My.A0P = nameA00;
        c176728My.A0Q = nameA002;
        c176728My.A0I = (C8N0) c9ed.A0h(C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1228196154);
        c176728My.A0C = c9ed.getTimeValue(-1653618004) * 1000;
        c176728My.A0W = builder.build();
        if (enumC198399Yu == null) {
            enumC198399Yu = EnumC198399Yu.UNKNOWN;
        }
        c176728My.A0L = enumC198399Yu;
        c176728My.A0z = c9ed.getBooleanValue(1370425158);
        HT4 ht4A0K = AbstractC165647oU.A0K(C18N.A0J(c9ed, C9EB.class, 295369720, 1297332678), C58462jc.class, 2034315806, -1124720536);
        if (ht4A0K != null) {
            c176728My.A0o = ht4A0K.A0n();
            c176728My.A0B = AbstractC165607oQ.A05(ht4A0K);
        }
        HT4 ht4A0K2 = AbstractC165647oU.A0K(C18N.A0J(c9ed, C193899Dh.class, 2006057137, 1226556361), C58462jc.class, 2034315806, -1124720536);
        if (ht4A0K2 != null) {
            c176728My.A0Z = ht4A0K2.A0n();
            c176728My.A05 = AbstractC165607oQ.A05(ht4A0K2);
        }
        HT4 ht4A0K3 = AbstractC165647oU.A0K(C18N.A0J(c9ed, C193909Di.class, -1271352164, -2054036201), C58462jc.class, 2034315806, -1124720536);
        if (ht4A0K3 != null) {
            c176728My.A0e = ht4A0K3.A0n();
            c176728My.A06 = AbstractC165607oQ.A05(ht4A0K3);
        }
        C194749Go c194749Go = (C194749Go) c9ed.A0L(1885402929, C194749Go.class, -1750116685);
        if (c194749Go != null) {
            c176728My.A0n = c194749Go.A0m();
            c176728My.A00 = c194749Go.A0y() == null ? 0.0f : (float) c194749Go.A0y().getDoubleValue(-29772510);
            c176728My.A04 = c194749Go.A0y() == null ? 0.0f : (float) c194749Go.A0y().getDoubleValue(-294254117);
            c176728My.A01 = c194749Go.A0y() == null ? 0.0f : (float) c194749Go.A0y().getDoubleValue(-1344026931);
            c176728My.A0r = c194749Go.A0z().getBooleanValue(-351255718);
            boolean z2 = false;
            c176728My.A0p = c194749Go.A0X(C193999Dr.class, "MessagingActor", 1911416938, -1796522685) == null ? false : c194749Go.A0X(C193999Dr.class, "MessagingActor", 1911416938, -1796522685).getBooleanValue(908917545);
            c176728My.A0J = c194749Go.A0y() == null ? null : (EnumC121675o9) c194749Go.A0y().A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961);
            c176728My.A0F = c194749Go.A0z().A0t(-875324) != null ? Long.parseLong(c194749Go.A0z().A0t(-875324)) : 0L;
            c176728My.A0s = c194749Go.A0z().getBooleanValue(2046506688);
            c176728My.A15 = c194749Go.A0x() == null ? false : c194749Go.A0x().getBooleanValue(-1946290897);
            c176728My.A13 = c194749Go.A0y() == null ? false : c194749Go.A0y().getBooleanValue(1594589286);
            String strA0m = null;
            if (c194749Go.A0y() != null && (ht4A0J4 = C18N.A0J(c194749Go.A0y(), C9EA.class, -664008627, -1116933358)) != null) {
                strA0m = ht4A0J4.A0m();
            }
            c176728My.A0h = strA0m;
            if (c194749Go.A0y() == null || (treeJNIA0L = c194749Go.A0y().A0L(-664008627, C9EA.class, -1116933358)) == null) {
                z = false;
                c176728My.A0x = z;
                strA0n = null;
                if (c194749Go.A0y() != null && (ht4A0J2 = C18N.A0J(c194749Go.A0y(), C9EA.class, -664008627, -1116933358)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C9E9.class, -935700189, 1389590804)) != null) {
                    strA0n = ht4A0J3.A0n();
                }
                c176728My.A0i = strA0n;
                if (c194749Go.A0x() != null || (ht4A0J = C18N.A0J(c194749Go.A0x(), C194019Dt.class, 791573251, 1358222578)) == null) {
                    neoUserStatusSetting = null;
                } else {
                    neoUserStatusSetting = new NeoUserStatusSetting(ht4A0J.A0L(248346061, C194009Ds.class, 1597970078) != null ? new NeoUserStatusTag(C18N.A0J(ht4A0J, C194009Ds.class, 248346061, 1597970078).A0m(), C18N.A0J(ht4A0J, C194009Ds.class, 248346061, 1597970078).A0t(96632902)) : null, (int) ht4A0J.getTimeValue(767170141), (int) ht4A0J.getTimeValue(-573446013));
                }
                c176728My.A0R = neoUserStatusSetting;
                C194749Go c194749Go2 = (C194749Go) c9ed.A0L(1885402929, C194749Go.class, -1750116685);
                c176728My.A0N = (c194749Go2.A0w() == null && c194749Go2.A0w().getBooleanValue(-592482624)) ? C8Mz.FOLLOWING : C8Mz.NOT_FOLLOWING;
                c176728My.A12 = c194749Go.A0w() != null ? false : c194749Go.A0w().getBooleanValue(-1707437051);
                c176728My.A11 = c194749Go.A0w() != null ? false : c194749Go.A0w().getBooleanValue(-140493021);
                if (this.A01.booleanValue()) {
                    if (c194749Go.A0y() != null) {
                        C194639Gd c194639GdA0y = c194749Go.A0y();
                        Boolean bool = false;
                        if (!bool.equals(c194639GdA0y.getBooleanVariable("is_work_build"))) {
                            hsl = (HSL) c194639GdA0y.A0K(654901722, C31705Er6.class, -104003663);
                        }
                    }
                    c176728My.A0S = ELB.A00(hsl);
                }
                c176728My.A0M = (c194749Go.A0y() == null && c194749Go.A0y().getBooleanValue(-644010660)) ? TriState.YES : TriState.NO;
                c176728My.A0t = c194749Go.A0z().getBooleanValue(-401406676);
                c176728My.A0w = c194749Go.A0y() != null ? false : c194749Go.A0y().getBooleanValue(715993815);
                c176728My.A0G = (c194749Go.A0y() != null ? c194749Go.A0y().getTimeValue(-1392003939) : 0L) * 1000;
                c176728My.A0D = this.A00.now();
                c176728My.A0q = c194749Go.A0y() != null ? false : c194749Go.A0y().getBooleanValue(-965958303);
                if (c194749Go.A0y() == null) {
                    boolean z3 = c194749Go.A0y().getBooleanValue(-1234294370) ? false : true;
                    c176728My.A0y = z3;
                    if (c194749Go.getBooleanValue(887162311)) {
                        c26w = C26W.A0C;
                    } else {
                        String typeName2 = c194749Go.getTypeName();
                        if ("User".equals(typeName2)) {
                            c26w = C26W.A0I;
                        } else {
                            c26w = C26W.A0D;
                            if (!c26w.graphQlParamValue.equals(typeName2)) {
                                c26w = C26W.A09;
                                if (!c26w.graphQlParamValue.equals(typeName2)) {
                                    c26w = C26W.A0A;
                                    if (!c26w.graphQlParamValue.equals(typeName2)) {
                                        c26w = C26W.A0B;
                                        if (!c26w.graphQlParamValue.equals(typeName2)) {
                                            InterfaceC09250Jq interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("contacts", "unknown_type");
                                            if (interfaceC09250JqA01 != null) {
                                                interfaceC09250JqA01.A8c("type", typeName2);
                                                interfaceC09250JqA01.report();
                                            }
                                            C18960nH.A02(C176518Mc.class, AbstractC10760Rg.A0Z("Malformed contact type name: ", typeName2));
                                            throw AbstractC10760Rg.A04("Malformed contact type name: ", typeName2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    c176728My.A0O = c26w;
                    ImmutableList immutableListA0Z = c194749Go.A0z().A0Z(-1342804643);
                    if (immutableListA0Z != null) {
                        c176728My.A0X = immutableListA0Z;
                    }
                    if (c194749Go.A0y() != null && c194749Go.A0y().A0L(-1209078547, C194039Dv.class, 1552344322) != null) {
                        int intValue = c194749Go.A0y().A0L(-1209078547, C194039Dv.class, 1552344322).getIntValue(104080000);
                        int intValue2 = c194749Go.A0y().A0L(-1209078547, C194039Dv.class, 1552344322).getIntValue(99228);
                        c176728My.A08 = intValue;
                        c176728My.A07 = intValue2;
                    }
                    if (c194749Go.A0y() != null && c194749Go.A0y().A0L(1468405873, C194049Dw.class, 334805137) != null && C18N.A0J(c194749Go.A0y(), C194049Dw.class, 1468405873, 334805137).A0l() != null) {
                        c176728My.A0j = C18N.A0J(c194749Go.A0y(), C194049Dw.class, 1468405873, 334805137).A0l();
                    }
                    if (c194749Go.A0y() != null && c194749Go.A0y().A0L(1003689066, C9E8.class, 890062466) != null) {
                        c176728My.A0A = c194749Go.A0y().A0L(1003689066, C9E8.class, 890062466).getIntValue(94851343);
                    }
                    if (c194749Go.A0x() != null && c194749Go.A0x().getBooleanValue(707375980)) {
                        z2 = true;
                    }
                    c176728My.A14 = z2;
                    c176728My.A02 = c194749Go.A0y() != null ? (float) c194749Go.A0y().getDoubleValue(2120409326) : 0.0f;
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    if (c194749Go.A0y() != null && AbstractC165647oU.A0K(c194749Go.A0y(), C194079Dz.class, -2042668715, 258109584).A0L(1737943201, C194069Dy.class, -612437412) != null) {
                        ImmutableList immutableListA0a = C18N.A0J(AbstractC165647oU.A0K(c194749Go.A0y(), C194079Dz.class, -2042668715, 258109584), C194069Dy.class, 1737943201, -612437412).A0a(-1223284952, C194059Dx.class);
                        C24750yX.A0C(immutableListA0a);
                        if (C0DB.A00(immutableListA0a)) {
                            ImmutableList immutableListA0a2 = C18N.A0J(AbstractC165647oU.A0K(c194749Go.A0y(), C194079Dz.class, -2042668715, 258109584), C194069Dy.class, 1737943201, -612437412).A0a(-1223284952, C194059Dx.class);
                            C24750yX.A0C(immutableListA0a2);
                            C4GG it2 = immutableListA0a2.iterator();
                            while (it2.hasNext()) {
                                HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                                String strA0m2 = AbstractC165647oU.A0K(ht4A0V2, C58462jc.class, 1983571766, -580225742).A0m();
                                Name nameA003 = A00(C18N.A0K(AbstractC165647oU.A0K(ht4A0V2, C58462jc.class, 1983571766, -580225742), 1066871207, 732392669));
                                AlohaUser alohaUser = new AlohaUser();
                                alohaUser.fbId = strA0m2;
                                alohaUser.name = nameA003;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder2.add((Object) alohaUser);
                            }
                        }
                    }
                    c176728My.A0U = builder2.build();
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    if (c194749Go.A0y() != null && AbstractC165647oU.A0K(c194749Go.A0y(), C9E4.class, -295040945, 1554022477).A0L(1044789589, C9E3.class, 1842795746) != null) {
                        ImmutableList immutableListA0b = C18N.A0J(AbstractC165647oU.A0K(c194749Go.A0y(), C9E4.class, -295040945, 1554022477), C9E3.class, 1044789589, 1842795746).A0b(1860935535, C9E2.class);
                        C24750yX.A0C(immutableListA0b);
                        if (C0DB.A00(immutableListA0b)) {
                            ImmutableList immutableListA0b2 = C18N.A0J(AbstractC165647oU.A0K(c194749Go.A0y(), C9E4.class, -295040945, 1554022477), C9E3.class, 1044789589, 1842795746).A0b(1860935535, C9E2.class);
                            C24750yX.A0C(immutableListA0b2);
                            C4GG it3 = immutableListA0b2.iterator();
                            while (it3.hasNext()) {
                                HT4 ht4 = (HT4) AbstractC93734aB.A0V(it3).A0T(C9E1.class, -2018069433);
                                if (ht4 != null && ht4.A0m() != null && ht4.A0L(1066871207, C9E0.class, -1742187726) != null && (strA0k = C18N.A0J(ht4, C9E0.class, 1066871207, -1742187726).A0k()) != null) {
                                    builder3.add((Object) new AlohaProxyUser(ht4.A0m(), strA0k));
                                }
                            }
                        }
                    }
                    c176728My.A0V = builder3.build();
                    if (c194749Go.A0y() != null && c194749Go.A0y().A0w() != null && c194749Go.A0y().A0w().A0w() != null && c194749Go.A0y().A0w().A0w().A0X(C9E6.class, "WorkMessageRequester", -1184250689, -1930193542) != null && ((HT4) c194749Go.A0y().A0w().A0w().A0X(C9E6.class, "WorkMessageRequester", -1184250689, -1930193542)).A0L(1090197788, C9E5.class, 606994527) != null) {
                        c176728My.A0H = (EnumC56758SUs) C18N.A0J((HT4) c194749Go.A0y().A0w().A0w().A0X(C9E6.class, "WorkMessageRequester", -1184250689, -1930193542), C9E5.class, 1090197788, 606994527).A0h(EnumC56758SUs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1417004505);
                    }
                }
            } else {
                boolean booleanValue = treeJNIA0L.getBooleanValue(1339431004);
                z = true;
                if (!booleanValue) {
                }
                c176728My.A0x = z;
                strA0n = null;
                if (c194749Go.A0y() != null) {
                    strA0n = ht4A0J3.A0n();
                }
                c176728My.A0i = strA0n;
                if (c194749Go.A0x() != null) {
                    neoUserStatusSetting = null;
                    c176728My.A0R = neoUserStatusSetting;
                    C194749Go c194749Go22 = (C194749Go) c9ed.A0L(1885402929, C194749Go.class, -1750116685);
                    if (c194749Go22.A0w() == null) {
                        c176728My.A0N = (c194749Go22.A0w() == null && c194749Go22.A0w().getBooleanValue(-592482624)) ? C8Mz.FOLLOWING : C8Mz.NOT_FOLLOWING;
                        c176728My.A12 = c194749Go.A0w() != null ? false : c194749Go.A0w().getBooleanValue(-1707437051);
                        c176728My.A11 = c194749Go.A0w() != null ? false : c194749Go.A0w().getBooleanValue(-140493021);
                        if (this.A01.booleanValue()) {
                        }
                        if (c194749Go.A0y() == null) {
                            c176728My.A0M = (c194749Go.A0y() == null && c194749Go.A0y().getBooleanValue(-644010660)) ? TriState.YES : TriState.NO;
                            c176728My.A0t = c194749Go.A0z().getBooleanValue(-401406676);
                            c176728My.A0w = c194749Go.A0y() != null ? false : c194749Go.A0y().getBooleanValue(715993815);
                            c176728My.A0G = (c194749Go.A0y() != null ? c194749Go.A0y().getTimeValue(-1392003939) : 0L) * 1000;
                            c176728My.A0D = this.A00.now();
                            c176728My.A0q = c194749Go.A0y() != null ? false : c194749Go.A0y().getBooleanValue(-965958303);
                            if (c194749Go.A0y() == null) {
                            }
                        }
                    }
                }
            }
        } else {
            c176728My.A0O = C26W.A0H;
        }
        ImmutableList.Builder builder4 = ImmutableList.builder();
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c9ed, C193959Dn.class, -1173389116, -595135401);
        if (!immutableListA0x.isEmpty()) {
            C4GG it4 = immutableListA0x.iterator();
            while (it4.hasNext()) {
                HT4 ht4A0V3 = AbstractC93734aB.A0V(it4);
                HT4 ht4A0J7 = C18N.A0J(ht4A0V3, C193949Dm.class, -193853315, 1934533066);
                if (ht4A0J7 == null || ht4A0J7.A0W(C193929Dk.class, -1519049048, 1826559937, -90095800) == null) {
                    C18960nH.A02(C176518Mc.class, "PhoneNode has no primary field");
                } else {
                    HT4 ht4A0K4 = AbstractC165647oU.A0K(C18N.A0J((HT4) ht4A0J7.A0W(C193929Dk.class, -1519049048, 1826559937, -90095800), C193919Dj.class, 106642798, 1253815076), C58462jc.class, 660473808, 1777756217);
                    String strA0m3 = ((HT4) ht4A0J7.A0X(C193939Dl.class, "Node", -1523602341, -287072287)).A0m();
                    String strA0s = ht4A0J7.A0s();
                    String strA0t = ht4A0K4.A0t(1633468774);
                    String strA0t2 = ht4A0K4.A0t(-1057996867);
                    boolean booleanValue2 = ht4A0V3.getBooleanValue(1565553213);
                    ContactPhone contactPhone = new ContactPhone();
                    contactPhone.mId = strA0m3;
                    contactPhone.mLabel = strA0s;
                    contactPhone.mDisplayNumber = strA0t;
                    contactPhone.mUniversalNumber = strA0t2;
                    contactPhone.mIsVerified = booleanValue2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder4.add((Object) contactPhone);
                }
            }
            c176728My.A0Y = builder4.build();
        }
        ELK elk = (ELK) c9ed.A0h(ELK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -483544115);
        if (elk != null) {
            c176728My.A0T = A01(elk);
        }
        return c176728My;
    }
}
