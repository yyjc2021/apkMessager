package p000X;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Oqb */
/* loaded from: classes10.dex */
public final class C51323Oqb extends MZe {
    public final AtomicReference A00;
    public final C51316OqH A01;

    public C51323Oqb(C51316OqH c51316OqH, C51309Oq8 c51309Oq8) {
        this.A01 = c51316OqH;
        this.A00 = AbstractC50863Ofy.A19(c51309Oq8);
    }

    @Override // p000X.MZe
    public void A00() {
        AtomicReference atomicReference = this.A00;
        C51309Oq8 c51309Oq8 = (C51309Oq8) atomicReference.get();
        if (c51309Oq8 != null) {
            C51309Oq8.A03(c51309Oq8);
            c51309Oq8.A02.BtI();
        }
        atomicReference.set(null);
    }

    @Override // p000X.MZe
    public void A02(Exception exc, Map map, int i, boolean z) {
        AbstractC93754aD.A1L(exc, map);
        AtomicReference atomicReference = this.A00;
        C51309Oq8 c51309Oq8 = (C51309Oq8) atomicReference.get();
        if (c51309Oq8 != null) {
            this.A01.A06.A00(exc);
            C51309Oq8.A01(EnumC52156Pdg.A02, c51309Oq8, exc, "Failed GET request for fetching offset", map, i, C51309Oq8.A00(exc), z);
        }
        atomicReference.set(null);
    }

    @Override // p000X.MZe
    public void A03(String str, int i, Map map) throws IOException, C52297PkB {
        AbstractC93754aD.A1K(str, map);
        AtomicReference atomicReference = this.A00;
        C51309Oq8 c51309Oq8 = (C51309Oq8) atomicReference.get();
        if (c51309Oq8 != null) {
            try {
                c51309Oq8.A02.C5t(str, map);
                try {
                    AbstractC78133k5 abstractC78133k5A00 = AbstractC871143l.A00(str);
                    boolean zA1S = false;
                    long jA16 = -1;
                    try {
                        if (abstractC78133k5A00.A19() != EnumC39391nP.A06) {
                            abstractC78133k5A00.A2B();
                        } else {
                            while (abstractC78133k5A00.A22() != EnumC39391nP.A02) {
                                String strA0q = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                if ("offset".equals(strA0q)) {
                                    jA16 = abstractC78133k5A00.A16();
                                } else if ("duplicate".equals(strA0q)) {
                                    zA1S = abstractC78133k5A00.A1S();
                                }
                                abstractC78133k5A00.A2B();
                            }
                            if (jA16 >= 0) {
                                if (zA1S) {
                                    jA16 = c51309Oq8.A07.A00;
                                }
                                C51309Oq8.A05(c51309Oq8, jA16, zA1S);
                            }
                        }
                        throw new C52297PkB(str);
                    } catch (Exception e) {
                        throw AbstractC871143l.A01(e);
                    }
                } catch (IOException unused) {
                    throw new C52297PkB(str);
                }
            } catch (C52297PkB e2) {
                C51309Oq8.A01(EnumC52156Pdg.A02, c51309Oq8, e2, AbstractC10760Rg.A0Z("Failed to parse offset from GET response:", str), map, i, -1L, true);
            }
        }
        atomicReference.set(null);
    }
}
