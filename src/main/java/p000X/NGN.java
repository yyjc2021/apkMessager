package p000X;

import android.net.Uri;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.tagging.model.TaggingProfile;
import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes9.dex */
public final class NGN {
    public final Locale A02 = (Locale) AbstractC272018e.A05(98392);
    public final C176578Mj A01 = (C176578Mj) AbstractC272018e.A05(66401);
    public final C0M4 A00 = AbstractC93744aC.A0G();

    public static Long A00(String str) {
        Long lValueOf = null;
        if (str == null) {
            return null;
        }
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
            return lValueOf;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("TaggingProfiles", AbstractC10760Rg.A0Z("Failed to parse ID as long: ", str), e);
            return lValueOf;
        }
    }

    public C48206Mvv A01(TaggingProfile.Type type, Name name, String str, String str2, String str3, String str4, long j, boolean z, boolean z2) {
        Uri uriA08;
        String lowerCase = name.A00().toLowerCase(this.A02);
        String strA00 = this.A01.A00(lowerCase);
        C48206Mvv c48206Mvv = new C48206Mvv();
        c48206Mvv.A05 = name;
        c48206Mvv.A01 = j;
        if (str == null || (uriA08 = AbstractC44815L6u.A08(this.A00, str)) == null || !uriA08.isAbsolute()) {
            str = null;
        }
        c48206Mvv.A08 = str;
        c48206Mvv.A04 = type;
        c48206Mvv.A0B = str2;
        c48206Mvv.A09 = lowerCase;
        c48206Mvv.A0A = strA00;
        c48206Mvv.A07 = str3;
        c48206Mvv.A0C = str4;
        c48206Mvv.A0D = z;
        c48206Mvv.A0F = z2;
        return c48206Mvv;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0008 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A02(String str, String str2, List list) {
        boolean z;
        HT4 ht4;
        boolean z2;
        HT4 ht4A0O;
        HT4 ht4A0O2;
        int i;
        TaggingProfile taggingProfile;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HT4 ht4A0K = AbstractC165647oU.A0K(AbstractC93734aB.A0V(it), C45840Ll2.class, -1794270515, -1608274635);
            HT4 ht4A0J = C18N.A0J(ht4A0K, C45839Ll1.class, -309425751, 108015077);
            if (ht4A0J != null) {
                String strA0t = null;
                boolean booleanValue = false;
                double doubleValue = 0.0d;
                String strA0t2 = null;
                ImmutableList immutableListM410of = ImmutableList.m410of();
                Name name = new Name(ht4A0J.A0l(), null, null);
                Long lA00 = A00(ht4A0K.A0m());
                C06D.A02(lA00);
                long jLongValue = lA00.longValue();
                String strA0n = ht4A0J.A0P(C45838Ll0.class, 1087698584) != null ? ((HT4) ht4A0J.A0P(C45838Ll0.class, 1087698584)).A0n() : null;
                TaggingProfile.Type typeA00 = TaggingProfile.A00(ht4A0J.getTypeName());
                String strA0t3 = ht4A0K.A0t(-1867586707);
                HT4 ht42 = (HT4) ht4A0J.A0N(C45837Lkz.class, -1640241552);
                boolean z3 = false;
                if (ht42 != null && (ht42.getBooleanValue(797854486) || ht42.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961) == EnumC121675o9.ARE_FRIENDS)) {
                    z3 = true;
                }
                boolean booleanValue2 = true;
                if (z3) {
                    z = booleanValue2;
                    ht4 = (HT4) ht4A0J.A0N(C45837Lkz.class, -1640241552);
                    z2 = false;
                    if (ht4 != null && (ht4.getBooleanValue(797854486) || ht4.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961) == EnumC121675o9.ARE_FRIENDS)) {
                        z2 = true;
                    }
                    if (ht4A0J.A0N(C45837Lkz.class, -1640241552) != null) {
                        ht4A0O2 = (HT4) ht4A0J.A0N(C45837Lkz.class, -1640241552);
                        C0OO.A00(ht4A0O2);
                        booleanValue = ht4A0O2.getBooleanValue(1565553213);
                        doubleValue = ht4A0O2.getDoubleValue(-1344026931);
                        immutableListM410of = AbstractC93764aE.A0R(ht4A0O2, -1342804643);
                        enumC28091Ch = ht4A0O2.A0L(-420572559, C45835Lkx.class, 1012216410) != null ? (EnumC28091Ch) C18N.A0J(ht4A0O2, C45835Lkx.class, -420572559, 1012216410).A0g(EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
                        enumC56758SUs = ht4A0O2.A0L(1090197788, C45836Lky.class, -283889848) != null ? (EnumC56758SUs) C18N.A0J(ht4A0O2, C45836Lky.class, 1090197788, -283889848).A0h(EnumC56758SUs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1417004505) : null;
                        strA0t = ht4A0O2.A0t(-208523472);
                        i = -265713450;
                    } else if (ht4A0J.A0W(C45834Lkw.class, -1523556120, 2479791, 687995197) != null) {
                        ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J, C45834Lkw.class, -1523556120, 2479791, 687995197);
                        C0OO.A00(ht4A0O2);
                        immutableListM410of = AbstractC93764aE.A0R(ht4A0O2, -1342804643);
                        booleanValue = ht4A0O2.getBooleanValue(1565553213);
                        i = 259265931;
                    } else {
                        if (ht4A0J.A0W(C45829Lkr.class, -716171542, 1942302979, -683070192) != null) {
                            ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C45829Lkr.class, -716171542, 1942302979, -683070192);
                        } else if (ht4A0J.A0W(C45831Lkt.class, 6603590, 69076575, 2103380661) != null) {
                            ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C45831Lkt.class, 6603590, 69076575, 2103380661);
                        } else if (ht4A0J.A0W(C45830Lks.class, 4865889, 67338874, -743288267) != null) {
                            ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C45830Lks.class, 4865889, 67338874, -743288267);
                        } else if (ht4A0J.A0W(C45832Lku.class, -296961182, 520931835, 702315635) != null) {
                            ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C45832Lku.class, -296961182, 520931835, 702315635);
                        } else {
                            if (ht4A0J.A0W(C45833Lkv.class, 928090286, 1562753717, 1832307246) != null) {
                                ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C45833Lkv.class, 928090286, 1562753717, 1832307246);
                            }
                            taggingProfile = new TaggingProfile(enumC56758SUs, enumC28091Ch, typeA00, name, immutableListM410of, strA0t, null, str, strA0n, null, null, strA0t3, null, str2, strA0t2, doubleValue, jLongValue, false, z, true, z2, false, booleanValue);
                            if (taggingProfile.A04 != TaggingProfile.Type.UNKNOWN) {
                                builder.add((Object) taggingProfile);
                            }
                        }
                        C0OO.A00(ht4A0O);
                        immutableListM410of = AbstractC93764aE.A0R(ht4A0O, -1342804643);
                        taggingProfile = new TaggingProfile(enumC56758SUs, enumC28091Ch, typeA00, name, immutableListM410of, strA0t, null, str, strA0n, null, null, strA0t3, null, str2, strA0t2, doubleValue, jLongValue, false, z, true, z2, false, booleanValue);
                        if (taggingProfile.A04 != TaggingProfile.Type.UNKNOWN) {
                        }
                    }
                    strA0t2 = ht4A0O2.A0t(i);
                    taggingProfile = new TaggingProfile(enumC56758SUs, enumC28091Ch, typeA00, name, immutableListM410of, strA0t, null, str, strA0n, null, null, strA0t3, null, str2, strA0t2, doubleValue, jLongValue, false, z, true, z2, false, booleanValue);
                    if (taggingProfile.A04 != TaggingProfile.Type.UNKNOWN) {
                    }
                } else {
                    HT4 ht4A0O3 = AbstractC22353AkE.A0O(ht4A0J, C45834Lkw.class, -1523556120, 2479791, 687995197);
                    if (ht4A0O3 == null) {
                        TreeJNI treeJNIA0W = ht4A0J.A0W(C45831Lkt.class, 6603590, 69076575, 2103380661);
                        if (treeJNIA0W != null) {
                            booleanValue2 = treeJNIA0W.getBooleanValue(986368786);
                        } else {
                            z = false;
                            if (ht4A0J.A0W(C45830Lks.class, 4865889, 67338874, -743288267) != null) {
                            }
                            ht4 = (HT4) ht4A0J.A0N(C45837Lkz.class, -1640241552);
                            z2 = false;
                            if (ht4 != null) {
                                z2 = true;
                            }
                            if (ht4A0J.A0N(C45837Lkz.class, -1640241552) != null) {
                            }
                            strA0t2 = ht4A0O2.A0t(i);
                            taggingProfile = new TaggingProfile(enumC56758SUs, enumC28091Ch, typeA00, name, immutableListM410of, strA0t, null, str, strA0n, null, null, strA0t3, null, str2, strA0t2, doubleValue, jLongValue, false, z, true, z2, false, booleanValue);
                            if (taggingProfile.A04 != TaggingProfile.Type.UNKNOWN) {
                            }
                        }
                    } else if (ht4A0O3.A0h(EnumC46633MIp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1518188409) != EnumC46633MIp.IS_SUBSCRIBED) {
                        booleanValue2 = false;
                    }
                    z = booleanValue2;
                    ht4 = (HT4) ht4A0J.A0N(C45837Lkz.class, -1640241552);
                    z2 = false;
                    if (ht4 != null) {
                    }
                    if (ht4A0J.A0N(C45837Lkz.class, -1640241552) != null) {
                    }
                    strA0t2 = ht4A0O2.A0t(i);
                    taggingProfile = new TaggingProfile(enumC56758SUs, enumC28091Ch, typeA00, name, immutableListM410of, strA0t, null, str, strA0n, null, null, strA0t3, null, str2, strA0t2, doubleValue, jLongValue, false, z, true, z2, false, booleanValue);
                    if (taggingProfile.A04 != TaggingProfile.Type.UNKNOWN) {
                    }
                }
            }
        }
        return builder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A03(String str, List list) {
        HT4 ht4;
        HT4 ht42;
        int i;
        TaggingProfile taggingProfile;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC50612ObS interfaceC50612ObSAAG = ((InterfaceC50610ObQ) it.next()).AAG();
            InterfaceC50617ObX interfaceC50617ObXB7h = interfaceC50612ObSAAG.B7h();
            if (interfaceC50617ObXB7h != 0) {
                String strA0t = null;
                boolean booleanValue = false;
                double doubleValue = 0.0d;
                String strA0t2 = null;
                ImmutableList immutableListM410of = ImmutableList.m410of();
                HT4 ht43 = (HT4) interfaceC50617ObXB7h;
                Name name = new Name(ht43.A0l(), null, null);
                Long lA00 = A00(ht43.A0m());
                C06D.A02(lA00);
                long jLongValue = lA00.longValue();
                String strA0n = interfaceC50617ObXB7h.B7j() != null ? ((HT4) interfaceC50617ObXB7h.B7j()).A0n() : null;
                TaggingProfile.Type typeA00 = TaggingProfile.A00(interfaceC50617ObXB7h.getTypeName());
                String strA0t3 = ((HT4) interfaceC50612ObSAAG).A0t(-1867586707);
                Object objAA6 = interfaceC50617ObXB7h.AA6();
                boolean z = false;
                if (objAA6 != null) {
                    HT4 ht44 = (HT4) objAA6;
                    if (ht44.getBooleanValue(797854486) || ht44.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961) == EnumC121675o9.ARE_FRIENDS) {
                        z = true;
                    }
                }
                boolean booleanValue2 = true;
                if (!z) {
                    Object objAA5 = interfaceC50617ObXB7h.AA5();
                    if (objAA5 == null) {
                        Object objAA1 = interfaceC50617ObXB7h.AA1();
                        if (objAA1 != null) {
                            booleanValue2 = ((TreeJNI) objAA1).getBooleanValue(986368786);
                        } else if (interfaceC50617ObXB7h.AA0() == null) {
                        }
                    } else if (((HT4) objAA5).A0h(EnumC46633MIp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1518188409) != EnumC46633MIp.IS_SUBSCRIBED) {
                        booleanValue2 = false;
                    }
                }
                Object objAA62 = interfaceC50617ObXB7h.AA6();
                boolean z2 = false;
                if (objAA62 != null) {
                    HT4 ht45 = (HT4) objAA62;
                    if (ht45.getBooleanValue(797854486) || ht45.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961) == EnumC121675o9.ARE_FRIENDS) {
                        z2 = true;
                    }
                }
                if (interfaceC50612ObSAAG.AlS() != null) {
                    boolean z3 = ((TreeJNI) interfaceC50612ObSAAG.AlS()).getBooleanValue(-634286772) ? false : true;
                    String strA0j = "";
                    if (interfaceC50612ObSAAG.AlS() != null && ((HT4) interfaceC50612ObSAAG.AlS()).A0j() != null) {
                        strA0j = ((HT4) interfaceC50612ObSAAG.AlS()).A0j();
                    }
                    if (interfaceC50617ObXB7h.AA6() != null) {
                        InterfaceC50611ObR interfaceC50611ObRAA6 = interfaceC50617ObXB7h.AA6();
                        C0OO.A00(interfaceC50611ObRAA6);
                        ht42 = (HT4) interfaceC50611ObRAA6;
                        booleanValue = ht42.getBooleanValue(1565553213);
                        doubleValue = ht42.getDoubleValue(-1344026931);
                        immutableListM410of = AbstractC93764aE.A0R(ht42, -1342804643);
                        enumC28091Ch = interfaceC50611ObRAA6.BOu() != null ? (EnumC28091Ch) ((HT4) interfaceC50611ObRAA6.BOu()).A0g(EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
                        enumC56758SUs = interfaceC50611ObRAA6.BOx() != null ? (EnumC56758SUs) ((HT4) interfaceC50611ObRAA6.BOx()).A0h(EnumC56758SUs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1417004505) : null;
                        strA0t = ht42.A0t(-208523472);
                        i = -265713450;
                    } else if (interfaceC50617ObXB7h.AA5() != null) {
                        Object objAA52 = interfaceC50617ObXB7h.AA5();
                        C0OO.A00(objAA52);
                        ht42 = (HT4) objAA52;
                        immutableListM410of = AbstractC93764aE.A0R(ht42, -1342804643);
                        booleanValue = ht42.getBooleanValue(1565553213);
                        i = 259265931;
                    } else {
                        if (interfaceC50617ObXB7h.A9z() != null) {
                            Object objA9z = interfaceC50617ObXB7h.A9z();
                            C0OO.A00(objA9z);
                            ht4 = (HT4) objA9z;
                        } else if (interfaceC50617ObXB7h.AA1() != null) {
                            Object objAA12 = interfaceC50617ObXB7h.AA1();
                            C0OO.A00(objAA12);
                            ht4 = (HT4) objAA12;
                        } else if (interfaceC50617ObXB7h.AA0() != null) {
                            Object objAA0 = interfaceC50617ObXB7h.AA0();
                            C0OO.A00(objAA0);
                            ht4 = (HT4) objAA0;
                        } else if (interfaceC50617ObXB7h.AA2() != null) {
                            Object objAA2 = interfaceC50617ObXB7h.AA2();
                            C0OO.A00(objAA2);
                            ht4 = (HT4) objAA2;
                        } else {
                            if (interfaceC50617ObXB7h.AA3() != null) {
                                Object objAA3 = interfaceC50617ObXB7h.AA3();
                                C0OO.A00(objAA3);
                                ht4 = (HT4) objAA3;
                            }
                            taggingProfile = new TaggingProfile(enumC56758SUs, enumC28091Ch, typeA00, name, immutableListM410of, strA0t, null, "online_db", strA0n, null, null, strA0t3, strA0j, str, strA0t2, doubleValue, jLongValue, false, booleanValue2, true, z2, z3, booleanValue);
                            if (taggingProfile.A04 != TaggingProfile.Type.UNKNOWN) {
                                builder.add((Object) taggingProfile);
                            }
                        }
                        immutableListM410of = AbstractC93764aE.A0R(ht4, -1342804643);
                        taggingProfile = new TaggingProfile(enumC56758SUs, enumC28091Ch, typeA00, name, immutableListM410of, strA0t, null, "online_db", strA0n, null, null, strA0t3, strA0j, str, strA0t2, doubleValue, jLongValue, false, booleanValue2, true, z2, z3, booleanValue);
                        if (taggingProfile.A04 != TaggingProfile.Type.UNKNOWN) {
                        }
                    }
                    strA0t2 = ht42.A0t(i);
                    taggingProfile = new TaggingProfile(enumC56758SUs, enumC28091Ch, typeA00, name, immutableListM410of, strA0t, null, "online_db", strA0n, null, null, strA0t3, strA0j, str, strA0t2, doubleValue, jLongValue, false, booleanValue2, true, z2, z3, booleanValue);
                    if (taggingProfile.A04 != TaggingProfile.Type.UNKNOWN) {
                    }
                }
            }
        }
        return builder.build();
    }
}
