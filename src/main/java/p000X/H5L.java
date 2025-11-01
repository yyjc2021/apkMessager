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
public final class H5L implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbid;
    public Long irisSeqId;
    public List irisTags;
    public String messageId;
    public List metaTags;
    public C35823H3n nonPersistedData;
    public String offlineThreadingId;
    public Long originalSenderFbid;
    public List participants;
    public Integer randomNonce;
    public EnumC32550FPa ravenActionType;
    public Map requestContext;
    public Long seenTimestampMs;
    public C35827H3r threadKey;
    public Long tqSeqId;
    public static final C58942lE A0D = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A03 = ECF.A0z("messageId", (byte) 11, 2);
    public static final C58942lE A0A = ECF.A0z("ravenActionType", (byte) 8, 3);
    public static final C58942lE A00 = ECF.A0z("actorFbid", (byte) 10, 4);
    public static final C58942lE A07 = ECH.A0Y("originalSenderFbid", (byte) 10);
    public static final C58942lE A0C = ECH.A0Z("seenTimestampMs", (byte) 10);
    public static final C58942lE A06 = ECH.A0a("offlineThreadingId", (byte) 11);
    public static final C58942lE A01 = ECK.A0q();
    public static final C58942lE A05 = ECF.A0z("nonPersistedData", (byte) 12, 1001);
    public static final C58942lE A0B = ECK.A0r();
    public static final C58942lE A09 = ECK.A0s();
    public static final C58942lE A08 = ECF.A0z("participants", (byte) 15, 1014);
    public static final C58942lE A02 = ECK.A0o();
    public static final C58942lE A04 = ECK.A0p();
    public static final C58942lE A0E = ECK.A0m();

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b2, code lost:
    
        p000X.AbstractC30253EFc.A0D();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H5L A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        Long lA0C = null;
        C35827H3r c35827H3rA00 = null;
        String strA0l = null;
        EnumC32550FPa enumC32550FPa = null;
        Long lA0C2 = null;
        Long lA0C3 = null;
        Long lA0C4 = null;
        String strA0l2 = null;
        Long lA0C5 = null;
        C35823H3n c35823H3nA00 = null;
        HashMap map = null;
        Integer numA0B = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5L h5l = new H5L();
                h5l.threadKey = c35827H3rA00;
                h5l.messageId = strA0l;
                h5l.ravenActionType = enumC32550FPa;
                h5l.actorFbid = lA0C2;
                h5l.originalSenderFbid = lA0C3;
                h5l.seenTimestampMs = lA0C4;
                h5l.offlineThreadingId = strA0l2;
                h5l.irisSeqId = lA0C5;
                h5l.nonPersistedData = c35823H3nA00;
                h5l.requestContext = map;
                h5l.randomNonce = numA0B;
                h5l.participants = arrayList;
                h5l.irisTags = arrayList2;
                h5l.metaTags = arrayList3;
                h5l.tqSeqId = lA0C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                h5l.A01();
                return h5l;
            }
            short s = c58942lEA0h.A03;
            if (s != 1000) {
                if (s != 1001) {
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
                            if (b != 11) {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            } else {
                                strA0l = abstractC30253EFc.A0l();
                                break;
                            }
                        case 3:
                            if (b != 8) {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            } else {
                                int iA0f = abstractC30253EFc.A0f();
                                if (iA0f == 0) {
                                    enumC32550FPa = EnumC32550FPa.SEEN;
                                    break;
                                } else if (iA0f == 1) {
                                    enumC32550FPa = EnumC32550FPa.REPLAY;
                                    break;
                                } else if (iA0f == 2) {
                                    enumC32550FPa = EnumC32550FPa.SCREENSHOT;
                                    break;
                                } else {
                                    enumC32550FPa = null;
                                    break;
                                }
                            }
                        case 4:
                            if (b != 10) {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            } else {
                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            }
                        case 5:
                            if (b != 10) {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            } else {
                                lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            }
                        case 6:
                            if (b != 10) {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            } else {
                                lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            }
                        case 7:
                            if (b != 11) {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            } else {
                                strA0l2 = abstractC30253EFc.A0l();
                                break;
                            }
                        default:
                            int i = 0;
                            switch (s) {
                                case 1012:
                                    if (b != 13) {
                                        TIF.A00(abstractC30253EFc, b);
                                        break;
                                    } else {
                                        int i2 = abstractC30253EFc.A0j().A02;
                                        map = new HashMap(Math.max(0, i2 * 2));
                                        if (i2 >= 0) {
                                            while (i < i2) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, map);
                                                i++;
                                            }
                                            break;
                                        } else {
                                            AbstractC30253EFc.A0E();
                                            break;
                                        }
                                    }
                                case 1013:
                                    if (b != 8) {
                                        TIF.A00(abstractC30253EFc, b);
                                        break;
                                    } else {
                                        numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        break;
                                    }
                                case 1014:
                                    if (b != 15) {
                                        TIF.A00(abstractC30253EFc, b);
                                        break;
                                    } else {
                                        int i3 = abstractC30253EFc.A0i().A01;
                                        arrayList = new ArrayList(Math.max(0, i3));
                                        if (i3 >= 0) {
                                            while (i < i3) {
                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayList);
                                                i++;
                                            }
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                case 1015:
                                    if (b != 15) {
                                        TIF.A00(abstractC30253EFc, b);
                                        break;
                                    } else {
                                        int i4 = abstractC30253EFc.A0i().A01;
                                        arrayList2 = new ArrayList(Math.max(0, i4));
                                        if (i4 >= 0) {
                                            while (i < i4) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList2);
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
                                        int i5 = abstractC30253EFc.A0i().A01;
                                        arrayList3 = new ArrayList(Math.max(0, i5));
                                        if (i5 >= 0) {
                                            while (i < i5) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList3);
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
                                        lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    }
                                default:
                                    TIF.A00(abstractC30253EFc, b);
                                    break;
                            }
                    }
                } else if (b == 12) {
                    c35823H3nA00 = C35823H3n.A00(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 10) {
                lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        throw C0RU.createAndThrow();
    }

    private void A01() {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.messageId == null) {
            throw FEj.A02(this, "Required field 'messageId' was not present! Struct: ");
        }
        if (this.ravenActionType == null) {
            throw FEj.A02(this, "Required field 'ravenActionType' was not present! Struct: ");
        }
        if (this.actorFbid == null) {
            throw FEj.A02(this, "Required field 'actorFbid' was not present! Struct: ");
        }
        if (this.originalSenderFbid == null) {
            throw FEj.A02(this, "Required field 'originalSenderFbid' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A01();
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0D);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.ravenActionType != null) {
            abstractC30253EFc.A0y(A0A);
            EnumC32550FPa enumC32550FPa = this.ravenActionType;
            abstractC30253EFc.A0w(enumC32550FPa == null ? 0 : enumC32550FPa.value);
        }
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.originalSenderFbid != null) {
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.originalSenderFbid);
        }
        if (this.seenTimestampMs != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.seenTimestampMs);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.offlineThreadingId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.nonPersistedData != null) {
            abstractC30253EFc.A0y(A05);
            this.nonPersistedData.DM3(abstractC30253EFc);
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
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5L) {
                    H5L h5l = (H5L) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h5l.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h5l.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            EnumC32550FPa enumC32550FPa = this.ravenActionType;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC32550FPa);
                            EnumC32550FPa enumC32550FPa2 = h5l.ravenActionType;
                            if (GTE.A06(enumC32550FPa, enumC32550FPa2, zA1S3, AnonymousClass001.A1S(enumC32550FPa2))) {
                                Long l = this.actorFbid;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = h5l.actorFbid;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    Long l3 = this.originalSenderFbid;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = h5l.originalSenderFbid;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Long l5 = this.seenTimestampMs;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = h5l.seenTimestampMs;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            String str3 = this.offlineThreadingId;
                                            boolean zA1S7 = AnonymousClass001.A1S(str3);
                                            String str4 = h5l.offlineThreadingId;
                                            if (GTE.A0D(str3, str4, zA1S7, AnonymousClass001.A1S(str4))) {
                                                Long l7 = this.irisSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l7);
                                                Long l8 = h5l.irisSeqId;
                                                if (GTE.A0B(l7, l8, zA1S8, AnonymousClass001.A1S(l8))) {
                                                    C35823H3n c35823H3n = this.nonPersistedData;
                                                    boolean zA1S9 = AnonymousClass001.A1S(c35823H3n);
                                                    C35823H3n c35823H3n2 = h5l.nonPersistedData;
                                                    if (GTE.A05(c35823H3n, c35823H3n2, zA1S9, AnonymousClass001.A1S(c35823H3n2))) {
                                                        Map map = this.requestContext;
                                                        boolean zA1S10 = AnonymousClass001.A1S(map);
                                                        Map map2 = h5l.requestContext;
                                                        if (GTE.A0G(map, map2, zA1S10, AnonymousClass001.A1S(map2))) {
                                                            Integer num = this.randomNonce;
                                                            boolean zA1S11 = AnonymousClass001.A1S(num);
                                                            Integer num2 = h5l.randomNonce;
                                                            if (GTE.A0A(num, num2, zA1S11, AnonymousClass001.A1S(num2))) {
                                                                List list = this.participants;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list);
                                                                List list2 = h5l.participants;
                                                                if (GTE.A0E(list, list2, zA1S12, AnonymousClass001.A1S(list2))) {
                                                                    List list3 = this.irisTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list3);
                                                                    List list4 = h5l.irisTags;
                                                                    if (GTE.A0E(list3, list4, zA1S13, AnonymousClass001.A1S(list4))) {
                                                                        List list5 = this.metaTags;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list5);
                                                                        List list6 = h5l.metaTags;
                                                                        if (GTE.A0E(list5, list6, zA1S14, AnonymousClass001.A1S(list6))) {
                                                                            Long l9 = this.tqSeqId;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(l9);
                                                                            Long l10 = h5l.tqSeqId;
                                                                            if (!GTE.A0B(l9, l10, zA1S15, AnonymousClass001.A1S(l10))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.messageId, this.ravenActionType, this.actorFbid, this.originalSenderFbid, this.seenTimestampMs, this.offlineThreadingId, this.irisSeqId, this.nonPersistedData, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags, this.tqSeqId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
