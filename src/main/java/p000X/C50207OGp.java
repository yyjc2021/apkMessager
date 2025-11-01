package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.OGp */
/* loaded from: classes9.dex */
public final class C50207OGp implements Map, Serializable {
    public static final C50207OGp A06 = new C50207OGp(null, new Object[0], 0);
    public transient AbstractC50298OKt A00;
    public transient MDB A01;
    public transient MDB A02;
    public final transient Object[] A03;
    public final transient int A04;
    public final transient Object A05;

    public C50207OGp(Object obj, Object[] objArr, int i) {
        this();
        this.A05 = obj;
        this.A03 = objArr;
        this.A04 = i;
    }

    public static int A00(int i) {
        return AbstractC44813L6s.A00(i);
    }

    @Override // java.util.Map
    /* renamed from: A01 */
    public final AbstractC50298OKt values() {
        AbstractC50298OKt abstractC50298OKt = this.A00;
        if (abstractC50298OKt != null) {
            return abstractC50298OKt;
        }
        MD7 md7A07 = A07();
        this.A00 = md7A07;
        return md7A07;
    }

    @Override // java.util.Map
    /* renamed from: A02 */
    public final MDB entrySet() {
        MDB mdb = this.A01;
        if (mdb != null) {
            return mdb;
        }
        MDA mdaA05 = A05();
        this.A01 = mdaA05;
        return mdaA05;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r2v0 ??, r2v4 ??, r2v1 ??, r2v2 short[], r2v3 ??, r2v8 byte[], r2v9 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:553)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    public static p000X.C50207OGp A03(p000X.N2C r17, java.lang.Object[] r18, int r19) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C50207OGp.A03(X.N2C, java.lang.Object[], int):X.OGp");
    }

    public static C50207OGp A04(Object obj, Object obj2, Object obj3) {
        AbstractC47432Mi2.A00("com.android.vending.billing.PURCHASES_UPDATED", obj);
        AbstractC47432Mi2.A00("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", obj2);
        AbstractC47432Mi2.A00("com.android.vending.billing.ALTERNATIVE_BILLING", obj3);
        return A03(null, new Object[]{"com.android.vending.billing.PURCHASES_UPDATED", obj, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", obj2, "com.android.vending.billing.ALTERNATIVE_BILLING", obj3}, 3);
    }

    private final MDA A05() {
        return new MDA(this, this.A03, this.A04);
    }

    private final MDD A06() {
        return new MDD(new MD7(this.A03, 0, this.A04), this);
    }

    private final MD7 A07() {
        return new MD7(this.A03, 1, this.A04);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        int i;
        Object obj2;
        if (obj != null) {
            int i2 = this.A04;
            Object[] objArr = this.A03;
            if (i2 != 1) {
                Object obj3 = this.A05;
                if (obj3 != null) {
                    if (obj3 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj3;
                        int length = bArr.length - 1;
                        int iA00 = A00(obj.hashCode());
                        while (true) {
                            int i3 = iA00 & length;
                            i = bArr[i3] & 255;
                            if (i != 255) {
                                if (obj.equals(objArr[i])) {
                                    break;
                                }
                                iA00 = i3 + 1;
                            } else {
                                break;
                            }
                        }
                        obj2 = objArr[i ^ 1];
                        if (obj2 == null) {
                            break;
                        }
                        return obj2;
                    }
                    if (obj3 instanceof short[]) {
                        short[] sArr = (short[]) obj3;
                        int length2 = sArr.length - 1;
                        int iA002 = A00(obj.hashCode());
                        while (true) {
                            int i4 = iA002 & length2;
                            i = (char) sArr[i4];
                            if (i != 65535) {
                                if (obj.equals(objArr[i])) {
                                    break;
                                }
                                iA002 = i4 + 1;
                            } else {
                                break;
                            }
                        }
                        obj2 = objArr[i ^ 1];
                        if (obj2 == null) {
                        }
                    } else {
                        int[] iArr = (int[]) obj3;
                        int length3 = iArr.length - 1;
                        int iA003 = A00(obj.hashCode());
                        while (true) {
                            int i5 = iA003 & length3;
                            i = iArr[i5];
                            if (i != -1) {
                                if (obj.equals(objArr[i])) {
                                    break;
                                }
                                iA003 = i5 + 1;
                            } else {
                                break;
                            }
                        }
                        obj2 = objArr[i ^ 1];
                        if (obj2 == null) {
                            break;
                        }
                    }
                }
            } else if (AbstractC44810L6p.A0f(objArr, 0).equals(obj)) {
                return AbstractC44810L6p.A0f(objArr, 1);
            }
        }
        return null;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC47433Mi3.A00(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        MDB mdb = this.A02;
        if (mdb != null) {
            return mdb;
        }
        MDD mddA06 = A06();
        this.A02 = mddA06;
        return mddA06;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    public final int size() {
        return this.A04;
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw AbstractC10760Rg.A03("size cannot be negative but was: ", size);
        }
        StringBuilder sbA0l = AbstractC44815L6u.A0l(size);
        Iterator it = entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            if (!z) {
                AnonymousClass001.A1G(sbA0l);
            }
            AbstractC44815L6u.A1O(sbA0l, entryA13);
            z = false;
        }
        return AnonymousClass001.A0f(sbA0l);
    }

    public C50207OGp() {
    }
}
