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
public final class H50 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String callState;
    public C35855H4t initiator;
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public List participants;
    public Integer randomNonce;
    public Map requestContext;
    public String serverInfoData;
    public Long tqSeqId;
    public Boolean willExpandToNewThread;
    public static final C58942lE A04 = ECF.A0z("messageMetadata", (byte) 12, 1);
    public static final C58942lE A00 = ECF.A0z("callState", (byte) 11, 2);
    public static final C58942lE A09 = ECK.A0w("serverInfoData", (byte) 11);
    public static final C58942lE A01 = ECH.A0X("initiator", (byte) 12);
    public static final C58942lE A0B = ECH.A0Y("willExpandToNewThread", (byte) 2);
    public static final C58942lE A02 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A0A = ECK.A0m();
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A07 = ECK.A0n();
    public static final C58942lE A06 = ECF.A0z("participants", (byte) 15, 1014);
    public static final C58942lE A03 = ECK.A0o();
    public static final C58942lE A05 = ECK.A0p();

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a9, code lost:
    
        p000X.AbstractC30253EFc.A0D();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H50 A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        H5E h5eA00 = null;
        String strA0l = null;
        String strA0l2 = null;
        C35855H4t c35855H4tA00 = null;
        Boolean boolA09 = null;
        Long lA0C = null;
        Long lA0C2 = null;
        HashMap mapA1I = null;
        Integer numA0B = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H50 h50 = new H50();
                h50.messageMetadata = h5eA00;
                h50.callState = strA0l;
                h50.serverInfoData = strA0l2;
                h50.initiator = c35855H4tA00;
                h50.willExpandToNewThread = boolA09;
                h50.irisSeqId = lA0C;
                h50.tqSeqId = lA0C2;
                h50.requestContext = mapA1I;
                h50.randomNonce = numA0B;
                h50.participants = arrayList;
                h50.irisTags = arrayList2;
                h50.metaTags = arrayList3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (h5eA00 != null) {
                    return h50;
                }
                throw FEj.A01(h50, "Required field 'messageMetadata' was not present! Struct: ");
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 5) {
                                if (s != 1000) {
                                    int i = 0;
                                    switch (s) {
                                        case 1012:
                                            if (b != 13) {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            } else {
                                                int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                mapA1I = ECK.A1I(iA06);
                                                if (iA06 >= 0) {
                                                    while (i < iA06) {
                                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I);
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
                                                int i2 = abstractC30253EFc.A0i().A01;
                                                arrayList = new ArrayList(Math.max(0, i2));
                                                if (i2 >= 0) {
                                                    while (i < i2) {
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
                                        case 1016:
                                            if (b != 15) {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            } else {
                                                int i4 = abstractC30253EFc.A0i().A01;
                                                arrayList3 = new ArrayList(Math.max(0, i4));
                                                if (i4 >= 0) {
                                                    while (i < i4) {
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
                                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            }
                                        default:
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                    }
                                } else if (b == 10) {
                                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            } else if (b == 2) {
                                boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 12) {
                            c35855H4tA00 = C35855H4t.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 11) {
                        strA0l2 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 11) {
                    strA0l = abstractC30253EFc.A0l();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 12) {
                h5eA00 = H5E.A00(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.messageMetadata == null) {
            throw FEj.A01(this, "Required field 'messageMetadata' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A04);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.callState != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.callState);
        }
        if (this.serverInfoData != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.serverInfoData);
        }
        if (this.initiator != null) {
            abstractC30253EFc.A0y(A01);
            this.initiator.DM3(abstractC30253EFc);
        }
        if (this.willExpandToNewThread != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.willExpandToNewThread);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H50) {
                    H50 h50 = (H50) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = h50.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        String str = this.callState;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h50.callState;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.serverInfoData;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h50.serverInfoData;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                C35855H4t c35855H4t = this.initiator;
                                boolean zA1S4 = AnonymousClass001.A1S(c35855H4t);
                                C35855H4t c35855H4t2 = h50.initiator;
                                if (GTE.A05(c35855H4t, c35855H4t2, zA1S4, AnonymousClass001.A1S(c35855H4t2))) {
                                    Boolean bool = this.willExpandToNewThread;
                                    boolean zA1S5 = AnonymousClass001.A1S(bool);
                                    Boolean bool2 = h50.willExpandToNewThread;
                                    if (GTE.A07(bool, bool2, zA1S5, AnonymousClass001.A1S(bool2))) {
                                        Long l = this.irisSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l);
                                        Long l2 = h50.irisSeqId;
                                        if (GTE.A0B(l, l2, zA1S6, AnonymousClass001.A1S(l2))) {
                                            Long l3 = this.tqSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l3);
                                            Long l4 = h50.tqSeqId;
                                            if (GTE.A0B(l3, l4, zA1S7, AnonymousClass001.A1S(l4))) {
                                                Map map = this.requestContext;
                                                boolean zA1S8 = AnonymousClass001.A1S(map);
                                                Map map2 = h50.requestContext;
                                                if (GTE.A0G(map, map2, zA1S8, AnonymousClass001.A1S(map2))) {
                                                    Integer num = this.randomNonce;
                                                    boolean zA1S9 = AnonymousClass001.A1S(num);
                                                    Integer num2 = h50.randomNonce;
                                                    if (GTE.A0A(num, num2, zA1S9, AnonymousClass001.A1S(num2))) {
                                                        List list = this.participants;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list);
                                                        List list2 = h50.participants;
                                                        if (GTE.A0E(list, list2, zA1S10, AnonymousClass001.A1S(list2))) {
                                                            List list3 = this.irisTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list3);
                                                            List list4 = h50.irisTags;
                                                            if (GTE.A0E(list3, list4, zA1S11, AnonymousClass001.A1S(list4))) {
                                                                List list5 = this.metaTags;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list5);
                                                                List list6 = h50.metaTags;
                                                                if (!GTE.A0E(list5, list6, zA1S12, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.callState, this.serverInfoData, this.initiator, this.willExpandToNewThread, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
