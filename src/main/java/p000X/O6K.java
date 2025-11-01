package p000X;

/* loaded from: classes9.dex */
public abstract class O6K implements Comparable {
    public static final O6K A00(O6K o6k, Class cls) throws C46687MLr {
        if (cls.isInstance(o6k)) {
            return (O6K) cls.cast(o6k);
        }
        throw new C46687MLr(AbstractC10760Rg.A0x("Expected a ", cls.getName(), " value, but got ", AnonymousClass001.A0Y(o6k)));
    }

    public int A01() {
        if (this instanceof MCB) {
            return 3;
        }
        if (this instanceof MCD) {
            return 5;
        }
        if (this instanceof MCE) {
            return ((((MCE) this).A00 >= 0 ? 0 : 32) >> 5) & 7;
        }
        if (this instanceof MCA) {
            return 2;
        }
        return this instanceof MC9 ? 7 : 4;
    }

    public int A02() {
        if (this instanceof MCD) {
            return ((MCD) this).A00;
        }
        if (this instanceof MCC) {
            return ((MCC) this).A00;
        }
        return 0;
    }
}
