package p000X;

import java.util.LinkedHashMap;

/* renamed from: X.1LZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1LZ implements C0LQ {
    public final InterfaceC08480Fn A00;

    public C1LZ(InterfaceC08480Fn interfaceC08480Fn) {
        this.A00 = interfaceC08480Fn;
    }

    @Override // p000X.C0LQ
    public int AUF(int i, String str) {
        LinkedHashMap linkedHashMap;
        Number number;
        C24750yX.A0G(str, 1);
        C1LU c1lu = (C1LU) this.A00.get(i);
        if (c1lu == null || (linkedHashMap = c1lu.A00) == null || (number = (Number) linkedHashMap.get(str)) == null) {
            return -1;
        }
        return number.intValue();
    }

    @Override // p000X.C0LQ
    public int AUG(int i, String str) {
        LinkedHashMap linkedHashMap;
        Number number;
        C24750yX.A0G(str, 1);
        C1LU c1lu = (C1LU) this.A00.get(i);
        if (c1lu == null || (linkedHashMap = c1lu.A01) == null || (number = (Number) linkedHashMap.get(str)) == null) {
            return -1;
        }
        return number.intValue();
    }

    @Override // p000X.C0LQ
    public boolean BZ7(int i) {
        return this.A00.get(i) != null;
    }
}
