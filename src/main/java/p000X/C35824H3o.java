package p000X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.H3o, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35824H3o implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("colorInfo", (byte) 15, 1);
    public List colorInfo;

    public static C35824H3o A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        ArrayList arrayListA1F = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35824H3o c35824H3o = new C35824H3o();
                c35824H3o.colorInfo = arrayListA1F;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35824H3o;
            }
            if (c58942lEA0h.A03 == 1 && b == 15) {
                int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                int iA09 = 0;
                arrayListA1F = ECK.A1F(iA07);
                if (iA07 < 0) {
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                while (iA09 < iA07) {
                    abstractC30253EFc.A0o();
                    String strA0l = null;
                    String strA0l2 = null;
                    String strA0l3 = null;
                    String strA0l4 = null;
                    while (true) {
                        C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                        byte b2 = c58942lEA0h2.A00;
                        if (b2 == 0) {
                            break;
                        }
                        short s = c58942lEA0h2.A03;
                        if (s != 1) {
                            if (s != 2) {
                                if (s != 3) {
                                    if (s == 4 && b2 == 11) {
                                        strA0l4 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b2);
                                    }
                                } else if (b2 == 11) {
                                    strA0l3 = abstractC30253EFc.A0l();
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
                    H2U h2u = new H2U();
                    h2u.bottomColor = strA0l;
                    h2u.topColor = strA0l2;
                    h2u.captionFontColor = strA0l3;
                    h2u.dominantColor = strA0l4;
                    iA09 = ECK.A09(h2u, arrayListA1F, iA09);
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
        if (this.colorInfo != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.colorInfo);
            Iterator it = this.colorInfo.iterator();
            while (it.hasNext()) {
                ((H2U) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35824H3o) {
                    List list = this.colorInfo;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = ((C35824H3o) obj).colorInfo;
                    if (!GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.colorInfo);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
