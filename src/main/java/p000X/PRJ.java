package p000X;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class PRJ extends AbstractC51987PQw {
    public static final Map A03;
    public Constructor A00;
    public Map A01;
    public Object[] A02;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(Byte.TYPE, (byte) 0);
        mapA0w.put(Short.TYPE, (short) 0);
        AnonymousClass001.A1E(Integer.TYPE, mapA0w, 0);
        AbstractC93734aB.A1T(Long.TYPE, mapA0w, 0L);
        mapA0w.put(Float.TYPE, AbstractC22355AkG.A0o());
        mapA0w.put(Double.TYPE, AbstractC50864Ofz.A0o());
        mapA0w.put(Character.TYPE, (char) 0);
        AbstractC93734aB.A1U(Boolean.TYPE, mapA0w, false);
        A03 = mapA0w;
    }

    @Override // p000X.AbstractC51987PQw
    public /* bridge */ /* synthetic */ Object A00() {
        return this.A02.clone();
    }
}
