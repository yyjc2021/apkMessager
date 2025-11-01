package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H4C implements InterfaceC36431HSl, Serializable, Cloneable {
    public H4D defaultFilterValues;
    public H2J sessionFilterTypes;
    public Map specificFilterValues;
    public static final C58942lE A01 = ECF.A0z("sessionFilterTypes", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0v("defaultFilterValues", (byte) 12);
    public static final C58942lE A02 = ECF.A0z("specificFilterValues", DalvikInternals.IOPRIO_CLASS_SHIFT, 3);

    public static H4C A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        H2J h2j = null;
        H4D h4dA00 = null;
        HashMap mapA1H = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H4C h4c = new H4C();
                h4c.sessionFilterTypes = h2j;
                h4c.defaultFilterValues = h4dA00;
                h4c.specificFilterValues = mapA1H;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return h4c;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b == 13) {
                        int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                        mapA1H = ECK.A1H(iA06 * 2);
                        if (iA06 < 0) {
                            AbstractC30253EFc.A0E();
                            throw C0RU.createAndThrow();
                        }
                        for (int i = 0; i < iA06; i++) {
                            int iA0f = abstractC30253EFc.A0f();
                            mapA1H.put(iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? iA0f != 4 ? null : EnumC32566FPq.RTI_CALLBACKS : EnumC32566FPq.PUSH : EnumC32566FPq.PYLON : EnumC32566FPq.DIRECT_MQTT : EnumC32566FPq.IRIS, H4D.A00(abstractC30253EFc));
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 12) {
                    h4dA00 = H4D.A00(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 12) {
                abstractC30253EFc.A0o();
                FPM fpm = null;
                FPM fpm2 = null;
                FPM fpm3 = null;
                while (true) {
                    C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                    byte b2 = c58942lEA0h2.A00;
                    if (b2 == 0) {
                        break;
                    }
                    short s2 = c58942lEA0h2.A03;
                    if (s2 != 1) {
                        if (s2 != 2) {
                            if (s2 == 3 && b2 == 8) {
                                int iA0f2 = abstractC30253EFc.A0f();
                                fpm3 = iA0f2 != 0 ? iA0f2 != 1 ? null : FPM.BLACKLIST : FPM.WHITELIST;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                            }
                        } else if (b2 == 8) {
                            int iA0f3 = abstractC30253EFc.A0f();
                            fpm2 = iA0f3 != 0 ? iA0f3 != 1 ? null : FPM.BLACKLIST : FPM.WHITELIST;
                        } else {
                            TIF.A00(abstractC30253EFc, b2);
                        }
                    } else if (b2 == 8) {
                        int iA0f4 = abstractC30253EFc.A0f();
                        fpm = iA0f4 != 0 ? iA0f4 != 1 ? null : FPM.BLACKLIST : FPM.WHITELIST;
                    } else {
                        TIF.A00(abstractC30253EFc, b2);
                    }
                }
                abstractC30253EFc.A0p();
                h2j = new H2J();
                h2j.endpointFilterSessionFilterType = fpm;
                h2j.appIdFilterSessionFilterType = fpm2;
                h2j.appVersionFilterSessionFilterType = fpm3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.sessionFilterTypes != null) {
            abstractC30253EFc.A0y(A01);
            this.sessionFilterTypes.DM3(abstractC30253EFc);
        }
        if (this.defaultFilterValues != null) {
            abstractC30253EFc.A0y(A00);
            this.defaultFilterValues.DM3(abstractC30253EFc);
        }
        if (this.specificFilterValues != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0G(abstractC30253EFc, (byte) 8, (byte) 12, this.specificFilterValues.size());
            Iterator itA12 = AnonymousClass001.A12(this.specificFilterValues);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                abstractC30253EFc.A0w(entryA13.getKey() == null ? 0 : ((EnumC32566FPq) entryA13.getKey()).value);
                ((H4D) entryA13.getValue()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4C) {
                    H4C h4c = (H4C) obj;
                    H2J h2j = this.sessionFilterTypes;
                    boolean zA1S = AnonymousClass001.A1S(h2j);
                    H2J h2j2 = h4c.sessionFilterTypes;
                    if (GTE.A05(h2j, h2j2, zA1S, AnonymousClass001.A1S(h2j2))) {
                        H4D h4d = this.defaultFilterValues;
                        boolean zA1S2 = AnonymousClass001.A1S(h4d);
                        H4D h4d2 = h4c.defaultFilterValues;
                        if (GTE.A05(h4d, h4d2, zA1S2, AnonymousClass001.A1S(h4d2))) {
                            Map map = this.specificFilterValues;
                            boolean zA1S3 = AnonymousClass001.A1S(map);
                            Map map2 = h4c.specificFilterValues;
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
        return ECK.A06(this.sessionFilterTypes, this.defaultFilterValues, this.specificFilterValues);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
