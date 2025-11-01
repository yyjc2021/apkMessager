package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SLl extends H08 {
    public static final C58942lE A01 = ECF.A0z("message", (byte) 12, 1);
    public static final Map A00 = AnonymousClass001.A0w();

    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        if (c58942lE.A03 != 1 || c58942lE.A00 != A01.A00) {
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        abstractC30253EFc.A0o();
        String strA0l = null;
        Integer numA0B = null;
        Integer numA0B2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C59203Tk7 c59203Tk7 = new C59203Tk7();
                c59203Tk7.mid = strA0l;
                c59203Tk7.offset = numA0B;
                c59203Tk7.length = numA0B2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59203Tk7;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b == 8) {
                        numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 8) {
                    numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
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

    @Override // p000X.H08
    public void A09(AbstractC30253EFc abstractC30253EFc, short s) {
        if (s != 1) {
            throw C18O.A0V("Cannot write union with unknown field ", s);
        }
        ((C59203Tk7) this.value_).DM3(abstractC30253EFc);
    }

    public boolean equals(Object obj) {
        if (obj instanceof SLl) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 1) {
            return A01;
        }
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}
