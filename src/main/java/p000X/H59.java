package p000X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H59 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actionTimestampMs;
    public Long actorFbId;
    public Long irisSeqId;
    public List irisTags;
    public Boolean isIgnorableMontage;
    public C35828H3s lastSeenItemIdBlob;
    public C35828H3s lastShhSeenItemIdBlob;
    public List metaTags;
    public C35823H3n nonPersistedData;
    public String offlineThreadingId;
    public Integer randomNonce;
    public Map requestContext;
    public C35827H3r threadKey;
    public Long tqSeqId;
    public Long watermarkTimestampMs;
    public static final C58942lE A0C = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A01 = ECF.A0z("actorFbId", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A0w("actionTimestampMs", (byte) 10);
    public static final C58942lE A0E = ECH.A0X("watermarkTimestampMs", (byte) 10);
    public static final C58942lE A05 = ECH.A0Y("lastSeenItemIdBlob", (byte) 12);
    public static final C58942lE A09 = ECF.A0z("offlineThreadingId", (byte) 11, 6);
    public static final C58942lE A06 = ECF.A0z("lastShhSeenItemIdBlob", (byte) 12, 8);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A0D = ECK.A0m();
    public static final C58942lE A04 = ECF.A0z("isIgnorableMontage", (byte) 2, 1002);
    public static final C58942lE A0B = ECK.A0r();
    public static final C58942lE A0A = ECK.A0s();
    public static final C58942lE A03 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A07 = ECK.A0p();
    public static final C58942lE A08 = ECF.A0z("nonPersistedData", (byte) 12, 1018);

    public static H59 A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        C35823H3n c35823H3nA00 = null;
        C35827H3r c35827H3rA00 = null;
        Long lA0C = null;
        Long lA0C2 = null;
        Long lA0C3 = null;
        C35828H3s c35828H3sA00 = null;
        String strA0l = null;
        C35828H3s c35828H3sA002 = null;
        Long lA0C4 = null;
        Long lA0C5 = null;
        Boolean boolA09 = null;
        HashMap mapA1I = null;
        Integer numA0B = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H59 h59 = new H59();
                h59.threadKey = c35827H3rA00;
                h59.actorFbId = lA0C;
                h59.actionTimestampMs = lA0C2;
                h59.watermarkTimestampMs = lA0C3;
                h59.lastSeenItemIdBlob = c35828H3sA00;
                h59.offlineThreadingId = strA0l;
                h59.lastShhSeenItemIdBlob = c35828H3sA002;
                h59.irisSeqId = lA0C4;
                h59.tqSeqId = lA0C5;
                h59.isIgnorableMontage = boolA09;
                h59.requestContext = mapA1I;
                h59.randomNonce = numA0B;
                h59.irisTags = arrayList;
                h59.metaTags = arrayList2;
                h59.nonPersistedData = c35823H3nA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return h59;
            }
            short s = c58942lEA0h.A03;
            if (s != 8) {
                if (s != 1000) {
                    if (s != 1002) {
                        int i = 0;
                        if (s != 1012) {
                            if (s != 1013) {
                                switch (s) {
                                    case 1:
                                        if (b != 12) {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        } else {
                                            c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                                            break;
                                        }
                                    case 2:
                                        if (b != 10) {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        } else {
                                            lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        }
                                    case 3:
                                        if (b != 10) {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        } else {
                                            lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        }
                                    case 4:
                                        if (b != 10) {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        } else {
                                            lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        }
                                    case 5:
                                        if (b != 12) {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        } else {
                                            c35828H3sA00 = C35828H3s.A00(abstractC30253EFc);
                                            break;
                                        }
                                    case 6:
                                        if (b != 11) {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        } else {
                                            strA0l = abstractC30253EFc.A0l();
                                            break;
                                        }
                                    default:
                                        switch (s) {
                                            case 1015:
                                                if (b != 15) {
                                                    TIF.A00(abstractC30253EFc, b);
                                                    break;
                                                } else {
                                                    int i2 = abstractC30253EFc.A0i().A01;
                                                    arrayList = new ArrayList(Math.max(0, i2));
                                                    if (i2 >= 0) {
                                                        while (i < i2) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList);
                                                            i++;
                                                        }
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            case 1016:
                                                if (b != 15) {
                                                    TIF.A00(abstractC30253EFc, b);
                                                    break;
                                                } else {
                                                    int i3 = abstractC30253EFc.A0i().A01;
                                                    arrayList2 = new ArrayList(Math.max(0, i3));
                                                    if (i3 >= 0) {
                                                        while (i < i3) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList2);
                                                            i++;
                                                        }
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            case 1017:
                                                if (b != 10) {
                                                    TIF.A00(abstractC30253EFc, b);
                                                    break;
                                                } else {
                                                    lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                }
                                            case 1018:
                                                if (b != 12) {
                                                    TIF.A00(abstractC30253EFc, b);
                                                    break;
                                                } else {
                                                    c35823H3nA00 = C35823H3n.A00(abstractC30253EFc);
                                                    break;
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                        }
                                }
                            } else if (b == 8) {
                                numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 13) {
                            int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                            mapA1I = ECK.A1I(iA06);
                            if (iA06 < 0) {
                                AbstractC30253EFc.A0E();
                            } else {
                                while (i < iA06) {
                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I);
                                    i++;
                                }
                            }
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 2) {
                        boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 10) {
                    lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 12) {
                c35828H3sA002 = C35828H3s.A00(abstractC30253EFc);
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
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0C);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.actionTimestampMs != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actionTimestampMs);
        }
        if (this.watermarkTimestampMs != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.watermarkTimestampMs);
        }
        if (this.lastSeenItemIdBlob != null) {
            abstractC30253EFc.A0y(A05);
            this.lastSeenItemIdBlob.DM3(abstractC30253EFc);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.offlineThreadingId);
        }
        if (this.lastShhSeenItemIdBlob != null) {
            abstractC30253EFc.A0y(A06);
            this.lastShhSeenItemIdBlob.DM3(abstractC30253EFc);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.isIgnorableMontage != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isIgnorableMontage);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it2 = this.metaTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        if (this.nonPersistedData != null) {
            abstractC30253EFc.A0y(A08);
            this.nonPersistedData.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H59) {
                    H59 h59 = (H59) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h59.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.actorFbId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h59.actorFbId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.actionTimestampMs;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = h59.actionTimestampMs;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Long l5 = this.watermarkTimestampMs;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = h59.watermarkTimestampMs;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    C35828H3s c35828H3s = this.lastSeenItemIdBlob;
                                    boolean zA1S5 = AnonymousClass001.A1S(c35828H3s);
                                    C35828H3s c35828H3s2 = h59.lastSeenItemIdBlob;
                                    if (GTE.A05(c35828H3s, c35828H3s2, zA1S5, AnonymousClass001.A1S(c35828H3s2))) {
                                        String str = this.offlineThreadingId;
                                        boolean zA1S6 = AnonymousClass001.A1S(str);
                                        String str2 = h59.offlineThreadingId;
                                        if (GTE.A0D(str, str2, zA1S6, AnonymousClass001.A1S(str2))) {
                                            C35828H3s c35828H3s3 = this.lastShhSeenItemIdBlob;
                                            boolean zA1S7 = AnonymousClass001.A1S(c35828H3s3);
                                            C35828H3s c35828H3s4 = h59.lastShhSeenItemIdBlob;
                                            if (GTE.A05(c35828H3s3, c35828H3s4, zA1S7, AnonymousClass001.A1S(c35828H3s4))) {
                                                Long l7 = this.irisSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l7);
                                                Long l8 = h59.irisSeqId;
                                                if (GTE.A0B(l7, l8, zA1S8, AnonymousClass001.A1S(l8))) {
                                                    Long l9 = this.tqSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l9);
                                                    Long l10 = h59.tqSeqId;
                                                    if (GTE.A0B(l9, l10, zA1S9, AnonymousClass001.A1S(l10))) {
                                                        Boolean bool = this.isIgnorableMontage;
                                                        boolean zA1S10 = AnonymousClass001.A1S(bool);
                                                        Boolean bool2 = h59.isIgnorableMontage;
                                                        if (GTE.A07(bool, bool2, zA1S10, AnonymousClass001.A1S(bool2))) {
                                                            Map map = this.requestContext;
                                                            boolean zA1S11 = AnonymousClass001.A1S(map);
                                                            Map map2 = h59.requestContext;
                                                            if (GTE.A0G(map, map2, zA1S11, AnonymousClass001.A1S(map2))) {
                                                                Integer num = this.randomNonce;
                                                                boolean zA1S12 = AnonymousClass001.A1S(num);
                                                                Integer num2 = h59.randomNonce;
                                                                if (GTE.A0A(num, num2, zA1S12, AnonymousClass001.A1S(num2))) {
                                                                    List list = this.irisTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list);
                                                                    List list2 = h59.irisTags;
                                                                    if (GTE.A0E(list, list2, zA1S13, AnonymousClass001.A1S(list2))) {
                                                                        List list3 = this.metaTags;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list3);
                                                                        List list4 = h59.metaTags;
                                                                        if (GTE.A0E(list3, list4, zA1S14, AnonymousClass001.A1S(list4))) {
                                                                            C35823H3n c35823H3n = this.nonPersistedData;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(c35823H3n);
                                                                            C35823H3n c35823H3n2 = h59.nonPersistedData;
                                                                            if (!GTE.A05(c35823H3n, c35823H3n2, zA1S15, AnonymousClass001.A1S(c35823H3n2))) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.actorFbId, this.actionTimestampMs, this.watermarkTimestampMs, this.lastSeenItemIdBlob, this.offlineThreadingId, this.lastShhSeenItemIdBlob, this.irisSeqId, this.tqSeqId, this.isIgnorableMontage, this.requestContext, this.randomNonce, this.irisTags, this.metaTags, this.nonPersistedData});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
