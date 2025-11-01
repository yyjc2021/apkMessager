package p000X;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.OGo */
/* loaded from: classes9.dex */
public final class C50206OGo implements Map, Serializable {
    public static final C50206OGo A06;
    public transient int A00;
    public transient AbstractC50295OKq A01;
    public transient MCm A02;
    public transient Object A03;
    public transient Object[] A04;
    public transient MCm A05;

    static {
        C50206OGo c50206OGo = new C50206OGo();
        c50206OGo.A03 = null;
        c50206OGo.A04 = new Object[0];
        c50206OGo.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06 = c50206OGo;
    }

    public C50206OGo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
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
        AbstractC50295OKq abstractC50295OKq = this.A01;
        AbstractC50295OKq abstractC50295OKq2 = abstractC50295OKq;
        if (abstractC50295OKq == null) {
            int i = this.A00;
            Object[] objArr = this.A04;
            MCf mCf = new MCf();
            mCf.A02 = objArr;
            mCf.A00 = 1;
            mCf.A01 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = mCf;
            abstractC50295OKq2 = mCf;
        }
        return abstractC50295OKq2.contains(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        MCm mCm = this.A02;
        if (mCm != null) {
            return mCm;
        }
        int i = this.A00;
        Object[] objArr = this.A04;
        MCl mCl = new MCl();
        mCl.A01 = this;
        mCl.A02 = objArr;
        mCl.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = mCl;
        return mCl;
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
            int i2 = this.A00;
            Object[] objArr = this.A04;
            if (i2 != 1) {
                Object obj3 = this.A03;
                if (obj3 != null) {
                    if (obj3 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj3;
                        int length = bArr.length - 1;
                        int iA00 = AbstractC44813L6s.A00(obj.hashCode());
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
                        int iA002 = AbstractC44813L6s.A00(obj.hashCode());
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
                        int iA003 = AbstractC44813L6s.A00(obj.hashCode());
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
        MCm mCm = this.A02;
        MCm mCm2 = mCm;
        if (mCm == null) {
            int i = this.A00;
            Object[] objArr = this.A04;
            MCl mCl = new MCl();
            mCl.A01 = this;
            mCl.A02 = objArr;
            mCl.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = mCl;
            mCm2 = mCl;
        }
        Iterator it = mCm2.iterator();
        int iA03 = 0;
        while (it.hasNext()) {
            iA03 += AnonymousClass001.A03(it.next());
        }
        return iA03;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        MCm mCm = this.A05;
        if (mCm != null) {
            return mCm;
        }
        int i = this.A00;
        Object[] objArr = this.A04;
        MCf mCf = new MCf();
        mCf.A02 = objArr;
        mCf.A00 = 0;
        mCf.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MCk mCk = new MCk();
        mCk.A01 = this;
        mCk.A00 = mCf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = mCk;
        return mCk;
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
        return this.A00;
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

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        AbstractC50295OKq abstractC50295OKq = this.A01;
        if (abstractC50295OKq != null) {
            return abstractC50295OKq;
        }
        int i = this.A00;
        Object[] objArr = this.A04;
        MCf mCf = new MCf();
        mCf.A02 = objArr;
        mCf.A00 = 1;
        mCf.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = mCf;
        return mCf;
    }
}
