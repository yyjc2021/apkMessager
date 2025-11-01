package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1O1 */
/* loaded from: classes2.dex */
public final class C1O1 {
    public HashMap A00;

    public C1O1(C1O1 c1o1) {
        this.A00 = new HashMap(c1o1.A00);
    }

    public C30441Nv A00() {
        C30441Nv c30441Nv = new C30441Nv();
        Iterator itA10 = AnonymousClass001.A10(this.A00);
        while (itA10.hasNext()) {
            c30441Nv.A00(C18P.A0g(itA10));
        }
        return c30441Nv;
    }

    public C59351Tmn A01() {
        C59351Tmn c59351Tmn = new C59351Tmn();
        Iterator itA10 = AnonymousClass001.A10(this.A00);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            Sfj sfj = new Sfj();
            sfj.A00 = key;
            sfj.A01 = value;
            c59351Tmn.A01(sfj);
        }
        return c59351Tmn;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1O1) {
            return this.A00.equals(((C1O1) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C1O1() {
        this.A00 = new HashMap();
    }
}
