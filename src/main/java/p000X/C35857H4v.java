package p000X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.H4v, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35857H4v implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public String link;
    public H5E messageMetadata;
    public List metaTags;
    public FP2 mode;
    public List participants;
    public Integer randomNonce;
    public Map requestContext;
    public Long tqSeqId;
    public static final C58942lE A03 = ECK.A0t();
    public static final C58942lE A02 = ECF.A0z("link", (byte) 11, 2);
    public static final C58942lE A05 = ECF.A0z("mode", (byte) 8, 3);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A09 = ECK.A0m();
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A07 = ECK.A0s();
    public static final C58942lE A06 = ECF.A0z("participants", (byte) 15, 1014);
    public static final C58942lE A01 = ECK.A0o();
    public static final C58942lE A04 = ECK.A0p();

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        p000X.AbstractC30253EFc.A0D();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C35857H4v A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        ArrayList arrayListA1F = null;
        H5E h5eA00 = null;
        String strA0l = null;
        FP2 fp2 = null;
        Long lA0C = null;
        Long lA0C2 = null;
        HashMap mapA1I = null;
        Integer numA0B = null;
        ArrayList arrayListA1F2 = null;
        ArrayList arrayListA1F3 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35857H4v c35857H4v = new C35857H4v();
                c35857H4v.messageMetadata = h5eA00;
                c35857H4v.link = strA0l;
                c35857H4v.mode = fp2;
                c35857H4v.irisSeqId = lA0C;
                c35857H4v.tqSeqId = lA0C2;
                c35857H4v.requestContext = mapA1I;
                c35857H4v.randomNonce = numA0B;
                c35857H4v.participants = arrayListA1F2;
                c35857H4v.irisTags = arrayListA1F3;
                c35857H4v.metaTags = arrayListA1F;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (h5eA00 != null) {
                    return c35857H4v;
                }
                throw FEj.A01(c35857H4v, "Required field 'messageMetadata' was not present! Struct: ");
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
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
                                        int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F2 = ECK.A1F(iA07);
                                        if (iA07 >= 0) {
                                            while (i < iA07) {
                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F2);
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
                                        arrayListA1F3 = ECK.A1F(iA072);
                                        if (iA072 >= 0) {
                                            while (i < iA072) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F3);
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
                    } else if (b == 8) {
                        int iA0f = abstractC30253EFc.A0f();
                        fp2 = iA0f != 0 ? iA0f != 1 ? null : FP2.JOINABLE : FP2.PRIVATE;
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
            abstractC30253EFc.A0y(A03);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.link != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.link);
        }
        if (this.mode != null) {
            abstractC30253EFc.A0y(A05);
            FP2 fp2 = this.mode;
            abstractC30253EFc.A0w(fp2 == null ? 0 : fp2.value);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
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
            abstractC30253EFc.A0y(A01);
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
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35857H4v) {
                    C35857H4v c35857H4v = (C35857H4v) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = c35857H4v.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        String str = this.link;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35857H4v.link;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            FP2 fp2 = this.mode;
                            boolean zA1S3 = AnonymousClass001.A1S(fp2);
                            FP2 fp22 = c35857H4v.mode;
                            if (GTE.A06(fp2, fp22, zA1S3, AnonymousClass001.A1S(fp22))) {
                                Long l = this.irisSeqId;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = c35857H4v.irisSeqId;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    Long l3 = this.tqSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c35857H4v.tqSeqId;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Map map = this.requestContext;
                                        boolean zA1S6 = AnonymousClass001.A1S(map);
                                        Map map2 = c35857H4v.requestContext;
                                        if (GTE.A0G(map, map2, zA1S6, AnonymousClass001.A1S(map2))) {
                                            Integer num = this.randomNonce;
                                            boolean zA1S7 = AnonymousClass001.A1S(num);
                                            Integer num2 = c35857H4v.randomNonce;
                                            if (GTE.A0A(num, num2, zA1S7, AnonymousClass001.A1S(num2))) {
                                                List list = this.participants;
                                                boolean zA1S8 = AnonymousClass001.A1S(list);
                                                List list2 = c35857H4v.participants;
                                                if (GTE.A0E(list, list2, zA1S8, AnonymousClass001.A1S(list2))) {
                                                    List list3 = this.irisTags;
                                                    boolean zA1S9 = AnonymousClass001.A1S(list3);
                                                    List list4 = c35857H4v.irisTags;
                                                    if (GTE.A0E(list3, list4, zA1S9, AnonymousClass001.A1S(list4))) {
                                                        List list5 = this.metaTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list5);
                                                        List list6 = c35857H4v.metaTags;
                                                        if (!GTE.A0E(list5, list6, zA1S10, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.link, this.mode, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
