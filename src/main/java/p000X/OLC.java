package p000X;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class OLC<K, V> extends LinkedHashMap<K, V> {
    public static final OLC A00;
    public boolean isMutable = true;

    static {
        OLC olc = new OLC();
        A00 = olc;
        olc.isMutable = false;
    }

    public static int A00(Object a) {
        if (!(a instanceof byte[])) {
            if (a instanceof InterfaceC55761Ro5) {
                throw AnonymousClass001.A0p();
            }
            return a.hashCode();
        }
        byte[] bArr = (byte[]) a;
        Charset charset = AbstractC53355QDl.A04;
        int length = bArr.length;
        for (byte b : bArr) {
            length = (length * 31) + b;
        }
        if (length == 0) {
            return 1;
        }
        return length;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public p000X.OLC A01() {
        /*
            r2 = this;
            boolean r0 = r2.isEmpty()
            X.OLC r1 = new X.OLC
            if (r0 == 0) goto Lc
            r1.<init>()
            return r1
        Lc:
            r1.<init>(r2)
            r0 = 1
            r1.isMutable = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.OLC.A01():X.OLC");
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (!this.isMutable) {
            throw AnonymousClass001.A0p();
        }
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object object) {
        if (!(object instanceof Map)) {
            return false;
        }
        Map map = (Map) object;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator itA10 = AnonymousClass001.A10(this);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (!map.containsKey(entryA13.getKey())) {
                return false;
            }
            Object value = entryA13.getValue();
            Object obj = map.get(entryA13.getKey());
            if (!(((value instanceof byte[]) && (obj instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj) : value.equals(obj))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        Iterator itA10 = AnonymousClass001.A10(this);
        int iA00 = 0;
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            iA00 += A00(entryA13.getValue()) ^ A00(entryA13.getKey());
        }
        return iA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        if (!this.isMutable) {
            throw AnonymousClass001.A0p();
        }
        Charset charset = AbstractC53355QDl.A04;
        if (key == 0) {
            throw new NullPointerException();
        }
        if (value != 0) {
            return super.put(key, value);
        }
        throw new NullPointerException();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map m) {
        if (!this.isMutable) {
            throw AnonymousClass001.A0p();
        }
        Iterator itA0v = C18O.A0v(m);
        while (itA0v.hasNext()) {
            Object next = itA0v.next();
            Charset charset = AbstractC53355QDl.A04;
            if (next == null) {
                throw new NullPointerException();
            }
            if (m.get(next) == null) {
                throw new NullPointerException();
            }
        }
        super.putAll(m);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        if (this.isMutable) {
            return super.remove(key);
        }
        throw AnonymousClass001.A0p();
    }
}
