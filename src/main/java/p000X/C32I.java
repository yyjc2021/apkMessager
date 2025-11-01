package p000X;

import androidx.fragment.app.Fragment;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.32I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C32I extends C32J {
    public static final char[] A0O;
    public int A00;
    public int A01;
    public InterfaceC17960lN A02;
    public EnumC55652eE A03;
    public EnumC55662eF A04;
    public C32H A05;
    public Class A06;
    public Integer A07;
    public Long A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public Map A0J;
    public Map A0K;
    public Map A0L;
    public boolean A0M;
    public volatile C3GL A0N;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        C24750yX.A0C(charArray);
        A0O = charArray;
    }

    public static final void A00(Fragment fragment, C32I c32i) {
        Map map;
        int iHashCode;
        Map map2 = c32i.A0J;
        C24750yX.A0F(map2);
        if (!C18P.A1X(fragment, map2)) {
            Fragment fragment2 = fragment.mParentFragment;
            C32H c32h = new C32H(fragment, c32i, fragment2 != null ? C18O.A0Y(fragment2) : null);
            C3GL c3gl = c32i.A0N;
            if (c3gl != null) {
                C1PD c1pd = c3gl.A00;
                String str = c32h.A0B;
                ImmutableList immutableList = C1PD.A0C;
                Map map3 = c1pd.A0A;
                synchronized (map3) {
                    map3.put(str, new WeakReference(fragment));
                }
            }
            if (fragment2 == null) {
                map = c32i.A0K;
                C24750yX.A0F(map);
                iHashCode = fragment.hashCode();
            } else {
                if (!C18P.A1X(fragment2, map2)) {
                    c32i.A02(fragment2);
                    return;
                }
                C32H c32h2 = (C32H) C18P.A0f(fragment2, map2);
                if (c32h2 != null) {
                    map = c32h2.A0J;
                    iHashCode = c32h.A0F;
                }
                map2.put(C18O.A0Y(fragment), c32h);
            }
            C18N.A1M(c32h, map, iHashCode);
            map2.put(C18O.A0Y(fragment), c32h);
        }
        if (fragment.getHost() == null || fragment.getChildFragmentManager().A0U.A0B() == null) {
            return;
        }
        Iterator itA00 = C07L.A00(fragment.getChildFragmentManager());
        while (itA00.hasNext()) {
            Fragment fragment3 = (Fragment) itA00.next();
            if (fragment3 != null) {
                c32i.A02(fragment3);
            }
        }
    }

    public static final void A01(C32H c32h, C32I c32i) {
        Iterator itA12 = AnonymousClass001.A12(c32h.A0J);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            int iA01 = AnonymousClass001.A01(entryA13.getKey());
            C32H c32h2 = (C32H) entryA13.getValue();
            Map map = c32i.A0J;
            C24750yX.A0F(map);
            map.remove(Integer.valueOf(iA01));
            A01(c32h2, c32i);
            C32H c32h3 = c32i.A05;
            if (c32h3 != null && c32h3.A0F == iA01) {
                c32i.A05 = null;
            }
        }
    }

    public final void A02(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        A00(fragment, this);
    }

    public final void A03(Fragment fragment) {
        Map map;
        C32H c32h = this.A05;
        if (c32h == null) {
            A00(fragment, this);
            map = this.A0J;
            C24750yX.A0F(map);
        } else {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            while (c32h.A0H != null) {
                Integer num = c32h.A0H;
                hashSetA0x.add(num);
                Map map2 = this.A0J;
                C24750yX.A0F(map2);
                c32h = (C32H) map2.get(num);
                if (c32h == null) {
                    break;
                }
            }
            if (C18O.A1Z(hashSetA0x, fragment.hashCode())) {
                return;
            }
            map = this.A0J;
            C24750yX.A0F(map);
            if (!C18P.A1X(fragment, map)) {
                A00(fragment, this);
            }
        }
        this.A05 = (C32H) C18P.A0f(fragment, map);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C32I c32i = (C32I) obj;
                if (this.A00 == c32i.A00 && this.A01 == c32i.A01 && this.A0M == c32i.A0M) {
                    String str = this.A0D;
                    String str2 = c32i.A0D;
                    if (str != null) {
                        if (str.equals(str2)) {
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    if (C24750yX.areEqual(this.A06, c32i.A06) && C24750yX.areEqual(this.A0G, c32i.A0G) && C24750yX.areEqual(this.A0H, c32i.A0H)) {
                        String str3 = this.A0C;
                        String str4 = c32i.A0C;
                        if (str3 != null) {
                            if (!str3.equals(str4)) {
                                return false;
                            }
                        } else if (str4 != null) {
                            return false;
                        }
                        String str5 = this.A0B;
                        String str6 = c32i.A0B;
                        if (str5 != null) {
                            if (!str5.equals(str6)) {
                                return false;
                            }
                        } else if (str6 != null) {
                            return false;
                        }
                        String str7 = this.A0I;
                        String str8 = c32i.A0I;
                        if (str7 != null) {
                            if (!str7.equals(str8)) {
                                return false;
                            }
                        } else if (str8 != null) {
                            return false;
                        }
                        String str9 = this.A0A;
                        String str10 = c32i.A0A;
                        if (str9 != null) {
                            if (!str9.equals(str10)) {
                                return false;
                            }
                        } else if (str10 != null) {
                            return false;
                        }
                        Integer num = this.A07;
                        Integer num2 = c32i.A07;
                        if (num != null) {
                            if (!num.equals(num2)) {
                                return false;
                            }
                        } else if (num2 != null) {
                            return false;
                        }
                        String str11 = this.A09;
                        String str12 = c32i.A09;
                        if (str11 != null) {
                            if (!str11.equals(str12)) {
                                return false;
                            }
                        } else if (str12 != null) {
                            return false;
                        }
                        EnumC55652eE enumC55652eE = this.A03;
                        EnumC55652eE enumC55652eE2 = c32i.A03;
                        if (enumC55652eE != null) {
                            if (enumC55652eE != enumC55652eE2) {
                                return false;
                            }
                        } else if (enumC55652eE2 != null) {
                            return false;
                        }
                        EnumC55662eF enumC55662eF = this.A04;
                        EnumC55662eF enumC55662eF2 = c32i.A04;
                        if (enumC55662eF != null) {
                            if (enumC55662eF != enumC55662eF2) {
                                return false;
                            }
                        } else if (enumC55662eF2 != null) {
                            return false;
                        }
                        Long l = this.A08;
                        Long l2 = c32i.A08;
                        if (l != null) {
                            if (!l.equals(l2)) {
                                return false;
                            }
                        } else if (l2 != null) {
                            return false;
                        }
                        String str13 = this.A0F;
                        String str14 = c32i.A0F;
                        if (str13 != null) {
                            if (!str13.equals(str14)) {
                                return false;
                            }
                        } else if (str14 != null) {
                            return false;
                        }
                        String str15 = this.A0E;
                        String str16 = c32i.A0E;
                        if (str15 != null) {
                            if (!str15.equals(str16)) {
                                return false;
                            }
                        } else if (str16 != null) {
                            return false;
                        }
                        Map map = this.A0K;
                        Map map2 = c32i.A0K;
                        if (map != null) {
                            if (!map.equals(map2)) {
                                return false;
                            }
                        } else if (map2 != null) {
                            return false;
                        }
                        Map map3 = this.A0J;
                        Map map4 = c32i.A0J;
                        if (map3 != null) {
                            if (!map3.equals(map4)) {
                                return false;
                            }
                        } else if (map4 != null) {
                            return false;
                        }
                        C32H c32h = this.A05;
                        C32H c32h2 = c32i.A05;
                        if (c32h != null) {
                            return c32h.equals(c32h2);
                        }
                        if (c32h2 == null) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((((((((((((((((((((((((((((AnonymousClass001.A04(this.A0H, (AnonymousClass001.A04(this.A0G, AnonymousClass002.A03(this.A06, ((this.A00 * 31) + C18P.A06(this.A0D)) * 31)) + this.A01) * 31) + C18P.A06(this.A0C)) * 31) + (this.A0M ? 1 : 0)) * 31) + C18P.A06(this.A0B)) * 31) + C18P.A06(this.A0I)) * 31) + C18P.A06(this.A0A)) * 31) + AnonymousClass001.A03(this.A07)) * 31) + C18P.A06(this.A09)) * 31) + AnonymousClass001.A03(this.A03)) * 31) + AnonymousClass001.A03(this.A04)) * 31) + AnonymousClass001.A03(this.A08)) * 31) + C18P.A06(this.A0F)) * 31) + C18P.A06(this.A0E)) * 31) + AnonymousClass001.A03(this.A0K)) * 31) + AnonymousClass001.A03(this.A0J)) * 31) + AnonymousClass001.A03(this.A0L)) * 31;
        C32H c32h = this.A05;
        return iA04 + (c32h != null ? c32h.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n      ActivitySession{mActivityInstanceId=");
        sbA0k.append(this.A00);
        sbA0k.append(",\n      moduleName='");
        sbA0k.append(this.A0D);
        sbA0k.append("',\n      activityClass=");
        sbA0k.append(this.A06);
        sbA0k.append(", sessionId='");
        sbA0k.append(this.A0G);
        sbA0k.append("',\n      subsessionId=");
        sbA0k.append(this.A01);
        sbA0k.append(",\n      subsessionTimestamp='");
        sbA0k.append(this.A0H);
        sbA0k.append("',\n      keyURI='");
        sbA0k.append(this.A0C);
        sbA0k.append("',\n      isFragmentActivity=");
        sbA0k.append(this.A0M);
        sbA0k.append(",\n      currentSurfaceLinkId='");
        sbA0k.append(this.A0B);
        sbA0k.append("',\n      surfaceName='");
        sbA0k.append(this.A0I);
        sbA0k.append("',\n      bookmarkTypeName='");
        sbA0k.append(this.A0A);
        sbA0k.append("',\n      badgeCount=");
        sbA0k.append(this.A07);
        sbA0k.append(",\n      promoSource='");
        sbA0k.append(this.A03);
        sbA0k.append("',\n      promoType='");
        sbA0k.append(this.A04);
        sbA0k.append("',\n      promoId=");
        sbA0k.append(this.A08);
        sbA0k.append(",\n      badgeType='");
        sbA0k.append(this.A09);
        sbA0k.append("',\n      ,originalNavigationTapPoint='");
        sbA0k.append(this.A0F);
        sbA0k.append("',\n      ,navigationTapPoint='");
        sbA0k.append(this.A0E);
        sbA0k.append("',\n      ,extras=");
        sbA0k.append(this.A0L);
        sbA0k.append(",\n      fragments=");
        sbA0k.append(this.A0K);
        sbA0k.append(",\n      allFragments=");
        sbA0k.append(this.A0J);
        sbA0k.append(",\n      currentFragment=");
        sbA0k.append(this.A05);
        return AbstractC18280lx.A0m(AnonymousClass001.A0e("}\n      ", sbA0k));
    }
}
