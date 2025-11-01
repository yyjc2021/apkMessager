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
public final class H5K implements InterfaceC36431HSl, Serializable, Cloneable {
    public EnumC32544FOu action;
    public Long inviterFbId;
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public List participants;
    public Integer randomNonce;
    public Long recipientFbId;
    public Map requestContext;
    public FP6 requestSource;
    public Long requestTimestamp;
    public Long tqSeqId;
    public static final C58942lE A04 = ECK.A0t();
    public static final C58942lE A00 = ECF.A0z("action", (byte) 8, 2);
    public static final C58942lE A08 = ECF.A0z("recipientFbId", (byte) 10, 3);
    public static final C58942lE A01 = ECH.A0X("inviterFbId", (byte) 10);
    public static final C58942lE A0A = ECH.A0Y("requestSource", (byte) 8);
    public static final C58942lE A0B = ECH.A0Z("requestTimestamp", (byte) 10);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A0C = ECK.A0m();
    public static final C58942lE A09 = ECK.A0r();
    public static final C58942lE A07 = ECK.A0s();
    public static final C58942lE A06 = ECF.A0z("participants", (byte) 15, 1014);
    public static final C58942lE A03 = ECK.A0o();
    public static final C58942lE A05 = ECK.A0p();

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a4, code lost:
    
        p000X.AbstractC30253EFc.A0D();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H5K A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        ArrayList arrayList = null;
        H5E h5eA00 = null;
        EnumC32544FOu enumC32544FOu = null;
        Long lA0C = null;
        Long lA0C2 = null;
        FP6 fp6 = null;
        Long lA0C3 = null;
        Long lA0C4 = null;
        Long lA0C5 = null;
        HashMap map = null;
        Integer numA0B = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5K h5k = new H5K();
                h5k.messageMetadata = h5eA00;
                h5k.action = enumC32544FOu;
                h5k.recipientFbId = lA0C;
                h5k.inviterFbId = lA0C2;
                h5k.requestSource = fp6;
                h5k.requestTimestamp = lA0C3;
                h5k.irisSeqId = lA0C4;
                h5k.tqSeqId = lA0C5;
                h5k.requestContext = map;
                h5k.randomNonce = numA0B;
                h5k.participants = arrayList2;
                h5k.irisTags = arrayList3;
                h5k.metaTags = arrayList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                h5k.A01();
                return h5k;
            }
            short s = c58942lEA0h.A03;
            if (s != 1000) {
                switch (s) {
                    case 1:
                        if (b != 12) {
                            TIF.A00(abstractC30253EFc, b);
                            break;
                        } else {
                            h5eA00 = H5E.A00(abstractC30253EFc);
                            break;
                        }
                    case 2:
                        if (b != 8) {
                            TIF.A00(abstractC30253EFc, b);
                            break;
                        } else {
                            int iA0f = abstractC30253EFc.A0f();
                            if (iA0f == 0) {
                                enumC32544FOu = EnumC32544FOu.REQUESTED;
                                break;
                            } else if (iA0f == 1) {
                                enumC32544FOu = EnumC32544FOu.REMOVED;
                                break;
                            } else {
                                enumC32544FOu = null;
                                break;
                            }
                        }
                    case 3:
                        if (b != 10) {
                            TIF.A00(abstractC30253EFc, b);
                            break;
                        } else {
                            lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                            break;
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
                        if (b != 8) {
                            TIF.A00(abstractC30253EFc, b);
                            break;
                        } else {
                            int iA0f2 = abstractC30253EFc.A0f();
                            if (iA0f2 == 0) {
                                fp6 = FP6.ADD;
                                break;
                            } else if (iA0f2 == 1) {
                                fp6 = FP6.JOIN_THROUGH_LINK;
                                break;
                            } else {
                                fp6 = null;
                                break;
                            }
                        }
                    case 6:
                        if (b != 10) {
                            TIF.A00(abstractC30253EFc, b);
                            break;
                        } else {
                            lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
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
                                    arrayList2 = new ArrayList(Math.max(0, i3));
                                    if (i3 >= 0) {
                                        while (i < i3) {
                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayList2);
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
                            case 1016:
                                if (b != 15) {
                                    TIF.A00(abstractC30253EFc, b);
                                    break;
                                } else {
                                    int i5 = abstractC30253EFc.A0i().A01;
                                    arrayList = new ArrayList(Math.max(0, i5));
                                    if (i5 >= 0) {
                                        while (i < i5) {
                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList);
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
                            default:
                                TIF.A00(abstractC30253EFc, b);
                                break;
                        }
                }
            } else if (b == 10) {
                lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        throw C0RU.createAndThrow();
    }

    private void A01() {
        if (this.messageMetadata == null) {
            throw FEj.A02(this, "Required field 'messageMetadata' was not present! Struct: ");
        }
        if (this.action == null) {
            throw FEj.A02(this, "Required field 'action' was not present! Struct: ");
        }
        if (this.recipientFbId == null) {
            throw FEj.A02(this, "Required field 'recipientFbId' was not present! Struct: ");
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
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A04);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.action != null) {
            abstractC30253EFc.A0y(A00);
            EnumC32544FOu enumC32544FOu = this.action;
            abstractC30253EFc.A0w(enumC32544FOu == null ? 0 : enumC32544FOu.value);
        }
        if (this.recipientFbId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.recipientFbId);
        }
        if (this.inviterFbId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.inviterFbId);
        }
        if (this.requestSource != null) {
            abstractC30253EFc.A0y(A0A);
            FP6 fp6 = this.requestSource;
            abstractC30253EFc.A0w(fp6 != null ? fp6.value : 0);
        }
        if (this.requestTimestamp != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.requestTimestamp);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A09);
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
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5K) {
                    H5K h5k = (H5K) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = h5k.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        EnumC32544FOu enumC32544FOu = this.action;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC32544FOu);
                        EnumC32544FOu enumC32544FOu2 = h5k.action;
                        if (GTE.A06(enumC32544FOu, enumC32544FOu2, zA1S2, AnonymousClass001.A1S(enumC32544FOu2))) {
                            Long l = this.recipientFbId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h5k.recipientFbId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.inviterFbId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h5k.inviterFbId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    FP6 fp6 = this.requestSource;
                                    boolean zA1S5 = AnonymousClass001.A1S(fp6);
                                    FP6 fp62 = h5k.requestSource;
                                    if (GTE.A06(fp6, fp62, zA1S5, AnonymousClass001.A1S(fp62))) {
                                        Long l5 = this.requestTimestamp;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = h5k.requestTimestamp;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            Long l7 = this.irisSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l7);
                                            Long l8 = h5k.irisSeqId;
                                            if (GTE.A0B(l7, l8, zA1S7, AnonymousClass001.A1S(l8))) {
                                                Long l9 = this.tqSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l9);
                                                Long l10 = h5k.tqSeqId;
                                                if (GTE.A0B(l9, l10, zA1S8, AnonymousClass001.A1S(l10))) {
                                                    Map map = this.requestContext;
                                                    boolean zA1S9 = AnonymousClass001.A1S(map);
                                                    Map map2 = h5k.requestContext;
                                                    if (GTE.A0G(map, map2, zA1S9, AnonymousClass001.A1S(map2))) {
                                                        Integer num = this.randomNonce;
                                                        boolean zA1S10 = AnonymousClass001.A1S(num);
                                                        Integer num2 = h5k.randomNonce;
                                                        if (GTE.A0A(num, num2, zA1S10, AnonymousClass001.A1S(num2))) {
                                                            List list = this.participants;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list);
                                                            List list2 = h5k.participants;
                                                            if (GTE.A0E(list, list2, zA1S11, AnonymousClass001.A1S(list2))) {
                                                                List list3 = this.irisTags;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list3);
                                                                List list4 = h5k.irisTags;
                                                                if (GTE.A0E(list3, list4, zA1S12, AnonymousClass001.A1S(list4))) {
                                                                    List list5 = this.metaTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list5);
                                                                    List list6 = h5k.metaTags;
                                                                    if (!GTE.A0E(list5, list6, zA1S13, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.action, this.recipientFbId, this.inviterFbId, this.requestSource, this.requestTimestamp, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
