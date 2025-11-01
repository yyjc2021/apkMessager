package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H4D implements InterfaceC36431HSl, Serializable, Cloneable {
    public Set appIds;
    public Map appVersions;
    public List endpoints;
    public static final C58942lE A02 = ECF.A0z("endpoints", (byte) 15, 1);
    public static final C58942lE A00 = ECF.A0z("appIds", (byte) 14, 2);
    public static final C58942lE A01 = ECF.A0z("appVersions", DalvikInternals.IOPRIO_CLASS_SHIFT, 3);

    public static H4D A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        ArrayList arrayListA1F = null;
        HashSet hashSet = null;
        HashMap mapA1I = null;
        loop0: while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H4D h4d = new H4D();
                h4d.endpoints = arrayListA1F;
                h4d.appIds = hashSet;
                h4d.appVersions = mapA1I;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return h4d;
            }
            short s = c58942lEA0h.A03;
            int iA09 = 0;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b == 13) {
                        int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                        mapA1I = ECK.A1I(iA06);
                        if (iA06 < 0) {
                            AbstractC30253EFc.A0E();
                            break;
                        }
                        for (int i = 0; i < iA06; i++) {
                            Long lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                            int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                            ArrayList arrayListA1F2 = ECK.A1F(iA07);
                            int iA092 = 0;
                            if (iA07 < 0) {
                                break loop0;
                            }
                            while (iA092 < iA07) {
                                abstractC30253EFc.A0o();
                                String strA0l = null;
                                String strA0l2 = null;
                                Boolean boolA09 = null;
                                Boolean boolA092 = null;
                                while (true) {
                                    C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                                    byte b2 = c58942lEA0h2.A00;
                                    if (b2 == 0) {
                                        break;
                                    }
                                    short s2 = c58942lEA0h2.A03;
                                    if (s2 != 3) {
                                        if (s2 != 4) {
                                            if (s2 != 5) {
                                                if (s2 == 6 && b2 == 2) {
                                                    boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                }
                                            } else if (b2 == 2) {
                                                boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b2);
                                            }
                                        } else if (b2 == 11) {
                                            strA0l2 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    } else if (b2 == 11) {
                                        strA0l = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b2);
                                    }
                                }
                                abstractC30253EFc.A0p();
                                C35786H2c c35786H2c = new C35786H2c();
                                c35786H2c.minValue = strA0l;
                                c35786H2c.maxValue = strA0l2;
                                c35786H2c.exclusiveMinValue = boolA09;
                                c35786H2c.exclusiveMaxValue = boolA092;
                                iA092 = ECK.A09(c35786H2c, arrayListA1F2, iA092);
                            }
                            mapA1I.put(lA0C, arrayListA1F2);
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 14) {
                    int i2 = abstractC30253EFc.A0k().A01;
                    hashSet = new HashSet(Math.max(0, i2 * 2));
                    if (i2 < 0) {
                        AbstractC30253EFc.A0F();
                        break;
                    }
                    while (iA09 < i2) {
                        AbstractC30253EFc.A0K(abstractC30253EFc, hashSet);
                        iA09++;
                    }
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 15) {
                int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                arrayListA1F = ECK.A1F(iA072);
                if (iA072 < 0) {
                    break;
                }
                while (iA09 < iA072) {
                    abstractC30253EFc.A0o();
                    String strA0l3 = null;
                    Long lA0C2 = null;
                    String strA0l4 = null;
                    Long lA0C3 = null;
                    String strA0l5 = null;
                    while (true) {
                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                        byte b3 = c58942lEA0h3.A00;
                        if (b3 == 0) {
                            break;
                        }
                        short s3 = c58942lEA0h3.A03;
                        if (s3 != 1) {
                            if (s3 != 2) {
                                if (s3 != 3) {
                                    if (s3 != 4) {
                                        if (s3 == 5 && b3 == 11) {
                                            strA0l3 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b3);
                                        }
                                    } else if (b3 == 11) {
                                        strA0l5 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b3);
                                    }
                                } else if (b3 == 10) {
                                    lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            } else if (b3 == 11) {
                                strA0l4 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b3);
                            }
                        } else if (b3 == 10) {
                            lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b3);
                        }
                    }
                    abstractC30253EFc.A0p();
                    C35792H2i c35792H2i = new C35792H2i();
                    c35792H2i.userId = lA0C2;
                    c35792H2i.deviceId = strA0l4;
                    c35792H2i.appId = lA0C3;
                    c35792H2i.appVersion = strA0l5;
                    c35792H2i.appBuildNumber = strA0l3;
                    iA09 = ECK.A09(c35792H2i, arrayListA1F, iA09);
                }
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        AbstractC30253EFc.A0D();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.endpoints != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.endpoints, (byte) 12);
            Iterator it = this.endpoints.iterator();
            while (it.hasNext()) {
                ((C35792H2i) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.appIds != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A11(new C8NL(this.appIds.size(), (byte) 10));
            Iterator it2 = this.appIds.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it2);
            }
        }
        if (this.appVersions != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0G(abstractC30253EFc, (byte) 10, (byte) 15, this.appVersions.size());
            Iterator itA12 = AnonymousClass001.A12(this.appVersions);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C18Q.A0T(abstractC30253EFc, (Number) entryA13.getKey());
                AbstractC30253EFc.A0Y(abstractC30253EFc, (List) entryA13.getValue(), (byte) 12);
                Iterator itA10 = AbstractC22353AkE.A10(entryA13.getValue());
                while (itA10.hasNext()) {
                    ((C35786H2c) itA10.next()).DM3(abstractC30253EFc);
                }
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4D) {
                    H4D h4d = (H4D) obj;
                    List list = this.endpoints;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = h4d.endpoints;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        Set set = this.appIds;
                        boolean zA1S2 = AnonymousClass001.A1S(set);
                        Set set2 = h4d.appIds;
                        if (GTE.A0H(set, set2, zA1S2, AnonymousClass001.A1S(set2))) {
                            Map map = this.appVersions;
                            boolean zA1S3 = AnonymousClass001.A1S(map);
                            Map map2 = h4d.appVersions;
                            if (!GTE.A0F(map, map2, zA1S3, AnonymousClass001.A1S(map2))) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A06(this.endpoints, this.appIds, this.appVersions);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
