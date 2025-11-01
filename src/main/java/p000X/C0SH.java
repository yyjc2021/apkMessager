package p000X;

import java.util.HashMap;

/* renamed from: X.0SH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0SH extends C0SG {
    public final HashMap A00 = new HashMap();

    @Override // p000X.C0SG
    public C07F A00(Object obj) {
        return (C07F) this.A00.get(obj);
    }

    @Override // p000X.C0SG
    public Object A01(Object obj) {
        Object objA01 = super.A01(obj);
        this.A00.remove(obj);
        return objA01;
    }

    @Override // p000X.C0SG
    public Object A02(Object obj, Object obj2) {
        C07F c07fA00 = A00(obj);
        if (c07fA00 != null) {
            return c07fA00.A03;
        }
        HashMap map = this.A00;
        C07F c07f = new C07F(obj, obj2);
        super.A00++;
        C07F c07f2 = this.A01;
        if (c07f2 == null) {
            this.A02 = c07f;
        } else {
            c07f2.A00 = c07f;
            c07f.A01 = c07f2;
        }
        this.A01 = c07f;
        map.put(obj, c07f);
        return null;
    }
}
