package p000X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.H4d, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35839H4d implements InterfaceC36431HSl, Serializable, Cloneable {
    public List deltas;
    public String errorCode;
    public Long firstDeltaSeqId;
    public Long lastIssuedSeqId;
    public Long queueEntityId;
    public String syncToken;
    public static final C58942lE A00 = ECF.A0z("deltas", (byte) 15, 1);
    public static final C58942lE A02 = ECF.A0z("firstDeltaSeqId", (byte) 10, 2);
    public static final C58942lE A03 = ECK.A0w("lastIssuedSeqId", (byte) 10);
    public static final C58942lE A04 = ECH.A0X("queueEntityId", (byte) 10);
    public static final C58942lE A05 = new C58942lE("syncToken", (byte) 11, 11);
    public static final C58942lE A01 = ECF.A0z("errorCode", (byte) 11, 12);

    public static C35839H4d A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        ArrayList arrayListA1F = null;
        Long lA0C = null;
        Long lA0C2 = null;
        Long lA0C3 = null;
        String strA0l2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35839H4d c35839H4d = new C35839H4d();
                c35839H4d.deltas = arrayListA1F;
                c35839H4d.firstDeltaSeqId = lA0C;
                c35839H4d.lastIssuedSeqId = lA0C2;
                c35839H4d.queueEntityId = lA0C3;
                c35839H4d.syncToken = strA0l2;
                c35839H4d.errorCode = strA0l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35839H4d;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 11) {
                                if (s == 12 && b == 11) {
                                    strA0l = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            } else if (b == 11) {
                                strA0l2 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 10) {
                            lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 10) {
                        lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 10) {
                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 15) {
                int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                arrayListA1F = ECK.A1F(iA07);
                if (iA07 < 0) {
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                for (int i = 0; i < iA07; i++) {
                    C56615SLq c56615SLq = new C56615SLq();
                    c56615SLq.A08(abstractC30253EFc);
                    arrayListA1F.add(c56615SLq);
                }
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
        if (this.deltas != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.deltas);
            Iterator it = this.deltas.iterator();
            while (it.hasNext()) {
                H08.A06(abstractC30253EFc, it);
            }
        }
        if (this.firstDeltaSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.firstDeltaSeqId);
        }
        if (this.lastIssuedSeqId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.lastIssuedSeqId);
        }
        if (this.queueEntityId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.queueEntityId);
        }
        if (this.syncToken != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.syncToken);
        }
        if (this.errorCode != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.errorCode);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35839H4d) {
                    C35839H4d c35839H4d = (C35839H4d) obj;
                    List list = this.deltas;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c35839H4d.deltas;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        Long l = this.firstDeltaSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35839H4d.firstDeltaSeqId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.lastIssuedSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35839H4d.lastIssuedSeqId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Long l5 = this.queueEntityId;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = c35839H4d.queueEntityId;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    String str = this.syncToken;
                                    boolean zA1S5 = AnonymousClass001.A1S(str);
                                    String str2 = c35839H4d.syncToken;
                                    if (GTE.A0D(str, str2, zA1S5, AnonymousClass001.A1S(str2))) {
                                        String str3 = this.errorCode;
                                        boolean zA1S6 = AnonymousClass001.A1S(str3);
                                        String str4 = c35839H4d.errorCode;
                                        if (!GTE.A0D(str3, str4, zA1S6, AnonymousClass001.A1S(str4))) {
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
        return Arrays.deepHashCode(new Object[]{this.deltas, this.firstDeltaSeqId, this.lastIssuedSeqId, this.queueEntityId, this.syncToken, this.errorCode});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
