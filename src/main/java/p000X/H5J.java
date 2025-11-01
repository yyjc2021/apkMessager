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
public final class H5J implements InterfaceC36431HSl, Serializable, Cloneable {
    public H5C deltaNewMessage;
    public Long irisSeqId;
    public List irisTags;
    public String messageId;
    public List metaTags;
    public Integer randomNonce;
    public H5C repliedToMessage;
    public EnumC32555FPf replyStatus;
    public Map requestContext;
    public Long tqSeqId;
    public EnumC32551FPb viewMode;
    public static final C58942lE A00 = ECF.A0z("deltaNewMessage", (byte) 12, 1);
    public static final C58942lE A03 = ECK.A0k();
    public static final C58942lE A0A = ECF.A0z("viewMode", (byte) 8, 3);
    public static final C58942lE A06 = ECH.A0X("repliedToMessage", (byte) 12);
    public static final C58942lE A07 = ECH.A0Y("replyStatus", (byte) 8);
    public static final C58942lE A01 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A09 = ECK.A0m();
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A05 = ECK.A0s();
    public static final C58942lE A02 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A04 = ECK.A0p();

    public static H5J A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        ArrayList arrayListA1F = null;
        H5C h5cA00 = null;
        String strA0l = null;
        EnumC32551FPb enumC32551FPb = null;
        H5C h5cA002 = null;
        EnumC32555FPf enumC32555FPf = null;
        Long lA0C = null;
        Long lA0C2 = null;
        HashMap mapA1I = null;
        Integer numA0B = null;
        ArrayList arrayListA1F2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5J h5j = new H5J();
                h5j.deltaNewMessage = h5cA00;
                h5j.messageId = strA0l;
                h5j.viewMode = enumC32551FPb;
                h5j.repliedToMessage = h5cA002;
                h5j.replyStatus = enumC32555FPf;
                h5j.irisSeqId = lA0C;
                h5j.tqSeqId = lA0C2;
                h5j.requestContext = mapA1I;
                h5j.randomNonce = numA0B;
                h5j.irisTags = arrayListA1F2;
                h5j.metaTags = arrayListA1F;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                h5j.A01();
                return h5j;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 5) {
                                if (s != 1000) {
                                    int i = 0;
                                    if (s != 1012) {
                                        if (s != 1013) {
                                            switch (s) {
                                                case 1015:
                                                    if (b != 15) {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    } else {
                                                        int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F2 = ECK.A1F(iA07);
                                                        if (iA07 >= 0) {
                                                            while (i < iA07) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F2);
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
                                                        int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F = ECK.A1F(iA072);
                                                        if (iA072 >= 0) {
                                                            while (i < iA072) {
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
                                } else if (b == 10) {
                                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            } else if (b == 8) {
                                int iA0f = abstractC30253EFc.A0f();
                                enumC32555FPf = iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? null : EnumC32555FPf.TEMPORARILY_UNAVAILABLE : EnumC32555FPf.DELETED : EnumC32555FPf.VALID;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 12) {
                            h5cA002 = H5C.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 8) {
                        int iA0f2 = abstractC30253EFc.A0f();
                        enumC32551FPb = iA0f2 != 0 ? iA0f2 != 1 ? iA0f2 != 2 ? null : EnumC32551FPb.PERMANENT : EnumC32551FPb.REPLAYABLE : EnumC32551FPb.READ_ONCE;
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 11) {
                    strA0l = abstractC30253EFc.A0l();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 12) {
                h5cA00 = H5C.A00(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        AbstractC30253EFc.A0D();
        throw C0RU.createAndThrow();
    }

    private void A01() {
        if (this.deltaNewMessage == null) {
            throw FEj.A02(this, "Required field 'deltaNewMessage' was not present! Struct: ");
        }
        if (this.messageId == null) {
            throw FEj.A02(this, "Required field 'messageId' was not present! Struct: ");
        }
        if (this.viewMode == null) {
            throw FEj.A02(this, "Required field 'viewMode' was not present! Struct: ");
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
        if (this.deltaNewMessage != null) {
            abstractC30253EFc.A0y(A00);
            this.deltaNewMessage.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.viewMode != null) {
            abstractC30253EFc.A0y(A0A);
            EnumC32551FPb enumC32551FPb = this.viewMode;
            abstractC30253EFc.A0w(enumC32551FPb == null ? 0 : enumC32551FPb.value);
        }
        if (this.repliedToMessage != null) {
            abstractC30253EFc.A0y(A06);
            this.repliedToMessage.DM3(abstractC30253EFc);
        }
        if (this.replyStatus != null) {
            abstractC30253EFc.A0y(A07);
            EnumC32555FPf enumC32555FPf = this.replyStatus;
            abstractC30253EFc.A0w(enumC32555FPf != null ? enumC32555FPf.value : 0);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A01);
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
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it2 = this.metaTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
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
                if (obj instanceof H5J) {
                    H5J h5j = (H5J) obj;
                    H5C h5c = this.deltaNewMessage;
                    boolean zA1S = AnonymousClass001.A1S(h5c);
                    H5C h5c2 = h5j.deltaNewMessage;
                    if (GTE.A05(h5c, h5c2, zA1S, AnonymousClass001.A1S(h5c2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h5j.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            EnumC32551FPb enumC32551FPb = this.viewMode;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC32551FPb);
                            EnumC32551FPb enumC32551FPb2 = h5j.viewMode;
                            if (GTE.A06(enumC32551FPb, enumC32551FPb2, zA1S3, AnonymousClass001.A1S(enumC32551FPb2))) {
                                H5C h5c3 = this.repliedToMessage;
                                boolean zA1S4 = AnonymousClass001.A1S(h5c3);
                                H5C h5c4 = h5j.repliedToMessage;
                                if (GTE.A05(h5c3, h5c4, zA1S4, AnonymousClass001.A1S(h5c4))) {
                                    EnumC32555FPf enumC32555FPf = this.replyStatus;
                                    boolean zA1S5 = AnonymousClass001.A1S(enumC32555FPf);
                                    EnumC32555FPf enumC32555FPf2 = h5j.replyStatus;
                                    if (GTE.A06(enumC32555FPf, enumC32555FPf2, zA1S5, AnonymousClass001.A1S(enumC32555FPf2))) {
                                        Long l = this.irisSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l);
                                        Long l2 = h5j.irisSeqId;
                                        if (GTE.A0B(l, l2, zA1S6, AnonymousClass001.A1S(l2))) {
                                            Long l3 = this.tqSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l3);
                                            Long l4 = h5j.tqSeqId;
                                            if (GTE.A0B(l3, l4, zA1S7, AnonymousClass001.A1S(l4))) {
                                                Map map = this.requestContext;
                                                boolean zA1S8 = AnonymousClass001.A1S(map);
                                                Map map2 = h5j.requestContext;
                                                if (GTE.A0G(map, map2, zA1S8, AnonymousClass001.A1S(map2))) {
                                                    Integer num = this.randomNonce;
                                                    boolean zA1S9 = AnonymousClass001.A1S(num);
                                                    Integer num2 = h5j.randomNonce;
                                                    if (GTE.A0A(num, num2, zA1S9, AnonymousClass001.A1S(num2))) {
                                                        List list = this.irisTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list);
                                                        List list2 = h5j.irisTags;
                                                        if (GTE.A0E(list, list2, zA1S10, AnonymousClass001.A1S(list2))) {
                                                            List list3 = this.metaTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list3);
                                                            List list4 = h5j.metaTags;
                                                            if (!GTE.A0E(list3, list4, zA1S11, AnonymousClass001.A1S(list4))) {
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
        return Arrays.deepHashCode(new Object[]{this.deltaNewMessage, this.messageId, this.viewMode, this.repliedToMessage, this.replyStatus, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
