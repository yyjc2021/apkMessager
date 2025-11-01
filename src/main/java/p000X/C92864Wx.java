package p000X;

import java.util.LinkedHashMap;

/* renamed from: X.4Wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C92864Wx implements C0LQ {
    public InterfaceC08480Fn A00;

    @Override // p000X.C0LQ
    public int AUF(int i, String str) {
        LinkedHashMap linkedHashMap;
        Number number;
        C4U1 c4u1 = (C4U1) this.A00.get(i);
        if (c4u1 == null || (linkedHashMap = c4u1.A00) == null || (number = (Number) linkedHashMap.get(str)) == null) {
            return -1;
        }
        return number.intValue();
    }

    @Override // p000X.C0LQ
    public int AUG(int i, String str) {
        LinkedHashMap linkedHashMap;
        Number number;
        C4U1 c4u1 = (C4U1) this.A00.get(i);
        if (c4u1 == null || (linkedHashMap = c4u1.A01) == null || (number = (Number) linkedHashMap.get(str)) == null) {
            return -1;
        }
        return number.intValue();
    }

    @Override // p000X.C0LQ
    public boolean BZ7(int i) {
        return this.A00.get(i) != null;
    }
}
