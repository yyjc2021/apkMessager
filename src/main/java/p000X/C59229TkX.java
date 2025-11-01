package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.TkX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59229TkX implements InterfaceC36431HSl, Serializable, Cloneable {
    public C59219TkN newContext;
    public SYM type;
    public static final C58942lE A01 = AbstractC56226RyZ.A0Z();
    public static final C58942lE A00 = AbstractC56226RyZ.A0b();

    public static C59229TkX A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        SYM symA00 = null;
        C59219TkN c59219TkN = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C59229TkX c59229TkX = new C59229TkX();
                c59229TkX.type = symA00;
                c59229TkX.newContext = c59219TkN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59229TkX;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s == 2 && b == 12) {
                    abstractC30253EFc.A0o();
                    String strA0l = null;
                    Long lA0C = null;
                    Boolean boolA09 = null;
                    Long lA0C2 = null;
                    String strA0l2 = null;
                    String strA0l3 = null;
                    while (true) {
                        C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                        byte b2 = c58942lEA0h2.A00;
                        if (b2 != 0) {
                            switch (c58942lEA0h2.A03) {
                                case 1:
                                    if (b2 != 10) {
                                        TIF.A00(abstractC30253EFc, b2);
                                        break;
                                    } else {
                                        lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    }
                                case 2:
                                    if (b2 != 2) {
                                        TIF.A00(abstractC30253EFc, b2);
                                        break;
                                    } else {
                                        boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    }
                                case 3:
                                    if (b2 != 10) {
                                        TIF.A00(abstractC30253EFc, b2);
                                        break;
                                    } else {
                                        lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    }
                                case 4:
                                    if (b2 != 11) {
                                        TIF.A00(abstractC30253EFc, b2);
                                        break;
                                    } else {
                                        strA0l2 = abstractC30253EFc.A0l();
                                        break;
                                    }
                                case 5:
                                    if (b2 != 11) {
                                        TIF.A00(abstractC30253EFc, b2);
                                        break;
                                    } else {
                                        strA0l3 = abstractC30253EFc.A0l();
                                        break;
                                    }
                                case 6:
                                    if (b2 != 11) {
                                        TIF.A00(abstractC30253EFc, b2);
                                        break;
                                    } else {
                                        strA0l = abstractC30253EFc.A0l();
                                        break;
                                    }
                                default:
                                    TIF.A00(abstractC30253EFc, b2);
                                    break;
                            }
                        } else {
                            abstractC30253EFc.A0p();
                            c59219TkN = new C59219TkN();
                            c59219TkN.appIdOverride = lA0C;
                            c59219TkN.isLivestreaming = boolA09;
                            c59219TkN.secondsSinceUnlock = lA0C2;
                            c59219TkN.groupPresenceOptions = strA0l2;
                            c59219TkN.pushToken = strA0l3;
                            c59219TkN.hwmEntId = strA0l;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 8) {
                symA00 = SYM.A00(abstractC30253EFc.A0f());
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
        if (this.type != null) {
            abstractC30253EFc.A0y(A01);
            SYM sym = this.type;
            abstractC30253EFc.A0w(sym == null ? 0 : sym.value);
        }
        if (this.newContext != null) {
            abstractC30253EFc.A0y(A00);
            this.newContext.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59229TkX) {
                    C59229TkX c59229TkX = (C59229TkX) obj;
                    SYM sym = this.type;
                    boolean zA1S = AnonymousClass001.A1S(sym);
                    SYM sym2 = c59229TkX.type;
                    if (GTE.A06(sym, sym2, zA1S, AnonymousClass001.A1S(sym2))) {
                        C59219TkN c59219TkN = this.newContext;
                        boolean zA1S2 = AnonymousClass001.A1S(c59219TkN);
                        C59219TkN c59219TkN2 = c59229TkX.newContext;
                        if (!GTE.A05(c59219TkN, c59219TkN2, zA1S2, AnonymousClass001.A1S(c59219TkN2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.type, this.newContext);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
