package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.NgX */
/* loaded from: classes9.dex */
public final class C49101NgX implements OYL {
    public static C49101NgX A01;
    public final Map A00;

    public C49101NgX() {
        WeakHashMap weakHashMap = new WeakHashMap();
        this.A00 = weakHashMap;
        C49100NgW c49100NgW = new C49100NgW();
        if (weakHashMap.containsKey("SystemCookieManager")) {
            return;
        }
        weakHashMap.put("SystemCookieManager", c49100NgW);
    }

    public static final C49101NgX A00() {
        C49101NgX c49101NgX = A01;
        if (c49101NgX == null) {
            c49101NgX = new C49101NgX();
        }
        c49101NgX.DIG();
        A01 = c49101NgX;
        return c49101NgX;
    }

    @Override // p000X.OYL
    public void CoF() {
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            ((OYL) itA0u.next()).CoF();
        }
    }

    @Override // p000X.OYL
    public void Cxs(String str, String str2) {
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            ((OYL) itA0u.next()).Cxs(str, str2);
        }
    }

    @Override // p000X.OYL
    public void Cxt(C48158Mus c48158Mus, String str, String str2) {
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            ((OYL) itA0u.next()).Cxt(c48158Mus, str, str2);
        }
    }

    @Override // p000X.OYL
    public void DIG() {
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            ((OYL) itA0u.next()).DIG();
        }
    }

    @Override // p000X.OYL
    public void flush() {
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            ((OYL) itA0u.next()).flush();
        }
    }
}
