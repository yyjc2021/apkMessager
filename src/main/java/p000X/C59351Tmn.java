package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.Tmn */
/* loaded from: classes11.dex */
public final class C59351Tmn implements InterfaceC90614Ks {
    public HashSet A00 = AnonymousClass001.A0x();

    @NeverInline
    public C59351Tmn() {
    }

    public static Iterator A00(C1O1 c1o1) {
        return c1o1.A01().iterator();
    }

    public void A01(Object obj) {
        this.A00.add(obj);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof C59351Tmn) {
            return this.A00.equals(((C59351Tmn) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // p000X.InterfaceC90614Ks, java.lang.Iterable
    public Iterator iterator() {
        return this.A00.iterator();
    }

    @Override // p000X.InterfaceC90614Ks
    public int size() {
        return this.A00.size();
    }
}
