package p000X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.H4o, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35850H4o implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public List participants;
    public Integer randomNonce;
    public List removedAdminFbIds;
    public Map requestContext;
    public Long tqSeqId;
    public static final C58942lE A02 = ECK.A0t();
    public static final C58942lE A06 = ECF.A0z("removedAdminFbIds", (byte) 15, 2);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A08 = ECK.A0m();
    public static final C58942lE A07 = ECK.A0r();
    public static final C58942lE A05 = ECK.A0n();
    public static final C58942lE A04 = ECK.A0i();
    public static final C58942lE A01 = ECK.A0o();
    public static final C58942lE A03 = ECK.A0p();

    public static C35850H4o A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        ArrayList arrayListA1F = null;
        H5E h5eA00 = null;
        ArrayList arrayListA1F2 = null;
        Long lA0C = null;
        Long lA0C2 = null;
        HashMap mapA1I = null;
        Integer numA0B = null;
        ArrayList arrayListA1F3 = null;
        ArrayList arrayListA1F4 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35850H4o c35850H4o = new C35850H4o();
                c35850H4o.messageMetadata = h5eA00;
                c35850H4o.removedAdminFbIds = arrayListA1F2;
                c35850H4o.irisSeqId = lA0C;
                c35850H4o.tqSeqId = lA0C2;
                c35850H4o.requestContext = mapA1I;
                c35850H4o.randomNonce = numA0B;
                c35850H4o.participants = arrayListA1F3;
                c35850H4o.irisTags = arrayListA1F4;
                c35850H4o.metaTags = arrayListA1F;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (h5eA00 == null) {
                    throw FEj.A02(c35850H4o, "Required field 'messageMetadata' was not present! Struct: ");
                }
                if (arrayListA1F2 != null) {
                    return c35850H4o;
                }
                throw FEj.A02(c35850H4o, "Required field 'removedAdminFbIds' was not present! Struct: ");
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                int i = 0;
                if (s != 2) {
                    if (s != 1000) {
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
                                    int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F3 = ECK.A1F(iA07);
                                    if (iA07 >= 0) {
                                        while (i < iA07) {
                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F3);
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
                                    int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F4 = ECK.A1F(iA072);
                                    if (iA072 >= 0) {
                                        while (i < iA072) {
                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F4);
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
                                    int iA073 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F = ECK.A1F(iA073);
                                    if (iA073 >= 0) {
                                        while (i < iA073) {
                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F);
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
                } else if (b == 15) {
                    int iA074 = AbstractC30253EFc.A07(abstractC30253EFc);
                    arrayListA1F2 = ECK.A1F(iA074);
                    if (iA074 >= 0) {
                        while (i < iA074) {
                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F2);
                            i++;
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 12) {
                h5eA00 = H5E.A00(abstractC30253EFc);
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
        if (this.messageMetadata == null) {
            throw FEj.A02(this, "Required field 'messageMetadata' was not present! Struct: ");
        }
        if (this.removedAdminFbIds == null) {
            throw FEj.A02(this, "Required field 'removedAdminFbIds' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A02);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.removedAdminFbIds != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.removedAdminFbIds, (byte) 10);
            Iterator it = this.removedAdminFbIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.participants, (byte) 10);
            Iterator it2 = this.participants.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it2);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it3 = this.irisTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it4 = this.metaTags.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it4);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35850H4o) {
                    C35850H4o c35850H4o = (C35850H4o) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = c35850H4o.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        List list = this.removedAdminFbIds;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35850H4o.removedAdminFbIds;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            Long l = this.irisSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35850H4o.irisSeqId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.tqSeqId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35850H4o.tqSeqId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Map map = this.requestContext;
                                    boolean zA1S5 = AnonymousClass001.A1S(map);
                                    Map map2 = c35850H4o.requestContext;
                                    if (GTE.A0G(map, map2, zA1S5, AnonymousClass001.A1S(map2))) {
                                        Integer num = this.randomNonce;
                                        boolean zA1S6 = AnonymousClass001.A1S(num);
                                        Integer num2 = c35850H4o.randomNonce;
                                        if (GTE.A0A(num, num2, zA1S6, AnonymousClass001.A1S(num2))) {
                                            List list3 = this.participants;
                                            boolean zA1S7 = AnonymousClass001.A1S(list3);
                                            List list4 = c35850H4o.participants;
                                            if (GTE.A0E(list3, list4, zA1S7, AnonymousClass001.A1S(list4))) {
                                                List list5 = this.irisTags;
                                                boolean zA1S8 = AnonymousClass001.A1S(list5);
                                                List list6 = c35850H4o.irisTags;
                                                if (GTE.A0E(list5, list6, zA1S8, AnonymousClass001.A1S(list6))) {
                                                    List list7 = this.metaTags;
                                                    boolean zA1S9 = AnonymousClass001.A1S(list7);
                                                    List list8 = c35850H4o.metaTags;
                                                    if (!GTE.A0E(list7, list8, zA1S9, AnonymousClass001.A1S(list8))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.removedAdminFbIds, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
