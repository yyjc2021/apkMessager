package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TMp {
    public static final C56641SMy A00(String str) {
        C56641SMy c56641SMy = new C56641SMy();
        c56641SMy.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56641SMy;
    }

    public static final C56642SMz A01(Object obj) {
        C56642SMz c56642SMz = new C56642SMz();
        c56642SMz.A00 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56642SMz;
    }

    public Object A02() throws NoSuchMethodException {
        if (this instanceof C56642SMz) {
            return ((C56642SMz) this).A00;
        }
        throw new NoSuchMethodException();
    }

    public String A03() {
        if (this instanceof C56642SMz) {
            return null;
        }
        return ((C56641SMy) this).A00;
    }

    public boolean A04() {
        return this instanceof C56642SMz;
    }
}
