package p000X;

import java.io.Serializable;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.H3q, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35826H3q implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("color", (byte) 11, 1);
    public static final C58942lE A01 = ECF.A0z("gradient", (byte) 12, 2);
    public String color;
    public C35760H1c gradient;

    public static C35826H3q A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        C35760H1c c35760H1c = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35826H3q c35826H3q = new C35826H3q();
                c35826H3q.color = strA0l;
                c35826H3q.gradient = c35760H1c;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35826H3q;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s == 2 && b == 12) {
                    abstractC30253EFc.A0o();
                    String strA0l2 = null;
                    ArrayList arrayListA1F = null;
                    while (true) {
                        C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                        byte b2 = c58942lEA0h2.A00;
                        if (b2 == 0) {
                            abstractC30253EFc.A0p();
                            c35760H1c = new C35760H1c();
                            c35760H1c.direction = strA0l2;
                            c35760H1c.style = arrayListA1F;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            break;
                        }
                        short s2 = c58942lEA0h2.A03;
                        if (s2 != 1) {
                            if (s2 == 2 && b2 == 15) {
                                int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                int iA09 = 0;
                                arrayListA1F = ECK.A1F(iA07);
                                if (iA07 < 0) {
                                    AbstractC30253EFc.A0D();
                                    throw C0RU.createAndThrow();
                                }
                                while (iA09 < iA07) {
                                    abstractC30253EFc.A0o();
                                    String strA0l3 = null;
                                    String strA0l4 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                                        byte b3 = c58942lEA0h3.A00;
                                        if (b3 == 0) {
                                            break;
                                        }
                                        short s3 = c58942lEA0h3.A03;
                                        if (s3 != 1) {
                                            if (s3 == 2 && b3 == 11) {
                                                strA0l4 = abstractC30253EFc.A0l();
                                            } else {
                                                TIF.A00(abstractC30253EFc, b3);
                                            }
                                        } else if (b3 == 11) {
                                            strA0l3 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b3);
                                        }
                                    }
                                    abstractC30253EFc.A0p();
                                    C35761H1d c35761H1d = new C35761H1d();
                                    c35761H1d.color = strA0l3;
                                    c35761H1d.position = strA0l4;
                                    iA09 = ECK.A09(c35761H1d, arrayListA1F, iA09);
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                            }
                        } else if (b2 == 11) {
                            strA0l2 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b2);
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 11) {
                strA0l = abstractC30253EFc.A0l();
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
        if (this.color != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.color);
        }
        if (this.gradient != null) {
            abstractC30253EFc.A0y(A01);
            this.gradient.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35826H3q) {
                    C35826H3q c35826H3q = (C35826H3q) obj;
                    String str = this.color;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35826H3q.color;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        C35760H1c c35760H1c = this.gradient;
                        boolean zA1S2 = AnonymousClass001.A1S(c35760H1c);
                        C35760H1c c35760H1c2 = c35826H3q.gradient;
                        if (!GTE.A05(c35760H1c, c35760H1c2, zA1S2, AnonymousClass001.A1S(c35760H1c2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.color, this.gradient);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
