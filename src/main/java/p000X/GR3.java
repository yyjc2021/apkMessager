package p000X;

import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public abstract class GR3 {
    public static final C34181GBe A00(C31661EqO c31661EqO) {
        C31305EkQ c31305EkQA0w;
        String strA0t;
        C34181GBe c34181GBeA01;
        Long lA0g;
        HSB hsb;
        if (c31661EqO == null || (c31305EkQA0w = c31661EqO.A0w()) == null || (strA0t = c31305EkQA0w.A0t(1930607596)) == null) {
            throw AnonymousClass001.A0P("threadFbid must be non-null after checking isSearchCacheGroup ");
        }
        HT4 ht4A0J = C18N.A0J(c31661EqO, C31304EkP.class, 223606866, 1917080735);
        String uri = (ht4A0J == null || (hsb = (HSB) AbstractC165607oQ.A0H(ht4A0J, C31682Eqj.class, -1117149013, 1076393585)) == null) ? null : hsb.getUri();
        String strA0t2 = c31661EqO.A0t(-917278645);
        long jLongValue = (strA0t2 == null || (lA0g = AbstractC18180ln.A0g(strA0t2)) == null) ? 0L : lA0g.longValue();
        HT4 ht4A0J2 = C18N.A0J(c31661EqO, C31303EkO.class, -1224321666, 1560952388);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (ht4A0J2 != null) {
            C4GG c4ggA0m = ECI.A0m(ht4A0J2.A0a(2019276272, C31302EkN.class));
            while (c4ggA0m.hasNext()) {
                try {
                    C31301EkM c31301EkM = (C31301EkM) AbstractC93734aB.A0V(c4ggA0m).A0L(266399994, C31301EkM.class, 636303571);
                    if (c31301EkM != null) {
                        C31314EkZ c31314EkZ = (C31314EkZ) c31301EkM.A0W(C31314EkZ.class, 874499461, 2645995, 617991856);
                        if (c31314EkZ == null || c31314EkZ.A0t(-147132913) == null) {
                            C31308EkT c31308EkT = (C31308EkT) c31301EkM.A0W(C31308EkT.class, -1774712509, 1923144317, -292400204);
                            if (c31308EkT != null && c31308EkT.A0t(-147132913) != null) {
                                c34181GBeA01 = A01((C31308EkT) c31301EkM.A0W(C31308EkT.class, -1774712509, 1923144317, -292400204), EnumC32503FMv.A0A);
                            }
                        } else {
                            c34181GBeA01 = A02((C31314EkZ) c31301EkM.A0W(C31314EkZ.class, 874499461, 2645995, 617991856), EnumC32503FMv.A0A);
                        }
                        builder.add((Object) c34181GBeA01);
                    }
                } catch (Exception e) {
                    C18960nH.A0R("SearchCacheItemParser", e, "Unable to parse group participant");
                }
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        String strA0t3 = c31661EqO.A0t(1930845088);
        boolean booleanValue = c31661EqO.getBooleanValue(-186618228);
        C24750yX.A0G(strA0t, 0);
        return new C34181GBe(null, C2MG.A04, EnumC32503FMv.A09, C1CS.A04, immutableListA01, strA0t, null, strA0t3, null, null, uri, null, null, null, null, 0L, 0L, 0L, 0L, jLongValue, booleanValue, false, false, false, false, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C34181GBe A01(C31308EkT c31308EkT, EnumC32503FMv enumC32503FMv) {
        String strA0t;
        HSB hsb;
        C8N0 c8n0;
        EnumC32503FMv enumC32503FMv2 = enumC32503FMv;
        C1CS c1csA01 = C1CS.A04;
        if (c31308EkT != null) {
            HT4 ht4A0J = C18N.A0J(c31308EkT, C31306EkR.class, -1479097612, 1740331024);
            if (ht4A0J == null || (c8n0 = (C8N0) ht4A0J.A0h(C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1228196154)) == null) {
                if (ht4A0J != null) {
                }
                HT4 ht4A0J2 = C18N.A0J(c31308EkT, C31307EkS.class, -194986338, 695776987);
                String uri = (ht4A0J2 != null || (hsb = (HSB) AbstractC165607oQ.A0H(ht4A0J2, C31682Eqj.class, -1117149013, 1076393585)) == null) ? null : hsb.getUri();
                strA0t = c31308EkT.A0t(-147132913);
                if (strA0t != null) {
                    String strA0t2 = c31308EkT.A0t(1615086568);
                    Integer num = C0RG.A01;
                    boolean booleanValue = c31308EkT.getBooleanValue(-756277092);
                    C24750yX.A0G(num, 0);
                    return AbstractC34256GFa.A00(null, enumC32503FMv2, c1csA01, strA0t, strA0t2, null, null, uri, Fn0.A00(num, 0L, booleanValue));
                }
            } else {
                int iOrdinal = c8n0.ordinal();
                if (iOrdinal == 1) {
                    enumC32503FMv2 = EnumC32503FMv.A06;
                } else if (iOrdinal == 3) {
                    enumC32503FMv2 = EnumC32503FMv.A0F;
                }
            }
            ELK elk = (ELK) ht4A0J.A0h(ELK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -483544115);
            if (elk != null) {
                c1csA01 = C176518Mc.A01(elk);
            }
            HT4 ht4A0J22 = C18N.A0J(c31308EkT, C31307EkS.class, -194986338, 695776987);
            if (ht4A0J22 != null) {
                strA0t = c31308EkT.A0t(-147132913);
                if (strA0t != null) {
                }
            }
        }
        throw AnonymousClass001.A0P("userId must be non-null after checking isSearchIgUser ");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C34181GBe A02(C31314EkZ c31314EkZ, EnumC32503FMv enumC32503FMv) {
        HT4 ht4A0J;
        String uri;
        String strA0k;
        String strA05;
        String strA0t;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HSB hsb;
        ELK elk;
        C8N0 c8n0;
        EnumC32503FMv enumC32503FMv2 = enumC32503FMv;
        C1CS c1csA01 = C1CS.A04;
        Object obj = null;
        if (c31314EkZ != null) {
            ht4A0J = C18N.A0J(c31314EkZ, C31311EkW.class, -1479097612, -21813516);
            if (ht4A0J != null && (c8n0 = (C8N0) ht4A0J.A0h(C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1228196154)) != null) {
                int iOrdinal = c8n0.ordinal();
                if (iOrdinal == 1) {
                    enumC32503FMv2 = EnumC32503FMv.A06;
                } else if (iOrdinal == 3) {
                    enumC32503FMv2 = EnumC32503FMv.A0F;
                }
                elk = (ELK) ht4A0J.A0h(ELK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -483544115);
                if (elk != null) {
                    c1csA01 = C176518Mc.A01(elk);
                }
            }
            if (c31314EkZ != null || (ht4A0J3 = C18N.A0J(c31314EkZ, C31313EkY.class, -194986338, 355811299)) == null || (hsb = (HSB) AbstractC165607oQ.A0H(ht4A0J3, C31682Eqj.class, -1117149013, 1076393585)) == null) {
                uri = null;
                if (c31314EkZ != null) {
                }
                String strA052 = null;
                if (obj != null) {
                    HT4 ht4 = (HT4) obj;
                    strA0k = ht4.A0k();
                    if (strA0k != null) {
                        C4GG c4ggA0l = ECI.A0l(ht4, C58462jc.class, 106437344, 24026291);
                        strA05 = null;
                        while (c4ggA0l.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0l);
                            int iA02 = ECG.A02(ht4A0V);
                            int iA01 = iA02 + ECG.A01(ht4A0V);
                            Enum enumA0h = ht4A0V.A0h(ELF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3433459);
                            if (enumA0h == ELF.FIRST) {
                                strA052 = C24750yX.A05(strA0k, iA02, iA01);
                            } else if (enumA0h == ELF.LAST) {
                                strA05 = C24750yX.A05(strA0k, iA02, iA01);
                            }
                        }
                    }
                    Name name = new Name(strA052, strA05, strA0k);
                    if (c31314EkZ != null || (strA0t = c31314EkZ.A0t(-147132913)) == null) {
                        throw AnonymousClass001.A0P("UserId should not be null after checking isSearchCacheUser");
                    }
                    String str = name.displayName;
                    String str2 = name.firstName;
                    String str3 = name.lastName;
                    Integer num = C0RG.A01;
                    boolean booleanValue = c31314EkZ.getBooleanValue(1565553213);
                    C24750yX.A0G(num, 0);
                    return AbstractC34256GFa.A00(null, enumC32503FMv2, c1csA01, strA0t, str, str2, str3, uri, Fn0.A00(num, 0L, booleanValue));
                }
                strA0k = null;
                strA05 = null;
                Name name2 = new Name(strA052, strA05, strA0k);
                if (c31314EkZ != null) {
                }
                throw AnonymousClass001.A0P("UserId should not be null after checking isSearchCacheUser");
            }
            uri = hsb.getUri();
            ht4A0J2 = C18N.A0J(c31314EkZ, C31312EkX.class, 339340927, 399363930);
            if (ht4A0J2 != null) {
                obj = (HS1) AbstractC165607oQ.A0H(ht4A0J2, C31685Eqm.class, 862874948, -810688903);
            }
            String strA0522 = null;
            if (obj != null) {
            }
            strA05 = null;
            Name name22 = new Name(strA0522, strA05, strA0k);
            if (c31314EkZ != null) {
            }
            throw AnonymousClass001.A0P("UserId should not be null after checking isSearchCacheUser");
        }
        ht4A0J = null;
        if (ht4A0J != null) {
            elk = (ELK) ht4A0J.A0h(ELK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -483544115);
            if (elk != null) {
            }
        }
        if (c31314EkZ != null) {
            uri = null;
            if (c31314EkZ != null) {
                ht4A0J2 = C18N.A0J(c31314EkZ, C31312EkX.class, 339340927, 399363930);
                if (ht4A0J2 != null) {
                }
            }
        }
        String strA05222 = null;
        if (obj != null) {
        }
        strA05 = null;
        Name name222 = new Name(strA05222, strA05, strA0k);
        if (c31314EkZ != null) {
        }
        throw AnonymousClass001.A0P("UserId should not be null after checking isSearchCacheUser");
    }

    public static final boolean A03(C31661EqO c31661EqO) {
        C31305EkQ c31305EkQA0w;
        return (c31661EqO == null || (c31305EkQA0w = c31661EqO.A0w()) == null || c31305EkQA0w.A0t(1930607596) == null || !c31661EqO.getBooleanValue(-914085697)) ? false : true;
    }
}
